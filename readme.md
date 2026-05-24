Descrierea proiectului final

Acest proiect reprezinta un framework de automatizare pentru testare UI si API, dezvoltat in Java folosind Selenium WebDriver, Rest Assured, TestNG și Maven.

Framework-ul utilizeaza Page Object Model (POM) pentru organizarea testelor UI, clase utilitare reutilizabile pentru configurare, WebDriver si o clasa pentru a defini wait-uri.

Proiectul este construit folosind urmatoarele tehnologii/tool-uri:
• Java
• Selenium WebDriver
• TestNG
• Maven
• REST Assured (for API testing)
• Allure Reports


Structura proiectului
Folderul src/main/java contine pachetele:
-	pages – BasePage, LoginPage, InventoryPage, CheckoutPage, NavigationPage
-	utilities – DriverFactory, ConfigReader si WaitUtils
-	resources – config.properties si allure.properties

Folderul src/test/java contine pachetele:
-	config – TestConfig
-	base – BaseTest
-	tests – LoginTests, LogoutTests, CartTests, CheckoutTests, NavigationTests
-	apiTests - ApiTests



Configurarea proiectului

Date precum url-ul de baza, username-ul si parola pentru testele de UI sunt stocate in config.properties.
ConfigReader citeste si este folosit prin ConfigReader.getProperties("") in teste.
In TestConfig sunt stocate datele necesare pentru testele de API - URL-ul, endpoint-urile si credentialele necesare.
Pentru rapoartele Allure, s-a folosit allure.properties



DriverFactory
Framework-ul utilizeaza o clasa centralizata DriverFactory pentru:
•	Initializarea WebDriver-ului 
•	Configurarea browserului 
•	Maximizarea ferestrei 
•	Inchiderea browserului 

Browser configurat:
•	Google Chrome 

Optiuni implementate:
•	Dezactivare pop-up pentru salvarea parolelor 
•	Dezactivare notificari browser 



Testele de UI au fost realizate pe platforma SauceDemo:
https://www.saucedemo.com/

În cadrul acestora au fost automatizate scenarii precum:
•	login - autentificare utilizator - atat valid cat si invalid
•	logout 
•	navigare intre pagini cu verificarea URL-ului curent - inventory - about - back
•	adaugare si stergere produse in cos
•	procesul de checkout pentru un produs


Testele de API au fost implementate folosind platforma ReqRes:
https://reqres.in/

Acestea includ validarea pentru:
•	coduri de status HTTP 
•	raspunsuri JSON 
•	crearea unui user
•	endpoint-ul de login 
•	existenta campurilor/verificarea continutului unor campuri in raspuns

Endpoint-uri testate: Health endpoint, create user, login endpoint.




Rularea testelor

Testele sunt gestionate cu Maven si pot fi rulate direct din IntelliJ IDEA sau din terminal prin comanda "mvn test".

Rulare din IntelliJ IDEA
1. Click dreapta pe clasa de test
2. Selecteaza  - Run “nume_test”
Testele se pot rula si printr-un singur click dreapta pe folderul care le contine si selectand optiunea "Run Tests".
Rezultatele sunt afisate cu statusul aferent (passed/failed) in consola.



Rapoarte Allure
Framework-ul include integrarea cu Allure Reports pentru generarea unor rapoarte ale executiei testelor automate.

Allure a fost integrat în proiect folosind:
   • Dependentele Allure din pom.xml
   • Fisierul de configurare allure.properties
   • Anotari pentru colectarea rezultatelor testelor

Rapoartele Allure includ informatii despre numarul de teste executate, statusul lor - passed/failed/skipped, timpul de executie, grafice si statistici.
Rapoartele se genereaza automat dupa rularea testelor in folderul allure-results, iar generarea in format HTML se poate face prin introducerea in consola a comenzii allure serve allure-results.




Dependinte Folosite
Principalele dependințe utilizate în proiect:

    <dependencies>
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.41.0</version>
            <scope>compile</scope>
        </dependency>

        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>RELEASE</version>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.testng</groupId>
            <artifactId>testng</artifactId>
            <version>RELEASE</version>
            <scope>test</scope>
        </dependency>

           <dependency>
            <groupId>org.aspectj</groupId>
            <artifactId>aspectjweaver</artifactId>
            <version>1.9.24</version>
        </dependency>

        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>rest-assured</artifactId>
            <version>6.0.0</version>
            <scope>test</scope>
        </dependency>

          <dependency>
            <groupId>io.qameta.allure</groupId>
            <artifactId>allure-testng</artifactId>
            <version>2.29.0</version>
        </dependency>
    </dependencies>


 




