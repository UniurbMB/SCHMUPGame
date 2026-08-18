package engine;

import java.util.Optional;

import org.joml.Matrix4f;

import collisions.CollisionObject;
import rendering.EmptyRenderObject;
import rendering.RenderObject;

public abstract class Entity implements Updatable{
	protected Optional<Model> game;
	protected Scene scene;
	protected CollisionObject collider;
	protected RenderObject r;
	public boolean visible = true;
	public float x, y;
	
	public Entity(float x, float y, CollisionObject collider, RenderObject r, Model game, Scene scene) {
		this.game = Optional.ofNullable(game);
		this.scene = scene;
		this.x = x; this.y = y;
		this.collider = collider;
		this.r = r;
		this.collider.setEntity(this);
		this.r.setEntity(this);
	}
	
	public Entity(float x, float y, CollisionObject collider, RenderObject r, Model game) {
		this(x, y, collider, r, game, null);
	}
	
	public Entity(float x, float y, CollisionObject collider, RenderObject r) {
		this(x, y, collider, r, null);
	}
	
	public Entity(CollisionObject collider, RenderObject r) {
		this(0.0f, 0.0f, collider, r);
	}
	
	public Entity(CollisionObject collider) {
		this(0, 0, collider, new EmptyRenderObject());
	}
	
	public final boolean isCollidingWith(Entity e) {
		if(e == this)return false;
		return this.collider.isCollidingWith(e.collider);
	}
	
	public final boolean isCollidingWithAndInvoke(Entity e) {
		if(e == this)return false;
		if(!this.isCollidingWith(e))return false;
		this.collisionEvent(e);
		return true;
	}
	
	public final boolean isCollidingWith(CollisionObject o) {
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
	public final void setScene(Scene s) {this.scene = s;}
	public final void setGame(Model game) {this.game = Optional.of(game);}
	
}
