# Descrierea proiectului final

Acest proiect reprezintă un framework de automatizare pentru testare **UI** și **API**, dezvoltat în **Java** folosind:

* Selenium WebDriver
* REST Assured
* TestNG
* Maven

Framework-ul utilizează:

* **Page Object Model (POM)** pentru organizarea testelor UI
* clase utilitare reutilizabile pentru configurare și managementul WebDriver-ului
* o clasă dedicată pentru gestionarea wait-urilor

---

# Tehnologii și tool-uri utilizate

* Java
* Selenium WebDriver
* TestNG
* Maven
* REST Assured (pentru testare API)
* Allure Reports

---

# Structura proiectului

## `src/main/java`

Conține următoarele pachete:

### `pages`

* `BasePage`
* `LoginPage`
* `InventoryPage`
* `CheckoutPage`
* `NavigationPage`

### `utilities`

* `DriverFactory`
* `ConfigReader`
* `WaitUtils`

### `resources`

* `config.properties`
* `allure.properties`

---

## `src/test/java`

Conține următoarele pachete:

### `config`

* `TestConfig`

### `base`

* `BaseTest`

### `tests`

* `LoginTests`
* `LogoutTests`
* `CartTests`
* `CheckoutTests`
* `NavigationTests`

### `apiTests`

* `ApiTests`

---

# Configurarea proiectului

Date precum URL-ul de bază, username-ul și parola pentru testele UI sunt stocate în fișierul `config.properties`.

Clasa `ConfigReader` citește aceste valori și este utilizată în teste prin:

```java
ConfigReader.getProperties("")
```

În `TestConfig` sunt stocate informațiile necesare pentru testele API:

* URL-ul aplicației
* endpoint-urile
* credentialele necesare

Pentru generarea rapoartelor Allure este utilizat fișierul:

```properties
allure.properties
```

---

# DriverFactory

Framework-ul utilizează o clasă centralizată `DriverFactory` pentru:

* inițializarea WebDriver-ului
* configurarea browserului
* maximizarea ferestrei
* închiderea browserului

## Browser configurat

* Google Chrome

## Opțiuni implementate

* dezactivarea pop-up-urilor pentru salvarea parolelor
* dezactivarea notificărilor browserului

---

# Testare UI

Testele UI au fost realizate pe platforma:

[https://www.saucedemo.com/](https://www.saucedemo.com/)

## Scenarii automatizate

* autentificare utilizator:

  * login valid
  * login invalid
* logout
* navigare între pagini cu verificarea URL-ului curent:

  * inventory
  * about
  * back
* adăugare și ștergere produse din coș
* procesul de checkout pentru un produs

---

# Testare API

Testele API au fost implementate folosind platforma:

[https://reqres.in/](https://reqres.in/)

## Validări implementate

* coduri de status HTTP
* răspunsuri JSON
* crearea unui user
* endpoint-ul de login
* verificarea existenței și conținutului anumitor câmpuri din răspuns

## Endpoint-uri testate

* Health endpoint
* Create User endpoint
* Login endpoint

---

# Rularea testelor

Testele sunt gestionate cu Maven și pot fi rulate:

* direct din IntelliJ IDEA
* din terminal

## Rulare din terminal

```bash
mvn test
```

## Rulare din IntelliJ IDEA

1. Click dreapta pe clasa de test
2. Selectează:

```text
Run "nume_test"
```

Testele pot fi rulate și prin click dreapta pe folderul care le conține și selectarea opțiunii:

```text
Run Tests
```

Rezultatele sunt afișate în consolă cu statusul aferent:

* passed
* failed

---

# Rapoarte Allure

Framework-ul include integrarea cu **Allure Reports** pentru generarea rapoartelor execuției testelor automate.

## Integrarea Allure

Allure a fost integrat folosind:

* dependențele Allure din `pom.xml`
* fișierul `allure.properties`
* anotări pentru colectarea rezultatelor testelor

## Informații disponibile în rapoarte

Rapoartele Allure includ:

* numărul de teste executate
* statusul testelor:

  * passed
  * failed
  * skipped
* timpul de execuție
* grafice și statistici

Rapoartele sunt generate automat după rularea testelor în folderul:

```text
allure-results
```

Generarea raportului HTML se face prin comanda:

```bash
allure serve allure-results
```

---

# Dependențe utilizate

```xml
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
```
