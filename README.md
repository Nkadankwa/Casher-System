# Casher-System

Casher-System is a JavaFX checkout application for cashier login, product lookup, sale totals and plain-text receipts.

## Local setup

Use JDK 21 and MySQL. Maven targets Java 21 and declares JavaFX, the JavaFX Maven plugin and MySQL Connector/J.

1. Review `billingsystem.sql` before importing it into an isolated development MySQL instance. Use fictional records for testing.
2. Check the connection settings in `src/main/java/utils/DBHelper.java` and `DBUtils.java` against your local instance. Connection details are embedded in the project. Keep local credentials out of commits.
3. From the directory containing `pom.xml`, run `./mvnw javafx:run` on Unix or `.\mvnw.cmd javafx:run` on Windows.

## Usage

1. **Login** with a local test cashier account.
2.  **Checkout Process:**
    * Navigate to the **Cash Page**.
    * Enter a product code in the search bar and the amount bought, then click **Add to List**.
    * Once all items are added, enter the customer's cash amount in the **Payment** field.
    * Click **Print** to finalize the sale and generate the text receipt in the output directory.
3. **Product catalog** — Open the product management page to inspect the available records.

## Example receipt

```text
Individual Bill
Cashier Name: Demo
Items Purchased:
1. Name: Notebook | Price: 3.50 | Quantity: 2 | Total: 7.00
Total: 7.00
Payment: 10.00
Change: 3.00
```

## How the desktop application is organized

| Component | Responsibility |
| --- | --- |
| `HelloApplication` | Loads FXML views and switches between screens. |
| `LoginPageController` and `LoginBLL` | Handle sign-in and the cashier session. |
| `CashpageController` | Maintains the checkout table, calculates totals and writes receipts. |
| `CashPageBLL` | Looks up a product by code and handles cashier status updates. |
| `ProductMng` | Loads product records into the catalog table. |
| `DBHelper` and `DBUtils` | Connect application logic to MySQL through JDBC. |

The Maven build sets the Java language target to 21. If JavaFX fails to launch, check the JDK used by Maven with `mvn -version` and compare it with the IDE project SDK. FXML views are packaged under `src/main/resources/com/example/`.

## Checking a sale

Use a test product priced at 3.50. Add two units and tender 10.00. The expected total is 7.00 and the expected change is 3.00. Check both the screen and the receipt below.

The print handler opens two text files relative to the process working directory. It appends to the combined bill file and rewrites the individual bill file. If a previous receipt appears to have disappeared, check the combined file and the launch directory selected by your IDE.

## Scope

The checkout records an amount tendered and calculates change. It does not establish that a payment provider processed a transaction. The catalog controller supports loading and viewing products. Use a disposable database for evaluation because the project includes embedded connection settings and a SQL dump.
