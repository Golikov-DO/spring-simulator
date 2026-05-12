package com.javarush.springsimulator.mapper;

import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.issue.IssueRequestTo;
import com.javarush.springsimulator.model.issue.IssueResponseTo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IssueDto {

    @Mapping(source = "user.id", target = "userId")
    IssueResponseTo out(Issue entity);

    Issue in(IssueRequestTo inputDto);
}
