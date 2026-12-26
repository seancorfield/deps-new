# Changes

* v0.18.0-alpha3 bb937ba -- 2026-12-26
  * Address [#85](https://github.com/seancorfield/deps-new/issues/85) by switching out the `clj-spdx` library for a caching version of the Babashka code added in v0.17.0.
  * Update Clojure to 1.12.8 in generated projects.
  * Update dev/test deps.

* v0.17.0 657fca6 -- 2026-10-21
  * Add canonicalization for license IDs for Babashka via PR [#83](https://github.com/seancorfield/deps-new/pull/83) from [@borkdude](https://github.com/borkdude).
  * Restore Babashka compatibility via PR [#82](https://github.com/seancorfield/deps-new/pull/82) from [@borkdude](https://github.com/borkdude). This broke in v0.11.0 when the SPDX library was introduced.

* v0.16.0 bac3a23 -- 2026-10-15
  * Add support for `deps.edn` and local templates in the configuration data directory (user-level and directory-level).

* v0.15.0 96d3ca0 -- 2026-10-07
  * Address [#81](https://github.com/seancorfield/deps-new/issues/81) by using `tools.deps.config` for global (user-level) defaults for options.

* v0.14.1 39d257c -- 2026-09-15
  * Address [#80](https://github.com/seancorfield/deps-new/issues/80) by adding `:min-bb-version` ("1.13.222") to generated `bb.edn` files.

* v0.14.0 415b3a8 -- 2026-09-15
  * Address [#79](https://github.com/seancorfield/deps-new/issues/79) by switching `build-bb` folders to use `bb`-driven `build.clj` files.
  * Update LazyTest in generated projects to 2.1.0.
  * Update Clojure to 1.12.6 in generated projects.
  * Update dev/test deps.

* v0.13.0 3406dff -- 2026-08-02
  * Address [#78](https://github.com/seancorfield/deps-new/issues/78) by adding `:raw-exts` option to `template.edn` to augment the list of file extensions that are not processed for substitutions (and are copied as-is). **This currently patches `tools.build` to workaround a [bug in `:non-replaced-exts`](https://ask.clojure.org/index.php/15208/tools-build-copy-task-does-not-respect-non-replaced-exts)**
  * Address [#77](https://github.com/seancorfield/deps-new/issues/77) by expanding the **Writing Templates** documentation to clarify the behavior around the `root` folder, and how to deal with subfolders or files that need different options etc.
  * Fix [#75](https://github.com/seancorfield/deps-new/issues/75) by removing the unnecessary and incorrect `:require` directives from `bb.tmpl` files.

* v0.12.2 465b303 -- 2026-05-30
  * Fix links to git deps via PR [#74](https://github.com/seancorfield/deps-new/pull/74) from [@fmjrey](https://github.com/fmjrey).
  * Update `tools.build` to 0.10.14 in generated projects.
  * Update `deps-deploy` to 0.2.5 in generated projects.

* v0.12.1 883e82c -- 2026-05-12
  * Update Clojure to 1.12.5 in generated projects.

* v0.12.0 cbabae0 -- 2026-05-07
  * Upgrade from EPL-1.0 to EPL-2.0 for broader compatibility. Explicitly allow for relicensing of `deps-new` code under Apache-2.0. Generated projects now default to EPL-2.0, rather than EPL-1.0 as was previously the case.
  * Update dev/test deps, including in generated projects.

* v0.11.1 dd459f0 -- 2026-03-06
  * Address [#72](https://github.com/seancorfield/deps-new/issues/72) by explicitly listing the files to include in the generated documentation, see PR [#73](https://github.com/seancorfield/deps-new/pull/73) from [@fmjrey](https://github.com/fmjrey).
  * Address [#70](https://github.com/seancorfield/deps-new/issues/70) by supporting `:license/id` in `template.edn` files.

* v0.11.0 8629dcc -- 2026-03-04
  * Add `clojure -X:codox` to `deps.edn` so folks can generate API documentation (since cljdoc does not work with source releases on GitHub yet), see PR [#69](https://github.com/seancorfield/deps-new/pull/69) from [@fmjrey](https://github.com/fmjrey).
  * License is now retrieved from SPDX library, default EPL-1.0 can easily be changed with the `:license/id` option, see PR [#68](https://github.com/seancorfield/deps-new/pull/68) from [@fmjrey](https://github.com/fmjrey).
  * Update `test.check` to 1.1.3.
  * Update `tools.build` to 0.10.12.

* v0.10.3 2c012c4 -- 2025-12-11
  * Update default version of Clojure to 1.12.4.

* v0.10.2 3153351 -- 2025-11-25
  * Update `test.check` to 1.1.2.
  * Update `tools.build` to 0.10.11.
  * Update default version of Clojure to 1.12.3.

* v0.10.1 a90029c -- 2025-08-08
  * Address [#66](https://github.com/seancorfield/deps-new/issues/66) by reimplementing `:test-runner` and `:build` options purely in terms of `:data-fn` and `:template-fn` options in `template.edn` files.
  * Address [#65](https://github.com/seancorfield/deps-new/issues/65) by allowing `:data-fn`, `:template-fn`, and `:post-process-fn` to accept either a single symbol or a sequence of symbols, to support multiple transformations in order.
  * Address [#59](https://github.com/seancorfield/deps-new/issues/59) by clarifying how options end up in the `data` hash map.
  * Update `tools.build` to 0.10.10.

* v0.10.0 20e82f8 -- 2025-07-27
  * Add `:build` option to select between `:build` or `:bb` for the main driver of tasks in generated projects.

* v0.9.0 da2f764 -- 2025-06-11
  * Add `:test-runner` option to select between `:clojure-test` or `:lazytest` for the test runner in generated projects.
  * Update default Clojure version in generated projects to 1.12.1.
  * Update `tools.build` to 0.10.9.

* v0.8.1 2859baf -- 2025-05-01
  * Fix [#61](https://github.com/seancorfield/deps-new/issues/61) by removing the spurious self-`require` in `impl`.
  * Switch from Expectations to LazyTest (just in this project, not in generated projects).
  * Update deps.

* v0.8.0 2f96530 -- 2024-09-05
  * Add example of `:post-process-fn` to documentation.
  * Update default Clojure version in generated projects to 1.12.0.
  * Update dev/test/build deps (Clojure to 1.12.0, `tools.build` to 0.10.5).

* v0.7.1 c1e42aa -- 2024-05-07
  * Update default Clojure version in generated projects to 1.11.3; update various other dependencies too.

* v0.7.0 58f2c19 -- 2024-01-13
  * Address [#55](https://github.com/seancorfield/deps-new/issues/55) by adding support for compound template names that can be resolved to git repositories and template paths within them.

* v0.6.0 64e79d1 -- 2023-12-25
  * Address [#54](https://github.com/seancorfield/deps-new/issues/54) by adding `:src-dirs` option to `create` so templates can be found in directories other than on the classpath.
  * Address [#52](https://github.com/seancorfield/deps-new/issues/52) by adding some notes about generated projects to the README.
  * Add `:post-process-fn` support to `template.edn` so that generated projects can be programmatically modified after generation.
  * Add note to README about possible `new` tool install error due to prior `clj-new` install (and how to fix it).

* v0.5.3 c899135 -- 2023-10-06
  * Address [#45](https://github.com/seancorfield/deps-new/issues/45) by updating `tools.build` to 0.9.6 and getting rid of the template `pom.xml` file altogether, in favor of the new `:pom-data` option to `b/write-pom`.
  * Update `expectations` to 2.1.182.

* v0.5.2 253f32a -- 2023-05-07
  * Fix [#49](https://github.com/seancorfield/deps-new/issues/49) by adding `.portal/vs-code.edn` to all `.gitignore` files.

* v0.5.1 21cede2 -- 2023-03-31
  * Fix [#47](https://github.com/seancorfield/deps-new/issues/47) by adding `:only` to template project specs.

* v0.5.0 48bf01e -- 2023-01-31
  * Fix [#43](https://github.com/seancorfield/deps-new/issues/43) by updating `tools.build` to v0.9.2.
  * Address [#42](https://github.com/seancorfield/deps-new/issues/42) by removing `build-clj` wrapper (from `app` and `lib` so far) and using plain `tools.build`.
  * Fix [#39](https://github.com/seancorfield/deps-new/issues/39) by using `.tmpl` file extension for `.clj` and `.edn` resource files in templates.
  * Fix [#37](https://github.com/seancorfield/deps-new/issues/37) by using `tools.deps`'s git provider for [inferring coordinates from lib names](https://clojure.org/reference/deps_and_cli#_git).

* v0.4.13 879c4eb -- 2022-08-02
  * Merge PR [#33](https://github.com/seancorfield/deps-new/pull/33) making `deps-new` compatible with Babashka -- [@borkdude](https://github.com/borkdude).
  * Address [#32](https://github.com/seancorfield/deps-new/issues/32) by adding `:scratch` variable, defaulting to `"scratch"`.

* v0.4.12 37aa288 -- 2022-06-10
  * Bump `deps-new` in `template` to non-broken version.

* v0.4.11 aa172ea -- 2022-06-10
  * Fix git coordinates for `tools.build` #31 (thank you @dpassen).
  * Update default Clojure version to 1.11.1.
  * Update various deps.
  * Add `babashka.cli` example to README (and `ns` metadata to support that).
  * Update README to link to Deps and Cli Reference > Quoting keys and values (for Powershell users).
  * Update `build-clj` to v0.8.2 for underlying updates.
  * Update `tools.build` to v0.8.2 for various enhancements and bug fixes.

* v0.4.10 was broken, sorry!

* v0.4.9 ba30a76 -- 2022-01-04
  * Update `build-clj` to v0.6.6 for another log4j2 update.

* v0.4.8 a059d98 -- 2021-12-23
  * Update `tools.build` to v0.7.4 and `build-clj` to v0.6.5 for bug fixes and enhancements.

* v0.4.7 8fd6af0 -- 2021-12-22
  * Update `tools.build` to v0.7.3 and `build-clj` to v0.6.4 for bug fixes, enhancements, and another log4j2 update.

* v0.4.6 acc1e86 -- 2021-12-15
  * Update `build-clj` to v0.6.3 for another log4j2 update.

* v0.4.5 d2b4cda -- 2021-12-13
  * Update `tools.build` to v0.7.2 and `build-clj` to v0.6.2 (for bug fixes/enhancements in `tools.build`).

* v0.4.4 287c8c9 -- 2021-12-10
  * Update `build-clj` to v0.6.1 (for updated log4j2 dependency) and use "slim" dependency for `app` template.

* v0.4.3 3b96da4 -- 2021-11-28
  * Address #17 by adding `:only` option to copy just named files.
  * Update `build-clj` to v0.5.5 and `tools.build` to v0.6.8.

* v0.4.2 1ec7e62 -- 2021-11-13
  * Clean up `template` template: remove JAR/deploy mentions; add test that validates `template.edn`. #20.
  * Update `build-clj` to v0.5.4 and `tools.build` to v0.6.5.

* v0.4.1 728d512 -- 2021-11-08
  * Clarify coordinates for templates in **More General Usage** in the `README`.
  * Update `build-clj` to v0.5.3 and `tools.build` to v0.6.5.

* v0.4.0 0fb18a6 -- 2021-10-11
  * Add `:raw` mode for copying non-text assets and/or suppressing textual substitution.
  * Document alternative substitution delimiters (added in v0.3.0).
  * Update `tools.build` to v0.6.1 515b334 (for non-replacement on some non-text files).
  * Update `build-clj` to v0.5.2 (`:transitive` support).

* v0.3.3 00192bc -- 2021-10-01
  * Update `template`'s generated `README` to correct how to use the generated project.

* v0.3.2 3e68761 -- 2021-09-28
  * Add clarification on licensing (copied from `clj-new`'s `README`).
  * Update `build-clj` to v0.5.0 (which exposes the various `default-*` functions).

* v0.3.1 e4e5bc0 -- 2021-09-22
  * Update `build-clj` to v0.4.0 (which adds `install` task).

* v0.3.0 419420c -- 2021-09-19
  * Address #8 by adding generation of a `template` project.
  * Fixes a bug in `:transform` handling while copying files that were not explicitly listed.
  * Fixes a bug in the group/artifact ID used in generated `build.clj` files.

* v0.2.1 411e687 -- 2021-09-17
  * Update `build-clj` in `app` and `lib` to v0.3.1 (which uses updated `tools.build` and `deps-deploy` versions).

* v0.2.0 d3e1caa -- 2021-09-16
  * Address #12 by switching all templates to `tools.build` (from `depstar`).
  * Update `.gitignore` template files (includes change of LSP database location).

* v0.1.0 089d868 -- 2021-08-18
  * Initial tagged release.

## Work done prior to v0.1.0

* Address #10 by adding `pom` function to generate a `pom.xml` file into the specified directory.
* Address #5 by adding support for `:data-fn` and `:template-fn` (but need to document these).
* Address #1 by allowing templates to be overlaid on an existing (target) directory if `:overwrite` is any truthy value, except for `:delete` which means to delete an existing (target) directory and then create the project from scratch.
