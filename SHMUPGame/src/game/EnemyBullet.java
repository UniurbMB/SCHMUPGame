package game;

import collisions.Circle;
import engine.Entity;
import engine.glfwBackend.Sprite;

public class EnemyBullet extends Entity{

	private float vx, vy;
	
	public EnemyBullet(float x, float y, float vx, float vy, float radius) {
		super(x, y, new Circle(radius / 4.0f), Sprite.newOrDefault("res/enemyBullet.png"));
		this.r.setSize(radius, radius);
		this.vx = vx; this.vy = vy;
	}

	@Override
	public void update(float dt) {
		this.x += this.vx * dt;
		this.y += this.vy * dt;
	}

}
