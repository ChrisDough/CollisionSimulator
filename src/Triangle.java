import java.awt.*;

public class Triangle extends Shape{
    
    public Triangle(int x, int y){
        _x = x;
        _y = y;
        _width = (int) (Math.random() * 46) + 5;
        _length = (int) (Math.random() * 41) + 10;
        _dx = (int) ((Math.random() * 8) - 3);
        _dy = (int) ((Math.random() * 8) - 3);
        _dxSave = _dx;
        _dySave = _dy;
        int red = (int) (Math.random() * 256);
        int green = (int) (Math.random() * 256);
        int blue = (int) (Math.random() * 256);
        color = new Color(red, green, blue);
        this.box = new Shape.BoundingBox(_x, _y, _width, _length);
    }
    @Override
    public void draw(Graphics g){
        int[] xPoints = {_x, _x + _width / 2, _x + _width};
        int[] yPoints = {_y + _length, _y, _y + _length};

        g.setColor(color);
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
