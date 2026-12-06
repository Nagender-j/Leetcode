class BoundedBlockingQueue {
    // semaphore based solution
    private final Semaphore producerSemaphore;
    private final Semaphore consumerSemaphore;
    private final Queue<Integer> queue;
    public BoundedBlockingQueue(int capacity) {
        this.producerSemaphore = new Semaphore(capacity);
        this.consumerSemaphore = new Semaphore(0);
        this.queue = new ConcurrentLinkedQueue<>();

    }
    
    public void enqueue(int element) throws InterruptedException {
        producerSemaphore.acquire();
        queue.add(element);
        consumerSemaphore.release();
    }
    
    public int dequeue() throws InterruptedException {
        consumerSemaphore.acquire();
        int take = queue.poll();
        producerSemaphore.release();

        return take;
    }
    
    public int size() {
        return queue.size();
    }
}