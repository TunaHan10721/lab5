package exercise1;

/**
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  220446033
 * Your Date:        26.12.2026
 */
public class QueueUsingArrayDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        Queue<String> queue = new Queue<>(10);

        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        System.out.println("Original Queue: " + queue);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("First Student: " + queue.peek());
        System.out.println();

        System.out.println("Removing three students:");
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println();

        System.out.println("Queue After Removal: " + queue);
        System.out.println("Final Queue Size: " + queue.size());

        // QUESTION ANSWER:
        // Rear is already at index 9.
        // Even though we removed 3 students, the empty spots at the start are not used again.
        // So it tries to go to index 10 and gives an error.
        // We can use a % operator so rear goes back to index 0 when it reaches the end.
    }
}