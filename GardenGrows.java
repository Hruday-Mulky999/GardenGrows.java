/* Hruday Mulky
 * Period 7
 * 3/1/26
 * GardenGrows.java
 * This program draws a garden and with specific input of mouse and keyboard
 * from the user, the garden waters and flowers
 * Working on: JPanel, JFrame, mouse listener and key listener
 * Pseudocode:
 * import JFrame, JPanel, Color, Graphics, MouseEvent, MouseListener
 * import KeyEvent, KeyListener and Font
 * GardenGrows class header
 *  main method
 *      create an instance of class called run
 *      use run to call runIt
 *  runIt
 *      create a JFrame frame with the name The Garden
 *      set the size as 1500 by 1500
 *      set close operation as the exit button
 *      set the location of the frame as 10,10
 *      allow it to be resizable
 *      create an instance of Garden called garden
 *      add garden to contentPane
 *      set it to be visible
 * Garden header extends JPanel and implements MouseListener and KeyListener
 *  D&I FV boolean clicked
 *  D&I FV String color
 *  constructor
 *      color is pink
 *      background color is white
 *      add mouseListener
 *      add keylistener
 *  paint component has a parameter of graphics g
 *      call the super's paintComponent
 *      D&I int width as the width of mouse location
 *      D&I int height as the height of mouse location
 *      if color is green or yellow
 *          set the color as green
 *      else if color is pink
 *          set color as pink
 *      draw a filled in rectangle
 *      top left corner at 50,50. width as 1000, height as 500
 *      if the color is yellow
 *          call drawFlowers, sending in graphics g
 *      call drawDirections, sending in graphics g
 *      request the focus in the window
 *  drawFlowers with a parameter of graphics g
 *      set the color as yellow
 *      D&I int x as 60
 *      D&I int y as 60
 *      for loop where x starts at 75, runs when x+50 is less than 1050 and x increments by 200
 *          for loop where y starts at 75, runs when y+50 is less than 550 and y increments by 200
 *              draw a filled in oval with top left corner as x,y
 *              with width and height of 50
 *  drawDirections with a parameter of graphics g
 *      set font of serif italic with size 50
 *      set the color as black
 *      draw a rectangle top left corner at 1100,50. width as 350, height as 200
 *      drawString of directions with x starting value of 1150 and y baseline of 100
 *      set font of serif plain with size 20
 *      drawString of directions to fill water with x starting value of 1100 and y baseline of 125
 *      drawString of directions to get flowers with x starting value of 1100 and y baseline of 175
 *      drawString of directions to reset with x starting value of 1100 and y baseline of 225
 *      mousePressed has a parameter of mousevent evt
 *      mouseReleased has a parameter of mousevent evt
 *      mouseClicked has a parameter of mousevent evt
 *      D&I int xMouse as the x value of mouse when clicked
 *      D&I int yMouse as the y value of mouse when clicked
 *      if the x and y values of mouse is within the garden
 *          set clicked as true
 *      else
 *          set clicked as false
 *  mouseEntered has a parameter of mousevent evt
 *  mouseExited has a parameter of mousevent evt
 *  keyPressed has a parameter of keyevent evt
 *      request the focus in the window
 *      D&I int code as the code value of key pressed
 *      if code is the code of space
 *          set color as pink
 *          repaint calls the paint component again
 *      else if code is code for up and clicked and color is green
 *          set color as yellow
 *      repaint calls the paint component again
 *  keyTyped has a parameter of keyevent evt
 *      request focus in window
 *      D&I char code as the char of key typed
 *      if clicked and code is a char and color is pink
 *          color is green
 *          clicked is false
 *      repaint calls the paint component again
 *  keyReleased has a parameter of keyevent evt
 * Testing plan:
 * if user clicks in the box and pressed 5 when pink, nothing happens
 * if user clicks in the box and pressed % when green, nothing happens
 * if user clicks outside the box and does anything except space, nothing happens
 * if user clicks space at any time, garden goes back to pink
 * if user clicks in the box and pressed % when pink, becomes green
 * if user clicks in the box and pressed up when green, yellow flowers emerges
 */
