package engine;

public interface TimedEventHandler {
	public void handle(float currentTime);
	public void request(float time, Runnable e);
}
