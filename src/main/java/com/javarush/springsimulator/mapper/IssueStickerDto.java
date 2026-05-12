package com.javarush.springsimulator.mapper;

import com.javarush.springsimulator.model.issue_sticker.IssueSticker;
import com.javarush.springsimulator.model.issue_sticker.IssueStickerRequestTo;
import com.javarush.springsimulator.model.issue_sticker.IssueStickerResponseTo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IssueStickerDto {

    @Mapping(source = "issue.id", target = "issueId")
    @Mapping(source = "sticker.id", target = "stickerId")
    IssueStickerResponseTo out(IssueSticker entity);

    @Mapping(source = "issueId", target = "issue.id")
    @Mapping(source = "stickerId", target = "sticker.id")
    IssueSticker in(IssueStickerRequestTo inputDto);
}
