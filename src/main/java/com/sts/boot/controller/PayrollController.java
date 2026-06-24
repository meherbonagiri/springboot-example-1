package com.sts.boot.controller;

import com.sts.boot.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/emp")
public class PayrollController {

    private Map<Integer, Employee> employeeMap = null;

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login(@RequestParam("un") String un, @RequestParam("password") String pwd) {
        return "Employee logged in with un:" + un + " and pwd:" + pwd;
    }

    //@RequestMapping(value = "/login/{un}/{password}", method = RequestMethod.GET)
    @GetMapping(value = "/login/{un}/{password}")
    public String loginViaPathParameter(@PathVariable("password") String pwd, @PathVariable("un") String un) {
        return "Employee logged in with un:" + un + " and pwd:" + pwd;
    }

    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logout(String sessionId) {
        return "Employee is logout the session";
    }

}
