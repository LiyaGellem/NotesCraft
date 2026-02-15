/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.notesapp.service;

import com.mycompany.notesapp.model.Note;
import com.mycompany.notesapp.util.FileManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author liya
 */
public class NoteService {
    
    private List<Note> notes;
    
    /**
     * Constructor - load notes from file on startup
     */
    public NoteService() {
        this.notes = FileManager.loadNotes();
    }
    
    /**
     * CREATE - Add a new note
     */
    public Note createNote(String title, String content) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        
        Note newNote = new Note(title, content);
        notes.add(newNote);
        saveToFile();  // Auto-save after creating
        return newNote;
    }
    
    /**
     * READ - Get all notes
     */
    public List<Note> getAllNotes() {
        List<Note> copy = new ArrayList<>();
        for (Note note : notes) {
            copy.add(note);
        }
        return copy;
    }
    
    /**
     * READ - Get a specific note by ID
     */
    public Note getNoteById(String id) {
        for (Note note : notes) {
            if (note.getId().equals(id)) {
                return note;
            }
        }
        return null;
    }
    
    /**
     * UPDATE - Update an existing note
     */
    public boolean updateNote(String id, String newTitle, String newContent) {
        Note note = getNoteById(id);
        
        if (note != null) {
            note.setTitle(newTitle);
            note.setContent(newContent);
            saveToFile();  // Auto-save after updating
            return true;
        }
        return false;
    }
    
    /**
     * DELETE - Remove a note
     */
    public boolean deleteNote(String id) {
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getId().equals(id)) {
                notes.remove(i);
                saveToFile();  // Auto-save after deleting
                return true;
            }
        }
        return false;
    }
    
    /**
     * SEARCH - Find notes by title or content
     */
    public List<Note> searchNotes(String searchTerm) {
        List<Note> results = new ArrayList<>();
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllNotes();
        }
        
        String lowerCaseSearch = searchTerm.toLowerCase();
        
        for (Note note : notes) {
            String titleLower = note.getTitle().toLowerCase();
            String contentLower = note.getContent().toLowerCase();
            
            if (titleLower.contains(lowerCaseSearch) || 
                contentLower.contains(lowerCaseSearch)) {
                results.add(note);
            }
        }
        
        return results;
    }
    
    /**
     * Get total number of notes
     */
    public int getNotesCount() {
        return notes.size();
    }
    
    /**
     * Clear all notes
     */
    public void clearAllNotes() {
        notes.clear();
        saveToFile();  // Save after clearing
    }
    
    /**
     * Save notes to file (private helper method)
     */
    private void saveToFile() {
        FileManager.saveNotes(notes);
    }
    
    /**
     * Reload notes from file
     */
    public void reloadFromFile() {
        this.notes = FileManager.loadNotes();
    }
}
