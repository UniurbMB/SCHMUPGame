package engine;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class ControllerTest {

	@Test
	void test() {
		TestController c = new TestController();
		c.setEvents(Arrays.asList(VirtualControllerEvent.V_KEY_LEFT, VirtualControllerEvent.V_KEY_RIGHT));
		c.pollEvents();
		ControllerEventsInterface e = c.getEvents();
		assert(e.isHeld(VirtualControllerEvent.V_KEY_LEFT));
		assert(e.isTapped(VirtualControllerEvent.V_KEY_LEFT));
		assertFalse(e.isTapped(VirtualControllerEvent.V_KEY_LEFT));
		
		assert(e.isHeld(VirtualControllerEvent.V_KEY_LEFT));
		assert(e.isHeld(VirtualControllerEvent.V_KEY_RIGHT));
		assert(e.isTapped(VirtualControllerEvent.V_KEY_RIGHT));
		assertFalse(e.isTapped(VirtualControllerEvent.V_KEY_RIGHT));
		assertFalse(e.isHeld(VirtualControllerEvent.V_SHIFT));
		
		c.setEvents(Arrays.asList(VirtualControllerEvent.V_KEY_RIGHT));
		c.pollEvents();
		assertFalse(e.isTapped(VirtualControllerEvent.V_KEY_RIGHT));
		assert(e.isHeld(VirtualControllerEvent.V_KEY_RIGHT));
		
		assertFalse(e.isHeld(VirtualControllerEvent.V_KEY_LEFT));
		assertFalse(e.isTapped(VirtualControllerEvent.V_KEY_LEFT));
		
		c.setEvents(Arrays.asList(VirtualControllerEvent.V_KEY_LEFT, VirtualControllerEvent.V_KEY_RIGHT));
		c.pollEvents();
		
		assert(e.isHeld(VirtualControllerEvent.V_KEY_LEFT));
		assert(e.isTapped(VirtualControllerEvent.V_KEY_LEFT));
		
		assert(e.isHeld(VirtualControllerEvent.V_KEY_RIGHT));
		assertFalse(e.isTapped(VirtualControllerEvent.V_KEY_RIGHT));
	}

}
