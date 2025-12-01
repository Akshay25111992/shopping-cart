package com.shopping.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;


import java.io.Serializable;
import java.sql.Timestamp;


@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public abstract class BaseEntity implements Serializable {

    @Id
    String id;
    @CreatedDate
    Timestamp createdAt;

    Timestamp updatedAt;

    boolean isDeleted;

    boolean isActive = true;

}
