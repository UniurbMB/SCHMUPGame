package engine;

import org.joml.Matrix4f;

import collisions.CollisionObject;
import rendering.EmptyRenderObject;
import rendering.RenderObject;

public abstract class Entity implements Updatable{
	private CollisionObject collider;
	private RenderObject r;
	public boolean visible = true;
	public float x, y;
	
	public Entity(float x, float y, CollisionObject collider, RenderObject r) {
		this.x = x; this.y = y;
		this.collider = collider;
		this.r = r;
		this.collider.setEntity(this);
		this.r.setEntity(this);
	}
	
	public Entity(CollisionObject collider, RenderObject r) {
		this(0.0f, 0.0f, collider, r);
	}
	
	public Entity(CollisionObject collider) {
		this(0, 0, collider, new EmptyRenderObject());
	}
	
	public boolean isCollidingWith(Entity e) {
		if(e == this)return false;
		return this.collider.isCollidingWith(e.collider);
	}
	
	public boolean isCollidingWith(CollisionObject o) {
		return this.collider.isCollidingWith(o);
	}

	public final CollisionObject getCollider() {return this.collider;}
	public final RenderObject getRenderObject() {return this.r;}
	public final float getX() {return this.x;}
	public final float getY() {return this.y;}

	public void collisionEvent(Entity other) {
		//System.out.println(this + " is colliding with " + other);
	}
	
	public final void render() {if(this.visible)this.r.render();}
	
	@Override
	public abstract void update(float dt);

	public final void render(Matrix4f projection) {if(this.visible)this.r.render(projection);}
	
}
