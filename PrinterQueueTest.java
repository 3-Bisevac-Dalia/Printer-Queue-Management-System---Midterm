import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PrinterQueueTest {

    @Test
    public void testAddDocument() {
        PrinterQueue pq = new PrinterQueue();
        Document d1 = new Document("HW1", 5);

        pq.addDocument(d1);

        assertEquals(1, pq.getQueueSize());
    }

    @Test
    public void testRemoveDocument() {
        PrinterQueue pq = new PrinterQueue();
        Document d1 = new Document("HW1", 5);

        pq.addDocument(d1);
        pq.removeDocument(d1);

        assertEquals(0, pq.getQueueSize());
    }

    @Test
    public void testPrintDocument() {
        PrinterQueue pq = new PrinterQueue();
        Document d1 = new Document("HW1", 5);

        pq.addDocument(d1);
        pq.printDocument();

        assertEquals(0, pq.getQueueSize());
    }

    @Test
    public void testQueueSize() {
        PrinterQueue pq = new PrinterQueue();

        pq.addDocument(new Document("A", 2));
        pq.addDocument(new Document("B", 3));

        assertEquals(2, pq.getQueueSize());
    }
}