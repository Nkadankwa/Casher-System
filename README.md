# Casher-System (POS Billing Application)

A robust Point of Sale (POS) and inventory management desktop application built with **Java** and **JavaFX**. This system is designed to streamline checkout processes, manage product databases, and generate detailed plain-text transaction receipts. 

## 🚀 Features

### 1. Secure Authentication
* **Cashier Login:** Dedicated login portal requiring a `User Code` and `Password`.
* **Session Management:** Tracks the active cashier and machine status throughout the application lifecycle.

### 2. Point of Sale (POS) Terminal
* **Quick Item Entry:** Search and add products to the cart using their unique Product Code and specifying the quantity.
* **Real-Time Calculations:** Automatically calculates unit prices, original prices, and final totals.
* **Payment Processing:** Accepts customer payment input and instantly calculates the required change.
* **Receipt Generation:** Automatically generates formatted `.txt` bills (e.g., `2024-09-11-individualBill.txt`) containing:
    * Cashier Name & ID
    * Machine Code & Sales Code
    * Timestamp (Date & Time)
    * Itemized list of purchased products
    * Total, Payment amount, and Change

### 3. Inventory & Product Management
* **Product Dashboard:** View a complete, real-time list of all inventory items.
* **Add/Remove Products:** Seamlessly add new items (Name, Unit, Price, Amount) or remove discontinued items from the database.
* **Operation Logging:** Tracks backend modifications, logging the operation time, type (e.g., DELETE), and associated comments.

## 🛠️ Technology Stack

* **Programming Language:** Java (JDK 17+)
* **GUI Framework:** JavaFX (FXML for layout design)
* **Architecture:** Model-View-Controller (MVC) Pattern
    * *Controllers:* `CashpageController`, `LoginPageController`, `ProductMngController`, etc.
    * *Views:* Standard FXML files.
    * *Data Access:* DAO (Data Access Object) pattern handling database queries (`ProductInfoDAO`, `CashierDAO`).
* **Database:** Relational Database (via JDBC and custom `DBHelper` utility)
* **IDE:** IntelliJ IDEA (Recommended)

## 📋 Prerequisites

To run this application locally, ensure you have the following installed:
* [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or higher.
* [JavaFX SDK](https://gluonhq.com/products/javafx/) matching your JDK version.
* A compatible relational database server (e.g., MySQL, PostgreSQL) configured with the necessary schemas.
* An IDE such as IntelliJ IDEA or Eclipse.

## ⚙️ Installation & Setup

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/Nkadankwa/Casher-System.git](https://github.com/Nkadankwa/Casher-System.git)
    cd Casher-System
    ```

2.  **Configure the Database:**
    * Create a local database.
    * Locate the SQL dump or schema creation files in the repository (if provided) and execute them to create the required tables:
        * `db_productinfo`
        * `db_casherinfo`
        * `db_saledetailinfo`
    * Update the database connection string, username, and password in the `tools.DBHelper` or configuration file.

3.  **Setup JavaFX in your IDE:**
    * Add the JavaFX `lib` folder to your project's libraries/dependencies.
    * Add the following VM options to your Run Configuration:
        ```text
        --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml
        ```

4.  **Run the Application:**
    * Navigate to `src/main/java/com/example/` and execute the `HelloApplication.java` class to launch the software.

## 🖥️ Usage Guide

1.  **Login:** Launch the app and enter the default cashier credentials (e.g., User Code: `100001`).
2.  **Checkout Process:**
    * Navigate to the **Cash Page**.
    * Enter a product code in the search bar and the amount bought, then click **Add to List**.
    * Once all items are added, enter the customer's cash amount in the **Payment** field.
    * Click **Print** to finalize the sale and generate the text receipt in the output directory.
3.  **Manage Inventory:**
    * Navigate to the **Product Management Page**.
    * Use the right-hand panel to input details for a new product and click **Add**.
    * Select an existing product from the table and click **Remove** to delete it.

## 📄 Output Example (Receipt)
Receipts are saved in the project's target directory. Here is an example of the output format:
```text
Individual Bill
====================================
Cashier Name: YASER
Cashier Code: 100001
Machine Code: 1002
Cash Machine Status: Online
Sales Code: 202411160FF91970
Date: 2024-11-16
Time: 15:08:21
------------------------------------
Items Purchased:
1. Name: cell phone | Price: 3.20 | Quantity: 4.0 | Total: 12.80
------------------------------------
Total: 12.80
Payment: 20.00
Change: 7.20
