import java.awt.*;

public class Circle extends Shape{
    int _radius, _diameter;

    public Circle(int x, int y){
        _radius = (int) (Math.random() * 46) + 5;
        _diameter = _radius * 2;
        _width = _diameter;
        _length = _diameter;
        _x = x;
        _y = y;
        _dx = (int) ((Math.random() * 8) - 3);
        _dy = (int) ((Math.random() * 8) - 3);
        int red = (int) (Math.random() * 256);
        int green = (int) (Math.random() * 256);
        int blue = (int) (Math.random() * 256);
        color = new Color(red, green, blue);
        this.box = new Shape.BoundingBox(_x, _y, _width, _length);
    }
    @Override
    public void draw(Graphics g){
        g.setColor(color);
        g.fillOval(_x, _y, _diameter, _diameter);
    }
        
}
