# Kezdőknek

[Saját webfejlesztői alapismeretekről szóló könyvem](https://nagraggini.github.io/my-awesome-book/)

# Spring Boot

Ezek a videókat követtem:
    
[Spring Boot: Zero to Employed](https://www.youtube.com/playlist?list=PLe4o91HFEtAL0eV8S0iTdXwbFcjK1-8QA)

[A videóban szereplő repo](https://github.com/Alanlands1/SpringBoot-Alan/tree/main)


# Projekt létrehozása

https://start.spring.io/

Group: com.codewith
Artifact: firstApp
Packaging: Jar
Java: 21

Dependecies: Spring Web

Download

## Mappa struktúra

Az src mappán belül van a java mappa, ahol a java kódunk van.
Ide készítjük, majd el a controllers, service, és egyéb java fájlokat.

src/resources mappában vannak a non-code fájlok, pl.: application.properties ami az app beállításához kell
meg static fájlok, vagy template-k, HTML fájlok stb.

pom.xml: Maven konfigurációs fájlja. Olyan mint egy recept, ami megmondta, hogy a mavennek melyik függőségeket használja és hogyan készítse össze a projektet.  
Spring Web ezeket tartalmazza:
- Spring MVC-t (Kezeli a kéréseket.)
- Jackson (Automatikusan konvertálja át a JSOn adatokat java objektumba és vissza.)
- tomcat Server (Nem kell telepíteni/konfigurálni a szervert manuálisan.)

FisrtAppApplication.java fájl: Ez a main osztályunk, eza  belépési pont az egész springboot applikációba. 

# Controller

Például, amikor pizzát rendelünk, akkor küldünk egy rest kérést. 
REST REQUEST: /ORDER?ITEM=PIZZA

Az applikációnk beszél a szerverrel. Utána a backend fogja kezelni a kérést, ami a controller.

SpringBoot controller egy osztály, ami megkapja a kérést, lefut az üzleti logika és visszaküldi a választ. 

A válasz (response):
- csak egy üzenet
- egy lista elemekkel
- "ORDER CONFIRMED!"

A firstApp mappán belül létrehozunk egy controller mappát benne egy HelloController osztállyal.

## HelloController

```java
package com.codewith.firstApp.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    /**
     * Ha valaki meglátogatja az app gyökér url-t, akkor az app ezt a metódust fogja
     * lefuttatni.
     * 
     * @return
     */
    public String hello() {
        return "Hello World";
    }
}
```

FirstAppApplication osztályban a Run szóra kattints. így tudod elindítani az appot.
Utána böngészőben nyisd meg ezt: `http://localhost:8080/`

Ezt fogod látni: Hello World

## OrderController osztály

```java
package com.codewith.firstApp.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/order")
    // Az item az urlből fog jönni.
    public String order(@RequestParam String item) {
        return "Your Order for " + item + " has been received";
    }
}
```

Ha ezt írod bele az url-be: http://localhost:8080/order?item=burger

Akkor ez fog megjelenni az oldalon:
Your order for burger has been received!

Ez az alapja, annak hogy elkezdjünk építeni egy interaktív és dinamikus API-kat Springben.

# Alkalmazás elindítása

Terminába:
`mvn clean spring-boot:run`

# MySQL konfigurálása

Töltsd le innen: https://www.phpmyadmin.net/downloads/

Linux Mint-en terminálban nyisd meg az adott mappát,a hova mentetted az archív fájlt:
sudo apt update
sudo apt install -y php libapache2-mod-php php-mysql php-mbstring php-zip php-gd php-json php-curl

Ellenőrzés: php -v
Apacha újraindítása: sudo systemctl restart apache2

A phpMyAdmin-5.2.3-all-languages.tar.gz fájl kicsomagolása és áthelyezése:

tar -xzf phpMyAdmin-5.2.3-all-languages.tar.gz
sudo mv phpMyAdmin-5.2.3-all-languages /usr/share/phpmyadmin
sudo cp /usr/share/phpmyadmin/config.sample.inc.php /usr/share/phpmyadmin/config.inc.php

Generálj egy legalább 32 karakteres kulcsot (openssl rand -base64 32), és írd be a /usr/share/phpmyadmin/config.inc.php fájl $cfg['blowfish_secret'] értékébe, majd állítsd be a könyvtárjogosultságokat:

sudo mkdir -p /usr/share/phpmyadmin/tmp
sudo chown -R www-data:www-data /usr/share/phpmyadmin
sudo chmod 777 /usr/share/phpmyadmin/tmp

Ellenőrzés: Nézd meg a /usr/share/phpmyadmin/config.inc.php fájlt (grep blowfish_secret /usr/share/phpmyadmin/config.inc.php), hogy szerepel-e benne a kitöltött titkos kulcs.

Apache alias engedélyezése és megnyitás:

Ellenőrzés: Nyisd meg a böngészőben a http://localhost/phpmyadmin címet. Ha a PHP és az Apache jól van összekötve, a phpMyAdmin bejelentkezési képernyője jelenik meg (nem pedig a fájl tartalma vagy letöltési ablak).

MySQL telepítése:
sudo apt update
sudo apt install -y mariadb-server

sudo mariadb

Az SQL promptban:

CREATE USER 'admin'@'localhost' IDENTIFIED BY 'admin';
GRANT ALL PRIVILEGES ON *.* TO 'admin'@'localhost' WITH GRANT OPTION;
FLUSH PRIVILEGES;
EXIT;

Utána a http://localhost/phpmyadmin oldalon be tudsz jelentkezni (felhasználónév és jelszó: admin).

Bal olda Új -> Adatbázis neve: springboot-crud

application.properties-t módosítsd erre:

```bash
# Adatbázis kapcsolat (MySQL / MariaDB)
spring.datasource.url=jdbc:mysql://localhost:3306/springboot_crud?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=admin
spring.datasource.password=admin
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA / Hibernate beállítások
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.use_sql_comments=true

# Logolás
logging.file.name=logs/login-and-registration.log
logging.level.com.roadmap.springboot=INFO
```

A táblákaz automatikusan megcsinálja a SpringBoot. A spring.jpa.hibernate.ddl-auto=update beállítás miatt az alkalmazás indításakor a Hibernate automatikusan létrehozza (és ha változik egy mező, frissíti) a táblákat az entitásaid alapján.

# Entry

Food Delivery App
1. ID - Unique Value
2. Name - Name of the item
3. Price -Price of the item

Az entity package-be hozd létre a FoodItems osztályt. Ez lesza  tervrajza a StingBoot-nak, hogy hogyan hozza létre a táblákat a MySQL-ben. 

A pom.xml-be rakd be a jpa és a mysql függőséget a dependencies részen belül:
```xml
<dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

 <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <scope>runtime</scope>
        </dependency>
```

# Repository

Adatok mentése és lekérése az adatbázisból.
A repository beszél az adatbázissal, ahelyett, hogy sql lekérdezéseket kellene írnunk. 

Hozzunk létre egy repository package-t, benne lesz egy interface, melynek a neve: FoodItemRepository

Jpa Repository ezeket a metódusokat tartalmazza, ezért ezeket nem kell megírnunk:
- Save
- FindAll
- FindByID
- Delete

# Controller második rész

FoodItemController osztályt hozzuk létre.

Ez a rest controller az amelyik megmondja a SpringBoot-nak, hogy az osztály fogja kezelni a HTTP kéréseket  és vissza adja a JSON válaszokat.

A @RequestMapping("/api/foods") azt mondja meg a Springnek, hogy az ebben az osztályban lévő műveletek mind a /api/foods alapútvonalhoz tartoznak (például http://localhost:8080/api/foods)

Mire jó? 

Szétválasztja a felületeket és a logikát. A frontend (pl. React, Angular, mobilapp) nem fér hozzá közvetlenül az adatbázishoz, hanem HTTP-kéréseket küld ezekre a végpontokra (pl. „add vissza az összes ételt” vagy „ments el egy új ételt”), a Controller pedig fogadja, továbbítja a Repositorynak, és visszaadja a választ (általában JSON formátumban).

# Tesztelés Postmannel

FirstAppApplication osztályt nyisd meg és Run.

Itt láthatod az appot: 
http://localhost:8080/

Itt éred el az adatbázist:
http://localhost/phpmyadmin

A FoodItemController osztályban lévő crud (Create,Read, Update, Delete) műveleteket teszteljük le.

A Postman mappába mentettem le a http kéréseket, a phpmyadmin-ban látszódnak a módosítások. 

[Spring Boot Project Structure for Real-World Applications (Best Practices)](https://www.youtube.com/watch?v=-tjlDhjCrMo&list=PLe4o91HFEtAL0eV8S0iTdXwbFcjK1-8QA&index=3)

SpringBoot alapok:

1. Controller
2. Services
3. Repository
4. Entity

Egy igazi backned rendszerben, nem csak egy funkció van, hanem rengeteg. Pl.: users, orders, payment, subscription, admin stb.

A tutorial projekt bemutatja a funkciókat több csomagban szétszórva. Az üzleti appokban, nem controller, services, repository-k szerint vannak csoportosítva a csomagok, hanem funkciók szerint (order, product, subscription, user).

A user-en belül lehet API, vagy controller, application, domain, business logic.

Például:

![alt text](structure.png)

Így könnyebb megérteni és skálázni.

A programozásban a scale (skálázás / skálázhatóság) azt a képességet jelenti, hogy egy rendszer vagy szoftver a növekvő terheléshez (több felhasználó, adat vagy kérés) alkalmazkodni tud anélkül, hogy lelassulna vagy összeomlana

# Validáció és hibakezelés

[Spring Boot REST API Part 3: Validation & Error Handling](https://www.youtube.com/watch?v=UXaeTEql214)

Ha egy ételt megpróbálunk felvenni név nélkül és negatív árral, akkor a válasz 200 OK lesz.
Le is mentődik helytelenül az adatbázisba.

Ha küldünk egy kérést ide: localhost:8081/api/foods/999
Akkor azt kapjuk vissza, hogy létezik, 200 OK, és üres lesz a body.

pom.xml-t egészítsd ki ezzel:
```xml
    <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
```
Ez egy validáló eszköz.

A FoodItems osztályt módosítsd:
```java
    @NotBlank
    private String name;
    @Positive
    private double price;
```

A FoodItemController egyik metódusát módosítsd:

```java
 /**
     * Itt lehet menteni az új ételt. (Create)
     * 
     * @param foodItem
     * @return
     */
    @PostMapping
    public FoodItems createdFoodItem(@Valid FoodItems foodItem) {
        return foodItemRepository.save(foodItem);
    }
```

Mostantól nem engedjük, hogy üres name mező értékkel el lehessen küldeni a kérést, valamint a price értéke csak pozitív lehet.

## Hibaüzenetek

A FoodItemController egyik metódusát módosítsd:

```java
 /**
     * Itt lehet menteni az új ételt. (Create)
     * 
     * @param foodItem
     * @return
     */
    @PostMapping
    public FoodItems createdFoodItem(@Valid @RequestBody FoodItems foodItem) {
        return foodItemRepository.save(foodItem);
    }
```

```java
  @PutMapping("/{id}")
    public FoodItems updateFoodItem(@PathVariable int id, @Valid @RequestBody FoodItems footItemDetails) {
        FoodItems foodItem = foodItemRepository.findById((int) id).orElse(null);

        if (foodItem != null) {
            foodItem.setName(footItemDetails.getName());
            foodItem.setPrice(footItemDetails.getPrice());
            return foodItemRepository.save(foodItem);
        }
        return null;
    }
```

Ha egy ételt megpróbálunk felvenni név nélkül és negatív árral, akkor a válasz 400 Bad Request lesz, most készítünk erre egy értelmezhető hibaüzenetet.

## 404 Not Found beállítása

Új package neve: exception
Új osztály: FoodNotFoundException

```java
package com.codewith.firstApp.exception;

public class FoodNotFoundException extends RuntimeException {
    public FoodNotFoundException(String message) {
        super(message);
    }
}
```
Kapunk egy üzenetet és azt tovább adjuk.

## Hibaüzenetek beállítása

A FoodItemController metódusát módosítsd erre:
```java
 @GetMapping("/{id}")
    public FoodItems getFoodItemById(@PathVariable int id) {
        return foodItemRepository.findById((int) id).orElseThrow(() -> new FoodNotFoundException("Food not found with id "+id));
    }
```

```java
 public FoodItems updateFoodItem(@PathVariable int id, @Valid @RequestBody FoodItems footItemDetails) {
        FoodItems foodItem = foodItemRepository.findById((int) id)
                .orElseThrow(() -> new FoodNotFoundException("Food not found with id " + id));

        if (foodItem != null) {
            foodItem.setName(footItemDetails.getName());
            foodItem.setPrice(footItemDetails.getPrice());
            return foodItemRepository.save(foodItem);
        }
        return null;
    }
```
```java
@DeleteMapping("/{id}")
public void deleteFoodItem(@PathVariable int id) {

    if (!foodItemRepository.existsById(id)) {
        throw new FoodNotFoundException("Food not found with id " + id);
    }

    foodItemRepository.deleteById(id);
}
```

Ha küldünk egy kérést ide: localhost:8081/api/foods/999
Akkor azt kapjuk vissza, hogy létezik, 500 Internal Server Error, és üres lesz a body.

### Nagy hibakezelő osztály

Az exception package-ben hozzunk létre egy új fájlt, GlobalExceptionHandler lesz a neve.

```java
package com.codewith.firstApp.exception;

import java.util.HashMap;
import java.util.Map;

import org.hibernate.tool.schema.internal.ExceptionHandlerCollectingImpl;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(FoodNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> notFound(FoodNotFoundException ex) {
        return Map.of("status", 404, "message", ex.getMessage());

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> badData(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError e : ex.getBindingResult().getFieldErrors()) {
            errors.put(e.getField(), e.getDefaultMessage());
        }
        return Map.of("status", 400, "message", "Validation failed", "errors", errors);
    }

}
```

Módosítsuk a FoodItems osztályt, így:
```java
 @NotBlank(message="Name is required")
    private String name;
    @Positive(message="Price must be greater than zero")
    private double price;
```



