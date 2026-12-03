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
import javax.swing.SwingConstants;

public class StorePanel extends JPanel
{
	private static final long serialVersionUID = 1L;
	
	private BlackjackGui gui;
	/**
	 * Create the panel.
	 */
	public StorePanel(BlackjackGui gui)
	{
		this.gui = gui;
		setLayout(new BorderLayout(0, 0));
		
		JPanel headerPanel = createHeaderPanel();
		add(headerPanel, BorderLayout.NORTH);
		setBackground(new Color(255, 255, 255));
		
		JButton backBtn = new JButton("BACK");
		backBtn.setBackground(Color.WHITE);
		backBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gui.showScreen("GAME");
			}
		});
		headerPanel.add(backBtn, BorderLayout.EAST);
		
		JPanel itemsPanel = new JPanel();
		itemsPanel.setLayout(new GridLayout(2, 3, 0, 0));
		add(itemsPanel, BorderLayout.CENTER);
		
		JPanel whiteDeckPanel = new JPanel();
		itemsPanel.add(whiteDeckPanel);
		
		JPanel blackDeckPanel = new JPanel();
		itemsPanel.add(blackDeckPanel);
		
		JPanel greenTablePanel = new JPanel();
		itemsPanel.add(greenTablePanel);
		
		JPanel redTablePanel = new JPanel();
		itemsPanel.add(redTablePanel);
		
		JPanel dealerNamePanel = new JPanel();
		itemsPanel.add(dealerNamePanel);
		
		JPanel multiplierCardPanel = new JPanel();
		itemsPanel.add(multiplierCardPanel);
		
	}
	private JPanel createHeaderPanel()
	{
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(Color.DARK_GRAY);
		headerPanel.setLayout(new BorderLayout(0, 0));
		headerPanel.setPreferredSize(new Dimension(0, 60));
		
		JLabel balanceLbl = new JLabel("Balance");
		balanceLbl.setForeground(Color.WHITE);
		headerPanel.add(balanceLbl, BorderLayout.WEST);
		
		JLabel titleLbl = new JLabel("STORE");
		titleLbl.setForeground(Color.WHITE);
		titleLbl.setHorizontalAlignment(SwingConstants.CENTER);
		headerPanel.add(titleLbl, BorderLayout.CENTER);
		
		return headerPanel;
	}

}
