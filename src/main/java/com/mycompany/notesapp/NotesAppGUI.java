package com.mycompany.notesapp;

import com.mycompany.notesapp.model.Note;
import com.mycompany.notesapp.service.NoteService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import com.mycompany.notesapp.model.Note;
import java.util.List;
import com.mycompany.notesapp.model.Note;
import com.mycompany.notesapp.model.Note;
import com.mycompany.notesapp.service.NoteService;

/**
 * Notes App GUI
 */
public class NotesAppGUI extends JFrame {
    
    
    private final NoteService noteService = new NoteService();
    
    
    private JTextField searchField;
    private DefaultListModel<String> notesListModel;
    private JList<String> notesList;
    private JTextField titleField;
    private JTextArea contentArea;
    private JLabel statusLabel;
    private JLabel countLabel;
    
    
    private JButton newNoteBtn;
    private JButton saveBtn;
    private JButton deleteBtn;
    private JButton searchBtn;
    private JButton clearSearchBtn;
    
    // Current note
    private Note currentNote;
    
    public NotesAppGUI() {
        setTitle("NotesCraft App");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        // Build UI
        createTopPanel();
        createCenterPanel();
        createBottomPanel();
        createMenuBar();
        
        
        // Load existing notes from file (ADD THIS!)
        refreshNotesList();
        updateNoteCount();
        // Show welcome
        JOptionPane.showMessageDialog(null, 
            "Welcome to NotesCraft!\nClick 'New Note' to start.",
            "Welcome", 
            JOptionPane.INFORMATION_MESSAGE);
        
        newNoteBtn.setFocusable(false);
        saveBtn.setFocusable(false);
        deleteBtn.setFocusable(false);
        searchBtn.setFocusable(false);
        clearSearchBtn.setFocusable(false);
        
        setVisible(true);
    }
    
    /**
     * TOP PANEL - Search and Buttons
     */
    private void createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.setBackground(new Color(44, 62, 80));
        
