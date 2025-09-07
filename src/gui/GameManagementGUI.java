package gui;
/**  
* Cody Schnetzler - cschnetzler  
* CIS171 <13493-11777>
* ${12/11/24}  
*/  

import game.FootballGameManager;
import players.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameManagementGUI {
    private JFrame frame;
    private FootballGameManager gameManager;
    private JTextArea gameReportArea;
    private JTextField team1NameField;
    private JTextField team2NameField;
    private JTextField teamNameField;
    private JTextField playerNameField;
    private JComboBox<String> playerTypeComboBox; 
    private JButton addPlayerButton;
    private JButton simulateGameButton;
    
    public GameManagementGUI() {
        frame = new JFrame("Football Game Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Team 1 Name:"));
        team1NameField = new JTextField();
       inputPanel.add(team1NameField);

        inputPanel.add(new JLabel("Team 2 Name:"));
      team2NameField = new JTextField();
        inputPanel.add(team2NameField);

        inputPanel.add(new JLabel("Team Name:"));
        teamNameField = new JTextField();
        inputPanel.add(teamNameField);

        inputPanel.add(new JLabel("Player Name:"));
       playerNameField = new JTextField();
        inputPanel.add(playerNameField);

        inputPanel.add(new JLabel("Player Type:"));
               
        playerTypeComboBox = new JComboBox<>(new String[] {"Quarterback", "Running Back", "Wide Receiver", "Defender"});
        inputPanel.add(playerTypeComboBox);

        addPlayerButton = new JButton("Add Player");
        inputPanel.add(addPlayerButton);

        simulateGameButton = new JButton("Simulate Game");
        inputPanel.add(simulateGameButton);
       
        gameReportArea = new JTextArea();
        gameReportArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(gameReportArea);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        addPlayerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String team1Name = team1NameField.getText().trim();
                String team2Name = team2NameField.getText().trim();

                if (team1Name.isEmpty() || team2Name.isEmpty()) {
                    gameReportArea.append("Both team names must be provided.\n");
                    return;
                }
                if (gameManager == null) {
                    gameManager = new FootballGameManager(team1Name, team2Name);
                    gameReportArea.append("Teams set to: " + team1Name + " vs " + team2Name + "\n");
                }
                String teamName = teamNameField.getText().trim();
                String playerName = playerNameField.getText().trim();
                String playerType = (String) playerTypeComboBox.getSelectedItem();
                int skillLevel = 5;  // default skill level

                Player player = null;
                switch (playerType) {
                    case "Quarterback":
                        player = new Quarterback(playerName, skillLevel);
                        break;
                    case "Running Back":
                        player = new RunningBack(playerName, skillLevel);
                        break;
                    case "Wide Receiver":
                        player = new WideReceiver(playerName, skillLevel);
                        break;
                    case "Defender": // Add Defender player type
                        player = new Defender(playerName, skillLevel);
                        break;
                }
                if (player != null) {
                    boolean success = gameManager.addPlayerToTeam(teamName, player);
                    if (success) {
                        gameReportArea.append(playerName + " added to " + teamName + ".\n");
                    } else {
                        gameReportArea.append("Failed to add player to team.\n");
                    }
                }
            }
        });       
        simulateGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gameManager == null) {
                    gameReportArea.append("Please set up the teams first.\n");
                    return;
                }

                String gameReport = gameManager.simulateGame();
                gameReportArea.setText(gameReport);
            }
        });
        frame.setVisible(true);
    }
    // Main method to start the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GameManagementGUI();
            }
        });
    }
}

