(ns sexpr-data.core
  "Модель древовидных данных в расширенных S-выражениях")

(defn element?
  "Проверка, является ли узел элементом"
  [node]
  (and (vector? node)
       (keyword? (first node))))

(defn leaf?
  "Проверка, является ли узел листовым значением"
  [node]
  (or (string? node)
      (number? node)
      (boolean? node)))

(defn text-node?
  "Проверка, является ли узел строковым листом"
  [node]
  (string? node))

(defn element
  "Создание канонического узла [tag attrs & children]"
  ([tag]
   (element tag {}))
  ([tag attrs & children]
   {:pre [(keyword? tag)
          (map? attrs)
          (every? keyword? (keys attrs))]}
   (into [tag attrs] (remove nil? children))))

(defn- expand-children
  "Раскрытие вложенных списков дочерних узлов"
  [items]
  (mapcat (fn [item]
            (cond
              (nil? item) nil
              (element? item) [item]
              (sequential? item) (expand-children item)
              :else [item]))
          items))

(defn normalize
  "Приведение узла и его поддерева к каноническому виду"
  [node]
  (cond
    (element? node)
    (let [[t & body] node
          has-attrs? (map? (first body))
          node-attrs (if has-attrs? (first body) {})
          raw-children (if has-attrs? (rest body) body)
          norm-children (map normalize (expand-children raw-children))]
      (apply element t node-attrs norm-children))

    (leaf? node)
    node

    :else
    (throw (ex-info "Неподдерживаемый узел дерева" {:node node}))))

(defn tag
  "Тег элемента"
  [node]
  {:pre [(element? node)]}
  (first node))

(defn attrs
  "Карта атрибутов элемента"
  [node]
  {:pre [(element? node)]}
  (let [second-item (second node)]
    (if (map? second-item) second-item {})))

(defn attr
  "Значение атрибута элемента"
  ([node k]
   (get (attrs node) k))
  ([node k default]
   (get (attrs node) k default)))

(defn children
  "Все дочерние узлы элемента"
  [node]
  {:pre [(element? node)]}
  (let [body (rest node)]
    (if (map? (first body))
      (vec (rest body))
      (vec body))))

(defn child-elements
  "Только дочерние элементы без текстовых листьев"
  [node]
  (filterv element? (children node)))

(defn text-content
  "Конкатенация всего текстового содержимого поддерева"
  [node]
  (cond
    (leaf? node) (str node)
    (element? node) (apply str (map text-content (children node)))
    :else ""))
