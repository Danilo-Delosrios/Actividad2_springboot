/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.act2.act2;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
      @GetMapping("/")
    public String home() {
        return "home";
    }
    @GetMapping("/pruebas")
    public String pruebas() {
        // Va a buscar un template llamado index.html
        return "index";
}
}
