package com.javarush.springsimulator.service;

import com.javarush.springsimulator.mapper.IssueDto;
import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.issue.IssueRequestTo;
import com.javarush.springsimulator.model.issue.IssueResponseTo;
import com.javarush.springsimulator.model.issue_sticker.IssueSticker;
import com.javarush.springsimulator.model.sticker.Sticker;
import com.javarush.springsimulator.model.user.User;
import com.javarush.springsimulator.repository.IssueRepository;
import com.javarush.springsimulator.repository.IssueStickerRepository;
import com.javarush.springsimulator.repository.StickerRepository;
import com.javarush.springsimulator.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class IssueService {
    private final IssueRepository issueRepository;
    private final IssueStickerRepository issueStickerRepository;
    private final UserRepository userRepository;
    private final StickerRepository stickerRepository;
    private IssueDto mapper;

    public List<IssueResponseTo> getAll() {
        return issueRepository.findAll().
                stream().
                map(mapper::out).
                toList();
    }

    public IssueResponseTo getById(Long id) {
        return issueRepository.findById(id).
                map(mapper::out).
                orElseThrow();
    }

    public IssueResponseTo create(IssueRequestTo issueIn) {
        User user = userRepository.findById(issueIn.getUserId())
                .orElseThrow();

        Issue issue = mapper.in(issueIn);

        issue.setUser(user);
        if (issueRepository.existsByTitle(issueIn.getTitle())) {
            throw new IllegalStateException("Issue title already exists");
        }
        Issue saved = issueRepository.save(issue);

        Long userId = user.getId();

        Sticker red = stickerRepository.save(
                Sticker.builder()
                        .name("red" + userId)
                        .build());

        Sticker green = stickerRepository.save(
                Sticker.builder()
                        .name("green" + userId)
                        .build());

        Sticker blue = stickerRepository.save(
                Sticker.builder()
                        .name("blue" + userId)
                        .build());

        issueStickerRepository.save(
                IssueSticker.builder()
                        .issue(saved)
                        .sticker(red)
                        .build());

        issueStickerRepository.save(
                IssueSticker.builder()
                        .issue(saved)
                        .sticker(green)
                        .build());

        issueStickerRepository.save(
                IssueSticker.builder()
                        .issue(saved)
                        .sticker(blue)
                        .build());

        return mapper.out(saved);
    }

    public IssueResponseTo update(IssueRequestTo issueIn) {
        Issue existing = issueRepository.findById(issueIn.getId())
                .orElseThrow(() -> new NoSuchElementException("Issue not found"));

        User user = userRepository.findById(issueIn.getUserId())
                .orElseThrow();

        existing.setUser(user);
        existing.setTitle(issueIn.getTitle());
        existing.setContent(issueIn.getContent());

        return mapper.out(issueRepository.save(existing));
    }

    public void delete(Long id) {

        List<IssueSticker> links = issueStickerRepository.findAllByIssueId(id);

        issueStickerRepository.deleteAllByIssueId(id);

        for (IssueSticker link : links) {
            stickerRepository.deleteById(link.getSticker().getId());
        }

        issueRepository.deleteById(id);
    }
}
