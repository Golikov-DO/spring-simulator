package com.javarush.springsimulator.service;

import com.javarush.springsimulator.mapper.UserDto;
import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.user.UserRequestTo;
import com.javarush.springsimulator.model.user.UserResponseTo;
import com.javarush.springsimulator.repository.IssueRepository;
import com.javarush.springsimulator.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final IssueRepository issueRepository;
    private final IssueService issueService;
    private UserDto mapper;

    public List<UserResponseTo> getAll() {
        return userRepository.findAll()
                .stream()
                .map(mapper::out)
                .toList();
    }

    public UserResponseTo getById(Long id) {
        return userRepository.findById(id).
                map(mapper::out).
                orElseThrow();
    }

    public UserResponseTo create(UserRequestTo userIn) {
        return mapper.out(userRepository.save(mapper.in(userIn)));
    }

    public UserResponseTo update(UserRequestTo userIn) {
        return mapper.out(userRepository.save(mapper.in(userIn)));
    }

    public void delete(Long id) {

        List<Issue> issues = issueRepository.findAllByUserId(id);

        for (Issue issue : issues) {
            issueService.delete(issue.getId());
        }

        userRepository.deleteById(id);
    }
}
