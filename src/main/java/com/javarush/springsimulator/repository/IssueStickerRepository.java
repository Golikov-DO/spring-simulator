package com.javarush.springsimulator.repository;

import com.javarush.springsimulator.model.issue_sticker.IssueSticker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface IssueStickerRepository extends JpaRepository<IssueSticker, Long> {
    List<IssueSticker> findAllByIssueId(Long issueId);

    @Transactional
    void deleteAllByIssueId(Long issueId);
}
