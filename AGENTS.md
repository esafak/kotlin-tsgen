* Inspect available MCP tools before starting. Mention relevant ones to subagents.
* Assume that tests pass in the main branch.
* Follow conventional commits with the following PR template, printed as a code block for easy copying.
```
## Why?

## This PR will...
* Bullet list

## Testing
* Move relevant material from previous section here.

## Notes
[things that did not fit above. omit section otherwise]
```
* Before committing, loop until a reviewer subagent signs off, then ask the user whether they want to review it too.
* Do not commit directly on `main`; create or switch to a feature branch first.
* Follow-up commits in the PR do not need to repeat the template and may use regular conventional commits.
* Do not amend or force-push over existing commits once a PR is opened; create a new commit.
* Amending commits is allowed before a PR is created.
* Do not rebase PR branches — rebasing rewrites history and destroys the PR.
* Do not create a new PR to fix a broken one — fix the existing branch and PR instead.
* Do not use --no-verify to bypass hooks; correct the issues.
* Do not download tools; ask the user to install them.
* Keep multiplatform Kotest `FunSpec` tests flat; Kotlin/JS does not support nested `context` blocks.
* Use mise to test and lint; don't call gradle directly.
* Search for Chrome-compatible browsers if Chrome is missing.
* Refresh the Kotlin/JS lockfile with `mise x -- ./gradlew kotlinUpgradeYarnLock kotlinStoreYarnLock --no-daemon`.
* Validate Kotlin/JS lockfile changes with `mise x -- ./gradlew kotlinNpmInstall --no-daemon` and `mise x -- ./gradlew :modules:kotlin-tsgen-core:jsTest --no-daemon`.
* Resolve a dependency advisory by moving to a patched version, even across a major version. Only ignore an advisory when upstream has no patched release, and say so in the ignore entry.
* Keep the documentation site's dependencies free of unaccepted high or critical advisories: `:site:check` runs `pnpm audit --audit-level=high`, so a new advisory fails the build. Fix it with a version, not with an ignore entry.
* Keep the Kotlin/JS dependencies free of unaccepted advisories: the `yarnAudit` task checks the tree against the registry's advisory endpoint, so a new advisory fails the build. Fix it with a version, not with an ignore entry.
* When adding a site pnpm override or Kotlin/JS Yarn resolution for an advisory, first test removing each existing one: remove it only if the upstream chain resolves a patched version without it and any documented removal conditions are met (see the header in `site/pnpm-workspace.yaml` and the comment in `buildSrc/src/main/kotlin/buildsrc/config/Kmm.kt`).
* Keep the `hk.pkl` package version on the same major as the `hk` version in `mise.toml`: a mismatch makes the config unloadable, and every linter silently stops running.
