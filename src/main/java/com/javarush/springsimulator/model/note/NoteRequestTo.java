package com.javarush.springsimulator.model.note;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NoteRequestTo {
    @Positive
    Long id;

    @Positive
    Long issueId;

    @Size(min = 2, max = 2048)
    String content;
}
