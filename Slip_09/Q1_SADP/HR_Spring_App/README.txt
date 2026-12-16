HR Application using Spring Framework (Maven project)

Requirements: JDK 11+ and Maven (internet needed once to download Spring jars).

Run:
    mvn compile exec:java

Files:
    pom.xml                          - Maven config (spring-context 5.3.39)
    src/main/resources/beans.xml     - Spring bean definitions (DI by setter)
    src/main/java/com/hr/*.java      - Department, Employee, HRService, MainApp

Eclipse / IntelliJ / NetBeans: File > Open/Import > Existing Maven Project, then run MainApp.
