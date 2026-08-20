package engine.glfwBackend;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Optional;

import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;

import engine.Frame;
import engine.View;

public class Window implements View {
	
	private interface WindowResizeEvent{
		public void invoke(int width, int height);
	}
	
	private ArrayList<WindowResizeEvent> resizeEvents = new ArrayList<>();
	private Optional<WindowResizeEvent> fe = Optional.empty();
	public final int WINDOW_WIDTH;
	public final int WINDOW_HEIGHT;
	private int windowWidth, windowHeight;
	private final String WINDOW_TITLE;
	private long window;
	private final int WINDOW_FULL_SCREEN_WIDTH;
	private final int WINDOW_FULL_SCREEN_HEIGHT;
	private float r, g, b;
	
	public Window(int width, int height, String title, boolean resizable, boolean fullScreen) {
		this.WINDOW_WIDTH = width;
		this.WINDOW_HEIGHT = height;
		this.windowWidth = width;
		this.windowHeight = height;
		this.WINDOW_TITLE = title;
		this.r = 0.25f;
		this.g = 0.25f;
		this.b = 0.25f;
		
		GLFWErrorCallback.createPrint(System.err).set();
		
		if(!org.lwjgl.glfw.GLFW.glfwInit()) {
			throw new IllegalStateException("Could not initialize GLFW!");
		}
		
		glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
		glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
		glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
		glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
		
		int resize = GLFW_FALSE;
		if(resizable)resize = GLFW_TRUE;
		glfwWindowHint(GLFW_RESIZABLE, resize);
		
		long monitor = glfwGetPrimaryMonitor();
		
		this.window = glfwCreateWindow(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_TITLE, monitor, NULL);
		
		IntBuffer wbt = BufferUtils.createIntBuffer(4);
		IntBuffer hbt = BufferUtils.createIntBuffer(4);
		glfwGetWindowSize(window, wbt, hbt);
		int wt = wbt.get();
		int ht = hbt.get();
		
		this.WINDOW_FULL_SCREEN_WIDTH = wt;
		this.WINDOW_FULL_SCREEN_HEIGHT = ht;
		
		glfwDestroyWindow(this.window);
		
		if(!fullScreen)monitor = NULL;
		
		this.window = glfwCreateWindow(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_TITLE, monitor, NULL);
		
		glfwMakeContextCurrent(this.window);
		glfwShowWindow(this.window);
		
		GL.createCapabilities(true);
		IntBuffer w = BufferUtils.createIntBuffer(1);
		IntBuffer h = BufferUtils.createIntBuffer(1);
		glfwGetWindowSize(window, w, h);
		
		glfwSetFramebufferSizeCallback(window, (window, newWidth, newHeight) -> {
			glViewport(0, 0, newWidth, newHeight);
			this.windowWidth = newWidth;
			this.windowHeight = newHeight;
			this.resizeEvents.forEach(e -> e.invoke(newWidth, newHeight));
			this.fe.ifPresent(e -> e.invoke(newWidth, newHeight));
		});
		
	}
	
	public Window(int width, int height, String title, boolean fullScreen) {
		this(width, height, title, false, fullScreen);
	}
	
	public Window(int width, int height, String title) {
		this(width, height, title, true, false);
	}
	
	@Override
	public void render() {
		glfwSwapBuffers(window);
		glClearColor(r, g, b, 1.0f);
		glClear(GL_COLOR_BUFFER_BIT);
	}
	
	public long getWindow() {
		return this.window;
	}
	
	public boolean shouldClose() {
		return glfwWindowShouldClose(window);
	}
	
	public void setShouldClose(boolean c) {
		glfwSetWindowShouldClose(window, c);
	}
	
	public void destroy() {
		glfwDestroyWindow(window);
		glfwSetErrorCallback(null).free();
	}
	
	@Override
	public void setClearColor(float r, float g, float b) {
		this.validateInRange(r, 0.0f, 1.0f);
		this.validateInRange(g, 0.0f, 1.0f);
		this.validateInRange(b, 0.0f, 1.0f);
		this.r = r; this.g = g; this.b = b;
	}
	
	private void validateInRange(float n, float minVal, float maxVal) {
		if(minVal >= maxVal)throw new IllegalArgumentException("The minVal must be smaller than maxVal!");
		if(n < minVal || n > maxVal)
			throw new IllegalArgumentException("The provided " + n + " must stay within " + minVal + " - " + maxVal + " range!");
	}

	@Override
	public Frame newFrame(int pixelWidth, int pixelHeight,
			float scale, float percentagePadding,
			float r, float g, float b) {
		this.validateInRange(percentagePadding, 0.0f, 1.0f);
		this.validateInRange(r, 0.0f, 1.0f);
		this.validateInRange(g, 0.0f, 1.0f);
		this.validateInRange(b, 0.0f, 1.0f);
		if(pixelWidth < 0)throw new IllegalArgumentException("Width of a frame must be positive!");
		if(pixelHeight <= 0)throw new IllegalArgumentException("Height of a frame must be positive and not equal zero!");
		final float widthToHeightRatio = ((float)pixelWidth)/((float)pixelHeight);
		
		GlfwFrame frame = new GlfwFrame(this, pixelWidth, pixelHeight, 1, 1, scale, r, g, b);
		
		WindowResizeEvent e = (w, h) -> {
			float ratio = ((float)w) / ((float)h);
			if(widthToHeightRatio < ratio) {
				frame.setSize(((1.0f - percentagePadding)/ratio)*widthToHeightRatio, (1.0f - percentagePadding));
			}else {
				frame.setSize((1.0f - percentagePadding), ((1.0f - percentagePadding) * ratio) / widthToHeightRatio);
			}
		};
		this.fe = Optional.of(e);
		e.invoke(this.windowWidth, this.windowHeight);
		
		return frame;
	}
	
	public void setFullScreen(boolean fullScreen) {
		if(fullScreen) {
			glfwSetWindowMonitor(window, glfwGetPrimaryMonitor(),
					0, 0,
					this.WINDOW_FULL_SCREEN_WIDTH, 
					this.WINDOW_FULL_SCREEN_HEIGHT,
					GLFW_DONT_CARE);
		}else {
			glfwSetWindowMonitor(window, 0,
					this.WINDOW_FULL_SCREEN_WIDTH/4,
					this.WINDOW_FULL_SCREEN_HEIGHT/4,
					this.WINDOW_FULL_SCREEN_WIDTH/2,
					this.WINDOW_FULL_SCREEN_HEIGHT/2,
					GLFW_DONT_CARE);
		}
	}
	
	public int getWindowWidth() {return this.windowWidth;}
	public int getWindowHeight() {return this.windowHeight;}

}
