package com.javarush.springsimulator.model.sticker;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StickerResponseTo {
    Long id;
    String name;
}
