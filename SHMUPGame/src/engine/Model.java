package engine;

public interface Model {
	public void changeScene(Scene s);
	ControllerEventsInterface pollEvents();
	public void terminate();
	public View getView();
}
