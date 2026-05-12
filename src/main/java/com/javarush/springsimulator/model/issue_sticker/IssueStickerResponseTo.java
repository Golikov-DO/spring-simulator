package com.javarush.springsimulator.model.issue_sticker;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IssueStickerResponseTo {
    Long id;
    Long issueId;
    Long stickerId;
}