package com.Project.ShareByte.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login") public String login() { return "login"; }

    @GetMapping("/dashboard") public String dashboard() { return "dashboard"; }

    @GetMapping("/add-food") public String addFood() { return "add-food"; }

    @GetMapping("/my-foods") public String myFoods() { return "my-foods"; }

    @GetMapping("/nearby-food") public String nearbyFood() { return "nearby-food"; }

    @GetMapping("/food-requests") public String foodRequests() { return "food-requests"; }

    @GetMapping("/delivery") public String delivery() { return "delivery"; }

    @GetMapping("/profile") public String profile() { return "profile"; }
}
