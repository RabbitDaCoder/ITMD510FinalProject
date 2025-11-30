### Retail Shop Management System (JavaFX + MySQL)

#### Overview
This is a simple retail shop desktop application built with JavaFX and MySQL. It supports:
- User signup and login
- Role-based dashboards (Admin and User)
- Admin: manage Products and Users (full CRUD)
- User: browse products added by Admin and buy
- Global Transactions list (role-aware Back navigation)
- Centralized scene loading and global styling

The UI is designed to be consistent across views using shared CSS. Window size is now flexible and preserved when navigating between screens.

---

### Folder structure
```
ITMD510FinalProject/
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/shop/
│  │  │     ├─ Main.java
│  │  │     ├─ controllers/
│  │  │     │  ├─ LoginController.java
│  │  │     │  ├─ SignupController.java
│  │  │     │  ├─ AdminDashboardController.java
│  │  │     │  ├─ UserDashboardController.java
│  │  │     │  ├─ ProductController.java
│  │  │     │  ├─ UsersController.java
│  │  │     │  ├─ TransactionsController.java
│  │  │     │  ├─ AddUserController.java
│  │  │     │  └─ EditUserController.java
│  │  │     ├─ models/
│  │  │     │  ├─ DBConnect.java
│  │  │     │  ├─ Product.java
│  │  │     │  ├─ ProductDAO.java
│  │  │     │  ├─ Sale.java
│  │  │     │  ├─ SalesDAO.java
│  │  │     │  ├─ User.java
│  │  │     │  └─ UserDAO.java
│  │  │     └─ utils/
│  │  │        ├─ AppConstants.java
│  │  │        ├─ SceneLoader.java
│  │  │        └─ Session.java
│  │  └─ resources/
│  │     ├─ css/
│  │     │  ├─ styles.css
│  │     │  ├─ components.css
│  │     │  ├─ dashboard.css
│  │     │  └─ auth.css
│  │     └─ views/
│  │        ├─ login.fxml
│  │        ├─ signup.fxml
│  │        ├─ admin_dashboard.fxml
│  │        ├─ user_dashboard.fxml
│  │        ├─ products.fxml
│  │        ├─ users.fxml
│  │        ├─ transactions.fxml
│  │        ├─ add_user.fxml
│  │        └─ edit_user.fxml
└─ out/ (IDE build output)
```

---

### Prerequisites
- JDK 17 (recommended) or later
- IntelliJ IDEA (Community or Ultimate)
- JavaFX SDK 21+ (download from https://openjfx.io)
- MySQL Server 8.x
- MySQL Connector/J (JDBC driver JAR) 8.x

---

### Configure JavaFX in IntelliJ
There is no Gradle/Maven; you add JavaFX manually.

1) Download and unzip the JavaFX SDK (e.g., `javafx-sdk-21`).
2) In IntelliJ: File → Project Structure → Libraries → + → Java → select the `lib` folder inside your JavaFX SDK.
3) Add the library to your project modules (Dependencies tab → Scope: Compile).
4) VM options for running the app (Run/Debug Configurations → VM options):
```
--module-path "C:\\path\\to\\javafx-sdk-21\\lib" --add-modules javafx.controls,javafx.fxml
```
Adjust the path for your system. On macOS/Linux, use forward slashes.

---

### Add MySQL Connector/J (JDBC driver)
1) Download MySQL Connector/J (e.g., `mysql-connector-j-8.4.0.jar`).
2) In IntelliJ: File → Project Structure → Libraries → + → Java → pick the downloaded JAR.
3) Add it to your module dependencies (Scope: Compile).

Tip: You can place the JAR under a local `libs/` folder inside the project and reference it from there.

---

### Database setup
Create a database and required tables. You can use this minimal schema that matches the DAO code:
```sql
CREATE DATABASE IF NOT EXISTS retail_shop;
USE retail_shop;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role ENUM('admin','user') NOT NULL DEFAULT 'user'
);

CREATE TABLE IF NOT EXISTS products (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  price DOUBLE NOT NULL,
  quantity INT NOT NULL
);

CREATE TABLE IF NOT EXISTS sales (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  product_id INT NOT NULL,
  quantity INT NOT NULL,
  total DOUBLE NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- seed an admin user (plain text password per current implementation)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')
ON DUPLICATE KEY UPDATE username=username;
```

---

