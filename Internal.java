// Import necessary packages
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

// The main class for our Notepad application
public class NotepadApp extends JFrame implements ActionListener {

    // Components for the UI
    private JTextArea textArea;
    private JMenuBar menuBar;
    private JMenu fileMenu, editMenu, formatMenu, helpMenu;
    private JMenuItem newItem, openItem, saveItem, exitItem;
    private JMenuItem cutItem, copyItem, pasteItem;
    private JCheckBoxMenuItem wordWrapItem;
    private JMenuItem aboutItem;

    // Constructor to set up the GUI
    public NotepadApp() {
        // --- 1. SETUP THE MAIN WINDOW (JFrame) ---
        setTitle("Simple Notepad");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // --- 2. SETUP THE TEXT AREA ---
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        // --- 3. ENABLE SCROLLING ---
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);

        // --- 4. CREATE THE MENU BAR ---
        menuBar = new JMenuBar();

        // --- 5. CREATE THE MENUS ---
        fileMenu = new JMenu("File");
        editMenu = new JMenu("Edit");
        formatMenu = new JMenu("Format");
        helpMenu = new JMenu("Help");

        // --- 6. CREATE THE MENU ITEMS ---
        // File Menu
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open...");
        saveItem = new JMenuItem("Save As...");
        exitItem = new JMenuItem("Exit");

        // Edit Menu
        cutItem = new JMenuItem("Cut");
        copyItem = new JMenuItem("Copy");
        pasteItem = new JMenuItem("Paste");
        
        // Format Menu
        wordWrapItem = new JCheckBoxMenuItem("Word Wrap");
        
        // Help Menu
        aboutItem = new JMenuItem("About");

        // --- REGISTER ACTION LISTENERS ---
        // This tells the program to call our `actionPerformed` method when an item is clicked
        newItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);
        cutItem.addActionListener(this);
        copyItem.addActionListener(this);
        pasteItem.addActionListener(this);
        wordWrapItem.addActionListener(this);
        aboutItem.addActionListener(this);

        // --- 7. ASSEMBLE THE MENUS ---
        // Add items to the File menu
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator(); // Adds a dividing line
        fileMenu.add(exitItem);

        // Add items to the Edit menu
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        // Add items to the Format menu
        formatMenu.add(wordWrapItem);

        // Add items to the Help menu
        helpMenu.add(aboutItem);

        // Add the menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);

        // --- 8. FINALIZE THE UI ---
        setJMenuBar(menuBar);
        setVisible(true);
    }

    // This method handles all the click events from the menu items
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "New":
                textArea.setText("");
                break;

            case "Open...":
                JFileChooser openChooser = new JFileChooser();
                int openOption = openChooser.showOpenDialog(this);
                if (openOption == JFileChooser.APPROVE_OPTION) {
                    try (BufferedReader reader = new BufferedReader(new FileReader(openChooser.getSelectedFile()))) {
                        textArea.read(reader, null);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "Could not open file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                break;

            case "Save As...":
                JFileChooser saveChooser = new JFileChooser();
                int saveOption = saveChooser.showSaveDialog(this);
                if (saveOption == JFileChooser.APPROVE_OPTION) {
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter(saveChooser.getSelectedFile()))) {
                        textArea.write(writer);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "Could not save file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                break;

            case "Exit":
                System.exit(0);
                break;

            case "Cut":
                textArea.cut();
                break;

            case "Copy":
                textArea.copy();
                break;

'```
            case "Paste":
                textArea.paste();
                break;

            case "About":
                JOptionPane.showMessageDialog(this, "Simple Notepad v1.0\nCreated with Java Swing", "About", JOptionPane.INFORMATION_MESSAGE);
                break;
        }
        
        // Special handling for the checkbox item
        if (e.getSource() == wordWrapItem) {
            if (wordWrapItem.isSelected()) {
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
            } else {
                textArea.setLineWrap(false);
                textArea.setWrapStyleWord(false);
            }
        }
    }

    // The main method that starts the application
    public static void main(String[] args) {
        // Run the GUI code on the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> new NotepadApp());
    }
}
