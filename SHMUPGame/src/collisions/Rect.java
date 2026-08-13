package collisions;

import org.joml.Vector2f;

import engine.DummyEntity;

public class Rect extends CollisionObject{
	
	private float width, height;
	
	public Rect(DummyEntity e, float x, float y, float width, float height) {
		super(e, x, y);
		this.validate(width);
		this.validate(height);
		this.width = width;
		this.height = height;
	}
	
	public Rect(float x, float y, float width, float height) {
		super(x, y);
		this.validate(width);
		this.validate(height);
		this.width = width;
		this.height = height;
	}
	
	public Rect(DummyEntity e, float width, float height) {
		this(e, 0.0f, 0.0f, width, height);
	}
	
	public Rect(float width, float height) {
		this(0.0f, 0.0f, width, height);
	}
	
	public Rect() {
		this(1.0f, 1.0f);
	}
	
	@Override
	public boolean collisionTest(CollisionObject other) {
		if(other == this)return false;
		if(other instanceof Rect) {
			Rect t = (Rect)other;
			Point p = new Point(
					Math.clamp(t.parent.x + t.x, this.parent.x + this.x - this.width, this.parent.x + this.x + this.width),
					Math.clamp(t.parent.y + t.y, this.parent.y + this.y - this.height, this.parent.y + this.y + this.height)
				);
			return p.isCollidingWith(t);
		}else return other.collisionTest(this);
	}
	
	public float getWidth() {return this.width;}
	public float getHeight() {return this.height;}
	public Vector2f getSize() {return new Vector2f(this.width, this.height);}
	public void setWidth(float width) {this.validate(width);this.width = width;}
	public void setHeight(float height) {this.validate(height);this.height = height;}
	public void setSize(Vector2f size) {this.setWidth(size.x);this.setHeight(size.y);}

}
