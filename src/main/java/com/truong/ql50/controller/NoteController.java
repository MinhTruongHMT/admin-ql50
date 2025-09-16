package com.truong.ql50.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.truong.ql50.model.Note;
import com.truong.ql50.service.NoteService;

import java.util.List;

@Controller
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @GetMapping
    public String getNotes(Model model) {
        List<Note> notes = noteService.getAllNotes();
        model.addAttribute("notes", notes);
        return "index";
    }

    @GetMapping("/create")
    public String showNotes(Model model) {
        model.addAttribute("note", new Note()); // để binding form
        return "/notes/create"; // render file notes.html
    }

    // Xử lý submit form
    @PostMapping
    public String CreateNote(@ModelAttribute("note") Note note) {
        noteService.addNote(note);
        return "redirect:/notes"; // quay lại danh sách
    }

    @PostMapping("/delete/{id}")
    public String deleteNote(@PathVariable("id") Long id) {
        noteService.deleteNote(id);
        return "redirect:/notes";
    }

}
