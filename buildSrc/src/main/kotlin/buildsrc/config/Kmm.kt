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
      resolution("glob", "14.0.6") // GHSA-qxr8-q827-836c / CVE-2026-137196
      // 11.0.25 is the first release patched for GHSA-p9q2-3w37-w9wr
      // (CVE-2026-162207); it also covers GHSA-cf2h-pxjq-68xw,
      // GHSA-hqmv-qgp3-jx75 and GHSA-3924-r96c-gp9w (patched by 11.0.10).
      // Without this pin, yarn keeps minimatch@11.0.10 for ^11.0.5.
      resolution("minimatch", "11.0.25")
      // 7.1.1 also covers GHSA-w3gc-668g-rf8f / CVE-2026-137197, where 7.1.0
      // still allowed command injection for non-plain Windows commands.
      resolution("cross-spawn", "7.1.1") // GHSA-ghv9-86vm-4v8m / CVE-2026-137199
      resolution("terser", "5.51.3") // GHSA-6jpm-p5cq-9q44
      resolution("webpack", "5.104.1") // GHSA-8fgc-7cc6-rx7x, GHSA-38r7-794h-5758
      // GHSA-8r9p-f939-6h3c, GHSA-q3jh-wrc6-jgq8, GHSA-mrwp-f3q8-3g9p: the last
      // one covers 1.16.0 and 1.16.1, the two releases the earlier pins needed.
      resolution("follow-redirects", "1.16.2")
    }
  }
}