### Configure database connection
Edit `src/main/java/com/shop/models/DBConnect.java` to set your connection string, user, and password. A typical implementation looks like:
```java
// DBConnect.java (example)
private static final String URL = "jdbc:mysql://localhost:3306/retail_shop?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASS = "your_password";

public static Connection getConnection() {
    try {
        return DriverManager.getConnection(URL, USER, PASS);
    } catch (SQLException e) {
        e.printStackTrace();
        return null;
    }
}
```

Make sure MySQL is running and reachable at the URL you set. If you change the database name or host/port, update the URL accordingly.

---

### How to run
1) Open the project in IntelliJ.
2) Ensure JavaFX Library and VM options are configured (see above).
3) Ensure MySQL Connector/J is added as a library.
4) Create the database and tables (schema above) and configure `DBConnect.java` credentials.
5) Run `com.shop.Main`.

On start, the app tries to connect to MySQL and prints a message in the Run console.

---

### Application flow
- Login
  - `LoginController` authenticates via `UserDAO.login(username, password)`.
  - On success, `Session.setCurrentUser(user)` and routes to the appropriate dashboard.

- Admin Dashboard
  - See total Products, Sales, and Users.
  - Navigate to Products, Users, or Transactions.
  - Logout clears the session.

- User Dashboard
  - See total Products and your Transactions count.
  - Navigate to Products (to buy) or Transactions.
  - Logout clears the session.

- Products (Admin only)
  - Table of products with Add, Edit, Delete.
  - Uses `ProductDAO` for persistence.

- Users (Admin only)
  - Table with Add, Edit, Delete.
  - Uses `UserDAO` for persistence. Prevents deleting the currently logged-in admin.

- User Products (User)
  - Table of available products. Enter quantity and click Buy.
  - Saves a sale via `SalesDAO.addSale` and decrements product quantity.

- Transactions (Admin/User)
  - Shows all sales. Back button returns to correct dashboard based on role.

---

### API (DAO) reference
- `UserDAO`
  - `login(String username, String password) : User`
  - `register(String username, String password) : boolean`
  - `getAllUsers() : ObservableList<User>`
  - `getTotalUsers() : int`
  - `createUser(String username, String password, String role) : boolean`
  - `updateUser(int id, String username, String role, String passwordOrNull) : boolean`
  - `deleteUser(int id) : boolean`

- `ProductDAO`
  - `getAllProducts() : ObservableList<Product>`
  - `getTotalProducts() : int`
  - `updateProduct(int id, String name, double price, int qty) : boolean`
  - `deleteProduct(int id) : boolean`
  - plus any add/create methods used by dialogs

- `SalesDAO`
  - `getAllSales() : ObservableList<Sale>`
  - `getTotalSales() : int`
  - `addSale(int userId, int productId, int qty, double total) : boolean`

Utilities:
- `SceneLoader.load(Stage, String)` centralizes loading FXML and attaching global styles.
- `Session` holds the current `User` in memory.
- `AppConstants` holds UI sizing options.

---

### Window sizing and behavior
We updated sizing so the app stays at the size you set while navigating to other pages.

- `AppConstants.USE_FIXED_SIZE = false` by default. This preserves whatever size the user has set when switching screens.
- `SceneLoader` reuses the existing `Scene` and calls `setRoot(...)` to keep size.
- The Stage is resizable, with optional minimum size `MIN_WIDTH`/`MIN_HEIGHT`.
- If you want a fixed size instead, set `USE_FIXED_SIZE = true` and adjust `STAGE_WIDTH`/`STAGE_HEIGHT`.

---

### Styling
Global stylesheets are attached automatically to every scene:
- `css/styles.css`
- `css/components.css`
- `css/dashboard.css`
- `css/auth.css`

You can add classes in FXML and define them in these files for a consistent look.

---

### Troubleshooting
- JavaFX errors about modules: ensure VM options point to the correct JavaFX SDK `lib` directory and include `javafx.controls,javafx.fxml`.
- Cannot connect to MySQL: verify credentials, port, and that MySQL is running. Try connecting with a MySQL client using the same URL.
- No tables or sample data: run the SQL schema above.
- CSS not applied: the CSS files must be under `src/main/resources/css`. Paths are case-sensitive.

---

### Security note
Passwords are currently stored in plain text to match the provided schema. For production, switch to hashed passwords (e.g., BCrypt) and update `UserDAO.login/register` accordingly.
