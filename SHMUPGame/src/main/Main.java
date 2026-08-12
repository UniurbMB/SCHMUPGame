package main;

import engine.Game;
import engine.glfwBackend.GLFWBackend;
import scenes.MainMenuScene;

public class Main {

	public static void main(String[] args) {
		GLFWBackend b = new GLFWBackend(1280, 768, "Hello, world!", false);
		Game g = new Game(new MainMenuScene(), b.getController(), b.getView(), b.getTime(), b.getTerminator());
		while(!b.shouldClose()) {
			g.run();
		}
		b.destroy();
	}

}
