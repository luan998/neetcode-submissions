class MinStack {
    
    Integer[] stack;
    Integer[] minStack;

    int size = 0;
    public MinStack() {
        stack = new Integer[10];
        minStack = new Integer[10];
    }

    public void push(int val) {
        if(size>=stack.length){
            stack = Arrays.copyOf(stack, stack.length*2);
            minStack = Arrays.copyOf(minStack, stack.length*2);
        }
        stack[size] = val;
        if(size == 0) {
            minStack[size] = val;
        }
        else if(val < minStack[size-1]){
            minStack[size] = val;
        } else {
            minStack[size] = minStack[size-1];
        }
        size++;
    }

    public void pop() {
        size--;
        stack[size] = null;
        minStack[size] = null;

        if(size > 10 && size < stack.length/4){
            stack = Arrays.copyOf(stack, stack.length/2);
            minStack = Arrays.copyOf(minStack, stack.length/2);
        }
    }

    public int top() {
        return stack[size-1];
    }

    public int getMin() {
        return minStack[size-1];
    }
}