package com.javarush.springsimulator.service;

import com.javarush.springsimulator.mapper.StickerDto;
import com.javarush.springsimulator.model.sticker.Sticker;
import com.javarush.springsimulator.model.sticker.StickerRequestTo;
import com.javarush.springsimulator.model.sticker.StickerResponseTo;
import com.javarush.springsimulator.repository.StickerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class StickerService {
    private final StickerRepository stickerRepository;
    private StickerDto mapper;

    public List<StickerResponseTo> getAll() {
        return stickerRepository.findAll().stream().map(mapper::out).toList();
    }

    public StickerResponseTo getById(Long id) {
        return stickerRepository.findById(id).map(mapper::out).orElseThrow();
    }

    public StickerResponseTo create(StickerRequestTo stickerIn) {
        return mapper.out(stickerRepository.save(mapper.in(stickerIn)));
    }

    public StickerResponseTo update(StickerRequestTo stickerIn) {

        Sticker existing = stickerRepository.findById(stickerIn.getId())
                .orElseThrow(() -> new NoSuchElementException("Sticker not found"));

        existing.setName(stickerIn.getName());

        return mapper.out(stickerRepository.save(existing));
    }

    public void delete(Long id) {

        if (!stickerRepository.existsById(id)) {
            throw new NoSuchElementException("Sticker not found");
        }

        stickerRepository.deleteById(id);
    }
}
