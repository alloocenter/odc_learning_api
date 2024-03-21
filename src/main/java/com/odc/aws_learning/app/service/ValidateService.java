package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.entity.LearnerChapter;
import com.odc.aws_learning.app.repository.ChapterRepository;
import com.odc.aws_learning.app.repository.ValidateRepository;
import com.odc.aws_learning.auth.entities.User;
import com.odc.aws_learning.auth.repository.UserRepository;
import com.odc.aws_learning.base.response.CResponse;
import org.apache.commons.lang3.Validate;

import java.util.Optional;

public class ValidateService {

    private final ValidateRepository validateRepository;
    private final ChapterRepository chapterRepository;
    private final LearnerChapter learnerChapter;
    private final UserRepository userRepository;

    public ValidateService(ValidateRepository validateRepository, ChapterRepository chapterRepository, LearnerChapter learnerChapter, UserRepository userRepository) {
        this.validateRepository = validateRepository;
        this.chapterRepository = chapterRepository;
        this.learnerChapter = learnerChapter;
        this.userRepository = userRepository;
    }

    public CResponse<?> saveValidare(){

        Optional<User> optionalUser = validateRepository.findById(id);
        if(optionalUser.isPresent()){

        }
    }
}
