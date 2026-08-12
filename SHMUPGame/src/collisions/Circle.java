package collisions;

import engine.DummyEntity;

public class Circle extends CollisionObject{
	public float radius;
	
	public Circle(DummyEntity e, float x, float y, float radius) {
		super(e, x, y);
		this.radius = radius;
	}
	
	public Circle(DummyEntity e, float radius) {
		this(e, 0.0f, 0.0f, radius);
	}
	
	public Circle(float x, float y, float radius) {
		super(x, y);
		this.radius = radius;
	}
	
	public Circle(float radius) {
		this(0.0f, 0.0f, radius);
	}
	
	@Override
	public boolean collisionTest(CollisionObject other) {
		if(other instanceof Circle) {
			Circle c = (Circle)other;
			float dx = this.x - c.x;
			float dy = this.y - c.y;
			return dx * dx + dy * dy <= (this.radius + c.radius) * (this.radius + c.radius);
		}else if(other instanceof Rect) {
			Rect r = (Rect)other;
			Point p = new Point(
				Math.clamp(this.x, r.x - r.width/2.0f, r.x + r.width/2.0f),
				Math.clamp(this.y, r.y - r.height/2.0f, r.y + r.height/2.0f)
			);
			return p.collisionTest(this);
		}
		return other.collisionTest(this);
	}

}
