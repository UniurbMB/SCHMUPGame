package engine.glfwBackend;

import static org.lwjgl.glfw.GLFW.GLFW_CONTEXT_VERSION_MAJOR;
import static org.lwjgl.glfw.GLFW.GLFW_CONTEXT_VERSION_MINOR;
import static org.lwjgl.glfw.GLFW.GLFW_FALSE;
import static org.lwjgl.glfw.GLFW.GLFW_OPENGL_CORE_PROFILE;
import static org.lwjgl.glfw.GLFW.GLFW_OPENGL_PROFILE;
import static org.lwjgl.glfw.GLFW.GLFW_RESIZABLE;
import static org.lwjgl.glfw.GLFW.GLFW_TRUE;
import static org.lwjgl.glfw.GLFW.GLFW_VISIBLE;
import static org.lwjgl.glfw.GLFW.glfwWindowShouldClose;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;
import static org.lwjgl.glfw.GLFW.glfwCreateWindow;
import static org.lwjgl.glfw.GLFW.glfwDestroyWindow;
import static org.lwjgl.glfw.GLFW.glfwGetPrimaryMonitor;
import static org.lwjgl.glfw.GLFW.glfwGetTime;
import static org.lwjgl.glfw.GLFW.glfwGetWindowSize;
import static org.lwjgl.glfw.GLFW.glfwMakeContextCurrent;
import static org.lwjgl.glfw.GLFW.glfwSetCursorPosCallback;
import static org.lwjgl.glfw.GLFW.glfwSetErrorCallback;
import static org.lwjgl.glfw.GLFW.glfwSetFramebufferSizeCallback;
import static org.lwjgl.glfw.GLFW.glfwSetKeyCallback;
import static org.lwjgl.glfw.GLFW.glfwSetMouseButtonCallback;
import static org.lwjgl.glfw.GLFW.glfwSetScrollCallback;
import static org.lwjgl.glfw.GLFW.glfwShowWindow;
import static org.lwjgl.glfw.GLFW.glfwSwapBuffers;
import static org.lwjgl.glfw.GLFW.glfwWindowHint;
import static org.lwjgl.openal.ALC10.ALC_DEFAULT_DEVICE_SPECIFIER;
import static org.lwjgl.openal.ALC10.alcCloseDevice;
import static org.lwjgl.openal.ALC10.alcCreateContext;
import static org.lwjgl.openal.ALC10.alcDestroyContext;
import static org.lwjgl.openal.ALC10.alcGetString;
import static org.lwjgl.openal.ALC10.alcMakeContextCurrent;
import static org.lwjgl.openal.ALC10.alcOpenDevice;
import static org.lwjgl.opengl.GL11.GL_COLOR_BUFFER_BIT;
import static org.lwjgl.opengl.GL11.glClear;
import static org.lwjgl.opengl.GL11.glClearColor;
import static org.lwjgl.system.MemoryUtil.NULL;

import java.nio.IntBuffer;

import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.ALC;
import org.lwjgl.openal.ALCCapabilities;
import org.lwjgl.openal.ALCapabilities;
import org.lwjgl.opengl.GL;

import engine.View;

public class Window implements View {
	
	private final int WINDOW_WIDTH;
	private final int WINDOW_HEIGHT;
	private final String WINDOW_TITLE;
	private long window;
	private boolean fullScreen;
	private final int WINDOW_FULL_SCREEN_WIDTH;
	private final int WINDOW_FULL_SCREEN_HEIGHT;
	
	private long audioContext;
	private long audioDevice;
	
	public Window(int width, int height, String title, boolean resizable, boolean fullScreen) {
		this.WINDOW_WIDTH = width;
		this.WINDOW_HEIGHT = height;
		this.WINDOW_TITLE = title;
		this.fullScreen = fullScreen;
		
		GLFWErrorCallback.createPrint(System.err).set();
		
		if(!org.lwjgl.glfw.GLFW.glfwInit()) {
			throw new IllegalStateException("Could not initialize GLFW!");
		}
		
		glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
		glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
		glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
		glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
		
		int resize = GLFW_FALSE;
		if(resizable)resize = GLFW_TRUE;
		glfwWindowHint(GLFW_RESIZABLE, resize);
		
		long monitor = glfwGetPrimaryMonitor();
		
		this.window = glfwCreateWindow(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_TITLE, monitor, NULL);
		
		IntBuffer wbt = BufferUtils.createIntBuffer(4);
		IntBuffer hbt = BufferUtils.createIntBuffer(4);
		glfwGetWindowSize(window, wbt, hbt);
		int wt = wbt.get();
		int ht = hbt.get();
		
		this.WINDOW_FULL_SCREEN_WIDTH = wt;
		this.WINDOW_FULL_SCREEN_HEIGHT = ht;
		
		glfwDestroyWindow(this.window);
		
		if(!fullScreen)monitor = NULL;
		
		this.window = glfwCreateWindow(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_TITLE, monitor, NULL);
		
		glfwMakeContextCurrent(this.window);
		glfwShowWindow(this.window);
		
		String defaultAudioDevice = alcGetString(0, ALC_DEFAULT_DEVICE_SPECIFIER);
		audioDevice = alcOpenDevice(defaultAudioDevice);
		
		int[] attributes = {0};
		audioContext = alcCreateContext(audioDevice, attributes);
		alcMakeContextCurrent(audioContext);
		
		ALCCapabilities alcCapabilities = ALC.createCapabilities(audioDevice);
		ALCapabilities alCapabilities = AL.createCapabilities(alcCapabilities);
		
		if(!alCapabilities.OpenAL10) {
			throw new RuntimeException("OpenAL10 is not supported on this device!");
		}
		
		GL.createCapabilities(true);
		IntBuffer w = BufferUtils.createIntBuffer(1);
		IntBuffer h = BufferUtils.createIntBuffer(1);
		glfwGetWindowSize(window, w, h);
		
	}
	
	public Window(int width, int height, String title, boolean fullScreen) {
		this(width, height, title, false, fullScreen);
	}
	
	public Window(int width, int height, String title) {
		this(width, height, title, true, false);
	}
	
	@Override
	public void render() {
		glfwSwapBuffers(window);
		glClearColor(0.25f, 0.25f, 0.25f, 1.0f);
		glClear(GL_COLOR_BUFFER_BIT);
	}
	
	public long getWindow() {
		return this.window;
	}
	
	public boolean shouldClose() {
		return glfwWindowShouldClose(window);
	}
	
	public void setShouldClose(boolean c) {
		glfwSetWindowShouldClose(window, c);
	}
	
	public void destroy() {
		glfwDestroyWindow(window);
		alcDestroyContext(this.audioContext);
		alcCloseDevice(this.audioDevice);
		glfwSetErrorCallback(null).free();
	}

}
