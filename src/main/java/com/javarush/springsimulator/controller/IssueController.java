package com.javarush.springsimulator.controller;

import com.javarush.springsimulator.model.issue.IssueRequestTo;
import com.javarush.springsimulator.model.issue.IssueResponseTo;
import com.javarush.springsimulator.model.sticker.StickerRequestTo;
import com.javarush.springsimulator.model.sticker.StickerResponseTo;
import com.javarush.springsimulator.service.IssueService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1.0/issues")
@AllArgsConstructor
public class IssueController {
    private IssueService issueService;

    @GetMapping
    public Collection<IssueResponseTo> getAllIssues() {
        return issueService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IssueResponseTo create(@RequestBody @Valid IssueRequestTo inputDto) {
        return issueService.create(inputDto);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public IssueResponseTo update(@RequestBody @Valid IssueRequestTo inputDto) {

        return issueService.update(inputDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public IssueResponseTo update(@PathVariable Long id, @RequestBody @Valid IssueRequestTo inputDto) {
        inputDto.setId(id);
        try {
            return issueService.update(inputDto);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public IssueResponseTo readById(@PathVariable Long id) {
        return issueService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        issueService.delete(id);
    }
}
