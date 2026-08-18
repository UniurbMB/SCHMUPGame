package game;

import collisions.Circle;
import engine.Entity;
import engine.Model;
import engine.Scene;
import engine.glfwBackend.Sprite;

public class Enemy extends Entity{

	private int health = 30;
	private float shootDebounce = -1.25f;
	public final float SHOOT_DEBOUNCE_OFFSET = 0.35f;
	
	public Enemy(float x, float y, Model game, Scene s) {
		super(x, y,
				new Circle(1),
				Sprite.newOrDefault("res/enemy.png"),
				game, s);
	}

	@Override
	public void update(float dt) {
		this.shootDebounce += dt;
		if(this.shootDebounce > this.SHOOT_DEBOUNCE_OFFSET) {this.shootDebounce = 0; this.shoot();}
	}
	
	private void shoot() {
		this.spawnBullet(0, -8);
		this.spawnBullet(0, 8);
		this.spawnBullet(8, 0);
		this.spawnBullet(-8, 0);
		
		this.spawnBullet(-4, -4);
		this.spawnBullet(4, -4);
		this.spawnBullet(-4, 4);
		this.spawnBullet(4, 4);
	}
	
	private void spawnBullet(float vx, float vy) {
		EnemyBullet b = new EnemyBullet(this.x, this.y, vx, vy, 0.75f);
		this.scene.addEntity(b);
		this.game.get().request(this.game.get().getCurrentTime() + 8, () -> this.scene.removeEntity(b));
	}

	@Override
	public void collisionEvent(Entity other) {
		if(other instanceof PlayerBullet) {
			this.health--; this.scene.removeEntity(other);
			if(this.health <= 0)this.scene.removeEntity(this);
		}
	}

}
