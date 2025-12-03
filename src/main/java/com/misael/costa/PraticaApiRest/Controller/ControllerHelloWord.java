package com.misael.costa.PraticaApiRest.Controller;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

// anotations - esteriotipo = declara para o java e spring um papel especifico da class
@RestController // recebe requisiçoes web - volta a string resultante a quem fez a chamada
@SpringBootApplication // é uma cobinaçao de anotation = @SpringBootConfiguration, @EnableAutoConfiguratione @ComponentScan.
public class ControllerHelloWord {

    @GetMapping("/get") // anatotation de roteamento - /<nome> mapeia para o home
    public String helloGet(){
        return "Hello Get";
    }

    @PostMapping("/post")
    public String helloPost(){
        return "Hello Post";
    }

    public static void main(String[] args) {
        SpringApplication.run(ControllerHelloWord.class, args);
    }
}
