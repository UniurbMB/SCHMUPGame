package engine;

public interface Model {
	public void changeScene(Scene s);
	public void run();
	ControllerEventsInterface pollEvents();
	public void terminate();
	public View getView();
	public void request(float t, Runnable e);
	public float getCurrentTime();
}
