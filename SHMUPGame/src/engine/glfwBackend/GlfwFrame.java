package engine.glfwBackend;

import static org.lwjgl.opengl.GL33.*;

import java.nio.ByteBuffer;
import java.util.ArrayList;

import engine.Entity;
import engine.Frame;
import rendering.RenderObject;

public class GlfwFrame extends Sprite implements Frame{
	
	private ArrayList<RenderObject> objectsToRender = new ArrayList<>();
	private static ArrayList<GlfwFrame> frames = new ArrayList<>();
	private int textureId;
	private int frameBufferId;
	private float r, g, b;
	private float scale;
	private int pixelWidth; private int pixelHeight;
	private Window w;
	
	protected GlfwFrame(Window w, int pixelWidth, int pixelHeight, float width, float height, float scale, float r, float g, float b) {
		super();
		
		this.textureId = glGenTextures();
		this.frameBufferId = glGenFramebuffers();
		glBindFramebuffer(GL_FRAMEBUFFER, this.frameBufferId);
		
		this.w = w;
		this.pixelWidth = pixelWidth; this.pixelHeight = pixelHeight;
		this.width = width; this.height = height;
		this.r = r; this.g = g; this.b = b;
		this.scale = scale;
		
		glBindTexture(GL_TEXTURE_2D, this.textureId);
		glTexImage2D(GL_TEXTURE_2D, 0, GL_RGB, this.pixelWidth, this.pixelHeight, 0, GL_RGB, GL_UNSIGNED_BYTE, (ByteBuffer)null);
		
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
		glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
		
		glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, this.textureId, 0);
		
		glBindFramebuffer(GL_FRAMEBUFFER, 0);
		
	}
	
	protected GlfwFrame(Window w, int pixelWidth, int pixelHeight, float scale, float r, float g, float b) {
		this(w, pixelWidth, pixelHeight, 1, 1, scale, r, g, b);
	}
	
	protected GlfwFrame(Window w, int pixelWidth, int pixelHeight, float width, float height, float scale) {
		this(w, pixelWidth, pixelHeight, width, height, scale, 0.125f, 0.125f, 0.125f);
	}
	
	protected GlfwFrame(Window w, int pixelWidth, int pixelHeight, float scale) {
		this(w, pixelWidth, pixelHeight, 1, 1, scale);
	}
	
	protected GlfwFrame(Window w, int pixelWidth, int pixelHeight) {
		this(w, pixelWidth, pixelHeight, 1);
	}
	
	public void render() {
		float tr = this.r;
		float tg = this.g;
		float tb = this.b;
		this.r = 1; this.g = 1; this.b = 1;
		super.textureId = this.textureId;
		super.render();
		this.r = tr; this.g = tg; this.b = tb;
	}
	
	public void draw() {
		glBindFramebuffer(GL_FRAMEBUFFER, this.frameBufferId);
		glViewport(0, 0, this.pixelWidth, this.pixelHeight);
		glClearColor(this.r, this.g, this.b, 1.0f);
		glClear(GL_COLOR_BUFFER_BIT);
		float t = RenderObject.scale;
		RenderObject.scale = this.scale;
		
		this.objectsToRender.forEach(o -> o.render());
		
		glBindFramebuffer(GL_FRAMEBUFFER, 0);
		glViewport(0, 0, this.w.getWindowWidth(), this.w.getWindowHeight());
		RenderObject.scale = t;
	}
	
	public void setClearColor(float r, float g, float b) {
		if(r < 0.0f || r > 1.0f)throw new IllegalArgumentException("Red must be within 0.0f - 1.0f!");
		if(g < 0.0f || g > 1.0f)throw new IllegalArgumentException("Green must be within 0.0f - 1.0f!");
		if(b < 0.0f || b > 1.0f)throw new IllegalArgumentException("Blue must be within 0.0f - 1.0f!");
		this.r = r; this.g = g; this.b = b;
	}

	@Override
	public void associate(Entity e) {this.associate(e.getRenderObject());}

	@Override
	public void associate(RenderObject r) {
		this.objectsToRender.add(r);
		//System.out.print(r + "\n" + this.objectsToRender.size());
	}
	
	public void destroyThis() {
		glDeleteTextures(this.textureId);
		glDeleteFramebuffers(this.frameBufferId);
		GlfwFrame.frames.remove(this);
	}
	
	static void destroy() {
		GlfwFrame.frames.forEach(f -> {glDeleteTextures(f.textureId);glDeleteFramebuffers(f.frameBufferId);});
		GlfwFrame.frames.clear();
	}
	
}
