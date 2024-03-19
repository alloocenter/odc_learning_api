package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Cohorte;
import com.odc.aws_learning.app.service.CohorteService;
import com.odc.aws_learning.base.response.CResponse;
import io.jsonwebtoken.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/cohorte")
@RestController

public class CohorteController {

    private final CohorteService cohorteService;

    public CohorteController(CohorteService cohorteService) {
        this.cohorteService = cohorteService;
    }

    @GetMapping("/read")
    public List<Cohorte> getAllCohortes() {
        return cohorteService.getAllCohortes();
    }

    @GetMapping("/reda/{id}")
    public ResponseEntity<Cohorte> getCohorteById(@PathVariable Long id) {
        Cohorte cohorte = cohorteService.getCohorteById(id);
        if (cohorte != null) {
            return ResponseEntity.ok().body(cohorte);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/save")
    public CResponse<?> createCohorte(@RequestBody Cohorte cohorte) {

           return cohorteService.createCohorte(cohorte);

    }

    @PutMapping("/update")
    public CResponse<?> updateCohorte(@RequestBody Cohorte cohorte) {
       return cohorteService.updateCohorte(cohorte);


    }

    @DeleteMapping("/delete")
    public CResponse<?> deleteCohorte(@PathVariable Long id) {

        return cohorteService.deleteCohorte(id);

    }
}
