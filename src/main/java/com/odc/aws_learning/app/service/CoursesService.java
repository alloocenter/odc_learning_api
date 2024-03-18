package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.repository.CoursesRepository;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CoursesService {
    private final CoursesRepository coursesRepository;

    public CoursesService(CoursesRepository coursesRepository) {

        this.coursesRepository = coursesRepository;
    }

    // Chemin vers le dossier de téléchargement configuré dans application.properties
    @Value("${upload.dir}")
    private String uploadDir;



    /*  public CResponse<?> saveCourses(Courses courses) {
        try {
            Courses courses1 = coursesRepository.save(courses);
            return CResponse.success(courses1, "Cours enregistré");
        } catch (Exception e) {
            return CResponse.error("Erreur d'enregistrement");
        }
    }
   public Courses saveCourses(String title, String description, String status, MultipartFile image) throws IOException {
        String imagePath = StringUtils.cleanPath(image.getOriginalFilename());
        Courses cours = new Courses(title, description, status, imagePath, image.getBytes());
        return coursesRepository.save(cours);
    }*/

    // Ajouter un nouveau cours avec une image
    public void addCourseWithImage(String title, String description, String status, MultipartFile image) throws IOException {
        // Générer un nom de fichier unique pour éviter les conflits de noms
        String fileName = UUID.randomUUID().toString() + "_" + image.getOriginalFilename();
        // Construire le chemin complet du fichier
        String filePath = uploadDir + File.separator + fileName;

        // Écrire les données de l'image dans le fichier
        Files.write(Paths.get(filePath), image.getBytes());

        // Créer un nouvel objet Course avec les détails fournis
        Courses course = new Courses();
        course.setTitle(title);
        course.setDescription(description);
        course.setStatus(status);
        // Enregistrer le chemin de l'image
        course.setImagePath(fileName);

        // Enregistrer le cours dans la base de données
        coursesRepository.save(course);
    }

    // Récupérer tous les cours
    public List<Courses> getAllCourses() {
        return coursesRepository.findAll();
    }

    // Récupérer un cours par son ID
   public Courses getCourseById(Long id) {
        Optional<Courses> optionalCourse = coursesRepository.findById(id);
        return optionalCourse.orElse(null);
    }

    // Mettre à jour un cours existant
    public void updateCourse(Long id, String title, String description, String status, MultipartFile image) throws IOException {
        Courses course = getCourseById(id);
        if (course != null) {
            // Si une nouvelle image est fournie, la mettre à jour
            if (!image.isEmpty()) {
                String fileName = UUID.randomUUID().toString() + "_" + image.getOriginalFilename();
                String filePath = uploadDir + File.separator + fileName;
                Files.write(Paths.get(filePath), image.getBytes());
                course.setImagePath(fileName);
            }
            // Mettre à jour les autres informations du cours
            course.setTitle(title);
            course.setDescription(description);
            course.setStatus(status);
            // Enregistrer les modifications dans la base de données
            coursesRepository.save(course);
        }
    }

    // Supprimer un cours par son ID
    public boolean deleteCourse(Long id) {
        Courses course = getCourseById(id);
        if (course != null) {
            // Supprimer le fichier image associé
            String filePath = uploadDir + File.separator + course.getImagePath();
            File file = new File(filePath);
            file.delete();
            // Supprimer le cours de la base de données
            coursesRepository.delete(course);
            return true;
        }
        return false;
    }
    /*
    }

    public Courses updateCours(Long id, String title, String description, String status, MultipartFile image) throws IOException {
        Optional<Courses> optionalCours = coursesRepository.findById(id);
        if (optionalCours.isPresent()) {
            Courses cours = optionalCours.get();
            cours.setTitle(title);
            cours.setDescription(description);
            cours.setStatus(status);
            if (image != null && !image.isEmpty()) {
                cours.setImagePath(StringUtils.cleanPath(image.getOriginalFilename()));
                cours.setImage(image.getBytes());
            }
            return coursesRepository.save(cours);
        } else {
            return null;
        }
    }

    public void deleteCours(Long id) {
            coursesRepository.deleteById(id);
    }
    public CResponse<?> getAll() {
        try {
            List<Courses> courses = coursesRepository.findAll();
            return CResponse.success(courses, "Les cours");
        } catch (Exception e) {
            return CResponse.error("Erreur de récupération");
        }
    }*/
}
