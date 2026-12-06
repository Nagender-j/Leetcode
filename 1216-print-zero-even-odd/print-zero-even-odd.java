class ZeroEvenOdd {

    // approach : use explit lock and wait and notify specific threads wait on their independent condition
    private int n;
    volatile int turn = 0;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition zeroCondition = lock.newCondition();
    private final Condition oddCondition = lock.newCondition();
    private final Condition evenCondition = lock.newCondition();

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i++) {
            lock.lock();
            try {
                while (turn != 0) {
                    zeroCondition.await();
                }

                printNumber.accept(0);
                if(i%2 == 0) {
                    turn = 2;
                    evenCondition.signal();
                } else {
                    turn = 1;
                    oddCondition.signal();
                }

            } catch(Exception exception) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }

        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        
        for(int i = 2; i<=n; i+=2) {
            lock.lock();
            try {
                while (turn != 2) {
                    evenCondition.await();
                }

                printNumber.accept(i);
                turn = 0;
                zeroCondition.signal();
            } catch(Exception exception) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }

        }

    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i<=n; i+=2) {
            lock.lock();
            try {
                while (turn != 1) {
                    oddCondition.await();
                }

                printNumber.accept(i);
                turn = 0;
                zeroCondition.signal();
            } catch(Exception exception) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }

        }
    }
}