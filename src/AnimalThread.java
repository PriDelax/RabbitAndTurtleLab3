public class AnimalThread extends Thread{
    public String nameThread;
    public int priorityThread;
    AnimalThread(String nameThread, int priorityThread){
        this.nameThread = nameThread;
        Thread thread = new Thread(this, this.nameThread);
        this.priorityThread = priorityThread;
    }
    public void setPriorityThread(int newPriority){
        this.priorityThread = newPriority;
    }
    public void run(){
        System.out.println("Поток  запущен");
        for (int i = 1; i <= 50; i++) {
            System.out.println(this.nameThread + " пробежал " + i + "м");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Главный поток прерван");
            }
        }
        System.out.println("Главный поток завершен");
    }
}
