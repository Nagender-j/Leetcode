class ZeroEvenOdd {

    // approach : use intrinsic lock and wait and notify all threads 
    private int n;
    volatile int turn = 0;

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i++) {
            synchronized(this) {
                while (turn != 0) {
                    wait();
                }

                printNumber.accept(0);
                if(i%2 == 0) {
                    turn = 2;
                } else {
                    turn = 1;
                }

                notifyAll();
            }

        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        
        for(int i = 2; i<=n; i+=2) {
            synchronized(this) {
                while(turn != 2) {
                    wait();
                }

                printNumber.accept(i);
                turn = 0;

                notifyAll();
            }

        }

    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i<=n; i+=2) {
            synchronized(this) {
                while(turn != 1) {
                    wait();
                }

                printNumber.accept(i);
                turn = 0;

                notifyAll();
            }
        }
    }
}