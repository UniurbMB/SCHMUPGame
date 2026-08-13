package collisions;

import engine.DummyEntity;

public class Point extends CollisionObject{

	public Point(DummyEntity e, float x, float y) {
		super(e, x, y);
	}
	
	public Point(float x, float y) {
		super(x, y);
	}
	
	public Point(DummyEntity e) {
		super(e, 0, 0);
	}
	
	public Point() {
		super();
	}
	
	@Override
	public boolean collisionTest(CollisionObject other) {
		if(other instanceof Point) {
			return 	this.parent.x + this.x == other.parent.x + other.x &&
					this.parent.y + this.y == other.parent.y + other.y;
		}else if(other instanceof Rect) {
			Rect r = (Rect)other;
			return 	this.parent.x + this.x >= r.parent.x + r.x - r.getWidth() &&
					this.parent.x + this.x <= r.parent.x + r.x + r.getWidth() &&
					this.parent.y + this.y >= r.parent.y + r.y - r.getHeight()&&
					this.parent.y + this.y <= r.parent.y + r.y + r.getHeight();
		}else if(other instanceof Circle) {
			Circle c = (Circle)other;
			float dx = (this.parent.x + this.x) - (c.parent.x + c.x);
			float dy = (this.parent.y + this.y) - (c.parent.y + c.y);
			return dx * dx + dy * dy <= c.getRadius() * c.getRadius();
		}else return false;
	}
	
}
