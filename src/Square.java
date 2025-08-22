import java.awt.*;
public class Square extends Shape{

    public Square(int x, int y){
        _width = (int) (Math.random() * 46) + 5;
        _length = _width;
        _x = x;
        _y = y;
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
        g.setColor(color);
        g.fillRect(_x, _y, _width, _length);
    }
    

}
