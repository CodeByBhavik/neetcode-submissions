class Entry{
    int key;
    int value;

    public Entry(int key , int value){
        this.key = key;
        this.value = value;
    }
}

class Bucket{
    private java.util.LinkedList<Entry> container;

    public Bucket(){
        this.container = new java.util.LinkedList<Entry>();
    }

    public void put(int key , int value){
        for(Entry e : this.container){
            if(e.key == key){
                e.value = value;
                return;
            }
            
        }
        this.container.addFirst(new Entry(key , value));
    }
    public int get(int key){
        for(Entry e: this.container){
            if(e.key == key){
                return e.value;
            }
           
        }
         return -1;
    }

    public void remove(int key){
        for(Entry e: this.container){
            if(e.key == key){
                this.container.remove(e);
                return;
            }
        }
    }
}

    


class MyHashMap {

    int numBuckets = 769;
    Bucket[] bucket;

    public int getIndex(int key){
        return Math.floorMod(key,numBuckets);
    }
    public MyHashMap() {
        this.bucket = new Bucket[this.numBuckets];
    }
    
    public void put(int key, int value) {
        int i = this.getIndex(key);
        if(this.bucket[i] == null){
            this.bucket[i] = new Bucket();
        }
        this.bucket[i].put(key,value);
    }
    
    public int get(int key) {
        int i = this.getIndex(key);
        if(this.bucket[i] == null){
            return -1;
        }else{
           return this.bucket[i].get(key);
        }
        
    }
    
    public void remove(int key) {
        int i = this.getIndex(key);
        if(this.bucket[i] == null){
            return;
        }
        this.bucket[i].remove(key);
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */