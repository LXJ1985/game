package com.lxj.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName: testController
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/16 20:41
 * Version：1.0
 */
@RestController
public class testController {
    @GetMapping("/test")
    public String test(){
        return "hello test";
    }
}
