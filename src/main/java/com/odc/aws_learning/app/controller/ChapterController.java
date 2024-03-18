package com.odc.aws_learning.app.controller;


import com.odc.aws_learning.app.service.ChapterService;
import com.odc.aws_learning.app.wrapper.ChapterPayload;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/chapters")
@RestController

public class ChapterController {
    private final ChapterService chapterService;
    public ChapterController(ChapterService chapterService) {
        this.chapterService = chapterService;
    }
    @PostMapping("/save")
    public CResponse<?> saveChapter(@RequestBody ChapterPayload chapterPayload) {
        return chapterService.saveChapter(chapterPayload);
    }

//    @GetMapping("/get-all")
//    public CResponse<?> getAll() {
//        return ChapterService.getAll();
//    }
}
