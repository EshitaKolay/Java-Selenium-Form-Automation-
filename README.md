# Selenium Registration Form Testing

This project demonstrates basic **Web UI Testing using Java and Selenium WebDriver**. It automates filling out a registration form and submitting it using Google Chrome.

## Question

Create a Selenium WebDriver program to automate a registration form by performing the following operations:

- Open the registration form in Google Chrome.
- Display the webpage title.
- Enter the user's name.
- Enter the email address.
- Enter the password.
- Click the Submit button.

## Technologies Used

- Java
- Selenium WebDriver
- Google Chrome
- ChromeDriver
- Maven
- Visual Studio Code / Eclipse IDE

## Concepts Covered

- WebDriver Interface
- ChromeDriver Class
- `get()` – Opens a webpage.
- `getTitle()` – Retrieves the webpage title.
- `findElement()` – Locates web elements.
- `By.id()` – Locates elements using their ID.
- `By.cssSelector()` – Locates elements using CSS selectors.
- `sendKeys()` – Enters text into input fields.
- `click()` – Clicks a button.

## Project Structure

```text
Java-Selenium-Form-Automation/
│
├── App.java
├── Register.html
├── pom.xml
└── README.md
```

## Execution Steps

1. Clone or download the repository.
2. Open `Register.html` using Live Server.
3. Copy the local Live Server URL.
4. Paste the URL inside the `wc.get()` method in `App.java`.
5. Make sure Maven dependencies are installed.
6. Run the Java Selenium program.
7. Chrome browser will open automatically.
8. The program will enter the name, email and password.
9. Finally, it will click the Submit button.

## Sample Output

```text
Title is: Registration Form
Entered name
Entered gmail
Entered pass
Done!
```

## Expected Result

- Google Chrome opens the registration form.
- Name, email and password fields are filled automatically.
- Submit button is clicked successfully.

## Learning Outcome

This project helps understand the fundamentals of Selenium WebDriver and Java-based browser automation for web UI testing.
