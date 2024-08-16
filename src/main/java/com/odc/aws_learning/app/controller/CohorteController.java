package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Cohorte;
import com.odc.aws_learning.app.service.CohorteService;
import com.odc.aws_learning.auth.base.response.CResponse;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/cohorte")
@RestController

public class CohorteController {

    private final CohorteService cohorteService;

    public CohorteController(CohorteService cohorteService) {
        this.cohorteService = cohorteService;
    }

    @GetMapping("/read")
    public CResponse<?> getAllCohortes() {
        return cohorteService.getAllCohortes();
    }

    @GetMapping("/read/{id}")
    public CResponse<?> getCohorteById(@PathVariable Long id) {
        return cohorteService.getCohorteById(id);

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
