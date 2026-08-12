package collisions;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import engine.DummyEntity;

class CollisionTests {

	@Test
	void RectTest() {
		DummyEntity e1 = new DummyEntity(new Rect(0.0f, 0.0f, 1.0f, 1.0f));
		DummyEntity e2 = new DummyEntity(new Rect(0.5f, 0.5f, 1.0f, 1.0f));
		assert(e1.isCollidingWith(e2));
		assert(e2.isCollidingWith(e1));
		DummyEntity e3 = new DummyEntity(new Rect(5.0f, 5.0f, 1.0f, 1.0f));
		assertFalse(e1.isCollidingWith(e3));
		assertFalse(e3.isCollidingWith(e1));
		DummyEntity e4 = new DummyEntity(new Rect(-1.0f, -1.0f, 1.0f, 1.0f));
		assert(e1.isCollidingWith(e4));
	}
	
	@Test
	void CircleTest() {
		Rect r1 = new Rect(0, 0, 1, 1);
		Circle c1 = new Circle(-1, 0, 0.5f);
		assert(r1.collisionTest(c1));
		Circle c2 = new Circle(-1, 1, 0.5f);
		assert(c1.collisionTest(c2));
		Circle c3 = new Circle(2, 0, 0.5f);
		assertFalse(r1.collisionTest(c3));
		assertFalse(c1.collisionTest(c3));
		Circle c4 = new Circle(1, 1, 1);
		assert(c4.collisionTest(r1));
	}
	
	@Test
	void PointTest() {
		Rect r = new Rect(0, 0, 1, 1);
		Point p = new Point(0.5f, 0.5f);
		assert(p.collisionTest(r));
		p.x = -0.5f;
		assert(p.collisionTest(r));
		p.x = 0.75f;
		assertFalse(p.collisionTest(r));
	}
	
	@Test
	void RectTreeTest() {
		QuadTree t = new QuadTree(8, 2, new Rect());
		Rect r1 = new Rect(-0.5f, -0.5f, 0.5f, 0.5f);
		t.add(r1);
		Rect r2 = new Rect(0.5f, 0.5f, 0.5f, 0.5f);
		t.add(r2);
		assertFalse(r1.collisionTest(r2));
		assertFalse(t.singleObjectCollision(r2));
		Rect r3 = new Rect(0.5f, -0.5f, 0.25f, 0.25f);
		t.add(r3);
		Rect r4 = new Rect(-0.5f, -0.5f, 0.25f, 0.25f);
		assert(r1.collisionTest(r4));
		assert(t.singleObjectCollision(r4));
		assertEquals(t.getDepth(), 2);
		Rect r5 = new Rect(0.0f, 0.0f, 0.125f, 0.125f);
		t.add(r5);
		Rect r6 = new Rect(0, 0, 0.125f, 0.125f);
		t.add(r6);
		Rect r7 = new Rect(0, 0, 0.125f, 0.125f);
		t.add(r7);
		assertEquals(t.getDepth(), 8);
		t.remove(r7);
		assertEquals(t.getDepth(), 8);
		t.remove(r6);
		t.remove(r5);
		assertEquals(t.getDepth(), 2);
	}

}
