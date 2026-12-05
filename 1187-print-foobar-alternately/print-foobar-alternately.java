class FooBar {
    private int n;
    private ReentrantLock lock = new ReentrantLock();
    private Condition fooPrintingCondition = lock.newCondition();
    private Condition barPrintingCondition = lock.newCondition();
    int flag = 0;

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
           try {
            lock.lock();
           while(flag == 1) {
            barPrintingCondition.await();
           } 
        	// printFoo.run() outputs "foo". Do not change or remove this line.
        	printFoo.run();
            flag = 1;
            fooPrintingCondition.signalAll();
           } catch(Exception e) {

           } finally {
            lock.unlock();
           }
         
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            try {
            lock.lock();
           while(flag == 0) {
            fooPrintingCondition.await();
           } 
        	// printFoo.run() outputs "foo". Do not change or remove this line.
        	printBar.run();
            flag = 0;
            barPrintingCondition.signalAll();
           } catch(Exception e) {

           } finally {
            lock.unlock();
           }
         
        }
    }
}