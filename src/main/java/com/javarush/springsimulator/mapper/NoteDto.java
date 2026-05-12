package com.javarush.springsimulator.mapper;

import com.javarush.springsimulator.model.note.Note;
import com.javarush.springsimulator.model.note.NoteRequestTo;
import com.javarush.springsimulator.model.note.NoteResponseTo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NoteDto {
    @Mapping(source = "issue.id", target = "issueId")
    NoteResponseTo out(Note entity);
    Note in(NoteRequestTo inputDto);
}
