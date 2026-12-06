enum Turn {
    NUMBER, FIZZ, BUZZ, FIZZ_BUZZ;
}

class FizzBuzz {
    private int n;
    private final Lock lock = new ReentrantLock();
    private final Condition numberCondition = lock.newCondition();
    private final Condition fizzCondition = lock.newCondition();
    private final Condition buzzCondition = lock.newCondition();
    private final Condition fizzBuzzCondition = lock.newCondition();

    private volatile Turn curTurn;
    /*
        turn = 0 -> number
     */
  public FizzBuzz(int n) {
        this.n = n;
        this.curTurn = Turn.NUMBER;
    }

    // printFizz.run() outputs "fizz".
    public void fizz(Runnable printFizz) throws InterruptedException {
        for(int i = 3; i <= n; i+=3) {
            lock.lock();
            try {
            if(i%3 == 0 && i%5 != 0) {
                while(!Turn.FIZZ.equals(curTurn)) {
                    fizzCondition.await();
                }
                
                printFizz.run();
                curTurn = Turn.NUMBER;
                numberCondition.signal();
            }
            } finally {
                lock.unlock();
            }

        }
    }

    // printBuzz.run() outputs "buzz".
    public void buzz(Runnable printBuzz) throws InterruptedException {
        for(int i = 5; i <= n; i+=5) {
            lock.lock();
            try {
            if(i%5==0 && i%3 != 0) {
                while(!Turn.BUZZ.equals(curTurn)) {
                        buzzCondition.await();
                }
                printBuzz.run();
                curTurn = Turn.NUMBER;
                numberCondition.signal();
            }
            }finally {
                lock.unlock();
            }

        }  
    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        for(int i = 15; i <= n; i+=15) {
            lock.lock();
            try {
            while(!Turn.FIZZ_BUZZ.equals(curTurn)) {
                        fizzBuzzCondition.await();
                }
            printFizzBuzz.run();
            curTurn = Turn.NUMBER;
            numberCondition.signal();
            } finally {
                lock.unlock();
            }
        }  
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void number(IntConsumer printNumber) throws InterruptedException {
        for(int i = 1; i <= n; i++) {
           lock.lock();
           try {
           while(!Turn.NUMBER.equals(curTurn)) {
                numberCondition.await();
            }
       
            // control handover
            if(i%3 == 0 && i%5 == 0) {
               curTurn = Turn.FIZZ_BUZZ;
               fizzBuzzCondition.signal();
            } else if(i%3 == 0) {
               curTurn = Turn.FIZZ;
               fizzCondition.signal();
            } else if(i%5 ==0 ) {
               curTurn = Turn.BUZZ;
               buzzCondition.signal();
            } else {
                printNumber.accept(i);
            }
           } finally {
            lock.unlock();
           }

        }
    }
}