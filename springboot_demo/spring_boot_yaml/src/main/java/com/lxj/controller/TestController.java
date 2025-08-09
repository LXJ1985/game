package com.lxj.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLOutput;
import java.util.Date;

/**
 * @ClassName: testController
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/5/3 19:50
 * Version：1.0
 */
@RestController
@RequestMapping("/test")
public class TestController {
    @Value("${sysUser}")
    private String sysUser;

    @Value("${age}")
    private int age;

    @Value ("${money}")
    private double money;

    @Value("${birth}")
    private Date birth;

    @GetMapping
    public Object show(){
        System.out.println(sysUser);
        System.out.println(age);
        System.out.println(money);
        System.out.println(""+birth);
        return "OK";
    }
}
