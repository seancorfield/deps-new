# Available Options

The following options can be provided to `deps-new`:

* `:template` (required) -- symbol (or string) identifying the template to use,
* `:name` (required) -- symbol (or string) identifying the project name to create,
* `:target-dir` -- string (or symbol) identifying the directory in which to create the project; defaults to the trailing portion of the qualified project name.
* `:overwrite` -- indicate whether an existing directory should be overwritten (added to), deleted, or prevent creation of the project; defaults to `nil` (prevents creation of the project); `:delete` means delete the existing directory and then create the project; any other truthy value means overlay the project on the existing directory.
* `:test-runner` -- as of v0.9.0, you can override the default (Cognitect) test runner in generated projects by specifying `:test-runner :lazytest`; as of v0.10.1, this is implemented via `org.corfield.new.transformers/choose-test-runner` as a `:template-fn` in the `app`, `lib`, and `template` templates.
* `:build` -- as of v0.10.0, you can override the default `build.clj` generation to add Babashka tasks for your project by specifying `:build :bb`; as of v0.10.1, this is implemented via `org.corfield.new.transformers/maybe-add-bb` as a `:data-fn` in `app` and `lib` templates.

All of these options, except `:name`, end up in the `data` hash map, available
to the template and any `:data-fn`, `:template-fn`, or `:post-process-fn`
transformers. The `:raw-name` key is added with the original value of the
`:name` option.

The following optional keys can be provided to override defaults in the template:

* `:artifact/id` -- the `artifact-id` to use in the `pom.xml` file; defaults to the trailing portion of the qualified project name,
* `:description` -- a string used in the generated README and `pom.xml` files to describe the project; the default value is typically provided by `template.edn`,
* `:developer` -- the capitalized version of your current username,
* `:group/id` -- the `group-id` to use in the `pom.xml` file; defaults the leading portion of the qualified project name, prefixed by `net.clojars.` if it does not already contain a `.`,
* `:main` -- the trailing portion of the qualified project name,
* `:name` -- the qualified project name (if the original `:name` was not a qualified symbol, e.g., `foo`, then this will be `foo/foo`),
* `:now/date` -- the current date, formatted as `yyyy-MM-dd`,
* `:now/year` -- the current year (four digits),
* `:raw-name` -- the original project name as supplied on the command-line (which may be unqualified),
* `:scm/domain` -- `"github.com"` unless the leading portion of the qualified project name suggests this should be hosted on `gitlab` or another SCM provider,
* `:scm/user` -- the leading portion of the qualified project name, with known SCM hosts removed and with leading `com.` or `org.` removed,
* `:scm/repo` -- the trailing portion of the qualified project name,
* `:top` -- the leading portion of the qualified project name, with known SCM hosts removed.
* `:user` -- your current username,
* `:version` -- the version string; defaults to `"0.1.0-SNAPSHOT"`.
* `:license/id` -- the license for the project if different than the default ``EPL-2.0``, see the [SPDX license list](https://spdx.org/licenses/) for a list of available license identifiers. The OSI also displays the SPDX id in their [listing of OSI-approved licenses](https://opensource.org/licenses). If the license required does not exist in SPDX, you can request its inclusion (if open source) and/or create your own template. From the license id the following additional keys are derived:
    * `:license/name`, the name of the license,
    * `:license/url`, the URL associated with the license,
    * `:license/text`, the full text of the license.
* `:licenses` -- the store to use for retrieving license information, which may be:
    * `:cache`, the default, to get license info from SPDX and build an incremental cache,
    * `:no-cache`, to get license info from SPDX without updating the local cache,
    * `:local-only`, to get license info from a local cache of common SPDX licenses,
    * DEPRECATED: `:jar` and `:full-cache`, introduced in v0.17.0 for use with the SPDX library, are now both treated as `:cache`; `:jar` was previously the default.

All of these options also end up in the `data` hash map, either as their
default value or the overridden value passed on the command line.

Any additional options you provide to the `deps-new` command will be also passed
through to the template as part of the `data` map, as well as any `:data-fn`,
`:template-fn`, or `:post-process-fn` transformers.

# Global Defaults

As of v0.15.0, you can configure "global" (user-level) defaults for any options
in `deps-new`. This is done via the recently released
[tools.deps.config](https://github.com/clojure/tools.deps.config) library,
which means that the you should create `.cljconf/org.corfield/deps-new.edn`
under your Clojure configuration directory (either `$HOME/.config/clojure`
if you follow XDG conventions, or `$HOME/.clojure` otherwise).

For example, you might decide to change the defaults for `:build` and `:test-runner`,
amongst others:

```
# XDG style:
> cat ~/.config/clojure/.cljconf/org.corfield/deps-new.edn 
{:build :bb
 :developer "Jane Engineer"
 :test-runner :lazytest
 :user "janee"}

# default:
> cat ~/.clojure/.cljconf/org.corfield/deps-new.edn 
{:build :bb
 :developer "Jane Engineer"
 :test-runner :lazytest
 :user "janee"}
```

These can still be overridden on the command line but can make those invocations
a lot simpler, since you no longer have to override `deps-new`'s defaults.

# "Project" Defaults

Although you wouldn't normally be creating new projects with `deps-new` inside
an actual project, you _can_ have per-directory defaults as well, by creating 
`.cljconf/org.corfield/deps-new.edn` in the directory where you will be
creating new projects. This might be useful if you have separate directories
for your open source projects, your school projects, or any other category.
`tools.deps.config` will automatically merge directory-specific defaults
over any global defaults, followed by any command-line options.
