package com.truong.ql50.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.truong.ql50.model.Note;
import com.truong.ql50.repository.NoteRepository;

import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepository repository;

    public List<Note> getAllNotes() {
        return repository.readNotes();
    }

    public Note addNote(Note note) {
        List<Note> notes = repository.readNotes();

        Long nextId = notes.stream()
                .mapToLong(n -> n.getId() != null ? n.getId() : 0L)
                .max()
                .orElse(0L) + 1;

        note.setId(nextId);
        notes.add(note);
        repository.writeNotes(notes);
        return note;
    }

     public void deleteNote(Long id) {
        repository.deleteById(id);
    }
}
