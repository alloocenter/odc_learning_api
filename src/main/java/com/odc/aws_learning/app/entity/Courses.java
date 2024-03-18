package com.odc.aws_learning.app.entity;

import com.odc.aws_learning.base.entity.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Lob;
import javax.persistence.Table;

@EqualsAndHashCode(callSuper = true)
@Entity()
@Table(name = "courses")
@Data


public class Courses extends BaseEntity {
    private String title;
    @Lob
    private String description;
    private String status;
    private String imagePath;




   /* public Courses(String title, String description, String imageName) {
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;

    }*/
}
