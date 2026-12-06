package com.saludo.mssaludo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Tag(name = "Saludo", description = "Operaciones de saludo")
public class HelloWorldController {

    @GetMapping("/hello")
    @Operation(summary = "Devuelve un saludo", description = "Saluda al nombre indicado; si no se envia, usa \"World\".")
    public String hello(
            @Parameter(description = "Nombre a saludar", example = "Carlos")
            @RequestParam(defaultValue = "World") String nombre) {
        return "***Hello ECS " + nombre + " !*** es el bien!ww!";
    }

    @GetMapping("/sumar")
    @Operation(summary = "Suma dos numeros", description = "Devuelve la suma de los parametros a y b.")
    public double sumar(
            @Parameter(description = "Primer numero", example = "2.5")
            @RequestParam double a,
            @Parameter(description = "Segundo numero", example = "4")
            @RequestParam double b) {
        return a + b;
    }

    @GetMapping("/restar")
    @Operation(summary = "Resta dos numeros", description = "Devuelve el resultado de a menos b.")
    public double restar(
            @Parameter(description = "Minuendo", example = "10")
            @RequestParam double a,
            @Parameter(description = "Sustraendo", example = "4.5")
            @RequestParam double b) {
        return a - b;
    }
}
