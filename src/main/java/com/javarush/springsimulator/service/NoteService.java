package com.javarush.springsimulator.service;

import com.javarush.springsimulator.mapper.NoteDto;
import com.javarush.springsimulator.model.issue.Issue;
import com.javarush.springsimulator.model.note.Note;
import com.javarush.springsimulator.model.note.NoteRequestTo;
import com.javarush.springsimulator.model.note.NoteResponseTo;
import com.javarush.springsimulator.repository.IssueRepository;
import com.javarush.springsimulator.repository.NoteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;
    private final IssueRepository issueRepository;
    private NoteDto mapper;

    public List<NoteResponseTo> getAll() {
        return noteRepository.
                findAll().
                stream().
                map(mapper::out).
                toList();
    }

    public NoteResponseTo getById(Long id) {
        return noteRepository.
                findById(id).
                map(mapper::out).
                orElseThrow();
    }

    public NoteResponseTo create(NoteRequestTo noteIn) {
        Issue issue = issueRepository.findById(noteIn.getIssueId())
                .orElseThrow();

        Note note = mapper.in(noteIn);

        note.setIssue(issue);

        return mapper.out(noteRepository.save(note));
    }

    public NoteResponseTo update(NoteRequestTo noteIn) {
        Note existing = noteRepository.findById(noteIn.getId())
                .orElseThrow(() -> new NoSuchElementException("Note not found"));

        Issue issue = issueRepository.findById(noteIn.getIssueId())
                .orElseThrow();

        existing.setIssue(issue);
        existing.setContent(noteIn.getContent());

        return mapper.out(noteRepository.save(existing));
    }

    public void delete(Long id) {
        noteRepository.deleteById(id);
    }
}
