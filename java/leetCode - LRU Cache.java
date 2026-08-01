import java.util.*;

class CacheItem {
    CacheItem prev;
    CacheItem next;
    int key;
    int value;
    public CacheItem(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    // 맨 앞, 맨 뒤에 접근해야 한다.
        //  Double Linked List
    // O(1) 으로 접근
        // HashMap
    // capacity

    int capacity;
    Map<Integer, CacheItem> map;
    CacheItem head;
    CacheItem tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
    }
    
    public int get(int key) {
        // 없으면 return -1;
        if (!map.containsKey(key)) {
            return -1;
        } else {
            // 원래 있으면 가져오기
            // 그 위치를 맨 앞으로
                // 맨 앞에 있다면 ?
            CacheItem curr = map.get(key);
            
            if(head == curr) {
            } else {
                // 맨 뒤에 있다면?
                if(tail == curr) {
                    head.prev = curr;
                    curr.next = head;
                    head = curr;
                    tail = tail.prev;
                    tail.next = null;
                    head.prev = null;
                } else {
                    // 중간에 있다면 ?
                    // head - head.next - ... - curr.prev - curr - curr.next 
                    // curr - head - head.next - ... curr.prev - curr.next
                    if(curr.prev != null) curr.prev.next = curr.next;
                    if(curr.next != null) curr.next.prev = curr.prev;
                    head.prev = curr;
                    curr.next = head;
                    curr.prev = null;
                    head = curr;
                }
            }
                
            return curr.value;
        }
    }
    
    public void put(int key, int value) {
        CacheItem curr = map.get(key);

        // 이미 있는 경우 변경
        if(curr != null) {
            curr.value = value;
            get(key);
        } else {
            curr = new CacheItem(key, value);
            // 아무것도 없으면 세팅
            if (map.size() == 0) {
                head = curr;
                tail = curr;
            } else {
                // 이미 뭐가 있으면 적용    
                curr.next = head;
                head.prev = curr;
                head = curr;
            }

            map.put(key, curr);
        }

        if(capacity < map.size()) {
            map.remove(tail.key);
            tail = tail.prev;
            tail.next = null;
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
