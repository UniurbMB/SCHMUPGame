package engine.glfwBackend;

import static org.lwjgl.opengl.GL33.*;
import static org.lwjgl.stb.STBImage.stbi_image_free;
import static org.lwjgl.stb.STBImage.stbi_load;
import static org.lwjgl.stb.STBImage.stbi_set_flip_vertically_on_load;

import java.io.FileNotFoundException;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;

import collisions.EmptyCollider;
import engine.DummyEntity;
import engine.Entity;
import rendering.RenderObject;

public class Sprite extends RenderObject {
	
	protected int textureId;
	private static HashMap<String, Integer> textures = new HashMap<>();
	private static int defaultSprite = 0;
	private static int vbo = 0, vao = 0, ebo = 0;
	public final static Shader shader = Shader.defaultShader;
	protected float r = 1.0f, g = 1.0f, b = 1.0f;
	
	public Sprite(String texturePath, Entity e, float w, float h) throws FileNotFoundException{
		super(w, h);
		this.parent = e;
		if(!Sprite.textures.containsKey(texturePath)) {
			
			Sprite.generateBuffers();
			IntBuffer width, height, channels;
			width = BufferUtils.createIntBuffer(1);
			height = BufferUtils.createIntBuffer(1);
			channels = BufferUtils.createIntBuffer(1);
			
			stbi_set_flip_vertically_on_load(true);
			ByteBuffer image = stbi_load(texturePath, width, height, channels, 4);
		
			if(image == null)throw new FileNotFoundException("Failed to load sprite at path " + texturePath);
			
			int result = glGenTextures();
			
			glActiveTexture(GL_TEXTURE0);
			glBindTexture(GL_TEXTURE_2D, result);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
			glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, width.get(0), height.get(0), 0, GL_RGBA, GL_UNSIGNED_BYTE, image);
			
			stbi_image_free(image);
			Sprite.textures.put(texturePath, result);
			
		}
		
		this.textureId = Sprite.textures.get(texturePath);
		
	}
	
	public Sprite(String texturePath, float width, float height) throws FileNotFoundException{
		this(texturePath, new DummyEntity(), width, height);
	}
	
	public Sprite(String texturePath) throws FileNotFoundException{
		this(texturePath, new DummyEntity(), 1, 1);
	}
	
	public static Sprite newOrDefault(String texturePath, Entity e, float width, float height) {
		Sprite out;
		try {out = new Sprite(texturePath, e, width, height);}catch(FileNotFoundException ex){out = new Sprite();}
		return out;
	}
	
	public static Sprite newOrDefault(String texturePath, Entity e) {
		return Sprite.newOrDefault(texturePath, e, 1, 1);
	}
	
	public static Sprite newOrDefault(String texturePath, float width, float height) {
		return Sprite.newOrDefault(texturePath, new DummyEntity(), width, height);
	}
	
	public static Sprite newOrDefault(String texturePath) {
		return Sprite.newOrDefault(texturePath, new DummyEntity());
	}
	
	public Sprite(Entity e, float width, float height) {
		this.width = width; this.height = height;
		this.parent = e;
		if(Sprite.defaultSprite == 0) {
			
			Sprite.generateBuffers();
			Sprite.defaultSprite = glGenTextures();
			glActiveTexture(GL_TEXTURE_2D);
			glBindTexture(GL_TEXTURE_2D, Sprite.defaultSprite);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_REPEAT);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_REPEAT);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
			glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);

			ByteBuffer image = ByteBuffer.allocateDirect(4);
			image.put((byte)-1).put((byte)-1).put((byte)-1).put((byte)-1);
			image.rewind();

			glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, 1, 1, 0, GL_RGBA, GL_UNSIGNED_BYTE, image);
		}
		
		this.textureId = Sprite.defaultSprite;
	}
	
	public Sprite(float width, float height) {
		this(new DummyEntity(new EmptyCollider()), width, height);
	}
	
	public Sprite() {
		this(new DummyEntity(new EmptyCollider()), 1, 1);
	}
	
	
	
	public void render(Matrix4f projection) {
		Sprite.shader.use();
		glBindBuffer(GL_ARRAY_BUFFER, vbo);
		glBindVertexArray(vao);
		glBindTexture(GL_TEXTURE_2D, this.textureId);
		int transformPos = shader.getAttribLocation("transform");
		int colorPos = shader.getAttribLocation("color");
		FloatBuffer fb = BufferUtils.createFloatBuffer(16);
		
		new Matrix4f()
		.mul(projection)
		.scale(RenderObject.scale)
		.translate(new Vector3f(this.parent.x, this.parent.y, 0.0f))
		.scale(new Vector3f(this.width, this.height, 1.0f))
		
		.get(fb);
		
		glUniformMatrix4fv(transformPos, false, fb);
		glUniform3f(colorPos, this.r, this.g, this.b);
		glDrawElements(GL_TRIANGLES, 6, GL_UNSIGNED_INT, 0);
		glBindVertexArray(0);
		
	}
	
	@Override
	public void render() {this.render(new Matrix4f());}
	
	public void setColor(float r, float g, float b) {
		if(r < 0.0f || r > 1.0f)throw new IllegalArgumentException("Red must be in range of 0.0f - 1.0f!");
		if(g < 0.0f || g > 1.0f)throw new IllegalArgumentException("Green must be in range of 0.0f - 1.0f!");
		if(b < 0.0f || b > 1.0f)throw new IllegalArgumentException("Blue must be in range of 0.0f - 1.0f!");
		this.r = r; this.g = g; this.b = b;
	}
	
	
	public void setEntity(Entity e) {this.parent = e;}
	
	public int getTextureId() {return this.textureId;}
	
	private static void generateBuffers() {
		if(Sprite.vbo != 0)return;
		float[] arr = {	-1.0f, -1.0f, 0.0f,		0.0f, 0.0f,
				-1.0f, 1.0f, 0.0f,		0.0f, 1.0f,
				1.0f, 1.0f, 0.0f,		1.0f, 1.0f,
				1.0f, -1.0f, 0.0f,		1.0f, 0.0f};

		int[] indeces = {	0, 1, 2,
							0, 2, 3};

		Sprite.vao = glGenVertexArrays();
		glBindVertexArray(Sprite.vao);
		
		Sprite.vbo = glGenBuffers();
		Sprite.ebo = glGenBuffers();

		glBindBuffer(GL_ARRAY_BUFFER, Sprite.vbo);
		glBufferData(GL_ARRAY_BUFFER, arr, GL_STATIC_DRAW);

		glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, ebo);
		glBufferData(GL_ELEMENT_ARRAY_BUFFER, indeces, GL_STATIC_DRAW);
	
		int stride = (3 + 2) * Float.BYTES;
	
		glVertexAttribPointer(0, 3, GL_FLOAT, false, stride, 0);
		glVertexAttribPointer(1, 2, GL_FLOAT, false, stride, 3*Float.BYTES);
	
		glEnableVertexAttribArray(0);
		glEnableVertexAttribArray(1);
		
	}
	
	static void destroy() {
		Sprite.textures.values().forEach(t -> glDeleteTextures(t));
		Sprite.textures.clear();
		glDeleteTextures(Sprite.defaultSprite);
	}
	
	public static int getVbo() {return Sprite.vbo;}
	public static int getVao() {return Sprite.vao;}
	public static int getEbo() {return Sprite.ebo;}

}
