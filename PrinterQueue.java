import java.util.LinkedList;
import java.util.Queue;

public class PrinterQueue {
    private Queue<Document> queue;

    // Constructor
    public PrinterQueue() {
        queue = new LinkedList<>();
    }

    //Add document
    public void addDocument(Document document) {
        queue.add(document);
    }

    //Remove specific document
    public void removeDocument(Document document) {
    if (queue.remove(document)) {
        System.out.println("Document removed.");
    } else {
        System.out.println("Document not found.");
    }
    }

    //Print (remove from front)
    public void printDocument() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            Document doc = queue.poll();
            System.out.println("Printing: " + doc);
        }
    }

    //Get size
    public int getQueueSize() {
        return queue.size();
    }

    //Get queue
    public Queue<Document> getQueue() {
        return queue;
    }
}