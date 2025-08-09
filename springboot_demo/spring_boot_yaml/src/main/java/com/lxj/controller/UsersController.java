package com.lxj.controller;

import com.lxj.model.Users;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @ClassName: UsersController
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/5/3 20:50
 * Version：1.0
 */
@RestController
@RequestMapping("/users")
public class UsersController {

    @Resource
    private Users users;

    @Resource
    private Environment env;

    @GetMapping
    private Object showYaml(){
        return users;
    }

    @GetMapping("/env")
    private Object showEnv(){
        System.out.println(env.getProperty("sysUser"));
        System.out.println(env.getProperty("age"));
        System.out.println(env.getProperty("money"));
        System.out.println(env.getProperty("birth"));
        System.out.println(env.getProperty("com.lxj.model.users.name"));
        return "abc";
    }
}
