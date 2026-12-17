
package semester5_data_structure;

public class Main2 {

    public static void main(String[] args) {

        assignemtn_printer<String> jobs =
                new assignemtn_printer<>();

        // ENQUEUE
        jobs.enqueue("J101 | Ali | Assignment.docx | 5 pages");
        jobs.enqueue("J102 | Ahmed | Report.pdf | 3 pages");
        jobs.enqueue("J103 | Hawa | Notes.docx | 4 pages");
        jobs.enqueue("J104 | Warsame | Project.pdf | 6 pages");

        // DISPLAY
        System.out.println("Waiting Jobs:");
        jobs.displayAll();

        // DEQUEUE
        System.out.println("\nRemoved: " + jobs.dequeue());
        System.out.println("Removed: " + jobs.dequeue());

        // ENQUEUE AGAIN
        jobs.enqueue("J105 | Mohamed | Java.pdf | 8 pages");
        jobs.enqueue("J106 | Hassan | Network.docx | 2 pages");

        // DISPLAY
        System.out.println("\nWaiting Jobs:");
        jobs.displayAll();

        // ENQUEUE J107
        jobs.enqueue("J107 | Fatima | Database.pdf | 5 pages");

        System.out.println("\nCapacity: " + jobs.capacity());
        System.out.println("Size: " + jobs.size());

        // DISPLAY ALL
        System.out.println("\nAll Waiting Jobs:");
        jobs.displayAll();

        // FIRST
        System.out.println("\nFirst Job: " + jobs.first());

        // OTHER OPERATIONS
        System.out.println("Size: " + jobs.size());
        System.out.println("Empty: " + jobs.isEmpty());
        System.out.println("Full: " + jobs.isFull());

        // DEQUEUE ALL
        System.out.println("\nPrinting Jobs:");

        while (!jobs.isEmpty()) {
            System.out.println("Printed: " + jobs.dequeue());
        }

        System.out.println("Size: " + jobs.size());
        System.out.println("Empty: " + jobs.isEmpty());

        // EXPAND CAPACITY SEPARATELY
        System.out.println("\nSeparate Expansion Test:");

        assignemtn_printer<String> test =
                new assignemtn_printer<>();

        test.enqueue("J103 | Hawa | Notes.docx | 4 pages");
        test.enqueue("J104 | Warsame | Project.pdf | 6 pages");

        System.out.println("Before expansion:");
        System.out.println("Capacity: " + test.capacity());
        System.out.println("Size: " + test.size());

        test.expandCapacity();

        System.out.println("After expansion:");
        System.out.println("Capacity: " + test.capacity());
        System.out.println("Size: " + test.size());

        test.displayAll();
    }
}
