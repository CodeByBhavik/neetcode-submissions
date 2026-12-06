class Bucket {
    private java.util.LinkedList<Integer> container;

    public Bucket() {
        this.container = new java.util.LinkedList<Integer>();
    }

    public void insert(Integer val) {
        int index = this.container.indexOf(val);
        if (index == -1) {
            this.container.addFirst(val);
        }
    }

    public void remove(Integer val) {
        this.container.remove(val);
    }

    public boolean contains(Integer val) {
        int index = this.container.indexOf(val);
        return index != -1;
    }
}

class MyHashSet {
    int numBuckets = 769;
    Bucket[] buckets;

    public MyHashSet() {
        this.buckets = new Bucket[this.numBuckets];   // no loop
    }

    private int getIndex(int key) {
        return Math.floorMod(key, numBuckets);
    }

    public void add(int key) {
        int i = this.getIndex(key);
        if (this.buckets[i] == null) {
            this.buckets[i] = new Bucket();
        }
        this.buckets[i].insert(key);
    }

    public void remove(int key) {
        int i = this.getIndex(key);
        if (this.buckets[i] != null) {
            this.buckets[i].remove(key);
        }
    }

    public boolean contains(int key) {
        int i = this.getIndex(key);
        return this.buckets[i] != null && this.buckets[i].contains(key);
    }
}