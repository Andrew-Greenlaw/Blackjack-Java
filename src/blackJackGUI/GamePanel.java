package blackJackGUI;

import javax.swing.JPanel;
import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.SwingConstants;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.border.EmptyBorder;

import blackJack.Card;
import blackJack.CardStyle;
import blackJack.Game;

import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.Image;

public class GamePanel extends JPanel
{
	private static final long serialVersionUID = 1L;
	
	private final Game game;
	
	private BlackjackGui gui;
	
	private JLabel currBetLbl;
	private JLabel betMultLbl;
	private JLabel roundRsltLbl;

	private JTextField betTxtField;
	private JButton chngBetBtn;
	private JButton dealBtn;
	private JButton hitBtn;
	private JButton standBtn;

	private JLabel balanceLbl;

	private JLabel dealerLabel;

	private JPanel dealerHandPanel;
	private JPanel playerHandPanel;

	private JButton storeBtn;

	private JLabel playerLabel;
	
	private int selectedBet = 25;
	
	/**
	 * Create the panel.
	 */
	public GamePanel(BlackjackGui gui)
	{
		this.game = gui.getGame();
		this.gui = gui;
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		// > Header (NORTH)
		JPanel headerPanel = createHeaderPanel();
		add(headerPanel, BorderLayout.NORTH);
		
		// > Table (CENTER)
		JPanel tablePanel = createTablePanel();
		add(tablePanel, BorderLayout.CENTER);
		
		// > Controls (SOUTH)
		JPanel controlsPanel = createControlsPanel();
		add(controlsPanel, BorderLayout.SOUTH);
		
		updateBalance();
		updateControls();
		updateHandValues();
		updateRoundResult();
	}
	
	public void refresh()
	{
		updateHands();
		updateBalance();
		updateControls();
		updateHandValues();
		updateRoundResult();
	}

	private void updateHands()
	{
		CardStyle style = game.getPlayer().getActiveStyle();
		List<Card> dCards = game.getDealer().getHand().getCards();
		List<Card> plCards = game.getPlayer().getHand().getCards();
		
		renderHand(dealerHandPanel, dCards, style, game.isRoundActive());
		renderHand(playerHandPanel, plCards, style, false);
	}
	
	private void renderHand(JPanel panel, List<Card> cards, CardStyle style, boolean hideSecondCard)
	{
		panel.removeAll();
		
		for (int i = 0; i < cards.size(); i++)
		{
			if (hideSecondCard && i == 1)
				panel.add(createCardLabel(style.getBackImagePath()));
			else
				panel.add(createCardLabel(style.getImagePath(cards.get(i))));
		}
		
		panel.revalidate();
		panel.repaint();
	}
	
	private JLabel createCardLabel(String imagePath)
	{
		ImageIcon cardIcon = new ImageIcon(getClass().getResource(imagePath));
		Image scaledImg = cardIcon.getImage().getScaledInstance(-1, 180, Image.SCALE_SMOOTH);
		JLabel cardLbl = new JLabel(new ImageIcon(scaledImg));
		return cardLbl;
	}
	
	private void updateHandValues()
	{
		boolean playerEmpty = game.getPlayer().getHand().getCards().isEmpty();
		boolean dealerEmpty = game.getDealer().getHand().getCards().isEmpty();
		
		if (playerEmpty)
		{
			playerLabel.setText(game.getPlayer().getName());
		}
		else
		{
			playerLabel.setText(game.getPlayer().getName() + " - " + game.getPlayer().handValue());
		}
		
		if (dealerEmpty)
		{
			dealerLabel.setText("Dealer");
		}
		else if (game.isRoundActive())
		{
			Card visibleCard = game.getDealer().getHand().getCards().get(0);
			dealerLabel.setText("Dealer - " + visibleCard.getValue());
		}
		else
		{
			dealerLabel.setText("Dealer - " + game.getDealer().handValue());
		}
	}
	
	private void updateBalance()
	{
		int balance = game.getPlayer().getWallet().getBalance();
		balanceLbl.setText("Balance: $" + balance);
	}
	
	private void updateControls()
	{
		boolean active = game.isRoundActive();
		
		dealBtn.setEnabled(!active);
		hitBtn.setEnabled(active);
		standBtn.setEnabled(active);
		chngBetBtn.setEnabled(!active);
		betTxtField.setEnabled(!active);
		storeBtn.setEnabled(!active);
	}
	
