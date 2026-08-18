package game;

import collisions.Circle;
import engine.ControllerEventsInterface;
import engine.Entity;
import engine.Model;
import engine.Scene;
import engine.VirtualControllerEvent;
import engine.glfwBackend.Sprite;

public class Player extends Entity{

	private float speed;
	private float focusSpeed;
	private float shootDebounce = 0.0f;
	public final float DEBOUNCE_OFFSET = 0.06125f;
	private boolean invulnerable = false;
	private boolean respawning = false;
	private int health = 5;
	ControllerEventsInterface events;
	
	public Player(	float x, float y, float speed, float focusSpeed,
					Model game, Scene s) {
		super(x, y,
			new Circle(0.125f),
			Sprite.newOrDefault("res/player.png"),
			game, s);
		if(speed <= 0.0f)throw new IllegalArgumentException("Speed value must be above 0!");
		if(speed <= 0.0f)throw new IllegalArgumentException("Focus speed value must be above 0!");
		this.events = game.pollEvents();
		this.speed = speed;
		this.focusSpeed = focusSpeed;
	}

	@Override
	public void update(float dt) {
		this.shootDebounce += dt;
		if(!this.respawning) {
			float currentSpeed = (this.events.isHeld(VirtualControllerEvent.V_SHIFT))?this.getFocusSpeed():this.getSpeed();
			if(this.events.isHeld(VirtualControllerEvent.V_KEY_LEFT)) {
				this.x -= currentSpeed * dt;
				if(this.x < -24)this.x = -24;
			}
			if(this.events.isHeld(VirtualControllerEvent.V_KEY_RIGHT)) {
				this.x += currentSpeed * dt;
				if(this.x > 24)this.x = 24;
			}
			if(this.events.isHeld(VirtualControllerEvent.V_KEY_UP)) {
				this.y += currentSpeed * dt;
				if(this.y > 16)this.y = 16;
			}
			if(this.events.isHeld(VirtualControllerEvent.V_KEY_DOWN)) {
				this.y -= currentSpeed * dt;
				if(this.y < -16)this.y = -16;
			}
			if(this.events.isHeld(VirtualControllerEvent.V_SHOOT)) {
				this.shoot();
			}
			
		}else {
			this.y += this.speed * 2.0f * dt;
		}
	}
	
	public float getSpeed() {return this.speed;}
	public float getFocusSpeed() {return this.focusSpeed;}
	public float getShootDebounce() {return this.shootDebounce;}
	public int getHealth() {return this.health;}

	@Override
	public void collisionEvent(Entity other) {
		if(this.invulnerable)return;
		if(other instanceof EnemyBullet) {
			this.getDamaged();
		}
	}
	
	public void shoot() {
		if(this.shootDebounce > this.DEBOUNCE_OFFSET) {
			this.shootDebounce = 0;
			PlayerBullet b = new PlayerBullet(this.x, this.y);
			this.scene.addEntity(b);
			this.game.get().request(this.game.get().getCurrentTime() + 5, () -> {
				this.scene.removeEntity(b);
			});
		}
	}
	
	private void respawn() {
		this.game.get().request(this.game.get().getCurrentTime() + 0.75f, () -> {
			this.respawning = false;
		});
		this.game.get().request(this.game.get().getCurrentTime() + 4.0f, () -> {
			this.invulnerable = false;
		});
		this.invulnerable = true;
		this.respawning = true;
		this.x = 0.0f;
		this.y = -22.0f;
	}
	
	private void getDamaged() {
		this.health--;
		this.respawn();
	}

}
