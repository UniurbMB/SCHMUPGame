package collisions;

public abstract class CollisionObject {
	public float x,  y;
	public abstract boolean isCollidingWith(CollisionObject other);
}
