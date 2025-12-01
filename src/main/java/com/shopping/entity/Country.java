package com.shopping.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(value = "country")
@EqualsAndHashCode(callSuper=false)
public class Country extends BaseEntity {

    String name;
    String code;
}
