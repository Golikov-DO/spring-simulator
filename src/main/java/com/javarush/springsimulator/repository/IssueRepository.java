package com.javarush.springsimulator.repository;

import com.javarush.springsimulator.model.issue.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findAllByUserId(Long userId);
    boolean existsByTitle(String title);
}
