package dev.financeflow.controllers;

import dev.financeflow.Services.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private SalaryService salaryService;


    @GetMapping(value = "/hello")
    public String hello(){
        return "olá pessoal";
    }


}
