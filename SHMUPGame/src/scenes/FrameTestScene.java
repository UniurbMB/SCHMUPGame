package scenes;

import collisions.EmptyCollider;
import engine.DummyEntity;
import engine.Entity;
import engine.Frame;
import engine.Scene;
import engine.glfwBackend.GlfwFrame;
import engine.glfwBackend.Sprite;
import engine.glfwBackend.Window;

public class FrameTestScene extends Scene{

	GlfwFrame f;
	Entity e1, e2;
	
	@Override
	public void init() {
		Window w  = (Window)this.game.getView();
		f = (GlfwFrame)w.newFrame(1000, 1500, 0.5f, 0.125f, 0.125f, 0.125f, 0.125f);
		e1 = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/enemyBullet.png"));
		//((Sprite)e1.getRenderObject()).setColor(0, 1, 0);
		e1.getRenderObject().setSize(0.25f, 0.25f);
		e2 = new DummyEntity(new EmptyCollider(), new Sprite(0.125f, 0.125f));
		e2.x = -0.5f;
		f.associate(e1); f.associate(e2);
	}
	
	@Override
	public void update(float dt) {
		f.draw();
		f.render();
	}

}
