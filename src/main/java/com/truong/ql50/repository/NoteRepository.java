package com.truong.ql50.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.truong.ql50.model.Note;

import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class NoteRepository {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("src/main/resources/json/notes.json");

    public List<Note> readNotes() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<Note>>() {
            });
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void writeNotes(List<Note> notes) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, notes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(Long id) {
        List<Note> notes = readNotes();
        notes.removeIf(note -> note.getId().equals(id));
        writeNotes(notes);
    }
}
