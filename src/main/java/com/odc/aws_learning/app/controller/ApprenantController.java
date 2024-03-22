package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Apprenant;
import com.odc.aws_learning.app.service.ApprenantService;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/apprenants")
@RestController

public class ApprenantController {
    private final ApprenantService apprenantService;

    public ApprenantController(ApprenantService apprenantService) {
        this.apprenantService = apprenantService;
    }
    @PostMapping("/save")
    public CResponse<?> saveApprenant(@RequestBody Apprenant apprenant) {
        return apprenantService.saveApprenant(apprenant);
    }

    @GetMapping("/get-all")
    public CResponse<?> getAll() {
        return apprenantService.getAll();
    }
}

