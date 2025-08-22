import java.awt.*;

public abstract class Shape {
    Color color;
    int _width, _length, _x, _y, _dx, _dy, _dxSave, _dySave;
    BoundingBox box;

    public void draw(Graphics g){}
    public void move(){
        if (_x <= 0 || _x + box.width() > Main.windowWidth - 190) {
            _dx = -_dx;
            _dxSave = _dx;
        }
        if (_y <= 0 || _y + box.length() > Main.windowHeight -30) {
            _dy = -_dy;
            _dySave = _dy;
        }
        for(Shape shp: Main.shapes){
            if (!this.equals(shp)) {
                this.checkCollision(shp);
            }
        }
        _x += _dx * Main.speed;
        _y += _dy * Main.speed;
        this.box = new Shape.BoundingBox(_x, _y, _width, _length);
    }
    public void checkCollision(Shape other){
        if (this.box.intersects(other.box)) {
            int tempdx = this._dx;
            int tempdy = this._dy;
            this._dx = other._dx;
            this._dy = other._dy;
            other._dx = tempdx;
            other._dy = tempdy;
            _dxSave = _dx;
            _dySave = _dy;
        }
    }
    public record BoundingBox(int x, int y, int width, int length){
        public boolean intersects(BoundingBox other) {
            return x < other.x + other.width &&
                   x + width > other.x &&
                   y < other.y + other.length &&
                   y + length > other.y;
        }
    }


}
