A Java EE web application designed to demonstrate the separation of concerns using Enterprise JavaBeans (EJB) and a web frontend. The application manages user sessions to encrypt and store text messages into a database and retrieve them in a decrypted, readable format.

📋 Project Overview
This project consists of two main modules:

ExamBEJBModule (Backend): Contains the business logic, entity management, and database interactions.

ExamBWebApp (Frontend): Handles the user interface (JSP/HTML) and HTTP requests (Servlets).

🚀 Features
Session Management: Initializes user sessions with specific attributes (Name, ID).

Message Encryption: Converts plain text into a cipher string using a custom substitution logic.

Message Decryption: Converts stored cipher strings back into readable text for display.

Persistence: Uses JPA (Java Persistence API) to store encryption entities (ID, CipherText, Length, CreationDate) in a database.

🔐 Encryption Logic
The application uses a simple substitution cipher specifically targeting vowels.

Vowel	Replaced With
a	1
e	2
i	3
o	4
u	5

Encryption: Converts text to lowercase and replaces vowels with their corresponding numbers.

Decryption: Reverses the process, replacing numbers with their corresponding vowels.

📂 Project Structure
1. ExamBEJBModule (EJB Layer)
za.ac.tut.entities.Encryption: The JPA Entity class representing the database table. It stores:

id: Unique identifier (Long).

cipherText: The encrypted message string.

lengthMessage: The length of the original message.

creationDate: Timestamp of when the encryption occurred.

za.ac.tut.ejb.bl.EncryptionFacade: A Stateless Session Bean implementing the business logic.

encryptText(String text): Performs the substitution logic.

decryptText(String text): Reverses the substitution logic.

2. ExamBWebApp (Web Layer)
index.html: The landing page of the application.

Servlets:

StartSessionServlet: Handles the initial login/setup logic (POST request), initializing session attributes like name and id.

ViewAllMessageServlet: Fetches all Encryption entities from the database, decrypts their content using the EJB, and forwards the list to the view.

Setup & Installation
Prerequisites:

JDK 8 or higher.

Application Server (e.g., GlassFish Server, Payara).

Relational Database (e.g., Derby, MySQL) configured with the JNDI name used in persistence.xml (likely ExamBEJBModulePU).

Build:

Build the ExamBEJBModule first to generate the JAR.

Build the ExamBWebApp (which depends on the EJB JAR) to generate the WAR file.

Deploy:

Deploy the ExamBWebApp.war to your application server.

Run:

Access the application via http://localhost:8080/ExamBWebApp/ (port may vary based on your server config).
