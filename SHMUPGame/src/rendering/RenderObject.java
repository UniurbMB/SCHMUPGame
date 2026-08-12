package rendering;

import engine.Entity;

public abstract class RenderObject {
	
	private Entity parent;
	public abstract void render();

	public void setEntity(Entity entity) {
		this.parent = entity;
	}
}
