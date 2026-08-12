package engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TestController implements Controller {

	private ControllerEventsInterface events = new ControllerEvents();
	private ArrayList<VirtualControllerEvent> e = new ArrayList<>();
	
	
	public void setEvents(Collection<VirtualControllerEvent> k) {
		Arrays.asList(VirtualControllerEvent.values()).forEach(x -> {
			if(!k.contains(x) && e.contains(x)) e.remove(x);
			else if(k.contains(x) && !e.contains(x)) e.add(x);
		});
	}
	
	@Override
	public void pollEvents() {
		events.update(e);
	}

	@Override
	public ControllerEventsInterface getEvents() {
		return this.events;
	}

}
