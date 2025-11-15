# 🚀 Unified Test Automation Framework (Selenium + Appium + API + Allure)

An enterprise-grade, modular automation framework supporting:

- **Web UI Testing** → Selenium WebDriver (Chrome, Firefox)
- **Mobile Testing** → Appium (Android & iOS)
- **API Testing** → REST-assured with JSON schema comparison
- **Reporting** → Allure Reports
- **Environment Handling** → Separate `dev`, `staging`, and `prod` property files
- **Utilities** → WaitUtils, ScreenshotUtils, DB Utils, API Helpers, Excel Reader, JSON Utils

---

## 📂 Project Structure

```text
.
├── pom.xml
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── actions/
│   │   │   ├── locators/
│   │   │   ├── utils/
│   │   │   ├── drivers/
│   │   │   └── listeners/
│   │   └── resources
│   │       └── config/
│   ├── expected-json/
│
├── test
│   └── java
│       ├── web/
│       ├── mobile/
│       ├── api/
│       └── base/
│
└── target/
```                 

---

## ⚙️ Setup & Installation

### 1️⃣ Prerequisites
- **Java 11+**
- **Maven 3.8+**
- **Node.js** (optional, for Allure CLI)
- **Appium** (installed & running for mobile tests)
- **Android SDK / Xcode** (for mobile emulators/simulators)

### 2️⃣ Install Dependencies
```bash
mvn clean install
```

### 3️⃣ Configure Environment
Update credentials and URLs in respective property files under `src/main/resources/config/`:

- `dev.properties`
- `staging.properties`
- `prod.properties`

Each contains:
```properties
authUrl=https://auth.dev.example.com
coreUrl=https://core.dev.example.com
shopUrl=https://shop.dev.example.com

admin.username=admin@example.com
admin.password=adminPass

user.username=user@example.com
user.password=userPass
```

---

## ▶️ Running Tests

### Run Web Tests
```bash
mvn clean test -Denv=dev -Dgroups=web
```

### Run Mobile Tests (Android/iOS)
```bash
mvn clean test -Denv=dev -Dgroups=mobile
```

### Run API Tests
```bash
mvn clean test -Denv=dev -Dgroups=api
```

⚡ If no `-Denv` is provided → defaults to **dev**.

---

## 📊 Reports

### Step-by-Step Guide to View Allure Reports

#### **Method 1: Using Allure CLI (Recommended)**

**Step 1:** Run your tests first (if not already run)
```bash
mvn clean test
```

**Step 2:** Generate and open the Allure report
```bash
allure serve allure-results
```

This will:
- Generate the HTML report
- Automatically open it in your default browser
- Start a local server (usually at `http://localhost:random-port`)

**Step 3:** To generate a static report (without opening browser)
```bash
allure generate allure-results -o allure-report --clean
```
Then open `allure-report/index.html` in your browser.

---

#### **Method 2: Using Maven Plugin (Easier)**

**Step 1:** Run tests
```bash
mvn clean test
```

**Step 2:** Generate and serve report using Maven
```bash
mvn allure:serve
```

This automatically:
- Finds the `allure-results` directory
- Generates the report
- Opens it in your browser

**Step 3:** To generate static report only
```bash
mvn allure:report
```
Then open `target/site/allure-maven-plugin/index.html` in your browser.

---

### 📸 Screenshots

Screenshots of failed test cases are stored in:
```
target/screenshots/
```

and automatically attached to Allure reports.

### 🔍 Report Location

- **Allure Results:** `allure-results/` (JSON files generated during test execution)
- **Generated Report:** `allure-report/` (if using `allure generate`) or `target/site/allure-maven-plugin/` (if using Maven plugin)

---

## 🛠 Features
✅ Page Object Model (POM)  
✅ Separate locators & actions  
✅ Environment-specific configs  
✅ API Auth token handling (with refresh token)  
✅ JSON comparison (skip dynamic fields like IDs)  
✅ Screenshot capture on failure  
✅ Allure reporting with screenshots & logs  
✅ DB Utils, Excel Reader, WaitUtils, CommonActions  
✅ CI/CD ready (Jenkins, GitHub Actions, GitLab CI)  

---

## 📌 Future Enhancements
- Dockerized Selenium Grid & Appium
- BrowserStack / SauceLabs / LambdaTest integration
- Visual Testing (Applitools / Percy)
- Dynamic Test Data Factory
- Parallel execution with TestNG + Maven Surefire

---

## 🤝 Contributing
1. Fork the repo  
2. Create a feature branch (`git checkout -b feature/new-utility`)  
3. Commit changes (`git commit -m 'Add new utility'`)  
4. Push & create a Pull Request  

---

## 📜 License
MIT License – free to use and modify.
