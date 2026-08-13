package engine.glfwBackend;

import static org.lwjgl.opengl.GL20.glGetUniformLocation;
import static org.lwjgl.opengl.GL33.*;

import java.util.HashMap;

public class Shader {
	private int programId, vertShaderid, fragmentShaderid;
	private HashMap<String, Integer> attributes = new HashMap<>();
	public final static Shader defaultShader = new Shader();
	
	private Shader() {
		String vertexShader = 
				"""
#version 330 core

layout (location = 0) in vec3 aPos;
layout (location = 1) in vec2 aUv;

out vec2 uv;

uniform mat4 transform;

void main(){
	uv = aUv;
    gl_Position = transform*vec4(aPos, 1.0f);
}
				""";
		String fragmentShader = """
#version 330 core

in vec2 uv;

out vec4 fragColor;

uniform vec3 color;
uniform sampler2D textureSampler;

void main(){
	vec4 tex = texture(textureSampler, uv);
	if(tex.w == 0.0f)discard;
	fragColor = vec4(color.xyz * tex.xyz, tex.w);
}				
				""";
		int vertS = glCreateShader(GL_VERTEX_SHADER);
		int fragS = glCreateShader(GL_FRAGMENT_SHADER);
		compile(vertS, vertexShader);
		compile(fragS, fragmentShader);
		this.vertShaderid = vertS;
		this.fragmentShaderid = fragS;
		
		this.programId = glCreateProgram();
		glAttachShader(this.programId, vertS);
		glAttachShader(this.programId, fragS);
		glLinkProgram(this.programId);
		glValidateProgram(this.programId);
	}
	
	public int getAttribLocation(String attribName) {
		int result;
		if(this.attributes.get(attribName) == null) {
			this.attributes.put(attribName, glGetUniformLocation(this.programId, attribName));
			if(this.attributes.get(attribName) == -1) {
				throw new IllegalArgumentException(attribName + " does not exist!");
			}
		}
		result = this.attributes.get(attribName);
		return result;
	}
	
	public void use() {glUseProgram(this.programId);}
	
	public void stop() {glUseProgram(0);}
	
	private void compile(int shader, String shaderSource) {
		glShaderSource(shader, shaderSource);
		glCompileShader(shader);
		if(glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) {
			System.err.println("Could not compile shader!");
			System.err.println(glGetShaderInfoLog(shader, 1024));
			throw new IllegalArgumentException("Shader source contains errors!");
		}
	}
	
	void destroy() {
		glDetachShader(this.programId, this.vertShaderid);
		glDetachShader(this.programId, this.fragmentShaderid);
		glDeleteShader(this.vertShaderid);
		glDeleteShader(this.fragmentShaderid);
		glDeleteProgram(this.programId);
	}
	
}
