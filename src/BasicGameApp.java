//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable {
    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;


    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //
    Nemo nemo;
    Dory dory;
    Marlin marlin;
    Image background;





    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        setUpGraphics();

        //variable and objects
        //create (construct) the objects needed for the game
        //this is where i constructed the characters and added their images and sizes
        nemo = new Nemo(500,350,1.5,1.5,100,100);
        nemo.name = "Nemo Nemo";
        nemo.aliveImage = Toolkit.getDefaultToolkit().getImage("Nemo.jpeg");
        nemo.deadImage = Toolkit.getDefaultToolkit().getImage("Boom.png");

        dory = new Dory(100,200,2.5,2.5,200,300);
        dory.name = "Dory dory";
        dory.image = Toolkit.getDefaultToolkit().getImage("Dory.jpeg");

        marlin = new Marlin(100,200,3.5,3.5,200,300);
        marlin.name = "Marlin marlin";
        marlin.image = Toolkit.getDefaultToolkit().getImage("Marlin.jpeg");

        background = Toolkit.getDefaultToolkit().getImage("FishTank.jpeg");




    }
    // end BasicGameApp constructor
// this is the move function of each character
    public void moveThings() {
        //call the move() code for each object
        nemo.move();
        dory.move();
        marlin.move();

    }

    public void checkCollisions(){
        System.out.println(nemo.hitbox);
        System.out.println(dory.hitbox);
        if (nemo.hitbox.intersects(dory.hitbox)){
            nemo.isAlive = false; //this makes it so that when nemo touches dory nemo dies and changes the picture
            System.out.println("Dory hit Nemo");
            dory.dx=-dory.dx;
            dory.dy=-dory.dy;
            nemo.dx=-nemo.dx;
            nemo.dy=-nemo.dy;
            marlin.dx=-marlin.dx;
            marlin.dy=-marlin.dy;

        }
        if (nemo.hitbox.intersects(marlin.hitbox)) {
            nemo.isAlive = true; //when nemo hits marlin he becomes alive
        }

    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);

        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)
        g.drawImage(background, 0,0,WIDTH,HEIGHT,null);
        if(nemo.isAlive){
            g.drawImage(nemo.aliveImage,nemo.xpos,nemo.ypos,nemo.width,nemo.height,null);
        }
        else{
            g.drawImage(nemo.deadImage,nemo.xpos,nemo.ypos,nemo.width,nemo.height,null);
        }
        g.drawImage(dory.image,dory.xpos,dory.ypos,dory.width,nemo.height,null);
        g.drawImage(marlin.image,marlin.xpos,marlin.ypos,marlin.width,marlin.height,null);



        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }














    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            checkCollisions(); //Check for collisions
            render();  // paint the graphics
            pause(10); // sleep for 10 ms
        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}