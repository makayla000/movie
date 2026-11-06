package edu.kirkwood.view;

public class Animator implements Runnable {
    private final String message;
    private final String[] states = {".", "..", "...", "...."};
    private int currentStateIndex = 0;
    private volatile boolean running = true;

    public Animator(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        while(running) {
            System.out.println("\n" + message + states[currentStateIndex]);
            currentStateIndex = (currentStateIndex + 1) % states.length;
            try {
                Thread.sleep(400); // animate the dots every 4/10ths of a second
                running = false;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        String cleanup = " ".repeat(message.length());
        System.out.println("\n" + cleanup+ "\n");
    }
}