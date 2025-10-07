package com.example.springmvc.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.example.springmvc.model.Person;

@Controller
@RequestMapping("/admin")
public class HomeController {
    @Autowired // Injecting Person bean
    @Qualifier("person2") // Specifying which bean to inject
    private Person person;

    // @GetMapping("/home")
    @RequestMapping(value = {"/", "/home", "/index"}, method = RequestMethod.GET)
    public String home(Model model) {
        model.addAttribute("message", "Hello Spring MVC!");
        model.addAttribute("person", person);
        return "home";  // trỏ tới /WEB-INF/views/home.jsp
    }

    @RequestMapping("/welcome")
    public ModelAndView sayHello1(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
        request.setAttribute("person", person);
        return new ModelAndView("welcome");
    }
}
