package engine;

import collisions.CollisionObject;
import collisions.EmptyCollider;
import rendering.RenderObject;

public class DummyEntity extends Entity{

	public DummyEntity(float x, float y, CollisionObject collider, RenderObject r) {
		super(x, y, collider, r);
	}

	public DummyEntity(CollisionObject collider, RenderObject r) {
		super(collider, r);
	}

	public DummyEntity(CollisionObject collider) {
		super(collider);
	}

	public DummyEntity() {
		super(new EmptyCollider());
	}

	@Override
	public void update(float dt) {}
	
}
