# Digital Wallet - Selenium (Java/TestNG) tests

SOURCE framework for the Selenium-to-Playwright migration harness. 8 tests (TC01-TC07, TC10) using Page Objects and `data-testid` locators.

```
# start the app: (cd ../digital-wallet-app && npm start)
mvn -q test                       # headless Chrome; -Dheadless=false to watch; -DbaseUrl=... to override
mvn -q -Dtest=WalletTests#tc03_transfer test
```
Needs Chrome plus a matching chromedriver (Selenium Manager downloads it automatically when allowed).

## Status
Compiles with `mvn test-compile`. Not executed in the build sandbox: the cached chromedriver (150) did not match installed Chrome (158) and the driver download was blocked. Run it locally with a matching chromedriver.
