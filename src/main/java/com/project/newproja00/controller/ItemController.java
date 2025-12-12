package com.project.newproja00.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

    @PostMapping("/submitData")
    @ResponseBody
    public String submitData(@RequestBody String data, Model model) {
        System.out.println("Received data: " + data);
        return "Data received Successfully";
    }

    @GetMapping("/fetchTest")
    public String fetchTest() {
        return "fetchAwait";
    }

    @GetMapping("/docs")
    public String docTest() {
        return "docs";
    }
}
