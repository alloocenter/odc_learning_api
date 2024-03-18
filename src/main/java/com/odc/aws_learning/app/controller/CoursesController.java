package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.service.CoursesService;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.io.IOException;
import java.util.List;

@RequestMapping("/courses")
@RestController
public class CoursesController {
    private final CoursesService coursesService;

    public CoursesController(CoursesService coursesService) {

        this.coursesService = coursesService;
    }

    // Ajouter un nouveau cours avec une image
    @PostMapping("/save")
    public ResponseEntity<String> addCourseWithImage(@RequestParam("title") String title,
                                                     @RequestParam("description") String description,
                                                     @RequestParam("status") String status,
                                                     @RequestParam("image") MultipartFile image) {
        try {
            coursesService.addCourseWithImage(title, description, status, image);
            return ResponseEntity.status(HttpStatus.CREATED).body("Le cours a été créé avec succès.");
        } catch (IOException e) {
            System.out.println(e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Une erreur s'est produite lors du téléchargement de l'image.");
        }
    }

    // Récupérer un cours par son ID
     @GetMapping("/read/{id}")
    public ResponseEntity<Courses> getCourseById(@PathVariable Long id) {
        Courses course = coursesService.getCourseById(id);
        if (course != null) {
            return ResponseEntity.ok().body(course);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

       // pour mettre à jour un cours
       // Mettre à jour un cours existant
       @PutMapping("/update/{id}")
       public ResponseEntity<String> updateCourse(@PathVariable Long id,
                                                  @RequestParam("title") String title,
                                                  @RequestParam("description") String description,
                                                  @RequestParam("status") String status,
                                                  @RequestParam("image") MultipartFile image) {
           try {
               coursesService.updateCourse(id, title, description, status, image);
               return ResponseEntity.ok().body("Le cours a été mis à jour avec succès.");
           } catch (IOException e) {
               System.out.println(e);
               return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Une erreur s'est produite lors du téléchargement de la nouvelle image.");
           }
       }




    // pour supprimer un cours
    // Supprimer un cours par son ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        if (coursesService.deleteCourse(id)) {
            return ResponseEntity.ok().body("Le cours a été supprimé avec succès.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Récupérer tous les cours
    @GetMapping("/read")
    public List<Courses> getAllCourses() {
        return coursesService.getAllCourses();

    }

}
