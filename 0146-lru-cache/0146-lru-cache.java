class Node {
    int key;
    int value;
    Node next;
    Node prev;

    Node(int key, int value){
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    int size;
    HashMap<Integer, Node> map;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.size = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

     private void addNode(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        Node previous = node.prev;
        Node next = node.next;

        previous.next = next;
        next.prev = previous;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        
        Node node = map.get(key);
        removeNode(node);
        addNode(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
        Node node = map.get(key);

        node.value = value;

        removeNode(node);
        addNode(node);
        }

        else {
        Node node = new Node(key, value);

        map.put(key, node);
        addNode(node);

        if (map.size() > size) {
            Node lru = tail.prev;

            removeNode(lru);
            map.remove(lru.key);
        }
    }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */