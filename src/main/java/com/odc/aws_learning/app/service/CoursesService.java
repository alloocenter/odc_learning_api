package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.repository.CoursesRepository;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService {
    private final CoursesRepository coursesRepository;

    public CoursesService(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public CResponse<?> saveCourses(Courses courses) {
        try {
            Courses courses1 = coursesRepository.save(courses);
            return CResponse.success(courses1, "Cours enregistré");
        } catch (Exception e) {
            return CResponse.error("Erreur d'enregistrement");
        }
    }

    public CResponse<?> getAll() {
        try {
            List<Courses> courses = coursesRepository.findAll();
            return CResponse.success(courses, "Les cours");
        } catch (Exception e) {
            return CResponse.error("Erreur de récupération");
        }
    }
}
