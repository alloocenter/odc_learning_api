package com.odc.aws_learning.app.repository;

import com.odc.aws_learning.app.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
}
