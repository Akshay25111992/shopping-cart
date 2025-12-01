package com.shopping.co;


import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;

@Data
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public abstract class BaseRequestCO {

    Timestamp createdAt;

    Timestamp updatedAt;

    boolean isDeleted;

    boolean isActive;
}
