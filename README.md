VOTE EASE

IT211 – Object-Oriented Programming Final Project

Project Overview

VoteEase is a Java-based electronic voting system designed to make organizational elections easier, more organized, and accessible. It allows administrators to manage organizations, candidates, and elections, while students can verify their identity, view available elections, and submit their votes. The system uses CSV files to store student records, election information, candidates, credentials, and ballots.

Group Members and Class Contributions

Member| Classes Assigned
Angela De Guzman| Admin.java, Organization.java
Daniel John Gudao| Student.java, Credential.java
Darell Maldo| Candidate.java, EmailService.java
Mar Grantos| Election.java
Mary Joy Granado| Ballot.java
Alvin Gipit| CsvService.java

Note: All classes are contained in the main source file, "VoteEase.java".

Technologies Used

- Java
- Object-Oriented Programming (OOP)
- CSV File Handling
- Java Scanner and File I/O

How to Run the Program

Requirements:

- Java Development Kit (JDK) installed.
- A computer with Windows, Linux, or macOS.

Instructions:

1. Download and extract the VoteEase project ZIP file.

2. Open the extracted "Vote Ease" folder.

3. Open Command Prompt or Terminal inside the folder.

4. Compile the Java source file:
   
   "javac VoteEase.java"

5. To run the Administrator Console:
   
   "java Admin"

6. To run the Student Voting Console:
   
   "java Student"

7. Follow the instructions displayed in the console.

Default Administrator Login:

- Username: "admin"
- Password: "admin123"

Data Storage:

The system automatically creates a "data" folder containing CSV files for storing records. The administrator can also import student records using an existing CSV file.

Important: The EmailService currently uses a demo email output and does not send actual emails.

---

Project: VoteEase
Course: IT211 – Object-Oriented Programming
Section: IT211 – 2-1