package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Categorie;
import com.odc.aws_learning.app.service.CategorieService;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RequestMapping("/categorie")
@RestController
public class CategorieController {

    @Autowired
    private CategorieService categorieService;

    @GetMapping("/read")
    public List<Categorie> getAllCategories() {
        return categorieService.getAllCategories();
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<Categorie> getCategoryById(@PathVariable Long id) {
        Categorie categorie = categorieService.getCategoryById(id);
        if (categorie != null) {
            return ResponseEntity.ok().body(categorie);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/save")
    public ResponseEntity<Categorie> createCategory(@RequestBody Categorie categorie) {
        Categorie createdCategory = categorieService.createCategorie(categorie);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateCategory(@RequestBody Categorie categorie) {
        try {
            if (categorie != null) {
                categorieService.updateCategorie(categorie);
                return ResponseEntity.ok().body("Le cours a été mis à jour avec succès.");
                //categorieService.updateCategorie(categorie);
            } else {
                return ResponseEntity.notFound().build();
            }
        }catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Une erreur s'est produite lors de la modification.");
        }



    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        boolean deleted = categorieService.deleteCategorie(id);
        if (deleted) {
            return ResponseEntity.ok().body("La catégorie a été supprimée avec succès.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
