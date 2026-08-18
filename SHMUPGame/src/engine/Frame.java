package engine;

import rendering.RenderObject;

public interface Frame{
	public void render();
	public void draw();
	public void associate(Entity e);
	public void associate(RenderObject o);
	public void disassociate(Entity e);
	public void setClearColor(float r, float g, float b);
	public Frame newSubFrame(int pixelWidth, int pixelHeight,
			float scale, float x, float y, float width, float height,
			float r, float g, float b);
	public void destroyThis();
}
