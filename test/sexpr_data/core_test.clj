(ns sexpr-data.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [sexpr-data.core :as core]))

(deftest test-core-contract
  (testing "создание и нормализация узлов"
    (let [raw [:book {:id "b1"}
               [:title "Война и мир"]
               nil
               [:price {:currency "RUB"} 950]]
          norm (core/normalize raw)]
      (is (core/element? norm))
      (is (= :book (core/tag norm)))
      (is (= {:id "b1"} (core/attrs norm)))
      (is (= "b1" (core/attr norm :id)))
      (is (= :none (core/attr norm :missing :none)))
      (is (= [:book {:id "b1"}
              [:title {} "Война и мир"]
              [:price {:currency "RUB"} 950]]
             norm))))

  (testing "дочерние элементы и текстовое содержимое"
    (let [node (core/normalize [:p "Текст " [:b "жирный"] "!"])]
      (is (= 3 (count (core/children node))))
      (is (= [[:b {} "жирный"]] (core/child-elements node)))
      (is (= "Текст жирный!" (core/text-content node))))))
