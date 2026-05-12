package com.javarush.springsimulator.model.issue;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IssueResponseTo {
    Long id;
    Long userId;
    String title;
    String content;
    LocalDateTime created;
    LocalDateTime modified;
}