import javax.swing.JFrame;//import JFrame, JPanel, Color, Graphics
import javax.swing.JPanel;//MouseEvent, MouseListener
import java.awt.Color;//KeyEvent, KeyListener and Font
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.KeyListener;        
import java.awt.event.KeyEvent;
import java.awt.Font;
public class GardenGrows//GardenGrows class header
{
    public static void main(String[] args)//main method
    {
        GardenGrows run = new GardenGrows();//create an instance of class called run
        run.runIt();//use run to call runIt
    }
    public void runIt()//runIt
    {
        JFrame frame= new JFrame("The Garden");//create a JFrame frame with the name The Garden
        frame.setSize(1500,1500);//set the size as 1500 by 1500
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//set close operation as the exit button
        frame.setLocation(10,10);//set the location of the frame as 10,10
        frame.setResizable(true);//allow it to be resizable
        Garden garden = new Garden();//create an instance of GardenPanel called garden
        frame.getContentPane().add( garden );//add garden to contentPane
        frame.setVisible(true);//set it to be visible
    }
}
class Garden extends JPanel implements MouseListener, KeyListener
//GardenPanel header extends JPanel and implements MouseListener and KeyListener
{
    private boolean clicked;//D&I FV boolean clicked
    private String color;//D&I FV String color              
    
    public Garden()//constructor
    {
        color="pink";//color is pink
        setBackground(Color.WHITE);//background color is white
        addMouseListener(this);//add mouseListener
        addKeyListener(this);//add keylistener
    }
    public void paintComponent( Graphics g )
    //paint component has a parameter of graphics g
    {
        super.paintComponent(g);//call the super's paintComponent
        int width = this.getWidth();//D&I int width as the width of mouse location
        int height = this.getHeight();//D&I int height as the height of mouse location
        if(color.equals("green")||color.equals("yellow"))
        //if color is green or yellow
            g.setColor(Color.GREEN);//set the color as green
        else if(color.equals("pink"))//if color is pink
            g.setColor(Color.PINK);//set color as pink
        g.fillRect(50,50,1000,500);//draw a filled in rectangle
        //top left corner at 50,50. width as 1000, height as 500
        if(color.equals("yellow"))//if the color is yellow
        {
			drawFlowers(g);//call drawFlowers, sending in graphics g
        }
        drawDirections(g);//call drawDirections, sending in graphics g
        requestFocusInWindow();//request the focus in the window
    }
    public void drawFlowers(Graphics g)//drawFlowers with a parameter of graphics g
    {
        g.setColor(Color.YELLOW);//set the color as yellow
        int x=60;//D&I int x as 60
        int y =60;//D&I int y as 60
        for(x=75;(x+50)<1050;x+=200)
        //for loop where x starts at 75, runs when x+50 is less than 1050 and x increments by 200
        {
			for(y=75;(y+50)<550;y+=200)
			//for loop where y starts at 75, runs when y+50 is less than 550 and y increments by 200
            {
				g.fillOval(x,y,50,50);//draw a filled in oval with top left corner as x,y
				//with width and height of 50
            }
        }
    }
    public void drawDirections(Graphics g)//drawDirections with a parameter of graphics g
    {
		g.setFont(new Font("serif",Font.ITALIC,50));
		//set font of serif italic with size 50
		g.setColor(Color.BLACK);//set the color as black
		g.drawRect(1100,50,350,200);
		//draw a rectangle top left corner at 1100,50. width as 350, height as 200
		g.drawString("Directions",1150,100);
		//drawString of directions with x starting value of 1150 and y baseline of 100
		g.setFont(new Font("serif",Font.PLAIN,20));
		//set font of serif plain with size 20
		g.drawString(" -Click and type % for water",1100,125);
		//drawString of directions to fill water with x starting value of 1100 and y baseline of 125
		g.drawString(" -Click and press UP button (^) for flowers",1100,175);
		//drawString of directions to get flowers with x starting value of 1100 and y baseline of 175
		g.drawString(" -Press SPACE to reset",1100,225);
		//drawString of directions to reset with x starting value of 1100 and y baseline of 225
	}
    public void mousePressed ( MouseEvent evt ) {}
    //mousePressed has a parameter of mousevent evt
    public void mouseReleased ( MouseEvent evt ) {}
    //mouseReleased has a parameter of mousevent evt
    public void mouseClicked ( MouseEvent evt )
    //mouseClicked has a parameter of mousevent evt
    {
        int xMouse = evt.getX();
        //D&I int xMouse as the x value of mouse when clicked
        int yMouse = evt.getY();
        //D&I int yMouse as the y value of mouse when clicked
        if ((50 < xMouse && xMouse < 1050) && (50 < yMouse && yMouse < (550) ))
        //if the x and y values of mouse is within the garden
            clicked = true;//set clicked as true
        else//else
            clicked=false;//set clicked as false
    }
    public void mouseEntered ( MouseEvent evt ) {}
    //mouseEntered has a parameter of mousevent evt
    public void mouseExited ( MouseEvent evt ) {}
    //mouseExited has a parameter of mousevent evt
    public void keyPressed(KeyEvent evt)
    //keyPressed has a parameter of keyevent evt
    {
        requestFocusInWindow();//request the focus in the window
        int code = evt.getKeyCode();
        //D&I int code as the code value of key pressed
        if(code == KeyEvent.VK_SPACE)
        //if code is the code of space
        {
            color="pink";//set color as pink
            repaint();//repaint calls the paint component again
        }
        else if(code == KeyEvent.VK_UP&&clicked&&color=="green")
        //else if code is code for up and clicked and color is green
        {
                color="yellow";//set color as yellow
                repaint();//repaint calls the paint component again
        }
    }
    public void keyTyped(KeyEvent evt)
    //keyTyped has a parameter of keyevent evt
    {
        requestFocusInWindow();//request focus in window
        char code = evt.getKeyChar();
        //D&I char code as the char of key typed
        if(clicked&&code=='%'&&color.equals("pink"))
        //if clicked and code is a char and color is pink
        {
            color="green";
            //color is green
            clicked=false;//clicked is false
            repaint();//repaint calls the paint component again
        }
    }
    public void keyReleased(KeyEvent evt) {}
    //keyReleased has a parameter of keyevent evt
}
