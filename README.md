# 📌 Selenium Maven TestNG Framework

## 📖 Project Overview

This project is a **Test Automation Framework** built using:

* **Java**
* **Selenium WebDriver**
* **TestNG**
* **Apache Maven**

It follows a structured approach with reusable utilities, configuration handling, and TestNG suite execution.

---

## 🏗️ Project Structure

```id="r1"
Module3_SeleniumMavenTestProject
│── src/main/java                # Core Java code (if any)
│── src/test/java
│   ├── com.linda.maven.testcases   # Test cases
│   ├── com.linda.maven.utils       # Utility classes
│
│── src/test/resources
│   ├── config.properties           # Configuration file
│   ├── TC0001.xml                  # TestNG suite file
│
│── pom.xml                         # Maven configuration
│── target/                         # Build output
│── test-output/                    # TestNG reports
```

---

## ⚙️ Tech Stack

* Java 17
* Selenium WebDriver
* TestNG
* Apache Maven

---

## 🔧 Prerequisites

Make sure you have installed:

* Java (JDK 17 or above)
* Maven
* IDE (Eclipse / IntelliJ)

Verify installation:

```id="r2"
java -version
mvn -version
```

---

## 🚀 How to Run Tests

### ▶️ Using Maven

```id="r3"
mvn clean install
```

### ▶️ Using TestNG XML

* Navigate to:

```
src/test/resources/TC0001.xml
```

* Right click → Run as **TestNG Suite**

---

## 🧪 Test Execution Configuration

The TestNG suite is configured in:

```id="r4"
src/test/resources/TC0001.xml
```

And mapped in `pom.xml` using:

```xml
<suiteXmlFiles>
    <suiteXmlFile>src/test/resources/TC0001.xml</suiteXmlFile>
</suiteXmlFiles>
```

---

## 📂 Key Components

### 🔹 BaseClass.java

* Handles WebDriver setup & teardown
* Common test initialization

### 🔹 PropertiesUtil.java

* Reads values from `config.properties`

### 🔹 TestListenerUtils.java

* Implements TestNG listeners for reporting/logging

---

## 📊 Reports

After execution, reports are available at:

```id="r5"
/test-output/index.html
```

---

## 🔑 Configuration

Modify environment-specific values in:

```id="r6"
src/test/resources/config.properties
```

Example:

```properties
browser=chrome
url=https://example.com
headless=true
```

---

## 🛠️ Maven Plugins Used

* `maven-compiler-plugin` – Compiles source code
* `maven-surefire-plugin` – Executes TestNG tests
* `maven-source-plugin` – Generates source JAR files

---

## ❗ Common Issues

### ❌ mvn not recognized

* Ensure Maven is installed
* Add `MAVEN_HOME/bin` to PATH

### ❌ Tests not running

* Check TestNG XML path in `pom.xml`
* Verify class names in suite file

---