package collisions;

import engine.DummyEntity;

public class Circle extends CollisionObject{
	private float radius;
	
	public Circle(DummyEntity e, float x, float y, float radius) {
		super(e, x, y);
		this.validate(radius);
		this.radius = radius;
	}
	
	public Circle(DummyEntity e, float radius) {
		this(e, 0.0f, 0.0f, radius);
	}
	
	public Circle(float x, float y, float radius) {
		super(x, y);
		this.validate(radius);
		this.radius = radius;
	}
	
	public Circle(float radius) {
		this(0.0f, 0.0f, radius);
	}
	
	@Override
	public boolean collisionTest(CollisionObject other) {
		if(other instanceof Circle) {
			Circle c = (Circle)other;
			float dx = (this.parent.x + this.x) - (c.parent.x + c.x);
			float dy = (this.parent.y + this.y) - (c.parent.y + c.y);
			return dx * dx + dy * dy <= (this.radius + c.radius) * (this.radius + c.radius);
		}else if(other instanceof Rect) {
			Rect r = (Rect)other;
			Point p = new Point(
				Math.clamp(this.parent.x + this.x, r.parent.x + r.x - r.getWidth(), r.parent.x + r.x + r.getWidth()),
				Math.clamp(this.parent.y + this.y, r.parent.y + r.y - r.getHeight(), r.parent.y + r.y + r.getHeight())
			);
			return p.collisionTest(this);
		}
		return other.collisionTest(this);
	}
	
	public float getRadius() {return this.radius;}
	public void setRadius(float radius) {this.validate(radius);this.radius = radius;}

}
