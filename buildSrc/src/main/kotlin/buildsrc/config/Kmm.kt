package buildsrc.config

import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension

/**
 * `kotlin-js` adds a directory in the root-dir for the Yarn lock.
 * That's a bit annoying. It's a little neater if it's in the
 * gradle dir, next to the version-catalog.
 */
fun Project.relocateKotlinJsStore() {
  afterEvaluate {
    rootProject.extensions.findByType<YarnRootExtension>()?.apply {
      lockFileDirectoryProperty.set(
        rootProject.layout.projectDirectory.dir("gradle/kotlin-js-store"),
      )

      // Keep transitive dependencies in the Kotlin/JS Yarn lockfile past
      // versions with open Dependabot advisories. Before adding a resolution,
      // try unpinning stale resolutions; remove each one when the upstream
      // dependency graph requires a patched version naturally.
      // No patched 7.x release exists for this advisory; 8.0.3 is required.
      resolution("diff", "8.0.3") // GHSA-73rr-hh4g-fpgx / CVE-2026-24001
      // Keep this aligned with the documentation site's patched pin.
      // GHSA-qj8w-gfj5-8c6v, GHSA-5c6j-r48x-rmvq, GHSA-m5mm-p8h7-m29v
      resolution("serialize-javascript", "7.1.4")
      // 15.0.14 is the first release patched for GHSA-w4g8-mp59-hhc3
      // (CVE-2026-162268; affects >= 9.2.0, < 15.0.14), reachable via
      // mocha's ^10.4.5. It also covers GHSA-ph72-6qx5-m2gq
      // (CVE-2026-162270; affects >= 10.4.0, <= 15.0.4; the 14.x line
      // ended at 14.0.9, so it cannot patch that one),
      // GHSA-c2rc-mfgr-7g6v (CVE-2026-162274, patched by 14.0.9/15.0.3),
      // GHSA-hp5p-9wvv-f553 (CVE-2026-162277, patched by 14.0.8/15.0.1)
      // and GHSA-qxr8-q827-836c (CVE-2026-137196), which the previous
      // pins covered. Without this pin, yarn resolves glob 10.5.0 for
      // mocha's ^10.4.5. Remove when the upstream graph requires a
      // patched version naturally.
      resolution("glob", "15.0.14")
      // 11.0.25 is the first release patched for GHSA-p9q2-3w37-w9wr
      // (CVE-2026-162207); it also covers GHSA-cf2h-pxjq-68xw,
      // GHSA-hqmv-qgp3-jx75 and GHSA-3924-r96c-gp9w (patched by 11.0.10).
      // Pinned at 11.0.26, the first release also satisfying glob
      // 15.0.14's ^11.0.26 requirement. Remove when the upstream graph
      // resolves patched minimatch for every consumer (glob's ^11.0.26
      // and mocha's ^9.0.5) without a pin.
      resolution("minimatch", "11.0.26")
    }
  }
}
