package engine;

import java.util.List;

public interface ControllerEventsInterface {
	public boolean isHeld(VirtualControllerEvent k);
	public boolean isTapped(VirtualControllerEvent k);
	void update(List<VirtualControllerEvent> l);
}
