package com.javarush.springsimulator.model.issue_sticker;

import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IssueStickerRequestTo {
    @Positive
    Long id;

    @Positive
    Long issueId;

    @Positive
    Long stickerId;
}