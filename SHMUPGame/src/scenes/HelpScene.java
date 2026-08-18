package scenes;

import collisions.EmptyCollider;
import engine.ControllerEventsInterface;
import engine.DummyEntity;
import engine.Entity;
import engine.Frame;
import engine.Scene;
import engine.VirtualControllerEvent;
import engine.glfwBackend.Sprite;

public class HelpScene extends Scene {

	Frame f;
	Entity helpText;
	ControllerEventsInterface events;
	
	@Override
	public void init() {
		this.f = this.game.getView().newFrame(1000, 1000, 1, 0.0306125f, 0.125f, 0.125f, 0.125f);
		this.helpText = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/Help.png"));
		this.helpText.getRenderObject().setSize(1, 0.85f);
		this.f.associate(helpText);
		this.events = this.game.pollEvents();
	}
	
	@Override
	public void update(float dt) {
		
		this.game.pollEvents();
		
		if(this.events.isTapped(VirtualControllerEvent.V_ESC)) {
			this.game.changeScene(new MainMenuScene());
		}
		this.f.draw();
		this.f.render();
	}
	
	@Override
	public void deinit() {
		this.f.destroyThis();
	}

}
