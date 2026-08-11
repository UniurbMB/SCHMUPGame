package collisions;

import engine.Entity;

public abstract class CollisionObject {
	public float x, y;
	protected Entity parent;
	public abstract boolean isCollidingWith(CollisionObject other);
	
	public CollisionObject(Entity entity, float x, float y) {
		this.parent = entity;
		this.x = x; this.y = y;
	}
	
	public CollisionObject(float x, float y) {
		this.parent = new Entity(this);
		this.x = x; this.y = y;
	}
	
	public CollisionObject() {
		this(0.0f, 0.0f);
	}
	
	public final void setEntity(Entity entity) {
		this.parent = entity;
	}
}
