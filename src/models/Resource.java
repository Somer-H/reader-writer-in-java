package models;

public class Resource {
    private int activeReaders = 0;
    private boolean isWriter = false;
    private int data = 0;

    public synchronized void readerIn(String id) {
        while (isWriter) {
            try {
                System.out.println(id + " waiting for read");
                wait();
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        activeReaders++;
        System.out.println(id + " reading. (Readers: " + activeReaders + ")");
    }

    public synchronized void readerOut(String id) {
        activeReaders--;
        System.out.println(id + " stop reading.");

        if (activeReaders == 0) {
            notifyAll();
        }
    }

    public synchronized void writerIn(String id) {
        while (activeReaders > 0 || isWriter) {
            try {
                System.out.println(id + " waiting for Write");
                wait();
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        isWriter = true;
        System.out.println(id + " start to write");
    }

    public synchronized void writerOut(String id) {
        isWriter = false;
        System.out.println(id + " stop to write");

        notifyAll();
    }

    public int getData() { return data; }
    public void setData() { data++; }
}