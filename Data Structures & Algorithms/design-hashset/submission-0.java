class MyHashSet {
    boolean[] switches ;
    public MyHashSet() {
         switches = new boolean[1000001];
    }
    
    public void add(int key) {
        switches[key] = true;
    }
    
    public void remove(int key) {
        switches[key] = false;
    }
    
    public boolean contains(int key) {
        return switches[key];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */