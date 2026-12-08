package blackJackGUI;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import blackJack.CardStyle;
import blackJack.Game;
import blackJack.Player;
import blackJack.StoreItem;

import javax.swing.Box;
import javax.swing.BoxLayout;
import java.awt.Component;
import java.awt.Font;

public class StorePanel extends JPanel
{
	private static final long serialVersionUID = 1L;
	
	private static Game game;
	private final CardStyle whiteDeck = new CardStyle("White Deck", 0, "white");
	private final CardStyle blackDeck = new CardStyle("Black Deck", 150, "black");
	
	private BlackjackGui gui;

	private JLabel balanceLbl;

	private JButton blkDeckPurchaseBtn;

	private JButton whtDeckPurchaseBtn;
	/**
	 * Create the panel.
	 */
	public StorePanel(BlackjackGui gui)
	{
		this.game = gui.getGame();
		this.gui = gui;
		setLayout(new BorderLayout(0, 0));
		
		JPanel headerPanel = createHeaderPanel();
		add(headerPanel, BorderLayout.NORTH);
		
		JPanel itemsPanel = createItemsPanel();
		add(itemsPanel, BorderLayout.CENTER);
		
		refresh();
	}
	
	private void updateButtons()
	{
		Player player = game.getPlayer();
		
		updateItemButton(blackDeck, blkDeckPurchaseBtn, player.getActiveStyle().getFolder().equals(blackDeck.getFolder()));
		updateItemButton(whiteDeck, whtDeckPurchaseBtn, player.getActiveStyle().getFolder().equals(whiteDeck.getFolder()));
	}
	
	private void updateItemButton(StoreItem item, JButton btn, boolean equipped)
	{
		if (equipped)
		{
			btn.setText("Equipped");
			btn.setEnabled(false);
			
			btn.setForeground(Color.BLACK);
		}
		else if (game.getPlayer().ownsItem(item) || item.getPrice() == 0)
		{
			btn.setText("Equip");
			btn.setEnabled(true);
			btn.setForeground(Color.BLACK);
		}
		else
		{
			btn.setText("Purchase");
			btn.setEnabled(true);
		}
	}
	
	public void refresh()
	{
		updateBalance();
		updateButtons();
	}
	
	private void updateBalance()
	{
		int balance = game.getPlayer().getWallet().getBalance();
		balanceLbl.setText("Balance: $" + balance);
	}
	
	private JPanel createItemsPanel()
	{
		JPanel itemsPanel = new JPanel();
		itemsPanel.setLayout(new GridLayout(2, 3, 15, 15));
		itemsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		JPanel whiteDeckPanel = createWhtDeckItemPnl();
		itemsPanel.add(whiteDeckPanel);

		JPanel blackDeckPanel = createBlkDeckItemPnl();
		itemsPanel.add(blackDeckPanel);
		
		JPanel grnTableItemPnl = createGrnTableItemPnl();
		itemsPanel.add(grnTableItemPnl);
		
		JPanel redTableItemPnl = createRedTableItemPnl();
		itemsPanel.add(redTableItemPnl);
		
		JPanel dealerNameItemPnl = createDealerNameItemPnl();
		itemsPanel.add(dealerNameItemPnl);
		
		JPanel multiplierCardItemPnl = createMultiplierCardItemPnl();
		itemsPanel.add(multiplierCardItemPnl);
		
		return itemsPanel;
	}

	private JPanel createMultiplierCardItemPnl()
	{
		JPanel multiplierCardItemPnl = new JPanel();
		multiplierCardItemPnl.setBackground(Color.GRAY);
		multiplierCardItemPnl.setLayout(new BoxLayout(multiplierCardItemPnl, BoxLayout.Y_AXIS));
		multiplierCardItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		JLabel nameLbl = new JLabel("Multiplier Card");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		multiplierCardItemPnl.add(nameLbl);
		multiplierCardItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		multiplierCardItemPnl.add(imgLbl);
		multiplierCardItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("$300");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		multiplierCardItemPnl.add(priceLbl);
		multiplierCardItemPnl.add(Box.createVerticalStrut(10));
		
		JButton purchaseBtn = new JButton("Purchase");
		purchaseBtn.setBackground(Color.LIGHT_GRAY);
		purchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		purchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		multiplierCardItemPnl.add(purchaseBtn);
		purchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return multiplierCardItemPnl;
	}

