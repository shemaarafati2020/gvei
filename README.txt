GVEI_DesktopApp
===============

Java Swing + AWT desktop application for Green Vehicle Exchange Initiative.

How to compile:
1. Place MySQL JDBC driver (mysql-connector-java.jar) in the project folder or classpath.
2. Compile:
   javac -cp .:mysql-connector-java.jar src/*.java
3. Run:
   java -cp .:mysql-connector-java.jar -Djava.library.path=. -cp src Main

Database:
- Create database and tables. Use the SQL schema provided in schema.sql.

Note:
- Update DBConfig.java with correct DB credentials.
