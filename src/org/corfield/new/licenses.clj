;; copyright (c) 2026 Francois Rey, Michiel Borkent, Sean Corfield, all rights reserved

(ns org.corfield.new.licenses
  "Light wrapper around the [clj-spdx](https://github.com/pmonks/clj-spdx)
  library to access the license repository managed by [SPDX](https://spdx.dev/)."
  (:require [babashka.http-client :as http]
            [clojure.data.json :as json]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(def ^:private license-cache-root
  "Location under `deps-new/resources` where license JSON files are cached."
  "org/corfield/new/licenses/")

(defn fetch-licenses-json
  "Depending on the value of `fetch`, either `:always` fetch from the SPDX 
   website, `:never` fetch from the SPDX website, or `:auto` (the default)
   which will fetch from the SPDX website if necessary, otherwise use the local
   cache if available (common licenses are cached in `deps-new`).

   If `:fetch :never` is specified, the function will only use the local cache 
   and will return `nil` if the license JSON is not available locally.

   Returns the specified SPDX license JSON `file` (either from the SPDX website
   or the local cache), or `nil` if not found.

   If successful, return the `transform`d JSON content."
  [& {:keys [file transform fetch update-cache]
      :or {file         "licenses.json"
           transform    json/read-str
           fetch        :auto
           update-cache true}}]
  (let [{:keys [status body deps-new/cached]}
        (if-let [json (and (not= :always fetch)
                           (io/resource (str license-cache-root file)))]
          {:status 200 :body (slurp json) :deps-new/cached true}
          (if (= :never fetch)
            {:status 404}
            (do
              (println "Fetching" file "from SPDX website...")
              (http/get (str "https://spdx.org/licenses/" file) {:throw false}))))]
    (when (= 200 status)
      (when (and update-cache (not cached))
        ;; index file is always present, so we use that as an anchor point:
        (let [index (io/file (io/resource (str license-cache-root "licenses.json")))]
          (println "Caching" file "locally...")
          (spit (io/file (.getParent index) file) body)))
      (transform body))))

(def ^:private cached-licenses
  "The commonly-used licenses we cache inside `deps-new`."
  ["AGPL-3.0" "Apache-2.0" "EPL-2.0" "GPL-3.0" "MIT" "Unlicense"])

(defn update-licenses-resource
  "Fetches the SPDX licenses JSON and updates the local resource files
   for the default cached licenses list and any additional `:license/ids`
   specified (as a vector of symbols or strings)."
  [{:license/keys [ids]}]
  (let [opts {:fetch :always :transform identity}]
    (fetch-licenses-json opts)
    (doseq [license (into cached-licenses ids)]
      (fetch-licenses-json (assoc opts :file (str license ".json"))))))

(defn- get-license-info
  "Returns license info for string-id from the SPDX license JSON passed in,
  or an empty map if SPDX does not list string-id.
  string-id matches a license id in any case."
  [licenses-json string-id opts]
  (let [canonical-id (some (fn [{:strs [licenseId]}]
                             (when (= (str/lower-case string-id)
                                      (str/lower-case licenseId))
                               licenseId))
                           (get licenses-json "licenses"))
        {:strs [licenseId name licenseText seeAlso]}
        (or (some-> canonical-id (str ".json")
                    (as-> file (fetch-licenses-json (assoc opts :file file))))
            (and (not= canonical-id string-id)
                 (fetch-licenses-json (assoc opts :file (str string-id ".json"))))
            {})]
    {:id licenseId :name name :text licenseText :see-also seeAlso}))

(def default-license-id
  "The default license id as a string."
  "EPL-2.0")

(defn id->license
  "Retrieve the info and text of a license identified by option `:license/id`.
  If `:license/id` is not provided it defaults to `\"EPL-2.0\"`, a license
  traditionally used in clojure projects.
  Other popular licenses are `\"MIT\"`, `\"Apache-2.0\"`, or any
  identifier found in the [SPDX license list](https://spdx.org/licenses/).

  Returns a map with the following entries:

    - `:licenses`, specifies where to get license info (see below)
    - `:license/id`, the SPDX identifier of the license
    - `:license/name`, the name of the license,
    - `:license/url`, the URL associated with the license,
    - `:license/text`, the full text of the license.
  The returned map will always contain the above keys, though their values
  may indicate a missing license attribute.

  An exception is thrown when a license is not found or the `:licenses` value 
  is invalid.

  The license info is either retrieved from a local cache (that is part of
  `deps-new`), or from the [SPDX license website](https://spdx.org/licenses/).
  library so as to not require internet access. Alternatively use the `:licenses`
  option which may be:

    - `:cache`, the default, to get license info from the local cache, or the
      SPDX website if not cached; any fetched licenses will be cached locally,
    - `:no-cache`, to get license info from the local cache, or the
      SPDX website if not cached; the local cache will NOT be updated,
    - `:local-only`, to get license info from the local cache only, without fetching 
      from the SPDX website (a request for an uncached license will fail).
    - `:jar`, DEPRECATED: treated as `:cache`,
    - `:full-cache`, DEPRECATED: treated as `:cache`."
  [{:keys [licenses], opts-id :license/id
    :or {licenses :cache opts-id default-license-id} :as license-opts}]
  (let [string-id (if (str/blank? (str opts-id))
                    default-license-id
                    (str opts-id))
        ;; handle 0.17.0 options that are now deprecated:
        licenses (if (#{:jar :full-cache} licenses)
                   (do
                     (println "DEPRECATED! :licenses" licenses "is treated as :cache")
                     :cache)
                   licenses)
        opts
        (case licenses
          :cache ; default: add to the local cache as needed
          {}     ; :fetch :auto :update-cache true
          :no-cache
          {:update-cache false} ; :fetch :auto
          :local-only
          {:fetch :never :update-cache false}
          (throw (ex-info ":licenses must be :cache, :no-cache, or :local-only" license-opts)))
        {:keys [id name text see-also]}
        (get-license-info (fetch-licenses-json) string-id opts)
        ;; helper fn to flag missing license attributes
        missing (fn [fieldname]
                  (format "*No %s for \"%s\" in SPDX *" fieldname id))]
    (if id
      {:licenses     licenses
       :license/id   id
       :license/name (or name             (missing "name"))
       :license/url  (or (first see-also) (missing "URL"))
       :license/text (or text             (missing "text"))}
      (throw (ex-info (format "License with id \"%s\" not found" string-id) opts)))))

(comment
  (id->license {:license/id "MIT"})
  (id->license {:license/id "Unlicense"})
  (id->license {:license/id "Apache-2.0" :licenses :jar})
  (id->license {:license/id "Apache-1.0" :licenses :no-cache})
  (id->license {:license/id "Apache-1.0" :licenses :local-only})
  (-> (fetch-licenses-json :transform json/read-str)
      (get "licenses")
      (->> (map #(get % "licenseId"))
           (sort)
           (filter #(re-find #"UNL" (str/upper-case %)))))
  )
