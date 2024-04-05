package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.Chapter;
import com.odc.aws_learning.app.entity.Courses;
import com.odc.aws_learning.app.repository.ChapterRepository;
import com.odc.aws_learning.app.repository.CoursesRepository;
import com.odc.aws_learning.app.wrapper.ChapterAndCoursePayload;
import com.odc.aws_learning.app.wrapper.ChapterPayload;
import com.odc.aws_learning.base.response.CResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChapterService {

    private final ChapterRepository chapterRepository;
    private final CoursesRepository coursesRepository;

    public ChapterService(ChapterRepository chapterRepository, CoursesRepository coursesRepository) {
        this.chapterRepository = chapterRepository;
        this.coursesRepository = coursesRepository;
    }

    public CResponse<?> saveChapter(ChapterAndCoursePayload chapterAndCoursePayload) {
        try {
             Optional<Courses> coursesOptional = coursesRepository.findById(chapterAndCoursePayload.getCourseId());
            if (coursesOptional.isPresent()) {
                coursesOptional.get().setCourseType(chapterAndCoursePayload.courseType);
                coursesRepository.save(coursesOptional.get());
                if(!chapterAndCoursePayload.getChapters().isEmpty()) {
                    List<Chapter> chapterList = new ArrayList<>();
                    chapterAndCoursePayload.getChapters().forEach(chapter -> {
                        Chapter chapterToSave = new Chapter();
                        chapterToSave.setCourse(coursesOptional.get());
                        chapterToSave.setDescription(chapter.getDescription());
                        chapterToSave.setTitle(chapter.getTitle());
                        chapterList.add(chapterToSave);
                    });
                    List<Chapter> chapterListSaved = chapterRepository.saveAll(chapterList);
                    return CResponse.success(chapterListSaved.size(), "Chapitres enregistré avec succès");
                }
                return CResponse.error("Attention, la liste des chapitres est vide");

            }
            return CResponse.error("Cours introuvable");

        } catch (Exception e) {
            return CResponse.error("Error d'enregistrement");
        }
    }

    public CResponse<?> getChaptersByCourse(Long courseId) {
        try {
            Optional<Courses> coursesOptional = coursesRepository.findById(courseId);
            if (coursesOptional.isPresent()) {
                List<Chapter> chapters = chapterRepository.findAllByActivateAndCourseId(true, courseId);
                return CResponse.success(chapters, "Chapitres");
            }
            return CResponse.error("Cours introuvable");
        } catch (Exception e) {
            return CResponse.error("Erreur de récupération");
        }
    }
}

