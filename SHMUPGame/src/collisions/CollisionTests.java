package collisions;

import static org.junit.Assert.assertThrows;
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
		
		Rect r1 = new Rect(-0.5f, 0, 0.25f, 0.25f);
		Rect r2 = new Rect(0.5f, 0, 0.25f, 0.25f);
		assertFalse(r1.isCollidingWith(r2));
		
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
		p.x = -1.0f;
		assert(p.collisionTest(r));
		p.x = 1.06125f;
		assertFalse(p.collisionTest(r));
	}
	
	@Test
	void RectTreeTest() {
		QuadTree t = new QuadTree(8, 2, new Rect());
		Rect r1 = new Rect(-0.5f, 0, 0.25f, 0.25f);
		Rect r2 = new Rect(0.5f, 0, 0.25f, 0.25f);
		t.add(r1); t.add(r2);
		assertFalse(r1.isCollidingWith(r2));
		assertFalse(t.singleObjectCollision(r1));
		assertEquals(t.getDepth(), 1);
		Rect r3 = new Rect(-0.5f, 0, 0.25f, 0.25f);
		assert(r1.isCollidingWith(r3));
		t.add(r3);
		assert(t.singleObjectCollision(r3));
		assertEquals(2, t.getDepth());
		assertFalse(r3.isCollidingWith(r2));
		Rect r4 = new Rect(-0.5f, 0, 0.25f, 0.25f);
		t.add(r4);
		assertEquals(8, t.getDepth());
		t.remove(r4);
		assertEquals(2, t.getDepth());
		t.remove(r3);
		assertEquals(1, t.getDepth());
		assertEquals(2, t.getObjectCount());
	}
	
	@Test
	void ExceptionTests() {
		assertThrows(IllegalArgumentException.class, () -> {new Rect(0, 0, -1.0f, 0);});
		assertThrows(IllegalArgumentException.class, () -> {new Circle(0, 0, -1.0f);});
	}

}
