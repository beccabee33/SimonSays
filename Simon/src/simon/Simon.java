//Rebecca Fyfe Simon Says Game

package simon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Random;

public class Simon implements ActionListener, MouseListener {

    /*
    * variables representing various aspects of the game state, such as the current flashed color,
    * the pattern being shown, the game's dimensions, and timers/counters used for animation and
    * gameplay logic.*/
    public static Simon simon;

    public Renderer renderer; //Renderer object for drawing the game

    public static final int WIDTH = 800, HEIGHT = 800; // Width and height of the game window

    public int flashed = 0, // Represents the currently flashed colour (0 = no colour)
            dark, // Counter for how long the colour stays dark after a flash
            ticks, //Counter for timer ticks
            indexPattern; //Index of the pattern being shown to the player

    public boolean creatingPattern = true; //Indicating if the game is currently creating a new pattern

    public ArrayList<Integer> pattern;

    public Random random; //random number generator

    private boolean gameOver;

    public int second; //counter for number of seconds since the game started

    public int points = 0;






    public Simon() {
        /*sets up the game window, including the frame, renderer, and counter label. It
        also initializes variables, starts timers, and configures various properties of the frame and label.*/

        JFrame frame = new JFrame("Simon");
        Timer timer = new Timer(20,this); //creates a timer that triggers the pattern everu 20 milliseconds

        renderer = new Renderer();

        frame.setSize(WIDTH + 10, HEIGHT + 30); //set the size of the frame to accommodate the game's width and height
        frame.setVisible(true);
        frame.addMouseListener(this); // Register this class as a mouse listener for the frame
        frame.add(renderer);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        second = 0;
        start();
        timer.start();


    }

    public void start() {

        //the start() method prepares the game state for a new round of Simon Says.

        random = new Random();

        pattern = new ArrayList<Integer>(); //Create a new ArrayList to store the pattern of flashes
        indexPattern = 0;
        dark = 2; //sets the duration (in ticks) where the colour remains dark after a flash
        flashed = 0;
        ticks = 0;

    }


    public static void main(String[] args) {

        simon = new Simon();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        ticks++;

        if(ticks % 20 == 0){ //check that 20 ticks have passed

            flashed = 0;//reset to no flash

            if (dark >= 0){
                dark --;
            }
        }



        if (creatingPattern){
            if (dark <= 0){
                if (indexPattern >= pattern.size()){ //check that the pattern has completed
                    flashed = random.nextInt(40) % 4 + 1; //generate random colour
                    pattern.add(flashed);//add new colour to pattern
                    indexPattern = 0; // reset the index of the current pattern element to 0
                    creatingPattern = false; //indicates that the pattern is complete


                }
                else{
                    flashed = pattern.get(indexPattern); //get the next flash colour from the pattern
                    indexPattern++; //move to next pattern index
                }

                dark = 2; //reset dark duration
            }
        } else if (indexPattern == pattern.size()) {
            //once player has completed the pattern a new one must be created

            creatingPattern = true;//set creating pattern t true to indicate that a new pattern will be created
            points++;//adds points once a new pattern in created
            indexPattern = 0; //reset pattern index
            dark = 2; //reset dark duration

        }


        renderer.repaint(); //repaint game screen
    }

    public void paint(Graphics2D g) {

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        //Draw buttons and set flash colour
        if (flashed == 1) {
            g.setColor(Color.GREEN.brighter());
        } else {
            g.setColor(Color.GREEN.darker());
        }
        g.fillRect(0, 0, WIDTH / 2, HEIGHT / 2);

        if (flashed == 2) {
            g.setColor(Color.red.brighter());
        } else {
            g.setColor(Color.red.darker());
        }
        g.fillRect(WIDTH / 2, 0, WIDTH / 2, HEIGHT / 2);

        if (flashed == 3) {
            g.setColor(Color.orange.brighter());
        } else {
            g.setColor(Color.orange.darker());
        }
        g.fillRect(0, HEIGHT / 2, WIDTH / 2, HEIGHT / 2);

        if (flashed == 4) {
            g.setColor(Color.blue.brighter());
        } else {
            g.setColor(Color.blue.darker());
        }
        g.fillRect(WIDTH / 2, HEIGHT / 2, WIDTH / 2, HEIGHT / 2);

        //Draw the black cross-section
        g.setColor(Color.black);
        g.fillRoundRect(220, 220, 350, 350, 300, 300);
        g.fillRect(WIDTH / 2 - WIDTH / 12, 0, WIDTH / 7, HEIGHT);
        g.fillRect(0, WIDTH / 2 - WIDTH / 12, WIDTH, HEIGHT / 7);

        //Set grey background
        g.setColor(Color.GRAY);
        g.setStroke(new BasicStroke(200));
        g.drawOval(-100, -100, WIDTH + 200, HEIGHT + 200);

        //Draw black centre circle
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(10));
        g.drawOval(0, 0, WIDTH, HEIGHT);

        //Draw points counter
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial",1,60));


        //converts points to string so it can be displayed
        String stringPoints = String.valueOf(points);
        if (gameOver){

            //Display Total Points
            g.drawString("Points: " + stringPoints, WIDTH / 2 - 125, HEIGHT / 2 );


        }else{

            //Display points counter
            g.drawString(stringPoints, WIDTH / 2 - 20, HEIGHT / 2 );
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

        int x = e.getX(), y = e.getY();

        if (!creatingPattern && !gameOver) {

            //check which quadrant of the screen was clicked
            if (x > 0 && x < WIDTH / 2 && y > 0 && y < HEIGHT / 2) {
                //Green quadrant clicked
                flashed = 1;
                ticks = 1;
            } else if (x > WIDTH / 2 && x < WIDTH && y > 0 && y < HEIGHT / 2) {
                //red quadrant clicked
                flashed = 2;
                ticks = 1;
            } else if (x > 0 && x < WIDTH / 2 && y > HEIGHT / 2 && y < HEIGHT) {
                //orange quadrant clicked
                flashed = 3;
                ticks = 1;
            } else if (x > WIDTH / 2 && x < WIDTH && y > HEIGHT / 2 && y < HEIGHT) {
                //blue quadrant clicked
                flashed = 4;
                ticks = 1;
            }

            if (flashed !=0){
                //check that the clicked quadrant was as expected
                if (pattern.get(indexPattern) == flashed){
                    indexPattern++;
                }else{
                    //if the expected quadrant is not clicked then it is game over
                    gameOver = true;
                }
            }
        }

        else if (gameOver) {
            //restarts game and resets points counter
            start();
            gameOver = false;
            points = -1;

        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }


    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
