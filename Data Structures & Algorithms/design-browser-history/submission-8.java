class ListNode {
    ListNode prev;
    ListNode next;
    String val;

    ListNode(String val, ListNode prev, ListNode next){
        this.val = val;
        this.prev = prev;
        this.next = next;
    }
    
    ListNode(String val){
        this(val, null, null);
    }
}

class BrowserHistory {
    int prevPageCount;
    int nextPageCount;
    ListNode cur;

    public BrowserHistory(String homepage) {
        prevPageCount = 0;
        nextPageCount = 0;
        cur = new ListNode(homepage);
    }
    
    public void visit(String url) {
        ListNode newPage = new ListNode(url);
        newPage.prev = cur;
        cur.next = newPage;
        cur = cur.next;
        prevPageCount++;
        nextPageCount = 0;
    }
    
    public String back(int steps) {
        if(prevPageCount == 0){
            return cur.val;
        }

        if(steps>prevPageCount){
            steps = prevPageCount;
        }

        prevPageCount -= steps;
        nextPageCount += steps;

        while(steps!=0){
            cur = cur.prev;
            steps--;
        }

        return cur.val;
    }
    
    public String forward(int steps) {
        if(nextPageCount == 0){
            return cur.val;
        }

        if(steps>nextPageCount){
            steps = nextPageCount;
        }

        prevPageCount += steps;
        nextPageCount -= steps;

        while(steps!=0){
            cur = cur.next;
            steps--;
        }

        return cur.val;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */