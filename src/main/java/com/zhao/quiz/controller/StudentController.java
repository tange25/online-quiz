package com.zhao.quiz.controller;

import com.zhao.quiz.domain.Classe;
import com.zhao.quiz.domain.Result;
import com.zhao.quiz.domain.Student;
import com.zhao.quiz.mapper.ClasseMapper;
import com.zhao.quiz.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private ClasseMapper classeMapper;
    @Autowired
    private StudentService studentService;

    //查看所有学生
    @RequestMapping("/getAllStudent")
    public String getAllStudent(Model model) {
        List<Student> students = studentService.getAll();
        model.addAttribute("students", students);
        return "student/studentList";
    }

    //修改编辑功能,先获取该id得学生信息
    @RequestMapping("/{id}")
    public String updateStudent(@PathVariable("id") Integer id, Model model) {
        Student student = studentService.getStudentById(id);
        List<Classe> classes = classeMapper.queryAll();
        model.addAttribute("classes", classes);
        model.addAttribute("student", student);
        return "student/studentEdit";
    }

    //更改学生信息
    @RequestMapping("/editStudent")
    public String EditStudent(Student student) {
        studentService.EditStudent(student);
        return "redirect:/student/getAllStudent";
    }

    //删除学生
    @RequestMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable("id") Integer id) {
        studentService.deleteById(id);
        return "redirect:/student/getAllStudent";
    }

    //查询所有学生姓名
    @GetMapping("/getAllStudentName")
    public Result<List<String>> getAllStudentName() {
        Result<List<String>> result = new Result<>();
        List<String> studentNames = studentService.getAllStudentName();

        System.out.println(studentNames);

        result.setCode(0);
        result.setMsg("查询成功");
        result.setData(studentNames);
        return result;
    }
}
