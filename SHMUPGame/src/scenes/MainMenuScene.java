package scenes;

import collisions.Circle;
import collisions.QuadTree;
import collisions.Rect;
import engine.ControllerEventsInterface;
import engine.DummyEntity;
import engine.Entity;
import engine.Scene;
import engine.VirtualControllerEvent;
import engine.glfwBackend.Sprite;

public class MainMenuScene extends Scene{

	float SPEED = 1.0f;
	Entity e, e2, e3, e4;
	QuadTree t;
	
	@Override
	public void init() {
		t = new QuadTree(8, 2, new Rect());
		
		this.e = new DummyEntity(new Rect(0.25f, 0.25f), new Sprite());
		e.getRenderObject().setSize(0.25f, 0.25f);
		
		this.e.y = 0.75f;
		
		this.e2 = new DummyEntity(new Rect(0.25f, 0.25f), new Sprite());
		//this.e2 = new DummyEntity(new Circle(0.125f), new Sprite());
		e2.getRenderObject().setSize(0.25f, 0.25f);
		e2.x = -0.5f;
		t.add(e2);
		
		this.e3 = new DummyEntity(new Circle(0.25f), Sprite.newOrDefault("res/bullet.png"));
		e3.getRenderObject().setSize(0.25f, 0.25f);
		e3.x = 0.5f;
		t.add(e3);
		
		this.e4 = new DummyEntity(new Rect(0.125f, 0.125f), new Sprite());
		e4.getRenderObject().setSize(0.125f, 0.125f);
		e4.y = -0.5f;
		t.add(e4);
	}
	
	@Override
	public void update(float dt) {
		e.render();
		e2.render();
		e3.render();
		e4.render();
		
		//if(e.isCollidingWith(e2))((Sprite)e.getRenderObject()).setColor(1, 0, 0);
		//else ((Sprite)e.getRenderObject()).setColor(1, 1, 1);
		
		if(t.singleObjectCollision(e.getCollider()))((Sprite)e.getRenderObject()).setColor(1, 0, 0);
		else ((Sprite)e.getRenderObject()).setColor(1, 1, 1);
		
		ControllerEventsInterface events = this.game.pollEvents();
		if(events.isTapped(VirtualControllerEvent.V_ESC)) {
			game.terminate();
		}
		//if(events.isHeld(VirtualControllerEvent.V_KEY_DOWN)) {
		//	System.out.println("Nice!");
		//}
		//if(events.isTapped(VirtualControllerEvent.V_KEY_UP)) {
		//	if(events.isHeld(VirtualControllerEvent.V_SHIFT))System.out.println("WAOW");
		//	else System.out.println("waow");
		//}
		if(events.isHeld(VirtualControllerEvent.V_KEY_LEFT)) {
			this.e.x -= SPEED * dt;
		}
		if(events.isHeld(VirtualControllerEvent.V_KEY_RIGHT)) {
			this.e.x += SPEED * dt;
		}
		if(events.isHeld(VirtualControllerEvent.V_KEY_UP)) {
			this.e.y += SPEED * dt;
		}
		if(events.isHeld(VirtualControllerEvent.V_KEY_DOWN)) {
			this.e.y -= SPEED * dt;
		}
		
	}

}
