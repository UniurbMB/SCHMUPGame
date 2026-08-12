package collisions;

import engine.DummyEntity;

public class Rect extends CollisionObject{
	
	public float width, height;
	
	public Rect(DummyEntity e, float x, float y, float width, float height) {
		super(e, x, y);
		this.width = width;
		this.height = height;
	}
	
	public Rect(float x, float y, float width, float height) {
		super(x, y);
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
			boolean xAxisCheck = this.parent.x + this.x - this.width/2.0f <=
					t.parent.x + t.x + t.width/2.0f
					&&
					this.parent.x + this.x + this.width/2.0f >=
					t.parent.x + t.x - t.width/2.0f;
					
			boolean yAxisCheck = this.parent.y + this.y - this.height/2.0f <=
					t.parent.y + t.y + t.height/2.0f
					&&
					this.parent.y + this.y + this.height/2.0f >=
					this.parent.y + t.y - t.height/2.0f;
			return xAxisCheck && yAxisCheck;
		}else return other.collisionTest(this);
	}

}
