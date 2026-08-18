package engine;

import java.util.PriorityQueue;

public class TimedEventHandlerImplementation implements TimedEventHandler {

	private class EventPair implements Comparable<EventPair>{
		Runnable e; float time;
		private EventPair(float time, Runnable e) {
			this.time = time;
			this.e = e;
		}
		
		private void invoke() {
			this.e.run();
		}

		@Override
		public int compareTo(EventPair o) {
			return Float.compare(this.time, o.time);
		}
	}
	
	private PriorityQueue<EventPair> q = new PriorityQueue<>();
	
	@Override
	public void handle(float currentTime) {
		while(!this.q.isEmpty() && currentTime >= this.q.peek().time)this.q.poll().invoke();

	}

	@Override
	public void request(float time, Runnable e) {
		this.q.add(new EventPair(time, e));
	}

}
