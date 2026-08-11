package collisions;

import engine.Entity;

public class Point extends CollisionObject{

	public Point(Entity e, float x, float y) {
		super(e, x, y);
	}
	
	public Point(float x, float y) {
		super(x, y);
	}
	
	public Point(Entity e) {
		super(e, 0, 0);
	}
	
	public Point() {
		super();
	}
	
	@Override
	public boolean isCollidingWith(CollisionObject other) {
		if(other instanceof Point) {
			return this.x == other.x && this.y == other.y;
		}else if(other instanceof Rect) {
			Rect r = (Rect)other;
			return 	this.x >= r.x - r.width / 2.0f &&
					this.x <= r.x + r.width / 2.0f &&
					this.y >= r.y - r.height / 2.0f &&
					this.y <= r.y + r.height / 2.0f;
		}else if(other instanceof Circle) {
			Circle c = (Circle)other;
			float dx = this.x - c.x;
			float dy = this.y - c.y;
			return dx * dx + dy * dy <= c.radius * c.radius;
		}else return false;
	}
	
}
