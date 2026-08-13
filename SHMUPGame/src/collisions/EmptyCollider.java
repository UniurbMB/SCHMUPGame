package collisions;

public class EmptyCollider extends CollisionObject {

	@Override
	protected boolean collisionTest(CollisionObject other) {
		return false;
	}

}
