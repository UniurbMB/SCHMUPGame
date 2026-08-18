package scenes;

import java.util.Random;

import collisions.*;
import engine.*;
import engine.glfwBackend.Sprite;
import game.*;

public class GameScene extends Scene {

	Random r = new Random();
	QuadTree collisionEnironment = new QuadTree(new Rect(24, 16));
	Frame gameFrame;
	Player p;
	Enemy en;
	EnemyBullet b;
	ControllerEventsInterface events;
	Entity healthText;
	Entity[] healthBobs = new Entity[5];
	float enemySpawnDebounce = 0.0f;
	final float ENEMY_SPAWN_DEBOUNCE_OFFSET = 5.125f;
	
	@Override
	public void init() {
		
		this.events = this.game.pollEvents();
		
		this.gameFrame = this.game.getView().newFrame(1500, 1000, 0.0625f, 0.0306125f, 0, 0, 0);
		
		this.healthText = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/Health.png"));
		this.healthText.getRenderObject().setSize(4, 1.5f);
		this.healthText.x = -20;
		this.healthText.y = -14.5f;

		for(int i = 0; i < healthBobs.length; i++) {
			this.healthBobs[i] = new DummyEntity(new EmptyCollider(), new Sprite());
			((Sprite)this.healthBobs[i].getRenderObject()).setColor(0.95f, 0, 0);
			this.healthBobs[i].x = -15 + 3 * i;
			this.healthBobs[i].y = -15.0f;
			this.gameFrame.associate(this.healthBobs[i]);
		}
		
		this.p = new Player(0, -10, 10, 4,
				this.game, this);
		//this.b = new EnemyBullet(6, 0, 0, 0, 0.75f);
		
		this.en = new Enemy(0, 0, this.game, this);
		
		this.entities.add(p);
		//this.entities.add(b);
		this.entities.add(en);
		
		
		//this.gameFrame.associate(p);
		//this.gameFrame.associate(b);
		//this.gameFrame.associate(en);
		this.gameFrame.associate(healthText);
	}
	
	@Override
	public void update(float dt) {
		
		this.enemySpawnDebounce += dt;
		
		if(this.enemySpawnDebounce >= this.ENEMY_SPAWN_DEBOUNCE_OFFSET) {
			this.enemySpawnDebounce = 0;
			this.addEntity(new Enemy(
					this.r.nextFloat(-20, 20),
					this.r.nextFloat(0, 12),
					this.game, this
					));
		}
		
		if(this.p.getHealth() < 0) {this.game.changeScene(new MainMenuScene());}
		
		this.game.pollEvents();
		
		this.entities.forEach(e -> {
			this.collisionEnironment.add(e);
			this.gameFrame.associate(e);
		});
		
		this.collisionEnironment.testAllCollisions();
		for(int i = 0; i < this.healthBobs.length; i++) {
			if(this.p.getHealth() > i)this.healthBobs[i].visible = true;
			else this.healthBobs[i].visible = false;
		}
		
		if(this.events.isTapped(VirtualControllerEvent.V_ESC)) {
			this.game.changeScene(new MainMenuScene());
		}

		this.gameFrame.draw();
		this.gameFrame.render();
		
		this.entities.forEach(e -> {
			this.collisionEnironment.remove(e);
			this.gameFrame.disassociate(e);
		});
		
	}
	
	@Override
	public void deinit() {
		this.gameFrame.destroyThis();
	}

}
