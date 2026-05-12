package com.javarush.springsimulator.controller;

import com.javarush.springsimulator.model.sticker.StickerRequestTo;
import com.javarush.springsimulator.model.sticker.StickerResponseTo;
import com.javarush.springsimulator.service.StickerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1.0/stickers")
@AllArgsConstructor
public class StickerController {
    private StickerService stickerService;

    @GetMapping
    public Collection<StickerResponseTo> getAllStickers() {
        return stickerService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StickerResponseTo create(@RequestBody @Valid StickerRequestTo inputDto) {
        return stickerService.create(inputDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StickerResponseTo update(@PathVariable Long id, @RequestBody @Valid StickerRequestTo inputDto) {
        inputDto.setId(id);
        try {
            return stickerService.update(inputDto);
        }
        catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public StickerResponseTo update(@RequestBody @Valid StickerRequestTo inputDto) {

        return stickerService.update(inputDto);
    }

    @GetMapping("/{id}")
    public StickerResponseTo readById(@PathVariable Long id) {
        return stickerService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        stickerService.delete(id);
    }
}
