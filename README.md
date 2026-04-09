# 🚀 Job Hunter API

A robust Java-based Web Scraper and RESTful API designed to automate the process of finding job opportunities. This project helps developers and job seekers by centralizing job listings from multiple sources into a single, structured data format.

---

## 🎯 Purpose & Benefits
Searching for jobs across multiple platforms can be time-consuming. **Job Hunter API** solves this by:

* **Automating Discovery:** Scrapes job boards (like Programathor) automatically.
* **Data Standardization:** Converts raw HTML data into clean, structured JSON.
* **Efficiency:** Reduces the time spent on manual searches, allowing users to focus on applications.

---

## 🛠️ Tech Stack
* **Java 21:** Core programming language.
* **Spring Boot 3:** Framework for building the REST API.
* **Spring Data JPA:** For database management and persistence.
* **Lombok:** To reduce boilerplate code (Getters, Setters, Builders).
* **Maven:** Project management and build automation.
* **Jsoup:** Powerful library for fetching and parsing HTML.

---

## 📋 Features
* [x] Automated web scraping for job positions.
* [x] Refactored codebase with English naming conventions.
* [x] Structured DTOs for clean API responses.
* [x] Built-in testing suite for service reliability.

---

## ⚙️ How to Use

### Prerequisites
* JDK 17 or higher
* Maven 3.6+

### Installation
1.  Clone the repository:
    ```bash
    git clone [https://github.com/cauafern/job-hunter-api.git](https://github.com/cauafern/job-hunter-api.git)
    ```
2.  Navigate to the project folder:
    ```bash
    cd job-hunter-api
    ```
3.  Build the project:
    ```bash
    mvn clean install
    ```

### Running the API
Run the following command to start the server:
```bash
mvn spring-boot:run
