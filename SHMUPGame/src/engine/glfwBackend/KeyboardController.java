package engine.glfwBackend;

import static org.lwjgl.glfw.GLFW.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import engine.Controller;
import engine.ControllerEvents;
import engine.ControllerEventsInterface;
import engine.VirtualControllerEvent;

public class KeyboardController implements Controller{
	
	private long glfwWindow;
	private ControllerEventsInterface controller = new ControllerEvents();
	private HashMap<Integer, VirtualControllerEvent> mapping;
	private ArrayList<VirtualControllerEvent> events;
	
	public KeyboardController(long glfwWindow, HashMap<Integer, VirtualControllerEvent> mapping) {
		glfwSetKeyCallback(glfwWindow, this::KeyPressCallback);
		this.mapping = mapping;
		this.glfwWindow = glfwWindow;
		this.events = new ArrayList<>();
	}
	
	public KeyboardController(long glfwWindow) {
		this(glfwWindow, defaultMapping());
	}
	
	@Override
	public ControllerEventsInterface getEvents() {
		return this.controller;
	}

	@Override
	public void pollEvents() {
		glfwPollEvents();
		this.controller.update(this.events);
		
	}
	
	private void KeyPressCallback(long window, int key, int scancode, int action, int mods) {
		if(this.mapping.containsKey(key) && action == GLFW_PRESS)this.events.add(this.mapping.get(key));
		else if(this.mapping.containsKey(key) && action == GLFW_RELEASE)this.events.remove(this.mapping.get(key));
	}
	
	static private HashMap<Integer, VirtualControllerEvent> defaultMapping(){
		HashMap<Integer, VirtualControllerEvent> mapping = new HashMap<>();
		mapping.put(GLFW_KEY_ESCAPE, VirtualControllerEvent.V_ESC);
		mapping.put(GLFW_KEY_DOWN, VirtualControllerEvent.V_KEY_DOWN);
		mapping.put(GLFW_KEY_UP, VirtualControllerEvent.V_KEY_UP);
		mapping.put(GLFW_KEY_RIGHT, VirtualControllerEvent.V_KEY_RIGHT);
		mapping.put(GLFW_KEY_LEFT, VirtualControllerEvent.V_KEY_LEFT);
		mapping.put(GLFW_KEY_Z, VirtualControllerEvent.V_SHOOT);
		mapping.put(GLFW_KEY_LEFT_SHIFT, VirtualControllerEvent.V_SHIFT);
		return mapping;
	}

}
