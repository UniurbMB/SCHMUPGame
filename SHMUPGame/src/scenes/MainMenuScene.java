package scenes;

import collisions.EmptyCollider;
import engine.ControllerEventsInterface;
import engine.DummyEntity;
import engine.Entity;
import engine.Frame;
import engine.Scene;
import engine.VirtualControllerEvent;
import engine.glfwBackend.Sprite;

public class MainMenuScene extends Scene{
	
	enum menuState {PLAY, HELP, EXIT};
	Frame menuFrame;
	menuState state = menuState.PLAY;
	Entity play, help, exit, instructions, mainMenu;
	ControllerEventsInterface events;
	
	@Override
	public void init() {
		
		this.events = this.game.pollEvents();
		
		menuFrame = this.game.getView().newFrame(1000, 1000, 1.0f, 0.0306125f, 0.125f, 0.125f, 0.125f);
		
		play = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/playButton.png"));
		play.getRenderObject().setSize(0.25f, 0.125f);
		menuFrame.associate(play);
		
		help = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/helpButton.png"));
		help.visible = false;
		help.getRenderObject().setSize(0.25f, 0.125f);
		menuFrame.associate(help);
		
		exit = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/exitButton.png"));
		exit.visible = false;
		exit.getRenderObject().setSize(0.25f, 0.125f);
		menuFrame.associate(exit);
		
		mainMenu = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/mainMenu.png"));
		mainMenu.getRenderObject().setSize(0.75f, 0.25f);
		mainMenu.y = 0.75f;
		menuFrame.associate(mainMenu);
		
		instructions = new DummyEntity(new EmptyCollider(), Sprite.newOrDefault("res/menuHelp.png"));
		instructions.y = -0.75f;
		instructions.getRenderObject().setSize(0.975f, 0.25f);
		menuFrame.associate(instructions);

	}
	
	@Override
	public void update(float dt) {
		
		this.game.pollEvents();
		
		play.visible = false;
		help.visible = false;
		exit.visible = false;
		
		switch(this.state) {
		case menuState.PLAY:
			play.visible = true; break;
		case menuState.HELP:
			help.visible = true; break;
		case menuState.EXIT:
			exit.visible = true; break;
		}
		
		if(this.events.isTapped(VirtualControllerEvent.V_ESC)) {
			this.game.terminate();
		}
		
		if(this.events.isTapped(VirtualControllerEvent.V_SHOOT)) {
			switch(this.state) {
			case menuState.PLAY:
				this.game.changeScene(new GameScene()); break;
			case menuState.HELP:
				this.game.changeScene(new HelpScene()); break;
			case menuState.EXIT:
				this.game.terminate(); break;
			default:
			}
		}
		
		if(this.events.isTapped(VirtualControllerEvent.V_KEY_RIGHT)) {
			switch(this.state) {
			case menuState.PLAY:
				this.state = menuState.HELP; break;
			case menuState.HELP:
				this.state = menuState.EXIT; break;
			case menuState.EXIT:
				this.state = menuState.PLAY; break;
			}
		}
		if(this.events.isTapped(VirtualControllerEvent.V_KEY_LEFT)) {
			switch(this.state) {
			case menuState.PLAY:
				this.state = menuState.EXIT; break;
			case menuState.HELP:
				this.state = menuState.PLAY; break;
			case menuState.EXIT:
				this.state = menuState.HELP; break;
			}
		}
		
		this.menuFrame.draw();
		this.menuFrame.render();
		
	}
	
	@Override
	public void deinit() {
		this.menuFrame.destroyThis();
	}

}
