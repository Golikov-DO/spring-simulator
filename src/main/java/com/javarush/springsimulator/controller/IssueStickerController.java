package com.javarush.springsimulator.controller;

import com.javarush.springsimulator.model.issue_sticker.IssueStickerRequestTo;
import com.javarush.springsimulator.model.issue_sticker.IssueStickerResponseTo;
import com.javarush.springsimulator.service.IssueStickerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1.0/issue-stickers")
@AllArgsConstructor
public class IssueStickerController {
    private IssueStickerService issueStickerService;

    @GetMapping
    public Collection<IssueStickerResponseTo> getAllIssues() {
        return issueStickerService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IssueStickerResponseTo create(@RequestBody @Valid IssueStickerRequestTo inputDto) {
        return issueStickerService.create(inputDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public IssueStickerResponseTo update(@PathVariable Long id, @RequestBody @Valid IssueStickerRequestTo inputDto) {
        inputDto.setId(id);
        try {
            return issueStickerService.update(inputDto);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public IssueStickerResponseTo readById(@PathVariable Long id) {
        return issueStickerService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        issueStickerService.delete(id);
    }
}
