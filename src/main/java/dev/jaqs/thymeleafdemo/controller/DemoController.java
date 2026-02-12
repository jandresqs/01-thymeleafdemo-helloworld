package dev.jaqs.thymeleafdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {

    // create a mapping for "/hello"
    @GetMapping("/hello")
    public String sayHello(Model model) {

        model.addAttribute("date", java.time.LocalDateTime.now());

        return "helloworld"; // spring boot searches for helloworld.html
    }

    //

}
