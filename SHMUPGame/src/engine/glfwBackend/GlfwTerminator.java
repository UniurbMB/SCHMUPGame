package engine.glfwBackend;

import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;

import engine.Terminator;

public class GlfwTerminator implements Terminator{
	
	private long window;
	
	public GlfwTerminator(long window) {
		this.window = window;
	}
	
	public void terminate() {
		glfwSetWindowShouldClose(window, true);
	}
}
