package net.Bouraoui.TP4.TicTacToe;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.Socket;

public class Joueur {
    static TicTacToeGUI game;
    private static OutputStream out;
    public String[][] XO = new String[3][3];
    private String X0;
    private boolean canPlay = false; // Flag to check if the player can start

    public Joueur() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                XO[i][j] = " ";
            }
        }
        Socket socket = null;
        try {
            socket = new Socket("localhost", 80);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            out = socket.getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        InputStream inp = null;
        try {
            inp = socket.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(inp));

        try {
            X0 = reader.readLine();
            System.out.println(X0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(X0);

        new Thread(() -> {
            SwingUtilities.invokeLater(() -> {
                game = new TicTacToeGUI();
                setupButtonListeners();
            });
        }).start();

        new Thread(() -> {
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("Received from server: " + line); // Debugging output

                    if (line.equals("L'autre joueur est connecté, vous pouvez jouer maintenant")) {
                        canPlay = true; // Set the flag to true when the message is received
                        SwingUtilities.invokeLater(() -> game.textArea.setText("It's your turn!"));
                    } else {
                        // Process the game moves
                        processGameMove(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading from server: " + e.getMessage());
            }
        }).start();
    }

    public static void main(String[] args) {
        new Joueur();
    }

    private void setupButtonListeners() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton btn = game.buttons[i][j];
                int finalJ = j;
                int finalI = i;
                btn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        JButton clickedButton = (JButton) e.getSource();
                        if (clickedButton.getText().equals("") && canPlay) { // Check if player can play
                            clickedButton.setText(X0);
                            XO[finalI][finalJ] = X0;
                            game.textAreaWinner.setText(checkWinner(XO));
                            sendMoveToServer(finalI, finalJ);
                            toggleButton(false);
                            game.textArea.setText("Wait, it's the other player's turn!");
                        }
                    }
                });
            }
        }
    }

    private void processGameMove(String line) {
        String[] a = line.split(" ");
        int i = Integer.parseInt(a[0]);
        int j = Integer.parseInt(a[1]);
        SwingUtilities.invokeLater(() -> {
            toggleButton(true);
            if (X0.equals("X")) {
                game.buttons[i][j].setText("O");
                XO[i][j] = "O";
            } else if (X0.equals("O")) {
                game.buttons[i][j].setText("X");
                XO[i][j] = "X";
            }
            game.textAreaWinner.setText(checkWinner(XO));
            String stop = checkWinner(XO);
            String winner = stop.split(" ")[0];
            if (winner.equals("X") || winner.equals("O") || stop.equals("No one wins.")) {
                toggleButton(false);
            }
            game.textArea.setText("It's your turn");
        });
    }

    private static void sendMoveToServer(int i, int j) {
        try {
            out.write((i + " " + j + "\n").getBytes());
            out.flush();
        } catch (IOException e) {
            System.out.println("Error sending move to server: " + e.getMessage());
        }
    }

    private static void toggleButton(boolean state) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                game.buttons[i][j].setEnabled(state);
            }
        }
    }

    public String checkWinner(String[][] board) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != null && board[i][1] != null && board[i][2] != null &&
                    board[i][0].equals(board[i][1]) && board[i][1].equals(board[i][2]) && !board[i][0].equals(" ")) {
                return board[i][0] + " wins!";
            }
            if (board[0][i] != null && board[1][i] != null && board[2][i] != null &&
                    board[0][i].equals(board[1][i]) && board[1][i].equals(board[2][i]) && !board[0][i].equals(" ")) {
                return board[0][i] + " wins!";
            }
        }
        if (board[0][0] != null && board[1][1] != null && board[2][2] != null &&
                board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2]) && !board[0][0].equals(" ")) {
            return board[0][0] + " wins!";
        }
        if (board[0][2] != null && board[1][1] != null && board[2][0] != null &&
                board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0]) && !board[0][2].equals(" ")) {
            return board[0][2] + " wins!";
        }
        boolean isFull = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == null || board[i][j].equals(" ")) {
                    isFull = false;
                    break;
                }
            }
            if (!isFull) {
                break;
            }
        }
        if (isFull) {
            return "No one wins.";
        }
        return "No winner yet.";
    }
}
