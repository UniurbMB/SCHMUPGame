package engine.glfwBackend;

import engine.Controller;
import engine.Terminator;
import engine.Time;
import engine.View;

public class GLFWBackend {
	
	private Window w;
	private KeyboardController c;
	private GlfwTime t;
	private GlfwTerminator term;
	
	public GLFWBackend(int width, int height, String title, boolean resizable, boolean fullScreen) {
		this.w = new Window(width, height, title, resizable, fullScreen);
		this.c = new KeyboardController(w.getWindow());
		this.t = new GlfwTime();
		this.term = new GlfwTerminator(w.getWindow());
	}
	
	public GLFWBackend(int width, int height, String title, boolean fullScreen) {
		this(width, height, title, false, fullScreen);
	}
	
	public GLFWBackend(int width, int height, String title) {
		this(width, height, title, true, false);
	}
	
	public View getView() {return this.w;}
	public Controller getController() {return this.c;}
	public Time getTime() {return this.t;}
	public Terminator getTerminator() {return this.term;}
	
	public boolean shouldClose() {return this.w.shouldClose();}
	
	public void destroy() {
		Sprite.destroy();
		Shader.defaultShader.destroy();
		GlfwFrame.destroy();
		w.destroy();
	}
}
