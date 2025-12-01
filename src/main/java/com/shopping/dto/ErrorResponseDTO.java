package com.shopping.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import java.util.HashMap;

import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponseDTO {

    Boolean status;
    String message;
    @Builder.Default
    Object data = new HashMap<>();

}
