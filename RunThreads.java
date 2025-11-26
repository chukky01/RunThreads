import java.util.concurrent.ExecutorService;  // Interface for managing thread execution
import java.util.concurrent.Executors;        // Factory class for creating thread pools
import java.util.concurrent.Executor;         // Base executor interface (not used directly here)


public class RunThreads {
    
    // Main entry point
    public static void main(String[] args) {
        // Create a thread pool with exactly 2 threads
        ExecutorService threadPool = Executors.newFixedThreadPool(2);
        
        // Submit first job (Job 1) to the pool for execution
        threadPool.execute(() -> runJob("Job 1"));
        
        // Submit second job (Job 2) to the pool for execution
        threadPool.execute(() -> runJob("Job 2"));
        
        // Shut down pool after tasks complete (no new tasks accepted)
        threadPool.shutdown();
    }

    // Job to run: prints job name and executing thread name 25 times
    public static void runJob(String jobName){
        for(int i = 0; i<25; i++){
            String threadName = Thread.currentThread().getName();  // Get current thread's name
            System.out.println(jobName + " is running on " + threadName);  // Print status
        }
    }
}
