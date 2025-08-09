package com.lxj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.oas.annotations.EnableOpenApi;

/**
 * @ClassName: AppServer1
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/19 21:42
 * Version：1.0
 */
@SpringBootApplication
@EnableOpenApi
public class AppServer1 {
    public static void main(String[] args) {
        SpringApplication.run(AppServer1.class,args);
    }
}
