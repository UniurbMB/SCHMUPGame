package engine;

public interface View {
	public void render();
	public void setClearColor(float r, float g, float b);
	public Frame newFrame(int pixelWidth, int pixelHeight,
			float scale, float percentagePadding,
			float r, float g, float b);
}
