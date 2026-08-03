class Node {
    int value;
    Node preNode;
    Node nextNode;
}

class MyCircularQueue {
    // FIFO구조
    // 데이터가 들어가면서 다음것이 생기는 구조이다.
    // 그냥 Queue 랑 비슷한데, 무슨 차이가 있는가.
    
    // 각 노드는 처음부터 끝까지 존재한다.
        // 최초 / 마지막이 존재하면 된다.
    // 전체 큐의 크기를 정해둔다.
    // 갯수를 정한다.

    Node first;
    Node last;
    int maxSize;
    int size;

    public MyCircularQueue(int k) {
        this.maxSize = k;
        this.size = 0;
    }
    
    public boolean enQueue(int value) {
        // 빈 상태에서 만들 때
        if(size == 0) {
            Node node = new Node();
            node.value = value;

            first = node;
            last = node;
            size++;
        } else if (size < maxSize) {
            // 아직 넣을 수 있을 때
            Node node = new Node();
            node.value = value;
            first.preNode = node;
            node.nextNode = first;
            first = node;
            size++;
        } else {
            // 꽉찬 상태
            return false;
        }

        return true;
    }
    
    public boolean deQueue() {
        if(size == 0) {
            // 다 뺐다면?
            return false;
        } else if(size != 1){
            // 다 빼는게 아닌 경우
            // 뺄 수 있는 상태인 경우
            // 가장 뒤에 있는 (가장 일찍 들어간) 노드를 빼주면 된다.
            // 그리고 그 전 노드가 맨 뒤가 되고, 이거랑 가장 앞 노드를 이어준다.
            last = last.preNode;
            first.preNode = last;
            last.nextNode = first;
            size--;
        } else {
            // 모든 노드를 다 빼는경우
            first = null;
            last = null;
            size = 0;
        }

        return true;
    }
    
    public int Front() {
        if(last == null) return -1;
        return last.value;
    }
    
    public int Rear() {
        if(first == null) return -1;
        return first.value;
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==maxSize;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
