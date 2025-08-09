package com.lxj.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName: StudentController
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/16 11:18
 * Version：1.0
 */
@RestController
public class StudentController {

    @GetMapping("/list")
    public String list(){

        return "Hello Spring Boot";
    }
}
