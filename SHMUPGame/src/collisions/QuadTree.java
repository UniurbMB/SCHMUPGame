package collisions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import engine.DummyEntity;
import engine.Entity;

public final class QuadTree {
	
	private class QuadTreeNode{
		private QuadTree tree;
		private Optional<ArrayList<CollisionObject>> objects;
		private Optional<QuadTreeNode[]> children;
		private Rect boundingBox;
		private int objectCount;
		private final int currentDepth;
		
		QuadTreeNode(QuadTree t, int depth, Rect r){
			this.tree = t;
			this.currentDepth = depth;
			this.children = Optional.empty();
			this.objects = Optional.of(new ArrayList<>());
			this.objectCount = 0;
			this.boundingBox = r;
		}
		
		private boolean collides(CollisionObject o) {
			return this.boundingBox.collisionTest(o);
		}
		
		private boolean collisionTest(CollisionObject o) {
			if(this.collides(o))
				if(this.isBranch()) return (
						this.children.get()[0].collisionTest(o) ||
						this.children.get()[1].collisionTest(o) ||
						this.children.get()[2].collisionTest(o) ||
						this.children.get()[3].collisionTest(o)
					);
				else for(int i = 0; i < this.objectCount; i++) if(this.objects.get().get(i).collisionTest(o))return true;
			return false;
		}
		
		private void testAllCollisions() {
			if(this.isLeaf())this.objects.get().forEach(x -> {
				this.objects.get().forEach(y->{
					if(x.collisionTest(y)) {
						x.parent.collisionEvent(y.parent);
					}
				});
			});
			else Arrays.asList(this.children.get()).forEach(c -> c.testAllCollisions());
		}
		
		public void add(CollisionObject o) {
			if(!this.collides(o))return;
			this.objectCount++;
			if(this.isLeaf() && this.objectCount > this.tree.MAX_COLLISION_ENTITIES && this.currentDepth < this.tree.MAX_DEPTH)this.split(o);
			else if(this.isBranch()) for(int i = 0; i < 4; i++)this.children.get()[i].add(o);
			else this.objects.get().add(o);
		}
		
		public void remove(CollisionObject o) {
			if(!this.collides(o))return;
			this.objectCount--;
			this.shake();
			if(this.isLeaf())this.objects.get().remove(o);
			else for(int i = 0; i < 4; i++)this.children.get()[i].remove(o);
		}
		
		private void split(CollisionObject o) {
			this.children = Optional.of(new QuadTreeNode[4]);
			for(int i = 0; i < 4; i++) {
				this.children.get()[i] = new QuadTreeNode(tree, currentDepth + 1,
				new Rect(
						this.boundingBox.x + (((float)(i%2)) * 2.0f - 1.0f) * this.boundingBox.getWidth() * 0.5f,
						this.boundingBox.y + (((float)(i/2)) * 2.0f - 1.0f) * this.boundingBox.getHeight() * 0.5f,
						this.boundingBox.getWidth() * 0.5f,
						this.boundingBox.getHeight() * 0.5f
				));
				this.children.get()[i].add(o);
			}
			this.objects.get().forEach(x -> {for(int i = 0; i < 4; i++)this.children.get()[i].add(x);});
			this.objects = Optional.empty();
		}
		
		private void shake() {
			if(this.objectCount <= this.tree.MAX_COLLISION_ENTITIES && this.isBranch()) {
				this.objects = Optional.of(new ArrayList<>());
				for(int i = 0; i < 4; i++) {
					if(this.children.get()[i].isBranch())this.children.get()[i].shake();
					if(this.children.get()[i].isLeaf()) {
						ArrayList<CollisionObject> arr = this.children.get()[i].objects.get();
						arr.forEach(x -> {if(!this.objects.get().contains(x))this.objects.get().add(x);});
					}
				}
				this.children = Optional.empty();
			}
		}
		
		boolean isBranch() {
			return this.children.isPresent();
		}
		
		boolean isLeaf() {
			return this.children.isEmpty();
		}
		
		int getDepth() {
			if(this.isLeaf())return this.currentDepth;
			else return Math.max(
					Math.max(this.children.get()[0].getDepth(), this.children.get()[1].getDepth()),
					Math.max(this.children.get()[2].getDepth(), this.children.get()[3].getDepth())
			);
		}
		
	}
	
	private QuadTreeNode root;
	public static final int DEFAULT_MAX_DEPTH = 16;
	public static final int DEFAULT_MAX_COLLISION_ENTITIES = 32;
	protected final int MAX_DEPTH;
	protected final int MAX_COLLISION_ENTITIES;
	
	public QuadTree(int maxDepth, int maxCollisionEntities, Rect r) {
		this.MAX_DEPTH = maxDepth;
		this.MAX_COLLISION_ENTITIES = maxCollisionEntities;
		this.root = new QuadTreeNode(this, 1, r);
	}
	
	public boolean singleObjectCollision(CollisionObject o) {return this.root.collisionTest(o);}
	public void testAllCollisions() {this.root.testAllCollisions();}
	
	public void add(CollisionObject o) {this.root.add(o);}
	public void add(Entity e) {this.add(e.getCollider());}
	
	public void remove(CollisionObject o) {this.root.remove(o);}
	public void remove(Entity e) {this.remove(e.getCollider());}
	
	public QuadTree(Rect r) {this(DEFAULT_MAX_DEPTH, DEFAULT_MAX_COLLISION_ENTITIES, r);}
	
	public int getDepth() {return this.root.getDepth();}
	public int getObjectCount() {return this.root.objectCount;}
	
}
