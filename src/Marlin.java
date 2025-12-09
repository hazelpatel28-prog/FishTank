import java.awt.*;

public class Marlin {
    String name;
    Image image;
    int xpos;
    int ypos;
    int speed;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;

    public Marlin(){
        hitbox = new Rectangle(xpos, ypos, width, height);
        //convention for making a rectangle
    }

    public Marlin(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput){
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    public void move() {
        xpos = xpos + (int) dx;
        ypos = ypos + (int) dy;
        /*if (xpos>=1000||xpos<=0){
            dx=-dx;

        }
        if (ypos>=700||ypos<=0) {
            dy=-dy;
        }*/
        if (xpos <= 0) {
            xpos=999;
        }
        if (xpos >= 1000) {
            xpos=1;
        }
        if (ypos <= 0 ) {
            ypos=699;

        }
        if (ypos >= 700 ) {
            ypos=1;

        }
        hitbox = new Rectangle (xpos,ypos,width,height);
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



