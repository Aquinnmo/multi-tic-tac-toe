//Adam Montgomery
//April 20, 2022

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.io.*;
import javax.sound.sampled.*;

public class TicTacToeGame extends JPanel implements MouseListener
{
	private static final long serialVersionUID = -1353472338832503895L;
	//was giving me a warning so I generated a random serial

	//Initializing the variables I need for the audio
	//first backing track
	String path = new File("").getAbsolutePath() + "\\Music1.wav";
	File track1 = new File(path);

	//second backing track
	String path1 = new File("").getAbsolutePath() + "\\Music2.wav";
	File track2 = new File(path1);

	//pressed button track
	String path2 = new File("").getAbsolutePath() + "\\Snap.wav";
	File snap = new File(path2);

	//Initializing the Image variables needed
	Image title;
	Image Bttn;
	Image background;
	Image endScreen;
	Image border;
	Image xImage;
	Image oImage;
	Image back1;
	Image back2;
	Image back3;
	Image back4;
	Image back5;
	Image back6;
	Image xWinScrn;
	Image oWinScrn;
	Image tieScrn;

	//Boolean to make sure the computer player doesn't move first
	boolean gone = false;

	//Various int variables
	int screen = 1;
	int players;
	int turn = 1;
	int winner;
	int w;
	int musicSelect;
	int mLoop = 2;

	//variables to make sure it isn't an automatic win screen without anyone playing
	int initboard = 1;
	int initboard1 = 1;
	int initboard2 = 1;
	int initboard3 = 1;
	int initboard4 = 1;
	int initboard5 = 1;
	int initboard6 = 1;

	//tracks how many boards won in 2 player mode
	int xWins;
	int oWins;
	int ties;

	//single player board
	int a = 0;
	int b = 0;
	int c = 0;
	int d = 0;
	int eA = 0;
	int f = 0;
	int gA = 0;
	int h = 0;
	int i = 0;

	//two player, board 1
	int a1 = 0;
	int b1 = 0;
	int c1 = 0;
	int d1 = 0;
	int eA1 = 0;
	int f1 = 0;
	int gA1 = 0;
	int h1 = 0;
	int i1 = 0;

	//two player, board 2
	int a2 = 0;
	int b2 = 0;
	int c2 = 0;
	int d2 = 0;
	int eA2 = 0;
	int f2 = 0;
	int gA2 = 0;
	int h2 = 0;
	int i2 = 0;

	//two player, board 3
	int a3 = 0;
	int b3 = 0;
	int c3 = 0;
	int d3 = 0;
	int eA3 = 0;
	int f3 = 0;
	int gA3 = 0;
	int h3 = 0;
	int i3 = 0;

	//two player, board 4
	int a4 = 0;
	int b4 = 0;
	int c4 = 0;
	int d4 = 0;
	int eA4 = 0;
	int f4 = 0;
	int gA4 = 0;
	int h4 = 0;
	int i4 = 0;

	//two player, board 5
	int a5 = 0;
	int b5 = 0;
	int c5 = 0;
	int d5 = 0;
	int eA5 = 0;
	int f5 = 0;
	int gA5 = 0;
	int h5 = 0;
	int i5 = 0;

	//two player, board 6
	int a6 = 0;
	int b6 = 0;
	int c6 = 0;
	int d6 = 0;
	int eA6 = 0;
	int f6 = 0;
	int gA6 = 0;
	int h6 = 0;
	int i6 = 0;

	//initializing colors, numbers are the RGB values
	Color grey = new Color (135, 135, 135);

	//initializing fonts
	//"font name", font formating(ex. BOLD, ITALIC, etc.), font size
	Font PlyrBttn = new Font("Comic Sans MS", Font.PLAIN, 25);
	Font WinC = new Font("Comic Sans MS", Font.BOLD, 40);
	Font BoardSelect = new Font("Comic Sans MS", Font.BOLD, 10);

	public TicTacToeGame()
	{
		addMouseListener(this);

		//load images here
		try
		{
			title = ImageIO.read(new File("V1.4title.png"));
			Bttn = ImageIO.read(new File("Bttn.png"));
			border = ImageIO.read(new File("Border.png"));
			back1 = ImageIO.read(new File("Board1.png"));
			back2 = ImageIO.read(new File("Board2.png"));
			back3 = ImageIO.read(new File("Board3.png"));
			back4 = ImageIO.read(new File("Board4.png"));
			back5 = ImageIO.read(new File("Board5.png"));
			back6 = ImageIO.read(new File("Board6.png"));
			xImage = ImageIO.read(new File("XImage.png"));
			oImage = ImageIO.read(new File("OImage.png"));
			xWinScrn = ImageIO.read(new File("WinScrn1.png"));
			oWinScrn = ImageIO.read(new File("WinScrn2.png"));
			tieScrn = ImageIO.read(new File("TieScrn.png"));
			endScreen = ImageIO.read(new File("EndScreen.png"));

			//loading background tracks
			AudioInputStream bk1 = AudioSystem.getAudioInputStream(track1);
			AudioInputStream bk2 = AudioSystem.getAudioInputStream(track2);
			Clip c = AudioSystem.getClip();

			//randomizes which track comes first
			musicSelect = (int) (2 * Math.random() + 1);

			if (musicSelect == 1)
			{
				//bk1 is two tracks glued together
				c.open(bk1);
				c.start();
			}
			else if (musicSelect == 2)
			{
				//bk2 plays the same 2 tracks but in reverse order
				c.open(bk2);
				c.start();
			}
			// source of code: https://stackoverflow.com/questions/43991004/playing-audio-file-in-eclipse
		}
		catch (IOException e)
		{
			// in case the image above is not found, this will ensure the program does not crash
		}
		catch (Exception e)
		{
			//same as above but for sound files
		}
	}

	public void paint(Graphics g)
	{
		//paints which screen you are on
		
		if (screen == 1)
		{
			//Start Screen
			startScreen(g);
		}
		else if (screen == 2)
		{
			//Win Screen
			WinCondition(g);
		}
		else if (screen == 3)
		{
			//two player, board 1
			drawBoard1(g);
		}
		else if (screen == 4)
		{
			//two player, board 2
			drawBoard2(g);
		}
		else if (screen == 5)
		{
			//two player, board 3
			drawBoard3(g);
		}
		else if (screen == 6)
		{
			//two player, board 4
			drawBoard4(g);
		}
		else if (screen == 7)
		{
			//two player, board 5
			drawBoard5(g);
		}
		else if (screen == 8)
		{
			//two player, board 6
			drawBoard6(g);
		}
		else if (screen == 9)
		{
			//single player
			drawBoard(g);
		}
	}

