class FooBar {
    private int n;
    int flag = 0;

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {

         synchronized(this) {
            while(flag == 1) {
                // bar is getting printed wait 
                wait();
            }
            	// printFoo.run() outputs "foo". Do not change or remove this line.
        	printFoo.run();
            flag = 1;
            notifyAll();
         }    
        
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            synchronized(this) {
                while(flag == 0) {
                    wait();
                }
                 // printBar.run() outputs "bar". Do not change or remove this line.
        	printBar.run();
            flag = 0;
            notifyAll();
            }
           
        }
    }
}