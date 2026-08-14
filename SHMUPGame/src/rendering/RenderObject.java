package rendering;

import org.joml.Matrix4f;

import engine.Entity;

public abstract class RenderObject {
	
	public static float scale = 1.0f;
	protected Entity parent;
	public float width = 1.0f, height = 1.0f;
	
	public RenderObject(Entity e, float width, float height) {
		this.parent = e;
		this.width = width;
		this.height = height;
	}
	
	public RenderObject(float width, float height) {
		this(null, width, height);
	}
	
	public RenderObject() {
		this(1, 1);
	}
	
	public abstract void render();
	public void render(Matrix4f projection) {this.render();}

	public void setEntity(Entity entity) {this.parent = entity;}
	
	public Entity getEntity() {return this.parent;}
	
	public final void setSize(float width, float height) {this.width = width; this.height = height;}
}
