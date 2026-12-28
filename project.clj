(defproject clojure-sexpr-data "0.1.0-SNAPSHOT"
  :description "Библиотека представления, валидации, запросов, HTML-трансформации и XML/JSON-сериализации данных в S-выражениях"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [org.clojure/data.json "2.5.1"]]
  :plugins [[lein-codox "0.10.8"]]
  :codox {:output-path "target/doc"
          :source-paths ["src"]
          :metadata {:doc/format :markdown}}
  :profiles {:examples {:source-paths ["examples"]}}
  :target-path "target/%s")
