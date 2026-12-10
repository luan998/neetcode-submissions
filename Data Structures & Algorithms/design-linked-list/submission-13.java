class ListNode {
    int val;
    ListNode prev;
    ListNode next;
    ListNode(int val, ListNode next, ListNode prev){
        this.val = val;
        this.next = next;
        this.prev = prev;
    }

    ListNode(int val) {
        this(val, null, null);
    }
}

class MyLinkedList {

    ListNode head;
    ListNode tail;
    int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
    
    public int get(int index) {
        int cont = 0;
        ListNode tempHead = head;
        if(index<= size-1){
            while(cont!=index) {
                tempHead = tempHead.next;
                cont++;
            }
            return tempHead.val;
        }
        return -1;
    
    }
    
    public void addAtHead(int val) {
        ListNode cur = new ListNode(val);
        if(head == null){
            head = cur;
            if(tail == null){
                tail = cur;
            }
        }else{
            head.prev = cur;
            cur.next = head;
            head = cur;
        }
        size++;
    }
    
    public void addAtTail(int val) {
        ListNode curTail = new ListNode(val);
    
        if (tail == null) {
            head = curTail;
            tail = curTail;
        } else {
            tail.next = curTail;
            curTail.prev = tail;
            tail = curTail; 
        }
    
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        int cont = 0;
        ListNode temp = head;
        if (index >= 0 && index <= size){
            if(index == 0){
                addAtHead(val);
            } else if(index == size){
                addAtTail(val);
            } else {
                while(index != cont){
                temp = temp.next;
                cont++;
            }
            ListNode cur = new ListNode(val);
            ListNode tempPrev = temp.prev;
            tempPrev.next = cur;
            cur.prev = tempPrev;
            temp.prev = cur;
            cur.next = temp;
            size++;
            }
        }
    }
    
    public void deleteAtIndex(int index) {
        int cont = 0;
        ListNode temp = head;
        if(index<= size-1){
            while(index != cont){
                temp = temp.next;
                cont++;
            }
            if(temp == tail){
                ListNode tempPrev = temp.prev;
                tempPrev.next = null;
                tail = tempPrev;
            } else if(temp == head){
                ListNode tempNext = temp.next;
                tempNext.prev = null;
                head = tempNext;
            } 
            else{
            ListNode tempPrev = temp.prev;
            ListNode tempNext = temp.next;
        
            tempPrev.next = tempNext;
            tempNext.prev = tempPrev;

            }
            size--;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */