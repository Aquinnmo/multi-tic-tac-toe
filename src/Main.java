//Adam Montgomery
//April 20, 2022

import javax.swing.JFrame;

public class Main
{
    public static void main (String[] args)
    {
        JFrame frame = new JFrame();
        
        frame.setBounds(0, 0, 610, 655);
        //had to set maximums differently because you couldn't fully see the title screen
        frame.setTitle("Tic Tac Toe");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Setting size of frame, title of window, not allowing window to be resized, and making sure you can close the program
        
        TicTacToeGame game =  new TicTacToeGame();
        frame.add(game);
        frame.setVisible(true);
    }
}