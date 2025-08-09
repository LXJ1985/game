package com.lxj.model;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * @ClassName: Users
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/5/3 20:36
 * Version：1.0
 */

@Data
@Component
@ConfigurationProperties(prefix = "com.lxj.model.users")
public class Users {
    private String name;
    private String gender;
    private int age;
    private double money;
    private LocalDate birth;
    private List<String> likes;

}
