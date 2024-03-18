package com.odc.aws_learning.app.controller;


import com.odc.aws_learning.app.entity.Evaluations;
import com.odc.aws_learning.app.service.EvaluationsService;
import com.odc.aws_learning.app.wrapper.Quiz_Answer;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/evaluations")
@RestController

public class EvaluationsController {
    private final EvaluationsService evaluationsService;
    public EvaluationsController(EvaluationsService evaluationsService) {
        this.evaluationsService = evaluationsService;
    }
    @PostMapping("/save")
    public CResponse<?> saveEvaluations(@RequestBody Quiz_Answer quiz_answer) {
        return evaluationsService.createEvaluation(quiz_answer);
    }

    @GetMapping("/get-all")
    public CResponse<?> getAll() {
        return evaluationsService.getAll();
    }
}