	private JPanel createDealerNameItemPnl()
	{
		JPanel dealerNameItemPnl = new JPanel();
		dealerNameItemPnl.setBackground(Color.GRAY);
		dealerNameItemPnl.setLayout(new BoxLayout(dealerNameItemPnl, BoxLayout.Y_AXIS));
		dealerNameItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));

		
		JLabel nameLbl = new JLabel("Custom Dealer Name");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		dealerNameItemPnl.add(nameLbl);
		dealerNameItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		dealerNameItemPnl.add(imgLbl);
		dealerNameItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("$100");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		dealerNameItemPnl.add(priceLbl);
		dealerNameItemPnl.add(Box.createVerticalStrut(10));
		
		JButton purchaseBtn = new JButton("Purchase");
		purchaseBtn.setBackground(Color.LIGHT_GRAY);
		purchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		purchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		dealerNameItemPnl.add(purchaseBtn);
		purchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return dealerNameItemPnl;
	}

	private JPanel createRedTableItemPnl()
	{
		JPanel redTableItemPnl = new JPanel();
		redTableItemPnl.setBackground(Color.GRAY);
		redTableItemPnl.setLayout(new BoxLayout(redTableItemPnl, BoxLayout.Y_AXIS));
		redTableItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		JLabel nameLbl = new JLabel("Red Table");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		redTableItemPnl.add(nameLbl);
		redTableItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		redTableItemPnl.add(imgLbl);
		redTableItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("$200");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		redTableItemPnl.add(priceLbl);
		redTableItemPnl.add(Box.createVerticalStrut(10));
		
		JButton purchaseBtn = new JButton("Purchase");
		purchaseBtn.setBackground(Color.LIGHT_GRAY);
		purchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		purchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		redTableItemPnl.add(purchaseBtn);
		purchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return redTableItemPnl;
	}

	private JPanel createGrnTableItemPnl()
	{
		JPanel grnTableItemPnl = new JPanel();
		grnTableItemPnl.setBackground(Color.GRAY);
		grnTableItemPnl.setLayout(new BoxLayout(grnTableItemPnl, BoxLayout.Y_AXIS));
		grnTableItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));
		
		JLabel nameLbl = new JLabel("Green Table");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		grnTableItemPnl.add(nameLbl);
		grnTableItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		grnTableItemPnl.add(imgLbl);
		grnTableItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("Default");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		grnTableItemPnl.add(priceLbl);
		grnTableItemPnl.add(Box.createVerticalStrut(10));
		
		JButton purchaseBtn = new JButton("Equipped");
		//purchaseBtn.setBackground(new Color(60, 179, 113));
		purchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		purchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		grnTableItemPnl.add(purchaseBtn);
		purchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return grnTableItemPnl;
	}

	private JPanel createBlkDeckItemPnl()
	{
		JPanel blkDeckItemPnl = new JPanel();
		blkDeckItemPnl.setBackground(Color.GRAY);
		blkDeckItemPnl.setLayout(new BoxLayout(blkDeckItemPnl, BoxLayout.Y_AXIS));
		blkDeckItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));

		JLabel nameLbl = new JLabel("Black Deck");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		blkDeckItemPnl.add(nameLbl);
		blkDeckItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		blkDeckItemPnl.add(imgLbl);
		blkDeckItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("$150");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		blkDeckItemPnl.add(priceLbl);
		blkDeckItemPnl.add(Box.createVerticalStrut(10));
		
		blkDeckPurchaseBtn = new JButton("Purchase");
		blkDeckPurchaseBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (game.getPlayer().buy(blackDeck))
				{
					blackDeck.apply(game.getPlayer(), game);
					refresh();
				}
				else
				{
					JOptionPane.showMessageDialog(StorePanel.this, "Insufficient balance.");
				}
			}
		});
		blkDeckPurchaseBtn.setBackground(Color.LIGHT_GRAY);
		blkDeckPurchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		blkDeckPurchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		blkDeckItemPnl.add(blkDeckPurchaseBtn);
		blkDeckPurchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return blkDeckItemPnl;
	}

	private JPanel createWhtDeckItemPnl()
	{
		JPanel whtDeckItemPnl = new JPanel();
		whtDeckItemPnl.setBackground(Color.GRAY);
		whtDeckItemPnl.setLayout(new BoxLayout(whtDeckItemPnl, BoxLayout.Y_AXIS));
		whtDeckItemPnl.setBorder(new EmptyBorder(20, 20, 20, 20));

		JLabel nameLbl = new JLabel("White Deck");
		nameLbl.setFont(new Font("Tahoma", Font.BOLD, 20));
		nameLbl.setHorizontalAlignment(SwingConstants.CENTER);
		nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		whtDeckItemPnl.add(nameLbl);
		whtDeckItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel imgLbl = new JLabel("\"Preview Image\"");
		imgLbl.setHorizontalAlignment(SwingConstants.CENTER);
		imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		whtDeckItemPnl.add(imgLbl);
		whtDeckItemPnl.add(Box.createVerticalStrut(10));
		
		JLabel priceLbl = new JLabel("Default");
		priceLbl.setFont(new Font("Tahoma", Font.BOLD, 18));
		priceLbl.setHorizontalAlignment(SwingConstants.CENTER);
		priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
		whtDeckItemPnl.add(priceLbl);
		whtDeckItemPnl.add(Box.createVerticalStrut(10));
		
		whtDeckPurchaseBtn = new JButton("Equipped");
		whtDeckPurchaseBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refresh();
			}
		});
		//whtDeckPurchaseBtn.setBackground(new Color(60, 179, 113));
		whtDeckPurchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 16));
		whtDeckPurchaseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
		whtDeckItemPnl.add(whtDeckPurchaseBtn);
		whtDeckPurchaseBtn.setMaximumSize(
			    new Dimension(Integer.MAX_VALUE, 40)
			);
		return whtDeckItemPnl;
	}
	
	private JPanel createHeaderPanel()
	{
		JPanel headerPanel = new JPanel();
		headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
		headerPanel.setBackground(Color.DARK_GRAY);
		headerPanel.setLayout(new BorderLayout(0, 0));
		headerPanel.setPreferredSize(new Dimension(0, 60));
		
		balanceLbl = new JLabel("Balance: $0");
		balanceLbl.setFont(new Font("Tahoma", Font.BOLD, 16));
		balanceLbl.setForeground(Color.WHITE);
		headerPanel.add(balanceLbl, BorderLayout.WEST);
		
		JLabel titleLbl = new JLabel("STORE");
		titleLbl.setFont(new Font("Tahoma", Font.BOLD, 26));
		titleLbl.setForeground(Color.WHITE);
		titleLbl.setHorizontalAlignment(SwingConstants.CENTER);
		headerPanel.add(titleLbl, BorderLayout.CENTER);
		
		JButton backBtn = new JButton("BACK");
		backBtn.setFont(new Font("Tahoma", Font.BOLD, 14));
		backBtn.setBackground(Color.WHITE);
		backBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gui.showScreen("GAME");
			}
		});
		headerPanel.add(backBtn, BorderLayout.EAST);
		
		return headerPanel;
	}

}
