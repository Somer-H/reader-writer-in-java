package logic;

import models.Resource;

public class Reader extends Thread {
    private Resource resource;
    private String id;

    public Reader(Resource resource, String id) {
        this.resource = resource;
        this.id = id;
    }

    @Override
    public void run() {
            while (true) {
                resource.readerIn(id);
                int val = resource.getData();
                resource.readerOut(id);
            }
    }
}