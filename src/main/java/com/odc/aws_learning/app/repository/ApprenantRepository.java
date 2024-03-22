package com.odc.aws_learning.app.repository;

import com.odc.aws_learning.app.entity.Apprenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprenantRepository extends JpaRepository<Apprenant,Long> {
}
