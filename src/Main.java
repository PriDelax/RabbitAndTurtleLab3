import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        AnimalThread rabbit = new AnimalThread("Кролик",1);
        AnimalThread turtle = new AnimalThread("Черепаха",10);
        RabbitAndTurtle race = new RabbitAndTurtle(rabbit, turtle,rabbit.getPriority(),turtle.getPriority());
        race.start();
        rabbit.setPriorityThread(10);
        turtle.setPriorityThread(1);
        race.start();
    }
}