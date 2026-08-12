package engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ControllerEvents implements ControllerEventsInterface {

	HashMap<VirtualControllerEvent, Boolean> held = new HashMap<>();
	HashMap<VirtualControllerEvent, Boolean> debounce = new HashMap<>();
	
	public ControllerEvents() {
		ArrayList<VirtualControllerEvent> a = new ArrayList<>(Arrays.asList(VirtualControllerEvent.values()));
		a.forEach(e -> {
			held.put(e, false);
			debounce.put(e, true);
		});
	}
	
	@Override
	public boolean isHeld(VirtualControllerEvent k) {
		return held.get(k);
	}

	@Override
	public boolean isTapped(VirtualControllerEvent k) {
		if(held.get(k) && debounce.get(k)) {
			debounce.put(k, false);
			//System.out.println("nic");
			return true;
		}
		return false;
	}

	@Override
	public void update(List<VirtualControllerEvent> l) {
		ArrayList<VirtualControllerEvent> a = new ArrayList<>(Arrays.asList(VirtualControllerEvent.values()));
		a.forEach(e -> {
			if(l.contains(e)) {
				held.put(e, true);
			}else {
				held.put(e, false);
				debounce.put(e, true);
			}
		});
		
	}

}
