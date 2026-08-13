package main;

import engine.Game;
import engine.glfwBackend.GLFWBackend;
import scenes.*;

public class Main {

	public static void main(String[] args) {
		GLFWBackend b = new GLFWBackend(1280, 768, "Hello, world!", true, false);
		Game g = new Game(new FrameTestScene(), b.getController(), b.getView(), b.getTime(), b.getTerminator());
		while(!b.shouldClose()) {
			g.run();
		}
		b.destroy();
	}

}
