import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static java.util.concurrent.Executors.newFixedThreadPool;

public class RabbitAndTurtle extends Thread{
    public int rabbit_priority;
    public int turtle_priority;
    RabbitAndTurtle(AnimalThread rabbit, AnimalThread turtle, int rabbit_priority, int turtle_priority) {
        this.rabbit_priority = rabbit_priority;
        this.turtle_priority = turtle_priority;
        ExecutorService executorService = newFixedThreadPool(2);
        rabbit.setPriorityThread(turtle_priority);
        turtle.setPriorityThread(rabbit_priority);
        rabbit.start();
        turtle.start();
    }
}
