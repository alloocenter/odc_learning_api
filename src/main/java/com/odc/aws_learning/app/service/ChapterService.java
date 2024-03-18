package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Chapter;
import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.repository.ChapterRepository;
import com.odc.aws_learning.app.repository.CoursesRepository;
import com.odc.aws_learning.app.wrapper.ChapterPayload;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ChapterService {

    private final ChapterRepository chapterRepository;
    private final CoursesRepository coursesRepository;

    public ChapterService(ChapterRepository chapterRepository, CoursesRepository coursesRepository) {
        this.chapterRepository = chapterRepository;
        this.coursesRepository = coursesRepository;
    }

    public CResponse<?> saveChapter(ChapterPayload chapterPayload) {
        try {
            Optional<Courses> coursesOptional = coursesRepository.findById(chapterPayload.getCourseId());
            if (coursesOptional.isPresent()) {
                Chapter chapter = new Chapter();
                chapter.setCourse(coursesOptional.get());
                chapter.setDescription(chapterPayload.getChapterDescription());
                chapter.setTitle(chapterPayload.getChapterTitle());
                Chapter chapterSave = chapterRepository.save(chapter);
                return CResponse.success(chapterSave, "Chapitre enregistre avec succes");

            }
            return CResponse.error("Ce cours n'existe pas");

        } catch (Exception e) {
            return CResponse.error("Error d'enregistrement");

        }


    }
}