	public void startScreen(Graphics g)
	{
		g.drawImage(title, 0, 0, null); //coordinates are location of upper left corner

		//draw 1 Player button
		g.drawImage(Bttn, 67, 400, null);
		g.setColor(Color.white);
		g.setFont(PlyrBttn);
		g.drawString("ONE PLAYER", 90, 442);

		//draw 2 Player button
		g.drawImage(Bttn, 333, 400, null);
		g.setColor(Color.white);
		g.setFont(PlyrBttn);
		g.drawString("TWO PLAYER", 352, 442);

		//resetting variables
		initboard = 1;
		initboard1 = 1;
		initboard2 = 1;
		initboard3 = 1;
		initboard4 = 1;
		initboard5 = 1;
		initboard6 = 1;

		gone = false;

		xWins = 0;
		oWins = 0;
		ties = 0;
		w = 0;

		a = 0;
		b = 0;
		c = 0;
		d = 0;
		eA = 0;
		f = 0;
		gA = 0;
		h = 0;
		i = 0;

		a1 = 0;
		b1 = 0;
		c1 = 0;
		d1 = 0;
		eA1 = 0;
		f1 = 0;
		gA1 = 0;
		h1 = 0;
		i1 = 0;

		a2 = 0;
		b2 = 0;
		c2 = 0;
		d2 = 0;
		eA2 = 0;
		f2 = 0;
		gA2 = 0;
		h2 = 0;
		i2 = 0;

		a3 = 0;
		b3 = 0;
		c3 = 0;
		d3 = 0;
		eA3 = 0;
		f3 = 0;
		gA3 = 0;
		h3 = 0;
		i3 = 0;

		a4 = 0;
		b4 = 0;
		c4 = 0;
		d4 = 0;
		eA4 = 0;
		f4 = 0;
		gA4 = 0;
		h4 = 0;
		i4 = 0;

		a4 = 0;
		b4 = 0;
		c4 = 0;
		d4 = 0;
		eA4 = 0;
		f4 = 0;
		gA4 = 0;
		h4 = 0;
		i4 = 0;

		a5 = 0;
		b5 = 0;
		c5 = 0;
		d5 = 0;
		eA5 = 0;
		f5 = 0;
		gA5 = 0;
		h5 = 0;
		i5 = 0;

		a6 = 0;
		b6 = 0;
		c6 = 0;
		d6 = 0;
		eA6 = 0;
		f6 = 0;
		gA6 = 0;
		h6 = 0;
		i6 = 0;
	}

