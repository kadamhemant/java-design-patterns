# Java examples

Runnable Java 21 code for every pattern page on the site. Packages follow `dp/<category>/<pattern>/`
(e.g. `dp.creational.singleton`). The site imports these files directly with Vite `?raw` imports.

```bash
# run all tests
mvn -q test

# run one pattern's demo (replace the main class)
mvn -q compile exec:java -Dexec.mainClass=dp.creational.singleton.Demo

# run a single pattern's test
mvn -q test -Dtest=SingletonTest
```

Requires JDK 21+ and Maven 3.9+.
