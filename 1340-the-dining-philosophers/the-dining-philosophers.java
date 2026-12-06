class DiningPhilosophers {
    private final Semaphore permits = new Semaphore(4);
    private Semaphore[] forkSemaphores = new Semaphore[5];
    public DiningPhilosophers() {
        for(int i = 0 ; i < 5; i++) {
            forkSemaphores[i] = new Semaphore(1);
        }
    }

    // call the run() method of any runnable to execute its code
    public void wantsToEat(int philosopher,
                           Runnable pickLeftFork,
                           Runnable pickRightFork,
                           Runnable eat,
                           Runnable putLeftFork,
                           Runnable putRightFork) throws InterruptedException {
        
        //1. take a permit
        permits.acquire();

        // 2. take forks
        int leftFork = philosopher;
        int rightFork = (philosopher+1) % 5;

        forkSemaphores[leftFork].acquire();
      
        forkSemaphores[rightFork].acquire();
       pickLeftFork.run();  
        pickRightFork.run();

        // 3. eat as i got forks
        eat.run();
        
        putLeftFork.run();
        putRightFork.run();
        forkSemaphores[leftFork].release();
      
        forkSemaphores[rightFork].release();
          
      


      permits.release();



        
    }
}