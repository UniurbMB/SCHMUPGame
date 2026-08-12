package engine.glfwBackend;

import static org.lwjgl.glfw.GLFW.glfwGetTime;

import engine.Time;

public class GlfwTime implements Time {

	@Override
	public float getCurrent() {
		return (float)glfwGetTime();
	}

}
