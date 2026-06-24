package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping("/hola")
    public String hola() {
        return "Hola Mundo desde Spring Boot";
    }

    @PostMapping("/hola")
    public String crearHola(@RequestBody(required = false) String mensaje,
                            @RequestParam(required = false) String msg) {
        String respuesta = mensaje != null ? mensaje : (msg != null ? msg : "Sin mensaje");
        return "Mensaje recibido: " + respuesta;
    }
}
