class MyCircularQueue {
    int l[];
    int k;
    int rear=0;
    int front=0;
    public MyCircularQueue(int k) {
        this.k=k;
        l=new int[k];
    }
    
    public boolean enQueue(int value) {
        if(rear==k)
        {
            return false;
        }
        l[rear]=value;
        rear++;
        return true;
    }
    
    public boolean deQueue() {
        if(rear==0)
        {
            return false;
        }
        for(int i=1;i<rear;i++)
        {
            l[i-1]=l[i];
        }
        rear--;
        l[rear]=0;
        return true;
    }
    
    public int Front() {
        if(rear==0)
        {
            return -1;
        }
        return l[front];
    }
    
    public int Rear() {
        if(rear==0)
        {
            return -1;
        }
        return l[rear-1];
    }
    
    public boolean isEmpty() {
        if(rear==0)
        {
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
        if(rear==k)
        {
            return true;
        }
        return false;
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