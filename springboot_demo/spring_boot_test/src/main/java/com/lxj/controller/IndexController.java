package com.lxj.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName: IndexController
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/16 9:42
 * Version：1.0
 */
//@Controller //表明当明是一个控制器，被 SPRING容器所管理
//@ResponseBody //表明当前是返JSON格式
@RestController
public class IndexController {
    @GetMapping("/index")
    public Object index(){
        return "Hello spring boot";
    }
}