	private void updateRoundResult()
	{
		roundRsltLbl.setText(game.getRoundResult());
	}
	
	private JPanel createControlsPanel()
	{
		JPanel controlsPanel = new JPanel();
		controlsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
		controlsPanel.setPreferredSize(new Dimension(0, 70));
		controlsPanel.setBackground(Color.DARK_GRAY);
		
		// >> Bet input panel
		JPanel betInputPanel = new JPanel();
		betInputPanel.setOpaque(false);
		controlsPanel.add(betInputPanel);
		
		JLabel usdSignLbl = new JLabel("$");
		usdSignLbl.setForeground(Color.WHITE);
		usdSignLbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
		betInputPanel.add(usdSignLbl);
		
		betTxtField = new JTextField();
		betTxtField.setFont(new Font("Tahoma", Font.PLAIN, 14));
		betTxtField.setText("25");
		betTxtField.setPreferredSize(new Dimension(0, 28));
		betTxtField.setColumns(10);
		betInputPanel.add(betTxtField);
		
		chngBetBtn = new JButton("Change Bet");
		chngBetBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
					int bet = Integer.parseInt(betTxtField.getText().trim());
					
					if (bet > 0 && (game.getPlayer().getWallet().canAfford(bet)))
					{
						selectedBet = bet;
						currBetLbl.setText("Current Bet: $" + selectedBet);
					}
					else
					{
						JOptionPane.showMessageDialog(GamePanel.this, "Bet must be positive and within your balance.");
					}
				}
				catch (NumberFormatException ex)
				{
					JOptionPane.showMessageDialog(GamePanel.this, "Please enter a valid whole number.");
				}
			}
		});
		chngBetBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		chngBetBtn.setPreferredSize(new Dimension(130, 40));
		betInputPanel.add(chngBetBtn);
		
		
		dealBtn = new JButton("Deal");
		dealBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!game.playRound(selectedBet))
				{
					JOptionPane.showMessageDialog(GamePanel.this, "Insufficient balance. Please select a lower bet.");
					return;
				}
				updateHands();
				updateBalance();
				updateControls();
				updateHandValues();
				updateRoundResult();
			}
		});
		dealBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		dealBtn.setPreferredSize(new Dimension(100, 40));
		controlsPanel.add(dealBtn);
		
		hitBtn = new JButton("Hit");
		hitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.playerHit();
				updateHands();
				updateBalance();
				updateControls();
				updateHandValues();
				updateRoundResult();
			}
		});
		hitBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		hitBtn.setPreferredSize(new Dimension(100, 40));
		controlsPanel.add(hitBtn);
		
		standBtn = new JButton("Stand");
		standBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.playerStand();
				updateHands();
				updateBalance();
				updateControls();
				updateHandValues();
				updateRoundResult();
			}
		});
		standBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		standBtn.setPreferredSize(new Dimension(100, 40));
		controlsPanel.add(standBtn);
		
		return controlsPanel;
	}

	/**
	 * Creates and returns the main playing table containing 
	 * the dealer, status, and player panels.
	 */
	private JPanel createTablePanel()
	{
		JPanel tablePanel = new JPanel();
		tablePanel.setBackground(Color.GRAY);
		tablePanel.setLayout(new GridBagLayout());
		
		// >> Dealer panel (TOP)
		JPanel dealerPanel = createDealerPanel();
		GridBagConstraints gbc_dealerPanel = new GridBagConstraints();
		gbc_dealerPanel.gridx = 0;
		gbc_dealerPanel.gridy = 0;
		gbc_dealerPanel.weightx = 1.0;
		gbc_dealerPanel.weighty = 1.0;
		gbc_dealerPanel.fill = GridBagConstraints.BOTH;
		tablePanel.add(dealerPanel, gbc_dealerPanel);
		
		// >> Status panel (MIDDLE)
		JPanel statusPanel = createStatusPanel();
		GridBagConstraints gbc_statusPanel = new GridBagConstraints();
		gbc_statusPanel.gridx = 0;
		gbc_statusPanel.gridy = 1;
		gbc_statusPanel.weightx = 1.0;
		gbc_statusPanel.weighty = 0.0;
		gbc_statusPanel.fill = GridBagConstraints.BOTH;
		tablePanel.add(statusPanel, gbc_statusPanel);
		
		// >> Player panel (BOTTOM)
		JPanel playerPanel = createPlayerPanel();
		GridBagConstraints gbc_playerPanel = new GridBagConstraints();
		gbc_playerPanel.gridx = 0;
		gbc_playerPanel.gridy = 2;
		gbc_playerPanel.weightx = 1.0;
		gbc_playerPanel.weighty = 1.0;
		gbc_playerPanel.fill = GridBagConstraints.BOTH;
		tablePanel.add(playerPanel, gbc_playerPanel);
		
		return tablePanel;
	}
	
	private JPanel createDealerPanel()
	{
		JPanel dealerPanel = new JPanel();
		dealerPanel.setBackground(new Color(124, 252, 0));
		dealerPanel.setLayout(new BorderLayout(0, 0));
		
		// >>> Dealer label (NORTH)
		dealerLabel = new JLabel("Dealer: Fred", SwingConstants.CENTER);
		dealerLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
		dealerPanel.add(dealerLabel, BorderLayout.NORTH);
		
		// >>> Dealer hand panel (CENTER)
		dealerHandPanel = new JPanel();
		dealerHandPanel.setBackground(new Color(0, 180, 0));
		dealerHandPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 12));

		dealerPanel.add(dealerHandPanel, BorderLayout.CENTER);
		
		return dealerPanel;
	}
	
	private JPanel createStatusPanel()
	{
		JPanel statusPanel = new JPanel();
		statusPanel.setLayout(new GridLayout(2, 1));
		statusPanel.setPreferredSize(new Dimension(0, 60));
		statusPanel.setBackground(new Color(0, 100, 0));
		
		// >>> Bet display panel (TOP)
		JPanel betDisplayPanel = new JPanel();
		betDisplayPanel.setOpaque(false);
		statusPanel.add(betDisplayPanel);
		
		// >>>> Current bet label (LEFT)
		currBetLbl = new JLabel("Current Bet: $25");
		currBetLbl.setForeground(Color.WHITE);
		currBetLbl.setFont(new Font("Tahoma", Font.BOLD, 19));
		betDisplayPanel.add(currBetLbl);
		
		// >>>> Bet multiplier label (RIGHT)
		betMultLbl = new JLabel(" x2");
		betMultLbl.setFont(new Font("Tahoma", Font.BOLD, 16));
		betMultLbl.setForeground(Color.YELLOW);
		//Use in logic for when a multiplier card is pulled: betMultLbl.setVisible(true);
		betDisplayPanel.add(betMultLbl);
		
		// >>> Match result label (BOTTOM)
		roundRsltLbl = new JLabel();
		roundRsltLbl.setForeground(Color.WHITE);
		roundRsltLbl.setFont(new Font("Tahoma", Font.BOLD, 16));
		roundRsltLbl.setHorizontalAlignment(SwingConstants.CENTER);
		statusPanel.add(roundRsltLbl);
		
		return statusPanel;
	}
	
	private JPanel createPlayerPanel()
	{
		JPanel playerPanel = new JPanel();
		playerPanel.setBackground(new Color(124, 252, 0));
		playerPanel.setLayout(new BorderLayout(0, 0));
		
		playerLabel = new JLabel("Player - 18", SwingConstants.CENTER);
		playerLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
		playerPanel.add(playerLabel, BorderLayout.SOUTH);
		
		// >>> Player hand panel (CENTER)
		playerHandPanel = new JPanel();
		playerHandPanel.setBackground(new Color(0, 180, 0));
		playerHandPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 12));
		
		playerPanel.add(playerHandPanel, BorderLayout.CENTER);
		
		return playerPanel;
	}
	
	private JPanel createHeaderPanel()
	{
		JPanel headerPanel = new JPanel();
		headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
		headerPanel.setPreferredSize(new Dimension(0, 60));
		headerPanel.setBackground(Color.DARK_GRAY);
		headerPanel.setLayout(new BorderLayout(0, 0));
		
		storeBtn = new JButton("STORE");
		storeBtn.setFont(new Font("Tahoma", Font.BOLD, 14));
		storeBtn.setHorizontalAlignment(SwingConstants.RIGHT);
		storeBtn.setBackground(new Color(255, 255, 255));
		storeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gui.showScreen("STORE");
			}
		});
		headerPanel.add(storeBtn, BorderLayout.EAST);
		
		balanceLbl = new JLabel("Balance: $0");
		balanceLbl.setFont(new Font("Tahoma", Font.BOLD, 16));
		balanceLbl.setForeground(Color.WHITE);
		headerPanel.add(balanceLbl, BorderLayout.WEST);
		return headerPanel;
	}
}
