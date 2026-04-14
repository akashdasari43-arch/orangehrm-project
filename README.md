# OrangeHRM Test Automation Framework

A Selenium-based Hybrid POM Framework built with Java, TestNG, Maven, and Apache POI to automate end-to-end testing of the OrangeHRM HR Management application.

---

## 🛠️ Tech Stack

| Tool | Purpose |
|------|---------|
| Java 11 | Programming Language |
| Selenium WebDriver 4.18 | Browser Automation |
| TestNG 7.9 | Test Execution & Reporting |
| Maven | Build Management & Dependency |
| Apache POI 5.2 | Excel Data-Driven Testing |
| Page Object Model | Framework Design Pattern |

---

## 📁 Project Structure

```
OrangeHRM_Automation/
├── src/test/java/
│   ├── base/
│   │   └── BaseClass.java          # Driver setup, teardown, config reader
│   ├── pages/
│   │   ├── LoginPage.java          # Login page elements & actions
│   │   ├── DashboardPage.java      # Dashboard navigation
│   │   ├── AddEmployeePage.java    # PIM - Add Employee form
│   │   ├── LeavePage.java          # Leave Management module
│   │   └── AdminPage.java          # Admin - User Management
│   ├── tests/
│   │   ├── LoginTest.java          # 9 Login test scenarios
│   │   ├── PIMTest.java            # 6 PIM test scenarios
│   │   ├── LeaveTest.java          # 6 Leave test scenarios
│   │   └── AdminTest.java          # 6 Admin test scenarios
│   └── utilities/
│       └── ExcelUtils.java         # Apache POI Excel reader
├── src/test/resources/
│   ├── config.properties           # Browser, URL, credentials config
│   └── testdata/
│       └── OrangeHRM_TestData.xlsx # Excel test data (Login + Employee)
├── testng.xml                      # TestNG suite — runs all 4 modules
└── pom.xml                         # Maven dependencies
```

---

## ✅ Test Coverage

### Login Module (9 Test Cases)
- Valid admin login
- Invalid username / Invalid password
- Empty username / Empty password / Both empty
- Data-driven login from Excel (5 data rows)
- Logout verification
- Page title verification

### PIM - Employee Management (6 Test Cases)
- Navigation to PIM module
- Add new employee with valid data
- Data-driven employee addition from Excel (3 records)
- Mandatory field validation — empty First Name
- Mandatory field validation — empty Last Name
- Add employee with Login Details enabled

### Leave Management (6 Test Cases)
- Navigation to Leave module
- Apply Leave page load verification
- Apply for leave with valid data
- Validation when Leave Type not selected
- Leave List page verification
- My Leave page verification

### Admin - User Management (6 Test Cases)
- Navigation to Admin module
- User Management page verification
- Add User form loads
- Add new system user
- Search user functionality
- Empty username validation

**Total: 27 Test Cases across 4 modules**

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 11 or above installed
- Maven installed
- Chrome browser installed
- OrangeHRM installed locally at `http://127.0.0.1/orangehrm-2.5.0.2/`

### Steps to Run

1. Clone this repository
```bash
git clone https://github.com/YOUR_USERNAME/OrangeHRM_Automation.git
cd OrangeHRM_Automation
```

2. Update `src/test/resources/config.properties` with your local credentials

3. Run all tests via Maven
```bash
mvn test
```

4. View TestNG report
```
Open: test-output/index.html
```

---

## 📊 Excel Test Data

File: `src/test/resources/testdata/OrangeHRM_TestData.xlsx`

**Sheet: LoginData**
| Username | Password | ExpectedResult |
|----------|----------|----------------|
| admin | admin | pass |
| admin | wrongpass | fail |
| invaliduser | admin | fail |

**Sheet: EmployeeData**
| FirstName | LastName | EmployeeID |
|-----------|----------|------------|
| Ravi | Kumar | EMP101 |
| Priya | Sharma | EMP102 |

---

## 🔧 Configuration

Edit `src/test/resources/config.properties`:

```properties
baseURL=http://127.0.0.1/orangehrm-2.5.0.2/login.php
browser=chrome
implicitWait=10
pageLoadTimeout=30
adminUsername=admin
adminPassword=admin
```

---

## 👤 Author

**D. N. V. S. Akash**  
QA Engineer | Automation Tester  
[LinkedIn](#) | [GitHub](#)
