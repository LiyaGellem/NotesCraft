/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.notesapp;

import com.mycompany.notesapp.model.Note;
import com.mycompany.notesapp.service.NoteService;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author liya
 */
public class TestApp {

    public static void main(String[] args) {
        //System.out.println("=== Notes App Test ===\\n");
        JOptionPane.showMessageDialog(null, "=== Notes App Test ===\\n");
        
        NoteService service = new NoteService();
        
        //TEST 1
        JOptionPane.showMessageDialog(null, "TEST 1: Creating Notes...");
        Note note1 = service.createNote("Shopping List", "Milk, bread & eggs");
        Note note2 = service.createNote("Meeting Notes", "Discuss project timeline with the team");
        Note note3 = service.createNote("Weekend Plans", "Go shopping on SDaturday");
        
        JOptionPane.showMessageDialog(null, "✅ Created " + service.getNotesCount() + " notes\n");
        
        //TEST 2
        JOptionPane.showMessageDialog(null, "TEST 2: Reading all notes...");
        List<Note> allNotes = service.getAllNotes();
        for(Note note: allNotes)
        {
            JOptionPane.showMessageDialog(null, "- " + note.getTitle() + "(Created: " + note.getFormattedCreatedAt());
        }
        
        //TEST 3
        JOptionPane.showMessageDialog(null, "TEST 3: Searching for shopping...");
        List<Note> results = service.searchNotes("shopping");
        JOptionPane.showMessageDialog(null, "Found " + results.size() + " notes:");
        for(Note note : results)
        {
            JOptionPane.showMessageDialog(null, "- " + note.getTitle());
        }
        
        //TEST 4
        JOptionPane.showMessageDialog(null, "TEST 4: Updating first note...");
        String noteId = note1.getId();
        boolean updated = service.updateNote(noteId, "Shopping List", "Milk, bread, eggs & cheese");
        
        if(updated)
        {
            Note updatedNote = service.getNoteById(noteId);
            JOptionPane.showMessageDialog(null, "✅ Updated: " + updatedNote.getTitle());
            JOptionPane.showMessageDialog(null, "   Content: " + updatedNote.getContent());
        }
        
        //TEST 5
        JOptionPane.showMessageDialog(null, "TEST 5: Deleting second note...");
        boolean deleteNote = service.deleteNote(note2.getId());
        
        if(deleteNote)
        {
            JOptionPane.showMessageDialog(null, "✅ Deleted successfully");
            JOptionPane.showMessageDialog(null, "Remaining notes: " + service.getNotesCount());
        }
        
        //TEST 6
        JOptionPane.showMessageDialog(null, "TEST 6: Testing validation(empty title)...");
        try{
            service.createNote("", "This should fail");
            JOptionPane.showMessageDialog(null, "❌ Validation failed - should have thrown exception!");
        }catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, "✅ Validation working: " + e.getMessage());
         }
        JOptionPane.showMessageDialog(null, "\n=== All Tests Complete! ===");
    }
    
}
