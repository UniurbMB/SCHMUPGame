package collisions;

import engine.DummyEntity;
import engine.Entity;

public abstract class CollisionObject {
	
	public float x, y;
	protected Entity parent;
	
	
	public final boolean isCollidingWith(CollisionObject other) {
		if(this.collisionTest(other)) {this.parent.collisionEvent(other.parent);return true;}
		return false;
	}
	
	protected abstract boolean collisionTest(CollisionObject other);
	
	public CollisionObject(Entity entity, float x, float y) {
		this.parent = entity;
		this.x = x; this.y = y;
	}
	
	public CollisionObject(float x, float y) {
		this.parent = new DummyEntity(this);
		this.x = x; this.y = y;
	}
	
	public CollisionObject() {
		this(0.0f, 0.0f);
	}
	
	public final void setEntity(Entity entity) {
		this.parent = entity;
	}
	
	protected final void validate(float in) {
		if(in < 0.0f)throw new IllegalArgumentException(in + " must be a positive value!");
	}
	
}
