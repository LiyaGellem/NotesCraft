/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.notesapp.util;


import com.mycompany.notesapp.model.Note;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author liya
 */
public class FileManager {
    private static final String FILE_NAME = "notes.txt";

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public static boolean saveNotes(List<Note> notes)
    {
        try{
            File file = new File(FILE_NAME);
            FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw);
            
            for(Note note:notes)
            {
                String line = note.getId() + "|" + note.getTitle() + "|" + note.getContent() + "|" + note.getCreatedAt().format(formatter) + "|" + note.getUpdatedAt().format(formatter);
                bw.write(line);
                bw.write("\n");
            }
            
            
            bw.close();
            
            return true;
        } catch (IOException ex) {
            return false;
        }
    }
    
    public static List<Note> loadNotes()
    {
        List<Note> notes = new ArrayList<>();
        try{
            File file = new File(FILE_NAME);
            
            if(!file.exists())
            {
                return notes;
            }
            
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            
            String line;
            while((line = br.readLine()) != null)
            {
                String[] parts = line.split("\\|");
                
                if(parts.length == 5)
                {
                    String id = parts[0];
                    String title = parts[1];
                    String content = parts[2];
                    LocalDateTime createdAt = LocalDateTime.parse(parts[3], formatter);
                    LocalDateTime updatedAt = LocalDateTime.parse(parts[4], formatter);
                    
                    Note note = new Note(id, title, content, createdAt, updatedAt);
                    notes.add(note);
                }
            }
            
            br.close();
        }catch (IOException ex) {
            return new ArrayList<>();
        }
        return notes;
    }
    
    public static boolean fileExists()
    {
        File file = new File(FILE_NAME);
        return file.exists();
    }
    
    public static boolean deleteFile()
    {
        File file = new File(FILE_NAME);
        if(fileExists())
        {
            return file.delete();
        }
        return false;
    }
}
