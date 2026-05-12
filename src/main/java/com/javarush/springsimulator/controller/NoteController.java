package com.javarush.springsimulator.controller;

import com.javarush.springsimulator.model.note.NoteRequestTo;
import com.javarush.springsimulator.model.note.NoteResponseTo;
import com.javarush.springsimulator.model.sticker.StickerRequestTo;
import com.javarush.springsimulator.model.sticker.StickerResponseTo;
import com.javarush.springsimulator.service.NoteService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1.0/notes")
@AllArgsConstructor
public class NoteController {
    private NoteService noteService;

    @GetMapping
    public Collection<NoteResponseTo> getAllNotes() {
        return noteService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponseTo create(@RequestBody @Valid NoteRequestTo inputDto) {
        return noteService.create(inputDto);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public NoteResponseTo update(@RequestBody @Valid NoteRequestTo inputDto) {

        return noteService.update(inputDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NoteResponseTo update(@PathVariable Long id, @RequestBody @Valid NoteRequestTo inputDto) {
        inputDto.setId(id);
        try {
            return noteService.update(inputDto);
        }
        catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public NoteResponseTo readById(@PathVariable Long id) {
        return noteService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        noteService.delete(id);
    }
}
