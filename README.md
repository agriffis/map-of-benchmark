```
▶ mise bench
[bench] $ clojure -M:run
Benchmarking Java Map.of:
Evaluation count : 462084 in 6 samples of 77014 calls.
             Execution time mean : 1.297966 µs
    Execution time std-deviation : 0.852481 ns
   Execution time lower quantile : 1.297264 µs ( 2.5%)
   Execution time upper quantile : 1.299310 µs (97.5%)
                   Overhead used : 1.117963 ns

Found 1 outliers in 6 samples (16.6667 %)
        low-severe       1 (16.6667 %)
 Variance from outliers : 13.8889 % Variance is moderately inflated by outliers

Benchmarking Clojure map:
Evaluation count : 127164 in 6 samples of 21194 calls.
             Execution time mean : 4.813660 µs
    Execution time std-deviation : 23.798455 ns
   Execution time lower quantile : 4.789797 µs ( 2.5%)
   Execution time upper quantile : 4.843167 µs (97.5%)
                   Overhead used : 1.117963 ns
```
