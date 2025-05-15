package seng201.team0.services;

import javafx.application.Platform;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class RaceExecutor {

    private final ScheduledExecutorService executor;

    public RaceExecutor() {
        this.executor = Executors.newScheduledThreadPool(1);
    }

    public void addTask(Runnable task) {
        //This method should submit new tasks to the executor service.
        executor.submit(task);
    }

    public void addScheduledTask(Runnable Task, long delay, TimeUnit unit) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Platform.runLater(Task);
    }

    public ScheduledExecutorService getExecutor() {
        //This should return your executor service.
        return executor;
    }

    public void killExecutor() {
        //This method should shut down your ExecutorService, you will need to look at the API documentation to find out how to do this.
        executor.shutdown();
    }
}
