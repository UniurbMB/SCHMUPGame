package game;

import collisions.Rect;
import engine.Entity;
import engine.glfwBackend.Sprite;

public class PlayerBullet extends Entity{
	
	private float vy = 12.5f;

	public PlayerBullet(float x, float y) {
		super(x, y,
			new Rect(0.4f, 0.5f), Sprite.newOrDefault("res/playerBullet.png"));
		this.r.setSize(0.4f, 0.5f);
	}

	@Override
	public void update(float dt) {
		this.y += this.vy * dt;
	}

}
