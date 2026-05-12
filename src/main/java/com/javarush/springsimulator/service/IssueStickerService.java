package com.javarush.springsimulator.service;

import com.javarush.springsimulator.mapper.IssueStickerDto;
import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.issue_sticker.IssueSticker;
import com.javarush.springsimulator.model.issue_sticker.IssueStickerRequestTo;
import com.javarush.springsimulator.model.issue_sticker.IssueStickerResponseTo;
import com.javarush.springsimulator.model.sticker.Sticker;
import com.javarush.springsimulator.repository.IssueRepository;
import com.javarush.springsimulator.repository.IssueStickerRepository;
import com.javarush.springsimulator.repository.StickerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class IssueStickerService {
    private final IssueStickerRepository issueStickerRepository;
    private final IssueRepository issueRepository;
    private final StickerRepository stickerRepository;
    private IssueStickerDto mapper;

    public List<IssueStickerResponseTo> getAll() {
        return issueStickerRepository.findAll().
                stream().
                map(mapper::out).
                toList();
    }

    public IssueStickerResponseTo getById(Long id) {
        return issueStickerRepository.findById(id).
                map(mapper::out).
                orElseThrow();
    }

    public IssueStickerResponseTo create(IssueStickerRequestTo issueStickerIn) {
        Issue issue = issueRepository.findById(issueStickerIn.getIssueId())
                .orElseThrow();
        Sticker sticker = stickerRepository.findById(issueStickerIn.getStickerId()).
                orElseThrow();

        IssueSticker issueSticker = mapper.in(issueStickerIn);

        issueSticker.setIssue(issue);
        issueSticker.setSticker(sticker);
        return mapper.out(issueStickerRepository.save(issueSticker));
    }

    public IssueStickerResponseTo update(IssueStickerRequestTo issueStickerIn) {
        IssueSticker existing = issueStickerRepository.findById(issueStickerIn.getId())
                .orElseThrow(() -> new NoSuchElementException("IssueSticker not found"));

        Issue issue = issueRepository.findById(issueStickerIn.getIssueId())
                .orElseThrow();

        Sticker sticker = stickerRepository.findById(issueStickerIn.getStickerId()).
                orElseThrow();

        existing.setIssue(issue);
        existing.setSticker(sticker);

        return mapper.out(issueStickerRepository.save(existing));
    }

    public void delete(Long id) {

        List<IssueSticker> links = issueStickerRepository.findAllByIssueId(id);

        for (IssueSticker link : links) {
            stickerRepository.deleteById(link.getSticker().getId());
        }

        issueStickerRepository.deleteAllByIssueId(id);

        issueRepository.deleteById(id);
    }
}
