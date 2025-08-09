package com.lxj.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName: Student
 * @Description: TODO
 * @Author: lixiaojia
 * @Date: 2023/4/19 21:48
 * Version：1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value="学生对象",description = "学生对象，用来对应数据库表student")
public class Student {
    @ApiModelProperty(value="学生ID",required = true,example = "12",dataType = "Integer")
    private int id;
    @ApiModelProperty(value="学生名字",required = true,example = "张三",dataType = "String")
    private String name;
    @ApiModelProperty(value="性别",required = true,example = "female or man",dataType = "String",allowableValues = "man,female")
    private String gender;
    @ApiModelProperty(value="年龄",required = true,example = "20",dataType = "Integer")
    private int age;
}
