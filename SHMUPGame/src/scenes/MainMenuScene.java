package scenes;

import engine.ControllerEventsInterface;
import engine.Scene;
import engine.VirtualControllerEvent;

public class MainMenuScene extends Scene{

	@Override
	public void update(float dt) {
		
		ControllerEventsInterface events = this.game.pollEvents();
		if(events.isTapped(VirtualControllerEvent.V_ESC)) {
			game.terminate();
		}
		if(events.isHeld(VirtualControllerEvent.V_KEY_DOWN)) {
			System.out.println("Nice!");
		}
		if(events.isTapped(VirtualControllerEvent.V_KEY_UP)) {
			if(events.isHeld(VirtualControllerEvent.V_SHIFT))System.out.println("WAOW");
			else System.out.println("waow");
		}
		
	}

}
