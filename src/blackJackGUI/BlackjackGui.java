package blackJackGUI;

import java.awt.CardLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import blackJack.Game;
import blackJack.Player;

public class BlackjackGui extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout cardLayout;
	private GamePanel gamePanel;
	private StorePanel storePanel;
	private Game game;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					BlackjackGui frame = new BlackjackGui();
					frame.setVisible(true);
				} catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	//Card style 
	
	/**
	 * Create the frame.
	 * Card deck images: https://mreliptik.itch.io/playing-cards-packs-52-cards
	 */
	public BlackjackGui()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1000, 700);
		setLocationRelativeTo(null);
		setResizable(false);
		
		contentPane = new JPanel();
		setContentPane(contentPane);
		
		cardLayout = new CardLayout();
		contentPane.setLayout(cardLayout);
		
		String name = JOptionPane.showInputDialog( this, "Enter your name:");
		Player.writeName(name);
		game = new Game(new Player());
		
		gamePanel = new GamePanel(this);
		storePanel = new StorePanel(this);
		
		contentPane.add(gamePanel, "GAME");
		contentPane.add(storePanel, "STORE");
		
		
		
		
		
	}
	
	public Game getGame()
	{
		return game;
	}
	
	public void showScreen(String screenName)
	{
		if (screenName.equals("GAME"))
		{
			gamePanel.refresh();
		}
		else if (screenName.equals("STORE"))
		{
			storePanel.refresh();
		}
		
		cardLayout.show(contentPane, screenName);
	}
}
