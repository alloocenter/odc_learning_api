package com.odc.aws_learning.app.repository;

import com.odc.aws_learning.app.wrapper.ValidateChapter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValidateRepository extends JpaRepository<ValidateChapter, Long> {

}
