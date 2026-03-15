# Selenium Web Element Extraction & Handling Project

## Project Overview

This project demonstrates various Selenium WebDriver techniques for extracting and interacting with web elements using Java. It includes examples for extracting elements, handling dropdowns, retrieving links, and working with HTML tags.

The project follows a modular structure where each functionality is separated into different packages for better readability and maintainability.

## Tech Stack

* Java
* Selenium WebDriver
* Maven (optional if used)
* ChromeDriver
* Test Automation Concepts

## Project Structure

### Base Setup

**base/baseTest.java**

This class initializes the Selenium WebDriver and provides common setup configurations required for executing test cases.

### Element Extraction

**ElementExtraction/extractElements.java**

Demonstrates how to:

* Locate multiple web elements
* Extract data from page elements
* Iterate through element collections

### Link Extraction

**LinkExtraction/extractingLinks.java**

Shows how to:

* Identify all anchor tags on a webpage
* Extract URLs from links
* Print or validate links

### Handling Dropdowns

**handlingDropdowns/dropdownElements.java**

Illustrates:

* Selecting dropdown values
* Using Selenium Select class
* Handling dropdown options dynamically

### Tag Name Extraction

**tagName/tagNames.java**

Demonstrates how to:

* Retrieve HTML tag names
* Validate elements based on tags
* Work with DOM structure

## How to Run the Project

1. Clone the repository

git clone https://github.com/ksbyte/automationTags

2. Open the project in your IDE

   * IntelliJ IDEA
   * Eclipse

3. Install dependencies

   * Selenium WebDriver
   * ChromeDriver

4. Run the test classes individually from the IDE.

## Learning Outcomes

This project demonstrates practical Selenium concepts including:

* Web element identification
* DOM interaction
* Dropdown handling
* Link extraction
* Test structure organization

## Future Improvements

* Add TestNG framework
* Add Page Object Model (POM)
* Integrate reporting (Extent Reports)
* Add automation test scenarios

## Author

Karan Sharma
Software Test Engineer | Manual Testing | Selenium | Performance Testing
