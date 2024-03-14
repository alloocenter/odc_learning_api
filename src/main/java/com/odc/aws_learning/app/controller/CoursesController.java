package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.service.CoursesService;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/courses")
@RestController
public class CoursesController {
    private final CoursesService coursesService;

    public CoursesController(CoursesService coursesService) {
        this.coursesService = coursesService;
    }
    @PostMapping("/save")
    public CResponse<?> saveCourses(@RequestBody Courses courses) {
        return coursesService.saveCourses(courses);
    }

    @GetMapping("/ger-all")
    public CResponse<?> getAll() {
        return coursesService.getAll();
    }
}
