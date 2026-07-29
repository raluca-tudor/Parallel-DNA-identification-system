# Parallel DNA identification system
Project for the parallel identification of individuals based on their DNA, developed in Java.

# Project Overview
This project is a Java-based criminalistics management system that integrates a relational database with a parallel DNA identification module.
The application manages criminal investigation data such as people, fingerprints, criminal records, DNA profiles, forensic evidence and criminal cases. In addition, it implements a multhithreaded DNA comparison algorithm capable of identifying potential matches between an unknown DNA sample and stored DNA profiles.

# Objectives
- Design a relational database for criminalistics investigations.
- Manage forensic information using the DAO (Data Access Object) pattern.
- Store and retrieve DNA profiles for MySQL database.
- Implement parallel DNA identification using Java multithreading.
- Compare DNA samples and rank possible matches.

# Technologies
- Java
- MySQL
- JDBC
- Object-Oriented Programming
- DAO Design Pattern

# Features
- User management
- Criminal case management
- Criminal record management
- DNA profile management
- Fingerprint management
- Evidence management
- Crime scene evidence correlation
- Automatic database population
- Parallel DNA identification
- Similarity score calculation
- Ranked DNA match results


# Project Structure
- dao
  - UtilizatorDAO.java
  - PersoanaDAO.java
  - ProfilADNDAO.java
  - AmprentaDAO.java
  - CazPenalDAO.java
  - CazierDAO.java
  - ProbaDAO.java
  - CorelareProbaDAO.java
  - BunuriPersoanaDAO.java
  - ModOperareDAO.java
- database
  - ConexiuneBD.java
- modele
  - Utilizator.java
  - Persoana.java
  - ProfilADN.java
  - Amprenta.java
  - CazPenal.java
  - Cazier.java
  - Proba.java
  - CorelareProba.java
  - BunuriPersoana.java
  - ModOperare.java
- utile
  - GeneratorDate.java
- main
  - IdentificareADN.java


# DNA Identification Algorithm
The application performs DNA identification by:
1. Loading DNA profiles from the database.
2. Generating or receiving a DNA sample.
3. Splitting the workload between multiple threads.
4. Comparing STR markers with each stored profile.
5. Computing a similarity score.
6. Ranking the most probable matches.
The implementation uses Java multithreading to improve execution speed when processing large datasets.


# Database
The project includes entities such as:
- Users
- Persons
- DNA Profiles
- Fingerprints
- Criminal Cases
- Criminal Records
- Evidence
- Crime Scene Evidence Correlation
- Personal Assets
- Modus Operandi


# How to Run
1. Create the MySQL database.
2. Configure the database connection in 'database/ConexiuneBD.java'.
3. Populate the database.
4. Run: 'main/IdentificareADN.java'. The application will:
   - connect to the database;
   - load DNA profiles;
   - execute parallel DNA matching;
   - display the best matching profiles.

# Academic Context
This project was developed as a university project for studying databases, OOP and parallel algorithms.

# Author
Raluca Tudor 

University of Craiova

2026

