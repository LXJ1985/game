package com.lxj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @ClassName: AppServer
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/16 10:30
 * Version：1.0
 */

//内嵌了容器 TOMCAT
@SpringBootApplication
public class AppServer {
    public static void main(String[] args) {

        SpringApplication.run(AppServer.class,args);
    }
}
