package collisions;

import java.util.ArrayList;
import java.util.Optional;

public final class QuadTree {
	
	private class QuadTreeNode{
		private QuadTree tree;
		private Optional<ArrayList<CollisionObject>> objects;
		private Optional<QuadTreeNode[]> children;
		private CollisionObject boundingBox;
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
			return this.boundingBox.isCollidingWith(o);
		}
		
		public void add(CollisionObject o) {
			if(!this.collides(o))return;
			this.objectCount++;
			if(this.isLeaf() && this.objectCount > this.tree.MAX_COLLISION_ENTITIES && this.currentDepth < this.tree.MAX_DEPTH)this.split(o);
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
				this.children.get()[i] = new QuadTreeNode(tree, currentDepth + 1, new Rect());;//FIXME
				this.children.get()[i].add(o);
			}
			this.objects.get().forEach(x -> {for(int i = 0; i < 4; i++)this.children.get()[i].add(x);});
			this.objects = Optional.empty();
		}
		
		private void shake() {
			if(this.objectCount <= this.tree.MAX_COLLISION_ENTITIES && this.isBranch()) {
				this.objects = Optional.of(new ArrayList<>());
				for(int i = 0; i < 4; i++) {
					ArrayList<CollisionObject> arr = this.children.get()[i].objects.get();
					arr.forEach(x -> {if(!this.objects.get().contains(x))this.objects.get().add(x);});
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
	
	public void add(CollisionObject o) {
		this.root.add(o);
	}
	
	public void remove(CollisionObject o) {
		this.root.remove(o);
	}
	
	public QuadTree(Rect r) {
		this(DEFAULT_MAX_DEPTH, DEFAULT_MAX_COLLISION_ENTITIES, r);
	}
	
}
