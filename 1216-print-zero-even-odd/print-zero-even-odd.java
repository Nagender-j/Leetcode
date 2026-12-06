class ZeroEvenOdd {
    private int n;
    // approach using blocking queues
    private final BlockingQueue<Integer> zeroBlockingQueue = new ArrayBlockingQueue<>(1);
    private final BlockingQueue<Integer> oddBlockingQueue = new ArrayBlockingQueue<>(1);
    private final BlockingQueue<Integer> evenBlockingQueue = new ArrayBlockingQueue<>(1);
    public ZeroEvenOdd(int n) {
        this.n = n;
        zeroBlockingQueue.add(1);
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <=n ;i++) {
            zeroBlockingQueue.take();
            printNumber.accept(0);

            if(i%2 ==0 ) {
                evenBlockingQueue.add(1);
            } else {
                oddBlockingQueue.add(1);
            }
           
        }

    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for(int i = 2; i <=n ;i+=2) {
            evenBlockingQueue.take();
            printNumber.accept(i);
            zeroBlockingQueue.add(1);
        }

    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
         for(int i = 1; i <=n ;i+=2) {
            oddBlockingQueue.take();
            printNumber.accept(i);
            zeroBlockingQueue.add(1);
        }
    }
}