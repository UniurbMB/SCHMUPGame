package engine;

public class Game implements Model{
	
	public final int MAX_FPS = 60;
	private float dt, lastTime;
	private Scene s;
	private Controller c;
	private View v;
	private Time t;
	private Terminator term;
	private TimedEventHandler e = new TimedEventHandlerImplementation();
	
	public Game(Scene s, Controller c, View v, Time t, Terminator term) {
		this.s = s;
		this.s.setModel(this);
		this.c = c;
		this.v = v;
		this.dt = 0;
		this.t = t;
		this.lastTime = 0;
		this.term = term;
		s.init();
	}
	
	@Override
	public void changeScene(Scene s) {
		this.s.deinit();
		this.s = s;
		this.s.setModel(this);
		this.s.init();
	}
	
	public void run() {
		c.pollEvents();
		this.e.handle(lastTime);
		s.update(dt);
		s.updateEntities(dt);
		v.render();
		dt = t.getCurrent() - lastTime;
		limitFps();
		lastTime = t.getCurrent();
	}

	@Override
	public ControllerEventsInterface pollEvents() {
		this.c.pollEvents();
		return this.c.getEvents();
	}
	
	private void limitFps() {
		if(dt < 1.0f / ((float)MAX_FPS)) {
			int millis = (int)(((1.0f / (float)MAX_FPS) - dt) * 1000);
			try{Thread.sleep(millis);}catch(InterruptedException e) {}
			dt = t.getCurrent() - lastTime;
		}
	}

	@Override
	public void terminate() {
		this.term.terminate();
	}
	
	public View getView() {return this.v;}
	
	public void request(float t, Runnable e) {
		this.e.request(t, e);
	}
	
	@Override
	public float getCurrentTime() {return this.lastTime;}

}