        // Title
        JLabel titleLabel = new JLabel("NotesCraft", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        topPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBackground(new Color(44, 62, 80));
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(Color.WHITE);
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        clearSearchBtn = new JButton("Clear");
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(clearSearchBtn);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttonPanel.setBackground(new Color(44, 62, 80));
        
        newNoteBtn = new JButton("New Note");
        newNoteBtn.setBackground(new Color(39, 174, 96));
        newNoteBtn.setForeground(Color.WHITE);
        
        saveBtn = new JButton("Save Changes");
        saveBtn.setBackground(new Color(52, 152, 219));
        saveBtn.setForeground(Color.WHITE);
        
        deleteBtn = new JButton("Delete Note");
        deleteBtn.setBackground(new Color(231, 76, 60));
        deleteBtn.setForeground(Color.WHITE);
        
        countLabel = new JLabel("Total Notes: 0");
        countLabel.setForeground(Color.WHITE);
        
        buttonPanel.add(newNoteBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(countLabel);
        
        // Combine search and buttons
        JPanel combinedPanel = new JPanel(new GridLayout(2, 1));
        combinedPanel.add(searchPanel);
        combinedPanel.add(buttonPanel);
        
        topPanel.add(combinedPanel, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Add ActionListeners
        newNoteBtn.addActionListener(new NewNoteListener());
        saveBtn.addActionListener(new SaveNoteListener());
        deleteBtn.addActionListener(new DeleteNoteListener());
        searchBtn.addActionListener(new SearchListener());
        clearSearchBtn.addActionListener(new ClearSearchListener());
    }
    
    /**
     * CENTER PANEL - Split: Notes List and Editor
     */
    private void createCenterPanel() {
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(250);
        
        // LEFT: Notes List
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder("Your Notes"));
        
        notesListModel = new DefaultListModel<>();
        notesList = new JList<>(notesListModel);
        notesList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        notesList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedNote();
            }
        });
        
        JScrollPane listScroll = new JScrollPane(notesList);
        listPanel.add(listScroll, BorderLayout.CENTER);
        
        // RIGHT: Editor
        JPanel editorPanel = new JPanel(new BorderLayout(10, 10));
        editorPanel.setBorder(BorderFactory.createTitledBorder("Note Editor"));
        
        // Title input
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel titleLabel = new JLabel("Title:");
        titleField = new JTextField();
        titlePanel.add(titleLabel);
        titlePanel.add(titleField);
        
        // Content input
        JPanel contentPanel = new JPanel(new BorderLayout(5, 5));
        JLabel contentLabel = new JLabel("Content:");
        contentArea = new JTextArea();
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        JScrollPane contentScroll = new JScrollPane(contentArea);
        
        contentPanel.add(contentLabel, BorderLayout.NORTH);
        contentPanel.add(contentScroll, BorderLayout.CENTER);
        
        editorPanel.add(titlePanel, BorderLayout.NORTH);
        editorPanel.add(contentPanel, BorderLayout.CENTER);
        
        splitPane.setLeftComponent(listPanel);
        splitPane.setRightComponent(editorPanel);
        
        add(splitPane, BorderLayout.CENTER);
    }
    
    /**
     * BOTTOM PANEL - Status Bar
     */
    private void createBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        statusLabel = new JLabel("Ready");
        bottomPanel.add(statusLabel, BorderLayout.WEST);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    /* ==================== ACTION LISTENERS ==================== */
    
    /**
     * New Note Button Listener
     */
    private class NewNoteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = JOptionPane.showInputDialog(null, "Enter note title:");

            if (title != null && !title.trim().isEmpty()) {
                try {
                    // Clear the editor fields first
                    titleField.setText("");
                    contentArea.setText("");
                    currentNote = null;

                    // Create new note
                    Note newNote = noteService.createNote(title, "");
                    refreshNotesList();
                    updateNoteCount();

                    // Select and display the new note
                    notesList.setSelectedValue(newNote.getTitle(), true);
                    currentNote = newNote;
                    displayNote(newNote);

                    statusLabel.setText("New note created: " + title);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, 
                        "Error: " + ex.getMessage(), 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * Save Note Button Listener
     */
    private class SaveNoteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (currentNote == null) {
                JOptionPane.showMessageDialog(null, 
                    "Please select a note first!", 
                    "No Note Selected", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String newTitle = titleField.getText().trim();
            String newContent = contentArea.getText().trim();
            
            // Validation
            if (newTitle.isEmpty()) {
                JOptionPane.showMessageDialog(null, 
                    "Title cannot be empty!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update note
            boolean updated = noteService.updateNote(currentNote.getId(), newTitle, newContent);
            
            if (updated) {
                refreshNotesList();
                currentNote = noteService.getNoteById(currentNote.getId());
                statusLabel.setText("✓ Note saved successfully!");
                
                // Re-select
                notesList.setSelectedValue(newTitle, true);
                
                JOptionPane.showMessageDialog(null, 
                    "Note saved successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    /**
     * Delete Note Button Listener
     */
    private class DeleteNoteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (currentNote == null) {
                JOptionPane.showMessageDialog(null, 
                    "Please select a note to delete!", 
                    "No Note Selected", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(null, 
                "Are you sure you want to delete '" + currentNote.getTitle() + "'?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean deleted = noteService.deleteNote(currentNote.getId());
                
                if (deleted) {
                    titleField.setText("");
                    contentArea.setText("");
                    currentNote = null;
                    refreshNotesList();
                    updateNoteCount();
                    statusLabel.setText("Note deleted!");
                    
                    JOptionPane.showMessageDialog(null, 
                        "Note deleted successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }
    
    /**
     * Search Button Listener
     */
    private class SearchListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String searchTerm = searchField.getText().trim();
            List<Note> results = noteService.searchNotes(searchTerm);
            
            notesListModel.clear();
            for (Note note : results) {
                notesListModel.addElement(note.getTitle());
            }
            
            statusLabel.setText("Found " + results.size() + " note(s)");
        }
    }
    
    /**
     * Clear Search Button Listener
     */
    private class ClearSearchListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            searchField.setText("");
            refreshNotesList();
            statusLabel.setText("Search cleared");
        }
    }
    
    /**
     * Clear All Notes Listener
     */
    private class ClearAllListener implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent e) {
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete ALL Notes?\nThis cannot be undone!", "Confirm Clear All", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
            if(confirm == JOptionPane.YES_OPTION)
            {
                noteService.clearAllNotes();
                
                //clear editor
                titleField.setText("");
                contentArea.setText("");
                currentNote = null;
                
                //refresh display
                refreshNotesList();
                updateNoteCount();
                
                statusLabel.setText("All notes cleared!");
                
                JOptionPane.showMessageDialog(null, "All Notes have been deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
    }
    /**
     * Export Notes Listener
     * */
    private class ExportNotesListener implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChosser = new JFileChooser();
            fileChosser.setDialogTitle("Export Notes");
            fileChosser.setSelectedFile(new java.io.File("my_notes_backup.txt"));
            
            int result = fileChosser.showSaveDialog(NotesAppGUI.this);
            
            if(result == JFileChooser.APPROVE_OPTION)
            {
                try{
                    java.io.File file = fileChosser.getSelectedFile();
                    java.io.FileWriter fw = new java.io.FileWriter(file);
                    java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);
                    
                    List<Note> allNotes = noteService.getAllNotes();
                    
                    for(Note note: allNotes)
                    {
                        String line = note.getId() + "|" + note.getTitle() + "|" + note.getContent() + "|" + note.getFormattedCreatedAt() + "|" + note.getFormattedUpdatedAt();
                        bw.write(line);
                        bw.write("\n");
                    }
                    bw.close();
                    statusLabel.setText("Notes exported successfully!");
                    JOptionPane.showMessageDialog(null, "Notes exported to: " + file.getAbsolutePath(), 
                    "Export Success", JOptionPane.INFORMATION_MESSAGE);
                }catch (java.io.IOException ex) {
                    JOptionPane.showMessageDialog(null, 
                    "Error exporting notes: " + ex.getMessage(), 
                    "Export Error", 
                    JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * About Listener - Show app info
     */
     private class AboutListener implements ActionListener
     {

        @Override
        public void actionPerformed(ActionEvent e) {
            String aboutMessage = "NotesCraft v1.0\n\n" + 
                                "A simple notes management application\n" +
                                "Built with Java Swing\n\n" +
                                "Created by: Liyabona Meyeliseli\n" +
                                "TUT Student - Final Year Computer Science\n" +
                                "Personal Project\n\n" +
                                "© 2026 - All Rights Reserved";
            
            JOptionPane.showMessageDialog(null, aboutMessage, "About NotesCraft", JOptionPane.INFORMATION_MESSAGE);
        }
         
     }
    /* ==================== HELPER METHODS ==================== */
    
    /**
     * Load selected note from list
     */
    private void loadSelectedNote() {
        String selectedTitle = notesList.getSelectedValue();
        
        if (selectedTitle != null) {
            List<Note> allNotes = noteService.getAllNotes();
            for (Note note : allNotes) {
                if (note.getTitle().equals(selectedTitle)) {
                    currentNote = note;
                    displayNote(note);
                    break;
                }
            }
        }
    }
    
    /**
     * Display note in editor
     */
    private void displayNote(Note note) {
        titleField.setText(note.getTitle());
        contentArea.setText(note.getContent());
        statusLabel.setText("Viewing: " + note.getTitle() + " (Created: " + note.getFormattedCreatedAt() + ")");
    }
    
    /**
     * Refresh notes list
     */
    private void refreshNotesList() {
        notesListModel.clear();
        List<Note> allNotes = noteService.getAllNotes();
        
        for (Note note : allNotes) {
            notesListModel.addElement(note.getTitle());
        }
    }
    
    /**
     * Update note count
     */
    private void updateNoteCount() {
        countLabel.setText("Total Notes: " + noteService.getNotesCount());
    }
    
    private void createMenuBar()
    {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        
        JMenuItem clearAllItem = new JMenuItem("Clear All Notes");
        JMenuItem exportItem = new JMenuItem("Export Notes");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        clearAllItem.addActionListener(new ClearAllListener());
        exportItem.addActionListener(new ExportNotesListener());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(clearAllItem);
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Help");
        
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(new AboutListener());
        
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }
    
    /* ==================== MAIN ==================== */
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(NotesAppGUI::new);
    }
}