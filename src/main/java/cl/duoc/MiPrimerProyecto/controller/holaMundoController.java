package cl.duoc.MiPrimerProyecto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //esto le está diciendo al programa que es de tipo controller
//el framework con esto va a saber cómo comportarse.
public class holaMundoController {

    @GetMapping("path")
}
