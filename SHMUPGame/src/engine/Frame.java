package engine;

import rendering.RenderObject;

public interface Frame{
	public void render();
	public void draw();
	public void associate(Entity e);
	public void associate(RenderObject o);
	public void setClearColor(float r, float g, float b);
}
