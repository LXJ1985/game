package com.lxj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.oas.annotations.EnableOpenApi;

/**
 * @ClassName: AppYamlServer
 * @Description:
 * @Author: lixiaojia
 * @Date: 2023/5/3 19:47
 * Version：1.0
 */
@SpringBootApplication
@EnableOpenApi
public class AppYamlServer {
    public static void main(String[] args) {
        SpringApplication.run(AppYamlServer.class,args);
    }

}
