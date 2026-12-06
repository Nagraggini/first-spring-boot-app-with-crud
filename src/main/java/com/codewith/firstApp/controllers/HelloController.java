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
