package dev.jaqs.thymeleafdemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    // need a controller method to show the initial HTML form
    @GetMapping("/showForm")
    public String showForm() {
        return "helloworld-form";
    }

    // need a controller method to process the HTML form
    @GetMapping("/processForm")
    public String processForm() {
        return "helloworld";
    }

    // need a controller method to read form data
    // and add data to the model
    @GetMapping("/processFormVersionTwo")
    public String processFormVersionTwo(HttpServletRequest request, Model model) {

        // read the request parameter from the HTML form
        String studentName = request.getParameter("studentName");
        // convert the data to all caps
        String studentNameAllCaps = studentName.toUpperCase();
        // create the message
        String message = "Hey my friend from v2! " + studentNameAllCaps + "!";
        // add the result to the model
        model.addAttribute("message", message);
        return "helloworld";
    }

    // need a controller method to read form data
    // and add data to the model
    @PostMapping("/processFormVersionThree")
    public String processFormVersionThree(
            @RequestParam("studentName") String studentName,
            Model model)
    {

        // convert the data to all caps
        String studentNameAllCaps = studentName.toUpperCase();
        // create the message
        String message = "Hey my friend from v3! " + studentNameAllCaps;
        // add the result to the model
        model.addAttribute("message", message);
        return "helloworld";
    }
}
