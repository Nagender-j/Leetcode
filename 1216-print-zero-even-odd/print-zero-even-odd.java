class ZeroEvenOdd {
    private int n;
    volatile int turn = 0;

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i++) {
            while (turn != 0) {
                
            }

            printNumber.accept(0);
            if(i%2 == 0) {
                turn = 2;
            } else {
                turn = 1;
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {

        for(int i = 2; i<=n; i+=2) {
            while(turn != 2) {

            }

            printNumber.accept(i);
            turn = 0;
        }

    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i<=n; i+=2) {
            while(turn != 1) {

            }

            printNumber.accept(i);
            turn = 0;
        }
    }
}