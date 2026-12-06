# Kezdőknek

[Saját webfejlesztői alapismeretekről szóló könyvem](https://nagraggini.github.io/my-awesome-book/)

# Spring Boot

Ezek a videókat követtem:
    
[Spring Boot: Zero to Employed](https://www.youtube.com/playlist?list=PLe4o91HFEtAL0eV8S0iTdXwbFcjK1-8QA)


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





