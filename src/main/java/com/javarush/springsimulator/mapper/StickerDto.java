package com.javarush.springsimulator.mapper;

import com.javarush.springsimulator.model.sticker.Sticker;
import com.javarush.springsimulator.model.sticker.StickerRequestTo;
import com.javarush.springsimulator.model.sticker.StickerResponseTo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StickerDto {
    StickerResponseTo out(Sticker entity);
    Sticker in(StickerRequestTo inputDto);
}
