(ns sexpr-data.demo
  "Сквозной модельный пример каталога библиотеки (задача T7)"
  (:require [sexpr-data.core :as core]))

(def sample-catalog
  (core/normalize
   [:catalog {:version "1.0" :library "НГУ"}
    [:book {:id "b1" :lang "ru" :year 1869 :available true}
     [:title "Война и мир"]
     [:author "Л. Н. Толстой"]
     [:price {:currency "RUB"} 950]]
    [:book {:id "b2" :lang "en" :year 1984 :available false}
     [:title "SICP"]
     [:author "H. Abelson"]
     [:author "G. J. Sussman"]
     [:price {:currency "USD"} 45]]]))

(defn -main
  "Запуск демонстрации каталога"
  [& _]
  (println "Корневой тег:" (core/tag sample-catalog))
  (println "Атрибуты:" (core/attrs sample-catalog))
  (println "Книг в каталоге:" (count (core/child-elements sample-catalog))))

(comment (-main))
