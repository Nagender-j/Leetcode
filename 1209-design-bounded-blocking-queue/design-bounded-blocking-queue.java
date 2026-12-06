class BoundedBlockingQueue {
    Queue<Integer> queue;
    Lock lock;
    int size;
    Condition fullCondition ;
    Condition emptyCondition;

    public BoundedBlockingQueue(int capacity) {
        this.size = capacity;
        queue = new LinkedList<>();
        lock = new ReentrantLock();
        fullCondition = lock.newCondition();
        emptyCondition = lock.newCondition();
    }
    
    public void enqueue(int element) throws InterruptedException {
        lock.lock();
        try {
        while(queue.size() == size) {
            fullCondition.await();
        }

        queue.add(element);

        emptyCondition.signal(); // saying now it's not empty , u can consume

        } finally {
            lock.unlock();
        }


    }
    
    public int dequeue() throws InterruptedException {
       lock.lock();
        try {
        while(queue.size() == 0) {
            emptyCondition.await();
        }

        int item = queue.poll();

        fullCondition.signal(); // saying now it's not full , u can consume
        return item;
        } finally {
            lock.unlock();
        }
    }
    
    public int size() {
        lock.lock();
        try {
             return queue.size();
        } finally {
            lock.unlock();
        }
       
    }
}