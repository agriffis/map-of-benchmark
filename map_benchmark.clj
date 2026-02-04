(ns map-benchmark
  (:require [criterium.core :as crit])
  (:import (java.util Map)))

(defn benchmark-java-map []
  (let [^Map java-map (Map/of "lib" "library/lib.ftl"
                              "my" "library/my.ftl")]
    (crit/quick-bench
     (dotimes [_ 1000]
       (.get java-map "lib")
       (.get java-map "my")))))

(defn benchmark-clojure-map []
  (let [^Map clj-map {"lib" "library/lib.ftl"
                      "my" "library/my.ftl"}]
    (crit/quick-bench
     (dotimes [_ 1000]
       (.get clj-map "lib")
       (.get clj-map "my")))))

(defn -main []
  (println "Benchmarking Java Map.of:")
  (benchmark-java-map)

  (println "\nBenchmarking Clojure map:")
  (benchmark-clojure-map))
