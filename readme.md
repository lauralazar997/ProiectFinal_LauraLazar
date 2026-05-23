Descrierea proiectului final

Acest proiect reprezinta un framework de automatizare pentru testare UI si API, dezvoltat in Java folosind Selenium WebDriver, Rest Assured, TestNG și Maven.

Framework-ul utilizeaza Page Object Model (POM) pentru organizarea testelor UI, clase utilitare reutilizabile pentru configurare - ConfigReader, WebDriver si o clasa pentru a defini wait-uri.




Configurarea proiectului

In clasa ConfigReader folosita in proiect sunt stocate:
•	URL-urile pentru ambele aplicatii de testare, atat pentru testele UI cat si cele de API
•	Endpoint-urile API
•	API Key
•	Credentialele de autentificare (username si parola)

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
•	login - autentificare utilizator
•	logout - delogare
•	navigare intre pagini
•	adaugare produse in cos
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
            <groupId>io.rest-assured</groupId>
            <artifactId>rest-assured</artifactId>
            <version>6.0.0</version>
            <scope>test</scope>
        </dependency>


 




