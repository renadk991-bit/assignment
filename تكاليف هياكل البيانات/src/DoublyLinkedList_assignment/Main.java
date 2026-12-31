package DoublyLinkedList_assignment;

public class Main {


        public static void main(String[] args) {
            DoublyLinkedList<Integer> list = new DoublyLinkedList<Integer>();
            // Lecture Main
            list.addFirst(7);
            list.addFirst(8);
            list.addFirst(5);
            list.addLast(6);
            list.addLast(2);
            list.addLast(1);
            list.display();

            // Question 10
            System.out.println("\nQuestion 10");
            DoublyLinkedList<Integer> list2 = new DoublyLinkedList<>();
            list2.addLast(10);
            list2.addLast(20);
            list2.addLast(10);
            list2.addLast(30);
            list2.addLast(20);
            System.out.println("Before:");
            list2.display();
            list2.removeDuplicates();
            System.out.println("After:");
            list2.display();

            System.out.println("--------------------------------------------------------");
            // Question 12
            System.out.println("\nQuestion 12");
            DoublyLinkedList<Integer> list3 = new DoublyLinkedList<>();
            list3.addLast(10);
            list3.addLast(20);
            list3.addLast(30);
            list3.addLast(40);
            System.out.println("Search 30: " + list3.search(30));
            System.out.println("Search 50: " + list3.search(50));
        }
    }

