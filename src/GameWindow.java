import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GameWindow extends JFrame {
    
    private final Game game;
    
    private final JPanel dealerCards;
    private final JPanel playerCards;

    private final JLabel dealerTotal;
    private final JLabel playerTotal;
    private final JLabel statusLabel;

    private final JButton hitButton;
    private final JButton standButton;
    private final JButton newRoundButton;

    private final int CARD_WIDTH = 100;
    private final int CARD_HEIGHT = 150;

    public GameWindow() {
        game = new Game();

        //Test players
        game.addPlayer(new Player("1", "Player 1"));
        game.addPlayer(new Player("2", "Player 2"));

        dealerCards = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        playerCards = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        dealerTotal = new JLabel("Dealer");
        playerTotal = new JLabel("Player");
        statusLabel = new JLabel("Welcome to Blackjack21!", SwingConstants.CENTER);

        hitButton = new JButton("HIT");
        standButton = new JButton("STAND");
        newRoundButton = new JButton("NEW ROUND");

        setupWindow();
        setupInterface();

        game.startRound();
        updateInterface();
    }

    private void setupWindow() {
        setTitle("Blackjack21");
        setSize(1100, 750);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void setupInterface() {
         JPanel table = new JPanel(new BorderLayout(10, 20));
        table.setBackground(new Color(20, 85, 55));
        table.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Dealer area
        JPanel dealerPanel = new JPanel(new BorderLayout(5, 10));
        dealerPanel.setOpaque(false);

        dealerTotal.setForeground(Color.WHITE);
        dealerTotal.setFont(new Font("Arial", Font.BOLD, 22));

        dealerPanel.add(dealerTotal, BorderLayout.NORTH);
        dealerPanel.add(dealerCards, BorderLayout.CENTER);

        dealerCards.setOpaque(false);

        // Center status
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(statusLabel, BorderLayout.CENTER);

        // Player area
        JPanel playerPanel = new JPanel(new BorderLayout(5, 10));
        playerPanel.setOpaque(false);

        playerTotal.setForeground(Color.WHITE);
        playerTotal.setFont(new Font("Arial", Font.BOLD, 22));

        playerCards.setOpaque(false);

        playerPanel.add(playerTotal, BorderLayout.NORTH);
        playerPanel.add(playerCards, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        hitButton.setPreferredSize(new Dimension(130, 45));
        standButton.setPreferredSize(new Dimension(130, 45));
        newRoundButton.setPreferredSize(new Dimension(150, 45));

        buttonPanel.add(hitButton);
        buttonPanel.add(standButton);
        buttonPanel.add(newRoundButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        bottomPanel.add(playerPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        table.add(dealerPanel, BorderLayout.NORTH);
        table.add(centerPanel, BorderLayout.CENTER);
        table.add(bottomPanel, BorderLayout.SOUTH);

        add(table);

        // Button actions
        hitButton.addActionListener(e -> {
            try {
                game.hit();
                updateInterface();
            } catch (IllegalStateException ex) {
                statusLabel.setText(ex.getMessage());
            }
        });

        standButton.addActionListener(e -> {
            try {
                game.stand();
                updateInterface();
            } catch (IllegalStateException ex) {
                statusLabel.setText(ex.getMessage());
            }
        });

        newRoundButton.addActionListener(e -> {
            game.startRound();
            updateInterface();
        });
    }

    private void updateInterface() {
        updateDealer();
        updatePlayer();
        updateStatus();
        updateButtons();

        revalidate();
        repaint();
    }

    private void updateDealer() {
        dealerCards.removeAll();

        List<Card> cards = game.getDealerHand().getCards();

        for (int i = 0; i < cards.size(); i++) {
            // Hide the dealer's second card during player turns
            if (i == 1 && game.getState() == Game.State.Player_Turns) {
                dealerCards.add(new JLabel(
                    CardImageLoader.loadBack(CARD_WIDTH, CARD_HEIGHT)
                ));
            } else {
                dealerCards.add(new JLabel(
                    CardImageLoader.load(cards.get(i), CARD_WIDTH, CARD_HEIGHT)
                ));
            }
        }

        if (game.getState() == Game.State.Player_Turns) {
            dealerTotal.setText("Dealer: ?");
        } else {
            dealerTotal.setText(
                "Dealer: " + game.getDealerHand().getValue()
            );
        }
    }

    private void updatePlayer() {
        playerCards.removeAll();

        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == null) {
            playerTotal.setText("Players");
            return;
        }

        playerTotal.setText(
            currentPlayer.getName() + ": "
            + currentPlayer.getHand().getValue()
        );

        for (Card card : currentPlayer.getHand().getCards()) {
            playerCards.add(new JLabel(
                CardImageLoader.load(card, CARD_WIDTH, CARD_HEIGHT)
            ));
        }
    }

    private void updateStatus() {
        if (game.getState() == Game.State.Round_Over) {
            statusLabel.setText("<html><center>"
                + String.join("<br>", game.getResults())
                + "</center></html>");
        } else {
            Player currentPlayer = game.getCurrentPlayer();

            if (currentPlayer != null) {
                statusLabel.setText(
                    currentPlayer.getName() + "'s turn"
                );
            } else {
                statusLabel.setText("Round finished");
            }
        }
    }

    private void updateButtons() {
        boolean playerTurn = game.getState() == Game.State.Player_Turns;

        hitButton.setEnabled(playerTurn);
        standButton.setEnabled(playerTurn);
        newRoundButton.setEnabled(
            game.getState() == Game.State.Round_Over
        );
    }
}

