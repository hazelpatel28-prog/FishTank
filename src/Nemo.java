import java.awt.*;

public class Nemo {
    String name;
    Image aliveImage;
    Image deadImage;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;
    boolean isAlive = true;
    //these are all my variables

    public Nemo(){
        hitbox = new Rectangle(xpos, ypos, width, height);
        //convention for making a rectangle
    }

    public Nemo(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput){
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos, ypos, width, height);
    }
//setting position
    public void move() {
        xpos = xpos + (int) dx;
        ypos = ypos + (int) dy;
        /*if (xpos>=1000||xpos<=0){
            dx=-dx;

        }
        if (ypos>=700||ypos<=0) {
            dy=-dy;
        }*/
        if (xpos >= 900){
            xpos=1;
        }
        if (ypos >= 600) {
            ypos=1;

        }
        if(xpos<=0){
            xpos=899;

        }
        if(ypos<=0){
            ypos=599;
        }
        hitbox = new Rectangle(xpos,ypos,width,height);
    }

    /*
    public void move(char key){
        if (key == 'a') xpos -=speed;
        else if (key == 'd') xpos += speed;
        else if (key == 'w') ypos += speed;
        else if (key == 's') ypos -= speed;
    }
    */
    public static void main(String[] args) {

    }
}


