🚀 Auto Test Case Generator
AI-Assisted Selenium Test Generation + Dynamic TestNG Execution + Extent Reporting (HTML + PDF)
This project automatically generates Selenium test cases from a given webpage URL, compiles them at runtime, executes them using TestNG, and produces rich Extent HTML + PDF reports — all through a clean Spring Boot web UI.

✨ Key Features
🧠 AI-Inspired Test Case Generator
Parses DOM dynamically
Extracts input fields, buttons, links, forms
Generates smart test steps
Creates Java TestNG test files under:
src/test/java/generatedtests/
⚙️ Dynamic Runtime Compilation
Uses Java Compiler API (ToolProvider.getSystemJavaCompiler)
Compiles generated tests into:
target/test-classes/

🧪 TestNG Execution Engine

Builds TestNG suite XML programmatically

Loads compiled classes using custom URLClassLoader

Executes tests and captures all results (pass/fail/stacktrace)

📊 Modern Extent Reporting

Includes:
🟢 Spark HTML Report
📘 PDF Report (Grasshopper Extent PDF)
🎨 Dark theme
📈 Animated pass/fail bars
🔽 Expand/collapse test steps
📁 Reports stored in:
src/main/reports/

🌐 Clean Web UI (Thymeleaf)

Pages included:
Input URL
Generate Tests
Run Tests
View Reports

🏗 Project Structure
auto-tc-generator/
├── src/
│   ├── main/
│   │   ├── java/com/example/autotc/
│   │   │   ├── controller/UIController.java
│   │   │   ├── service/
│   │   │   │   ├── PageFetcher.java
│   │   │   │   ├── DomParser.java
│   │   │   │   ├── TestCaseGenerator.java
│   │   │   │   ├── TestExecutor.java
│   │   │   │   └── ReportGenerator.java
│   │   ├── resources/
│   │   │   ├── templates/index.html
│   │   │   ├── extent-config.json
│   │   │   └── application.properties
│   │   └── reports/  ← (Generated HTML + PDF reports)
│   └── test/
│       └── java/generatedtests/ ← (Generated Test Classes)
├── pom.xml
└── README.md

🔧 How It Works
1️⃣ Generate Tests
Go to:
http://localhost:9091
Enter any webpage URL.
Click Generate Tests.
A Java test file is created under:
src/test/java/generatedtests/GeneratedTests_<timestamp>.java

2️⃣ Run Tests
Click Run Generated Tests.
Steps that happen automatically:
Finds the latest generated .java file
Compiles it
Loads it via URLClassLoader
Generates a TestNG suite in-memory
Executes all tests
Generates HTML + PDF Extent Reports
You are redirected to the HTML report.

3️⃣ View Reports
Reports available at:
src/main/reports/report-<timestamp>.html
src/main/reports/report-<timestamp>.pdf
UI auto-redirects after test execution.

📦 Dependencies

Major libraries used:

Component	            Library
Web Framework	        Spring Boot 3.x
UI	                    Thymeleaf
Test Execution	        TestNG
Browser Automation	    Selenium WebDriver
PDF Reporting	        extent-pdf-report
HTML Reporting	        Extent Spark Reporter
DOM Parser	            Jsoup
Dynamic Compilation	    Java Compiler API
Frontend Chart	        Chart.js

Required Maven Dependencies (primary)
<dependency>
<groupId>com.aventstack</groupId>
<artifactId>extentreports</artifactId>
<version>5.1.1</version>
</dependency>

<dependency>
    <groupId>tech.grasshopper</groupId>
    <artifactId>extent-pdf-report</artifactId>
    <version>2.10.0</version>
</dependency>

<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.10.2</version>
</dependency>

<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.23.0</version>
</dependency>

▶️ How to Run the Project
1. Build the project
   **mvn clean install**

2. Start Spring Boot app
   **mvn spring-boot:run**

3. Open UI

➡️ http://localhost:9091/

📘 Configuration
Edit API timeouts, browser config, or headless mode in:
src/main/java/com/example/autotc/util/SeleniumUtil.java

📤 Export Report to PDF
Project automatically generates PDF reports via:
ExtentPdfReporter pdf = new ExtentPdfReporter("src/main/reports/report.pdf");
No manual steps required.

🛠 Troubleshooting
❌ Java compiler not available
Run with full JDK, not JRE:
java -version
javac -version

❌ “Name for argument not specified”
Add in pom.xml:

<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <configuration>
        <parameters>true</parameters>
    </configuration>
</plugin>

❌ Report loads blank
Usually means:
Test class didn't compile
Wrong classloader
Missing @Test methods
Check backend logs.

🧩 Roadmap
🚀 Multi-URL batch test generation
🤖 AI-based assertion engine
🏗 Playwright support
☁️ Upload reports to S3 / GCS
🎥 Video recording of test runs

🏁 Conclusion
This project gives you a complete AI-powered test automation pipeline, from test generation → runtime execution → rich reporting, all from a simple web UI.