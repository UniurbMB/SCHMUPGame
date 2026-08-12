package engine;

public abstract class Scene implements Updatable{
	
	protected Model game;
	
	public Scene(Model game) {
		this.game = game;
	}
	
	public Scene() {}
	
	public final void setModel(Model game) {
		this.game = game;
	}
	
	public void init() {}
	public abstract void update(float dt);
	
}
