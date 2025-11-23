package logic;

import models.Resource;

public class Writer extends Thread {
    private Resource resource;
    private String id;

    public Writer(Resource resource, String id) {
        this.resource = resource;
        this.id = id;
    }

    @Override
    public void run() {
            while (true) {
                resource.writerIn(id);

                resource.setData();
                resource.writerOut(id);
            }
    }
}