	public void drawBoard(Graphics g)
	{
		//single player board
		
		//drawing the background image
		g.drawImage(back1, 0, 0, null);

		//drawing board lines
		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		//drawing border backing to fill missing space in frame (used in 2 player)
		g.drawImage(border, 0, 600, null);

		//drawing the move in box a
		if (a == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//drawing the move in box b
		if (b == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//drawing the move in box c
		if (c == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//drawing the move in box d
		if (d == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//drawing the move in box eA (or just box e)
		if (eA == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//drawing the move in box f
		if (f == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//drawing the move in box gA (or just box g)
		if (gA == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//drawing the move in box h
		if (h == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//drawing the move in box i
		if (i == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//checking win conditions
		//checking if someone has gone and if player one fulfills conditions
		if (gone == true && a== 1 && b== 1 && c== 1 || d== 1 && eA== 1 && f== 1 || gA== 1 && h== 1 && i== 1 || 
				a== 1 && d== 1 && gA==1 || b== 1 && eA== 1 && h== 1 || c== 1 && f== 1 && i== 1 ||
				a== 1 && eA == 1 && i == 1 || c == 1 && eA == 1 && gA == 1)
		{
			w = 1;
			WinCondition(g);
		}
		//same as above but checking player two
		else if (gone == true && a == 2 && b == 2 && c == 2 || d == 2 && eA == 2 && f == 2 || gA == 2 && h == 2 && i == 2 || 
				a == 2 && d == 2 && gA == 2 || b == 2 && eA == 2 && h == 2 || c == 2 && f == 2 && i == 2 ||
				a == 2 && eA == 2 && i == 2 || c == 2 && eA == 2 && gA == 2)
		{
			w = 2;
			WinCondition(g);
		}
		//if both these fail, checks if all boxes are taken
		else if (gone == true && a != 0 && b != 0 && c != 0 && d != 0 && eA != 0 && f != 0 && gA != 0 && h != 0 && i != 0)
		{ 
			w = 0;
			WinCondition(g);
		}
	}

	public void drawBoard1(Graphics g)
	{
		//drawing background 1
		g.drawImage(back1, 0, 0, null);

		//drawing tic tac toe board
		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		//drawing border, board options, and which one you have selected
		//drawing border
		g.drawImage(border, 0, 600, null);
		
		//board options
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);
		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		
		//underlining current option
		g.drawRect(46, 615, 11, 1);

		//box a1
		if (a1 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a1 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b1 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b1 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c1 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c1 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d1 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d1 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA1 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA1 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f1 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f1 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA1 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA1 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h1 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h1 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i1 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i1 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}
		
		//win conditions
		if (initboard1 == 1 && a1 == 1 && b1 == 1 && c1 == 1 || d1 == 1 && eA1 == 1 && f1 == 1 || gA1 == 1 && h1 == 1 && i1 == 1 || 
				a1 == 1 && d1 == 1 && gA1 ==1 || b1 == 1 && eA1 == 1 && h1 == 1 || c1 == 1 && f1 == 1 && i1 == 1 ||
				a1 == 1 && eA1 == 1 && i1 == 1 || c1 == 1 && eA1 == 1 && gA1 == 1)
		{
			//draws win screen over board 1
			g.drawImage(xWinScrn, 0, 0, null);
			//adds one to x win total
			xWins++;
			//makes sure you can't win again after x wins
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				//checks win condition
				WinCondition(g);
			}
		}
		else if (initboard1 == 1 && a1 == 2 && b1 == 2 && c1 == 2 || d1 == 2 && eA1 == 2 && f1 == 2 || gA1 == 2 && h1 == 2 && i1 == 2 || 
				a1 == 2 && d1 == 2 && gA1 == 2 || b1 == 2 && eA1 == 2 && h1 == 2 || c1 == 2 && f1 == 2 && i1 == 2 ||
				a1 == 2 && eA1 == 2 && i1 == 2 || c1 == 2 && eA1 == 2 && gA1 == 2)
		{
			//draws win screen over board 1
			g.drawImage(oWinScrn, 0, 0, null);
			//adds one to o win total
			oWins++;
			//makes sure you can't win again after o wins
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				//checks win conditions
				WinCondition(g);
			}
		}
		else if (initboard1 == 1 && a1 != 0 && b1 != 0 && c1 != 0 && d1 != 0 && eA1 != 0 && f1 != 0 && gA1 != 0 && h1 != 0 && i1 != 0)
		{ 
			//draws tie screen over board 1
			g.drawImage(tieScrn, 0, 0, null);
			//adds one to tie total
			ties++;
			//makes sure you can't change the outcome after you have tied
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				//checks win conditions
				WinCondition(g);
			}
		}
		else if (a1 == 1 && b1 == 1 && c1 == 1 || d1 == 1 && eA1 == 1 && f1 == 1 || gA1 == 1 && h1 == 1 && i1 == 1 || 
				a1 == 1 && d1 == 1 && gA1 ==1 || b1 == 1 && eA1 == 1 && h1 == 1 || c1 == 1 && f1 == 1 && i1 == 1 ||
				a1 == 1 && eA1 == 1 && i1 == 1 || c1 == 1 && eA1 == 1 && gA1 == 1)
		{
			//drawing win screen if you go back to the board afterwards
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if (a1 == 2 && b1 == 2 && c1 == 2 || d1 == 2 && eA1 == 2 && f1 == 2 || gA1 == 2 && h1 == 2 && i1 == 2 || 
				a1 == 2 && d1 == 2 && gA1 == 2 || b1 == 2 && eA1 == 2 && h1 == 2 || c1 == 2 && f1 == 2 && i1 == 2 ||
				a1 == 2 && eA1 == 2 && i1 == 2 || c1 == 2 && eA1 == 2 && gA1 == 2)
		{
			//drawing win screen if you go back to the board afterwards
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a1 != 0 && b1 != 0 && c1 != 0 && d1 != 0 && eA1 != 0 && f1 != 0 && gA1 != 0 && h1 != 0 && i1 != 0)
		{ 
			//drawing tie screen if you go back to the board afterwards
			g.drawImage(tieScrn, 0, 0, null);
		}
	}

	public void drawBoard2 (Graphics g)
	{
		//same as board1 but with differing coordinates and variables
		g.drawImage(back2, 0, 0, null);

		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false);
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		g.drawImage(border, 0, 600, null);
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);
		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		g.drawRect(146, 615, 11, 1);

		//box a1
		if (a2 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a2 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b2 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b2 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c2 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c2 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d2 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d2 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA2 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA2 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f2 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f2 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA2 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA2 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h2 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h2 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i2 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i2 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//win conditions
		if (initboard2 == 1 && a2 == 1 && b2 == 1 && c2 == 1 || d2 == 1 && eA2 == 1 && f2 == 1 || gA2 == 1 && h2 == 1 && i2 == 1 || 
				a2 == 1 && d2 == 1 && gA2 ==1 || b2 == 1 && eA2 == 1 && h2 == 1 || c2 == 1 && f2 == 1 && i2 == 1 ||
				a2 == 1 && eA2 == 1 && i2 == 1 || c2 == 1 && eA2 == 1 && gA2 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
			initboard2--;
			xWins++;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard2 == 1 && a2 == 2 && b2 == 2 && c2 == 2 || d2 == 2 && eA2 == 2 && f2 == 2 || gA2 == 2 && h2 == 2 && i2 == 2 || 
				a2 == 2 && d2 == 2 && gA2 == 2 || b2 == 2 && eA2 == 2 && h2 == 2 || c2 == 2 && f2 == 2 && i2 == 2 ||
				a2 == 2 && eA2 == 2 && i2 == 2 || c2 == 2 && eA2 == 2 && gA2 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
			initboard2--;
			oWins++;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard2 == 1 && a2 != 0 && b2 != 0 && c2 != 0 && d2 != 0 && eA2 != 0 && f2 != 0 && gA2 != 0 && h2 != 0 && i2 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
			initboard2--;
			ties++;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (a2 == 1 && b2 == 1 && c2 == 1 || d2 == 1 && eA2 == 1 && f2 == 1 || gA2 == 1 && h2 == 1 && i2 == 1 || 
				a2 == 1 && d2 == 1 && gA2 ==1 || b2 == 1 && eA2 == 1 && h2 == 1 || c2 == 1 && f2 == 1 && i2 == 1 ||
				a2 == 1 && eA2 == 1 && i2 == 1 || c2 == 1 && eA2 == 1 && gA2 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if (a2 == 2 && b2 == 2 && c2 == 2 || d2 == 2 && eA2 == 2 && f2 == 2 || gA2 == 2 && h2 == 2 && i2 == 2 || 
				a2 == 2 && d2 == 2 && gA2 == 2 || b2 == 2 && eA2 == 2 && h2 == 2 || c2 == 2 && f2 == 2 && i2 == 2 ||
				a2 == 2 && eA2 == 2 && i2 == 2 || c2 == 2 && eA2 == 2 && gA2 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a2 != 0 && b2 != 0 && c2 != 0 && d2 != 0 && eA2 != 0 && f2 != 0 && gA2 != 0 && h2 != 0 && i2 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
		}
	}

	public void drawBoard3(Graphics g)
	{
		//same as board1 but with differing coordinates and variables
		g.drawImage(back3, 0, 0, null);

		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		g.drawImage(border, 0, 600, null);
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);
		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		g.drawRect(246, 615, 11, 1); //underline



		//box a1
		if (a3 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a3 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b3 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b3 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c3 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c3 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d3 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d3 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA3 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA3 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f3 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f3 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA3 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA3 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h3 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h3 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i3 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i3 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//win conditions
		if (initboard3 == 1 && a3 == 1 && b3 == 1 && c3 == 1 || d3 == 1 && eA3 == 1 && f3 == 1 || gA3 == 1 && h3 == 1 && i3 == 1 || 
				a3 == 1 && d3 == 1 && gA3 ==1 || b3 == 1 && eA3 == 1 && h3 == 1 || c3 == 1 && f3 == 1 && i3 == 1 ||
				a3 == 1 && eA3 == 1 && i3 == 1 || c3 == 1 && eA3 == 1 && gA3 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
			xWins++;
			initboard3--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard3 == 1 && a3 == 2 && b3 == 2 && c3 == 2 || d3 == 2 && eA3 == 2 && f3 == 2 || gA3 == 2 && h3 == 2 && i3 == 2 || 
				a3 == 2 && d3 == 2 && gA3 == 2 || b3 == 2 && eA3 == 2 && h3 == 2 || c3 == 2 && f3 == 2 && i3 == 2 ||
				a3 == 2 && eA3 == 2 && i3 == 2 || c3 == 2 && eA3 == 2 && gA3 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
			oWins++;
			initboard3--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard3 == 1 && a3 != 0 && b3 != 0 && c3 != 0 && d3 != 0 && eA3 != 0 && f3 != 0 && gA3 != 0 && h3 != 0 && i3 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
			ties++;
			initboard3--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (a3 == 1 && b3 == 1 && c3 == 1 || d3 == 1 && eA3 == 1 && f3 == 1 || gA3 == 1 && h3 == 1 && i3 == 1 || 
				a3 == 1 && d3 == 1 && gA3 ==1 || b3 == 1 && eA3 == 1 && h3 == 1 || c3 == 1 && f3 == 1 && i3 == 1 ||
				a3 == 1 && eA3 == 1 && i3 == 1 || c3 == 1 && eA3 == 1 && gA3 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if ( a3 == 2 && b3 == 2 && c3 == 2 || d3 == 2 && eA3 == 2 && f3 == 2 || gA3 == 2 && h3 == 2 && i3 == 2 || 
				a3 == 2 && d3 == 2 && gA3 == 2 || b3 == 2 && eA3 == 2 && h3 == 2 || c3 == 2 && f3 == 2 && i3 == 2 ||
				a3 == 2 && eA3 == 2 && i3 == 2 || c3 == 2 && eA3 == 2 && gA3 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a3 != 0 && b3 != 0 && c3 != 0 && d3 != 0 && eA3 != 0 && f3 != 0 && gA3 != 0 && h3 != 0 && i3 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
		}
	}

	public void drawBoard4(Graphics g)
	{
		//same as board1 but with differing coordinates and variables
		g.drawImage(back4, 0, 0, null);

		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		g.drawImage(border, 0, 600, null);
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);

		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		g.drawRect(346, 615, 11, 1); //underline



		//box a1
		if (a4 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a4 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b4 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b4 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c4 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c4 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d4 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d4 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA4 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA4 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f4 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f4 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA4 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA4 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h4 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h4 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i4 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i4 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//win conditions
		if (initboard4 == 1 && a4 == 1 && b4 == 1 && c4 == 1 || d4 == 1 && eA4 == 1 && f4 == 1 || gA4 == 1 && h4 == 1 && i4 == 1 || 
				a4 == 1 && d4 == 1 && gA4 ==1 || b4 == 1 && eA4 == 1 && h4 == 1 || c4 == 1 && f4 == 1 && i4 == 1 ||
				a4 == 1 && eA4 == 1 && i4 == 1 || c4 == 1 && eA4 == 1 && gA4 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
			xWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard4 == 1 && a4 == 2 && b4 == 2 && c4 == 2 || d4 == 2 && eA4 == 2 && f4 == 2 || gA4 == 2 && h4 == 2 && i4 == 2 || 
				a4 == 2 && d4 == 2 && gA4 == 2 || b4 == 2 && eA4 == 2 && h4 == 2 || c4 == 2 && f4 == 2 && i4 == 2 ||
				a4 == 2 && eA4 == 2 && i4 == 2 || c4 == 2 && eA4 == 2 && gA4 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
			oWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard4 == 1 && a4 != 0 && b4 != 0 && c4 != 0 && d4 != 0 && eA4 != 0 && f4 != 0 && gA4 != 0 && h4 != 0 && i4 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
			ties++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (a4 == 1 && b4 == 1 && c4 == 1 || d4 == 1 && eA4 == 1 && f4 == 1 || gA4 == 1 && h4 == 1 && i4 == 1 || 
				a4 == 1 && d4 == 1 && gA4 ==1 || b4 == 1 && eA4 == 1 && h4 == 1 || c4 == 1 && f4 == 1 && i4 == 1 ||
				a4 == 1 && eA4 == 1 && i4 == 1 || c4 == 1 && eA4 == 1 && gA4 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if (a4 == 2 && b4 == 2 && c4 == 2 || d4 == 2 && eA4 == 2 && f4 == 2 || gA4 == 2 && h4 == 2 && i4 == 2 || 
				a4 == 2 && d4 == 2 && gA4 == 2 || b4 == 2 && eA4 == 2 && h4 == 2 || c4 == 2 && f4 == 2 && i4 == 2 ||
				a4 == 2 && eA4 == 2 && i4 == 2 || c4 == 2 && eA4 == 2 && gA4 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a4 != 0 && b4 != 0 && c4 != 0 && d4 != 0 && eA4 != 0 && f4 != 0 && gA4 != 0 && h4 != 0 && i4 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
		}

	}

	public void drawBoard5(Graphics g)
	{
		//same as board1 but with differing coordinates and variables
		g.drawImage(back5, 0, 0, null);

		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		g.drawImage(border, 0, 600, null);
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);
		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		g.drawRect(446, 615, 11, 1); //underline



		//box a1
		if (a5 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a5 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b5 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b5 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c5 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c5 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d5 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d5 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA5 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA5 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f5 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f5 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA5 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA5 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h5 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h5 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i5 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i5 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//win conditions
		if (initboard5 == 1 && a5 == 1 && b5 == 1 && c5 == 1 || d5 == 1 && eA5 == 1 && f5 == 1 || gA5 == 1 && h5 == 1 && i5 == 1 || 
				a5 == 1 && d5 == 1 && gA5 ==1 || b5 == 1 && eA5 == 1 && h5 == 1 || c5 == 1 && f5 == 1 && i5 == 1 ||
				a5 == 1 && eA5 == 1 && i5 == 1 || c5 == 1 && eA5 == 1 && gA5 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
			xWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard5 == 1 && a5 == 2 && b5 == 2 && c5 == 2 || d5 == 2 && eA5 == 2 && f5 == 2 || gA5 == 2 && h5 == 2 && i5 == 2 || 
				a5 == 2 && d5 == 2 && gA5 == 2 || b5 == 2 && eA5 == 2 && h5 == 2 || c5 == 2 && f5 == 2 && i5 == 2 ||
				a5 == 2 && eA5 == 2 && i5 == 2 || c5 == 2 && eA5 == 2 && gA5 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
			oWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard5 == 1 && a5 != 0 && b5 != 0 && c5 != 0 && d5 != 0 && eA5 != 0 && f5 != 0 && gA5 != 0 && h5 != 0 && i5 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
			ties++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (a5 == 1 && b5 == 1 && c5 == 1 || d5 == 1 && eA5 == 1 && f5 == 1 || gA5 == 1 && h5 == 1 && i5 == 1 || 
				a5 == 1 && d5 == 1 && gA5 ==1 || b5 == 1 && eA5 == 1 && h5 == 1 || c5 == 1 && f5 == 1 && i5 == 1 ||
				a5 == 1 && eA5 == 1 && i5 == 1 || c5 == 1 && eA5 == 1 && gA5 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if (a5 == 2 && b5 == 2 && c5 == 2 || d5 == 2 && eA5 == 2 && f5 == 2 || gA5 == 2 && h5 == 2 && i5 == 2 || 
				a5 == 2 && d5 == 2 && gA5 == 2 || b5 == 2 && eA5 == 2 && h5 == 2 || c5 == 2 && f5 == 2 && i5 == 2 ||
				a5 == 2 && eA5 == 2 && i5 == 2 || c5 == 2 && eA5 == 2 && gA5 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a5 != 0 && b5 != 0 && c5 != 0 && d5 != 0 && eA5 != 0 && f5 != 0 && gA5 != 0 && h5 != 0 && i5 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
		}
	}

	public void drawBoard6(Graphics g)
	{
		//same as board1 but with differing coordinates and variables
		g.drawImage(back6, 0, 0, null);

		g.setColor(Color.WHITE);
		g.fill3DRect(198, 0, 4, 600, false);
		g.fill3DRect(398, 0, 4, 600, false); //fill3DRect just makes it look more interesting
		g.fill3DRect(0, 198, 610, 4, false);
		g.fill3DRect(0, 398, 610, 4, false);

		g.drawImage(border, 0, 600, null);
		g.setColor(Color.BLACK);
		g.fillRect(98, 600, 4, 20);
		g.fillRect(198, 600, 4, 20);
		g.fillRect(298, 600, 4, 20);
		g.fillRect(398, 600, 4, 20);
		g.fillRect(498, 600, 4, 20);
		g.fillRect(598, 600, 4, 20);
		g.setFont(BoardSelect);
		g.setColor(Color.WHITE);
		g.drawString("1", 49, 612);
		g.drawString("2", 149, 612);
		g.drawString("3", 249, 612);
		g.drawString("4", 349, 612);
		g.drawString("5", 449, 612);
		g.drawString("6", 549, 612);
		g.drawRect(546, 615, 11, 1); //underline



		//box a1
		if (a6 == 1)
		{
			g.drawImage(xImage, 0, 0, null);
		}
		else if (a6 == 2)
		{
			g.drawImage(oImage, 0, 0, null);
		}

		//box b1
		if (b6 == 1)
		{
			g.drawImage(xImage, 202, 0, null);
		}
		else if (b6 == 2)
		{
			g.drawImage(oImage, 202, 0, null);
		}

		//box c1
		if (c6 == 1)
		{
			g.drawImage(xImage, 402, 0, null);
		}
		else if (c6 == 2)
		{
			g.drawImage(oImage, 402, 0, null);
		}

		//box d1
		if (d6 == 1)
		{
			g.drawImage(xImage, 0, 202, null);
		}
		else if (d6 == 2)
		{
			g.drawImage(oImage, 0, 202, null);
		}

		//box eA1
		if (eA6 == 1)
		{
			g.drawImage(xImage, 202, 202, null);
		}
		else if (eA6 == 2)
		{
			g.drawImage(oImage, 202, 202, null);
		}

		//box f1
		if (f6 == 1)
		{
			g.drawImage(xImage, 402, 202, null);
		}
		else if (f6 == 2)
		{
			g.drawImage(oImage, 402, 202, null);
		}

		//box gA1
		if (gA6 == 1)
		{
			g.drawImage(xImage, 0, 402, null);
		}
		else if (gA6 == 2)
		{
			g.drawImage(oImage, 0, 402, null);
		}

		//box h1
		if (h6 == 1)
		{
			g.drawImage(xImage, 202, 402, null);
		}
		else if (h6 == 2)
		{
			g.drawImage(oImage, 202, 402, null);
		}

		//box i1
		if (i6 == 1)
		{
			g.drawImage(xImage, 402, 402, null);
		}
		else if (i6 == 2)
		{
			g.drawImage(oImage, 402, 402, null);
		}

		//win conditions
		if (initboard6 == 1 && a6 == 1 && b6 == 1 && c6 == 1 || d6 == 1 && eA6 == 1 && f6 == 1 || gA6 == 1 && h6 == 1 && i6 == 1 || 
				a6 == 1 && d6 == 1 && gA6 ==1 || b6 == 1 && eA6 == 1 && h6 == 1 || c6 == 1 && f6 == 1 && i6 == 1 ||
				a6 == 1 && eA6 == 1 && i6 == 1 || c6 == 1 && eA6 == 1 && gA6 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
			xWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard6 == 1 && a6 == 2 && b6 == 2 && c6 == 2 || d6 == 2 && eA6 == 2 && f6 == 2 || gA6 == 2 && h6 == 2 && i6 == 2 || 
				a6 == 2 && d6 == 2 && gA6 == 2 || b6 == 2 && eA6 == 2 && h6 == 2 || c6 == 2 && f6 == 2 && i6 == 2 ||
				a6 == 2 && eA6 == 2 && i6 == 2 || c6 == 2 && eA6 == 2 && gA6 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
			oWins++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (initboard6 == 1 && a6 != 0 && b6 != 0 && c6 != 0 && d6 != 0 && eA6 != 0 && f6 != 0 && gA6 != 0 && h6 != 0 && i6 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
			ties++;
			initboard1--;
			if ((xWins + oWins + ties) == 6)
			{
				WinCondition(g);
			}
		}
		else if (a6 == 1 && b6 == 1 && c6 == 1 || d6 == 1 && eA6 == 1 && f6 == 1 || gA6 == 1 && h6 == 1 && i6 == 1 || 
				a6 == 1 && d6 == 1 && gA6 ==1 || b6 == 1 && eA6 == 1 && h6 == 1 || c6 == 1 && f6 == 1 && i6 == 1 ||
				a6 == 1 && eA6 == 1 && i6 == 1 || c6 == 1 && eA6 == 1 && gA6 == 1)
		{
			g.drawImage(xWinScrn, 0, 0, null);
		}
		else if (a6 == 2 && b6 == 2 && c6 == 2 || d6 == 2 && eA6 == 2 && f6 == 2 || gA6 == 2 && h6 == 2 && i6 == 2 || 
				a6 == 2 && d6 == 2 && gA6 == 2 || b6 == 2 && eA6 == 2 && h6 == 2 || c6 == 2 && f6 == 2 && i6 == 2 ||
				a6 == 2 && eA6 == 2 && i6 == 2 || c6 == 2 && eA6 == 2 && gA6 == 2)
		{
			g.drawImage(oWinScrn, 0, 0, null);
		}
		else if (a6 != 0 && b6 != 0 && c6 != 0 && d6 != 0 && eA6 != 0 && f6 != 0 && gA6 != 0 && h6 != 0 && i6 != 0)
		{ 
			g.drawImage(tieScrn, 0, 0, null);
		}
	}

	public void WinCondition(Graphics g)
	{
		repaint();

		if (players == 2)
		{
			//checking to see which player won
			checkWinner();
		}

		//runs different scenarios depending on what's returned (who won)
		if (w == 1)
		{
			//player 1 win scenario
			screen = 2;
			g.setColor(Color.WHITE);
			g.drawImage(endScreen, 0, 0, null);
			g.setFont(WinC);
			g.drawString("Player One Wins", 150, 280);
			g.drawImage(Bttn, 205, 450, null);
			g.setFont(PlyrBttn);
			g.drawString("PLAY AGAIN", 230, 492);
		}
		else if (w == 2 && players == 2)
		{
			//player 2 win scenario
			screen = 2;
			g.setColor(Color.WHITE);
			g.drawImage(endScreen, 0, 0, null);
			g.setFont(WinC);
			g.drawString("Player Two Wins", 150, 280);
			g.drawImage(Bttn, 205, 450, null);
			g.setFont(PlyrBttn);
			g.drawString("PLAY AGAIN", 230, 492);
		}
		else if(w == 0)
		{
			//tie scenario
			screen = 2;
			g.setColor(Color.WHITE);
			g.drawImage(endScreen, 0, 0, null);
			g.setFont(WinC);
			g.drawString("Tie Game", 215, 280);
			g.drawImage(Bttn, 205, 450, null);
			g.setFont(PlyrBttn);
			g.drawString("PLAY AGAIN", 230, 492);
		}
		else if (w == 2 && players == 1)
		{
			//computer win scenario
			screen = 2;
			g.setColor(Color.WHITE);
			g.drawImage(endScreen, 0, 0, null);
			g.setFont(WinC);
			g.drawString("Computer Wins", 165, 280);
			g.drawImage(Bttn, 205, 450, null);
			g.setFont(PlyrBttn);
			g.drawString("PLAY AGAIN", 230, 492);
		}
	}

	public void mouseClicked(MouseEvent e)
	{

	}

	public void mousePressed(MouseEvent e)
	{
		//getting press coordinates
		int x = e.getX();
		int y = e.getY();

		if (screen == 1)
		{
			
			if (x >= 333 && x <= 533 && y >= 400 && y <= 467)
			{
				//two player button
				screen = 3;
				players = 2;
				gone = false;
				Snap();
			}
			else if(x >= 67 && x <= 267 && y >= 400 && y <= 467)
			{
				//one player button
				screen = 9;
				players = 1;
				gone = false;
				Snap();
			}
		}
		else if(screen == 3 && players == 2) //two player, board 1
		{
			//changes the variable that corresponds with the box needing changing,
			//box changes what is printed inside of it when repaint() is called
			if (initboard1 == 1)
			{
				if (x <= 200 && y <= 200 && a1 == 0) //box a1
				{
					if (turn == 1)
					{
						a1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b1 == 0) //box b1
				{
					if (turn == 1)
					{
						b1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c1 == 0) //box c1
				{
					if (turn == 1)
					{
						c1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d1 == 0) //box d1
				{
					if (turn == 1)
					{
						d1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA1 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f1 == 0) //box f1
				{
					if (turn == 1)
					{
						f1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA1 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h1 == 0) //box h1
				{
					if (turn == 1)
					{
						h1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h1 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i1 == 0) //box i1
				{
					if (turn == 1)
					{
						i1 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i1 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			//board selection, changes screen depending on coordinates
			if(x < 198 && x >= 102 && y > 600)
			{
				screen = 4;
				repaint();
				Snap();
			}
			else if(x < 298 && x >= 202 && y > 600)
			{
				screen = 5;
				repaint();
				Snap();
			}
			else if(x < 398 && x >= 302 && y > 600)
			{
				screen = 6;
				repaint();
				Snap();
			}
			else if(x < 498 && x >= 402 && y > 600)
			{
				screen = 7;
				repaint();
				Snap();
			}
			else if(x > 502 && y > 600)
			{
				screen = 8;
				repaint();
				Snap();
			}
		}

		else if(screen == 4 && players == 2) //two player, board 2
		{
			if (initboard2 == 1)
			{
				if (x <= 200 && y <= 200 && a2 == 0) //box a1
				{
					if (turn == 1)
					{
						a2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b2 == 0) //box b1
				{
					if (turn == 1)
					{
						b2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c2 == 0) //box c1
				{
					if (turn == 1)
					{
						c2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d2 == 0) //box d1
				{
					if (turn == 1)
					{
						d2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA2 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f2 == 0) //box f1
				{
					if (turn == 1)
					{
						f2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA2 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h2 == 0) //box h1
				{
					if (turn == 1)
					{
						h2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h2 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i2 == 0) //box i1
				{
					if (turn == 1)
					{
						i2 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i2 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			if(x < 98 && y > 600)
			{
				screen = 3;
				repaint();
				Snap();
			}
			else if(x < 298 && x >= 202 && y > 600)
			{
				screen = 5;
				repaint();
				Snap();
			}
			else if(x < 398 && x >= 302 && y > 600)
			{
				screen = 6;
				repaint();
				Snap();
			}
			else if(x < 498 && x >= 402 && y > 600)
			{
				screen = 7;
				repaint();
				Snap();
			}
			else if(x > 502 && y > 600)
			{
				screen = 8;
				repaint();
				Snap();
			}
		}

		else if(screen == 5 && players == 2) //two player, board 3
		{
			if (initboard3 == 1)
			{
				if (x <= 200 && y <= 200 && a3 == 0) //box a1
				{
					if (turn == 1)
					{
						a3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b3 == 0) //box b1
				{
					if (turn == 1)
					{
						b3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c3 == 0) //box c1
				{
					if (turn == 1)
					{
						c3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d3 == 0) //box d1
				{
					if (turn == 1)
					{
						d3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA3 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f3 == 0) //box f1
				{
					if (turn == 1)
					{
						f3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA3 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h3 == 0) //box h1
				{
					if (turn == 1)
					{
						h3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h3 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i3 == 0) //box i1
				{
					if (turn == 1)
					{
						i3 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i3 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			if(x < 98 && y > 600)
			{
				screen = 3;
				repaint();
				Snap();
			}
			else if(x < 198 && x >= 102 && y > 600)
			{
				screen = 4;
				repaint();
				Snap();
			}
			else if(x < 398 && x >= 302 && y > 600)
			{
				screen = 6;
				repaint();
				Snap();
			}
			else if(x < 498 && x >= 402 && y > 600)
			{
				screen = 7;
				repaint();
				Snap();
			}
			else if(x > 502 && y > 600)
			{
				screen = 8;
				repaint();
				Snap();
			}
		}

		else if(screen == 6 && players == 2) //two player, board 4
		{
			if (initboard4 == 1)
			{
				if (x <= 200 && y <= 200 && a4 == 0) //box a1
				{
					if (turn == 1)
					{
						a4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b4 == 0) //box b1
				{
					if (turn == 1)
					{
						b4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c4 == 0) //box c1
				{
					if (turn == 1)
					{
						c4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d4 == 0) //box d1
				{
					if (turn == 1)
					{
						d4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA4 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f4 == 0) //box f1
				{
					if (turn == 1)
					{
						f4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA4 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h4 == 0) //box h1
				{
					if (turn == 1)
					{
						h4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h4 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i4 == 0) //box i1
				{
					if (turn == 1)
					{
						i4 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i4 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			if(x < 98 && y > 600)
			{
				screen = 3;
				repaint();
				Snap();
			}
			else if (x < 198 && x >= 102 && y > 600)
			{
				screen = 4;
				repaint();
				Snap();
			}
			else if (x < 298 && x >= 202 && y > 600)
			{
				screen = 5;
				repaint();
				Snap();
			}
			else if (x < 498 && x >= 402 && y > 600)
			{
				screen = 7;
				repaint();
				Snap();
			}
			else if(x > 502 && y > 600)
			{
				screen = 8;
				repaint();
				Snap();
			}
		}

		else if(screen == 7 && players == 2) //two player, board 5
		{
			if (initboard5 == 1)
			{
				if (x <= 200 && y <= 200 && a5 == 0) //box a1
				{
					if (turn == 1)
					{
						a5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b5 == 0) //box b1
				{
					if (turn == 1)
					{
						b5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c5 == 0) //box c1
				{
					if (turn == 1)
					{
						c5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d5 == 0) //box d1
				{
					if (turn == 1)
					{
						d5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA5 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f5 == 0) //box f1
				{
					if (turn == 1)
					{
						f5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA5 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h5 == 0) //box h1
				{
					if (turn == 1)
					{
						h5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h5 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i5 == 0) //box i1
				{
					if (turn == 1)
					{
						i5 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i5 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			if(x < 98 && y > 600)
			{
				screen = 3;
				repaint();
				Snap();
			}
			else if(x < 198 && x >= 102 && y > 600)
			{
				screen = 4;
				repaint();
				Snap();
			}
			else if(x < 298 && x >= 202 && y > 600)
			{
				screen = 5;
				repaint();
				Snap();
			}
			else if(x < 398 && x >= 302 && y > 600)
			{
				screen = 6;
				repaint();
				Snap();
			}
			else if(x > 502 && y > 600)
			{
				screen = 8;
				repaint();
				Snap();
			}
		}

		else if(screen == 8 && players == 2) //two player, board 6
		{
			if (initboard6 == 1)
			{
				if (x <= 200 && y <= 200 && a6 == 0) //box a1
				{
					if (turn == 1)
					{
						a6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						a6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 200 && b6 == 0) //box b1
				{
					if (turn == 1)
					{
						b6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						b6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 200 && c6 == 0) //box c1
				{
					if (turn == 1)
					{
						c6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						c6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 400 && y > 200 && d6 == 0) //box d1
				{
					if (turn == 1)
					{
						d6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						d6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA6 == 0) //box eA1
				{
					if (turn == 1)
					{
						eA6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						eA6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 400 && y > 200 && f6 == 0) //box f1
				{
					if (turn == 1)
					{
						f6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						f6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 200 && y <= 600 && y > 400 && gA6 == 0) //box gA1
				{
					if (turn == 1)
					{
						gA6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						gA6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x <= 400 && x > 200 && y <= 600 && y > 400 && h6 == 0) //box h1
				{
					if (turn == 1)
					{
						h6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						h6 = 2;
						turn = 1;
						Snap();
					}
				}
				else if (x > 400 && y <= 600 && y > 400 && i6 == 0) //box i1
				{
					if (turn == 1)
					{
						i6 = 1;
						turn = 2;
						gone = true;
						Snap();
					}
					else
					{
						i6 = 2;
						turn = 1;
						Snap();
					}
				}
			}
			if (x < 98 && y > 600)
			{
				screen = 3;
				repaint();
				Snap();
			}
			else if(x < 198 && x >= 102 && y > 600)
			{
				screen = 4;
				repaint();
				Snap();
			}
			else if(x < 298 && x >= 202 && y > 600)
			{
				screen = 5;
				repaint();
				Snap();
			}
			else if(x < 398 && x >= 302 && y > 600)
			{
				screen = 6;
				repaint();
				Snap();
			}
			else if(x < 498 && x >= 402 && y > 600)
			{
				screen = 7;
				repaint();
				Snap();
			}
		}

		else if(screen == 9 && players == 1) // One player
		{
			//seperate chunk of code for single player,
			//performs same function on a different board
			if (x <= 200 && y <= 200 && a == 0 && turn == 1) //box a1
			{
				a = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x <= 400 && x > 200 && y <= 200 && b == 0 && turn == 1) //box b1
			{
				b = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x > 400 && y <= 200 && c == 0 && turn == 1) //box c1
			{
				c = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x <= 200 && y <= 400 && y > 200 && d == 0 && turn == 1) //box d1
			{
				d = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x <= 400 && x > 200 && y <= 400 && y > 200 && eA == 0 && turn == 1) //box eA1
			{
				eA = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x > 400 && y <= 400 && y > 200 && f == 0 && turn == 1) //box f1
			{

				f = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x <= 200 && y > 400 && gA == 0 && turn == 1) //box gA1
			{
				gA = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x <= 400 && x > 200 && y > 400 && h == 0 && turn == 1) //box h1
			{
				h = 1;
				turn = 2;
				gone = true;
				Snap();

			}
			else if (x > 400 && y > 400 && i == 0 && turn == 1) //box i1
			{
				i = 1;
				turn = 2;
				gone = true;
				Snap();
			}
			//calls computer move after p1 makes selection,
			//repaints after both are completed
			computerMove();
		}
		else if (screen == 2) //play again button
		{
			if (x >= 205 && x <= 405 && y >= 450 && y <= 517)
			{
				//sets screen back to the start screen where all values are reset
				gone = false;
				turn = 1;
				screen = 1;
				Snap();
			}
		}
		repaint();
	}

	public void computerMove()
	{
		//offensive (win scenarios)

		if(a == 0 && b == 2 && c == 2 && turn == 2)
		{
			a = 2;
			turn = 1;
		}
		else if(a == 0 && d == 2 && gA == 2 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if(a == 0 && eA == 2 && i == 2 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if(a == 2 && b == 0 && c == 2 && turn == 2)
		{
			turn = 1;
			b = 2;
		}
		else if(b == 0 && eA == 2 && h == 2 && turn == 2)
		{
			turn = 1;
			b = 2;
		}
		else if(a == 2 && b == 2 && c == 0 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(c == 0 && eA == 2 && gA == 2 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(c == 0 && f == 2 && i == 2 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(a == 2 && d == 0 && gA == 2 && turn == 2)
		{
			turn = 1;
			d = 2;
		}
		else if(d == 0 && eA == 2 && f == 2 && turn == 2)
		{
			turn = 1;
			d = 2;
		}
		else if(a == 2 && eA == 0 && i == 2 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if(b == 2 && eA == 0 && h == 2 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if(c == 2 && eA == 0 && gA == 2 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if(d == 2 && eA == 0 && f == 2 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if(d == 2 && eA == 2 && f == 0 && turn == 2)
		{
			turn = 1;
			f = 2;
		}
		else if(c == 2 && f == 0 && i == 2 && turn == 2)
		{
			turn = 1;
			f = 2;
		}
		else if(a == 2 && d == 2 && gA == 0 && turn == 2)
		{
			gA = 2;
			turn = 1;
		}
		else if(c == 2 && eA == 2 && gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if(gA == 0 && h == 2 && i == 2 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if(gA == 2 && h == 0 && i == 2 && turn == 2)
		{
			turn = 1;
			h = 2;
		}
		else if(b == 2 && eA == 2 && h == 0 && turn == 2)
		{
			turn = 1;
			h = 2;
		}
		else if(a == 2 && eA == 2 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		else if(c == 2 && f == 2 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		else if(gA == 2 && h == 2 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}

		//defensive (preventing a loss)

		else if (a == 0 && b == 1 && c == 1 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if (a == 0 && d == 1 && gA == 1 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if (a == 0 && eA == 1 && i == 1 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if (a == 1 && b == 0 && c == 1 && turn == 2)
		{
			turn = 1;
			b = 2;
		}
		else if (b == 0 && eA == 1 && h == 1 && turn == 2)
		{
			turn = 1;
			b = 2;
		}
		else if (a == 1 && b == 1 && c == 0 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if (c == 0 && f == 1 && i == 1 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if (c == 0 && eA == 1 && gA == 1 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if (d == 0 && eA == 1 && f == 1 && turn == 2)
		{
			turn = 1;
			d = 2;
		}
		else if (a == 1 && d == 0 && gA == 1 && turn == 2)
		{
			turn = 1;
			d = 2;
		}
		else if (a == 1 && eA == 0 && i == 1 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if (b == 1 && eA == 0 && h == 1 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if (c == 1 && eA == 0 && gA == 1 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if (d == 1 && eA == 0 && f == 1 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if (c == 1 && f == 0 && i == 1 && turn == 2)
		{
			turn = 1;
			f = 2;
		}
		else if (d == 1 && eA == 1 && f == 0 && turn == 2)
		{
			turn = 1;
			f = 2;
		}
		else if (a == 1 && d == 1 && gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if (gA == 0 && h == 1 && i == 1 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if (c == 1 && eA == 1 && gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if (b == 1 && eA == 1 && h == 1 && turn == 2)
		{
			turn = 1;
			h = 2;
		}
		else if (gA == 1 && h == 0 && i == 1 && turn == 2)
		{
			turn = 1;
			h = 2;
		}
		else if (a == 1 && eA == 1 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		else if (c == 1 && f == 1 && i == 0 && turn == 2)
		{
			i = 2;
			turn = 1;
		}
		else if (gA == 1 && h == 1 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		
		// offensive strategies if no imminent win or loss
		else if(a == 0 && eA == 2 && c == 2 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if(a == 0 && eA == 2 && gA == 2 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if(a == 2 && eA == 2 && c == 0 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(c == 0 && eA == 2 && i == 2 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(a == 2 && eA == 2 && gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if(i == 2 && eA == 2 && gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if(c == 2 && eA == 2 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		else if(gA == 2 && eA == 2 && i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
		
		//other
		else if(eA == 0 && turn == 2)
		{
			turn = 1;
			eA = 2;
		}
		else if(a == 0 && turn == 2)
		{
			turn = 1;
			a = 2;
		}
		else if(b == 0 && turn == 2)
		{
			turn = 1;
			b = 2;
		}
		else if(c == 0 && turn == 2)
		{
			turn = 1;
			c = 2;
		}
		else if(d == 0 && turn == 2)
		{
			turn = 1;
			d = 2;
		}
		else if(f == 0 && turn == 2)
		{
			turn = 1;
			f = 2;
		}
		else if(gA == 0 && turn == 2)
		{
			turn = 1;
			gA = 2;
		}
		else if(h == 0 && turn == 2)
		{
			turn = 1;
			h = 2;
		}
		else if(i == 0 && turn == 2)
		{
			turn = 1;
			i = 2;
		}
	}

	public void checkWinner()
	{
		if (xWins > oWins)
		{
			w = 1;
		}
		else if(oWins > xWins)
		{
			w = 2;
		}
		else
		{
			w = 0;
		}
	}

	public void mouseReleased(MouseEvent e)
	{

	}

	public void mouseEntered(MouseEvent e)
	{

	}

	public void mouseExited(MouseEvent e)
	{

	}

	public void Snap()
	{
		//method to be called when an action is done, cool sound effect
		try
		{
			//same basic stack of code as near the beginning of the program
			AudioInputStream action = AudioSystem.getAudioInputStream(snap);
			Clip c = AudioSystem.getClip();
			
			c.open(action);
			c.start();
		}
		catch (Exception e)
		{
			
		}
	}
}