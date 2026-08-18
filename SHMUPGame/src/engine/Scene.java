package engine;

import java.util.ArrayList;

public abstract class Scene implements Updatable{
	
	protected Model game;
	protected ArrayList<Entity> entities = new ArrayList<Entity>();
	protected ArrayList<Entity> entitiesToAdd = new ArrayList<Entity>();
	protected ArrayList<Entity> entitiesToRemove = new ArrayList<Entity>();
	
	public Scene(Model game) {
		this.game = game;
	}
	
	public Scene() {}
	
	public final void setModel(Model game) {
		this.game = game;
	}
	
	public final void addEntity(Entity e) {this.entitiesToAdd.add(e); e.setScene(this); e.setGame(game);}
	public final void removeEntity(Entity e) {this.entitiesToRemove.add(e);}
	public final void updateEntities(float dt) {
		this.entities.addAll(this.entitiesToAdd);
		this.entitiesToAdd.clear();
		this.entities.forEach(e -> e.update(dt));
		this.entitiesToRemove.forEach(e -> this.entities.remove(e));
		this.entitiesToRemove.clear();
	}
	
	public void init() {}
	public void deinit() {}
	public abstract void update(float dt);
	
}
