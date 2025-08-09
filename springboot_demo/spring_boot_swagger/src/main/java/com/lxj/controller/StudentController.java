package com.lxj.controller;

import com.lxj.model.Student;
import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * ClassName: StudentController
 * Description: TODO
 * Author: lixiaojia
 * Date: 2023/4/19 21:47
 * Version：1.0
 */
@RestController
@RequestMapping("/student")
@Api(tags="学生信息") //用于类上，表示类的说明，tags表示该类的作用
public class StudentController {
    @GetMapping()
    @ApiOperation(value = "用来显示全部学生信息") //用在方法上，说明方法的用途和作用
    public Object list(){
        List<Student> list = new ArrayList<>();
        list.add(new Student(1,"lxj","man",20));
        list.add(new Student(2,"xxx","female",50));
        list.add(new Student(3,"yyy","female",40));
        return list;
    }

    @GetMapping("/{id}")
    @ApiOperation("按指定ID来查询学生信息")
    @ApiImplicitParams(
            @ApiImplicitParam(
                    name = "id",value="学生ID",required = true,
                    paramType = "path",
                    dataType = "Integer",dataTypeClass = Integer.class
            )
    )
    public Object selectById(@PathVariable int id){
        return new Student(id, "zzz","man",22);
    }
    @DeleteMapping("/{id}")
    @ApiOperation("按指定ID来删除学生信息")
    public Object deleteById(@ApiParam(name="id",value="学生ID") @PathVariable int id){
        return "已删除给定ID为"+id+"的学生对象";
    }

    @PostMapping()
    @ApiOperation("新增学生")
    public Object save(@ApiParam(name="student",value="学生对象") Student student){
        return student;
    }

    @PutMapping()
    @ApiOperation("更新学生信息")
    public Object updateByID(Student student){
        return student;
    }
}
