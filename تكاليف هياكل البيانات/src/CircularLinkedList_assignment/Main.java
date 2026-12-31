package CircularLinkedList_assignment;

public class Main {

        public static void main(String[] args) {
        //Q14
            CircularLinkedList<Integer> list =
                    new CircularLinkedList<>();

            list.addLast(10);
            list.addLast(20);
            list.addLast(30);
            list.addLast(40);
            list.addLast(50);

            System.out.println("base List:");
            list.display();


            System.out.println("After Delete:");
            list.display();

            System.out.println("------------------------------------------------");

            //Q16
            CircularLinkedList<Integer>[] lists =
                    list.split();

            System.out.println("First Half:");
            lists[0].display();

            System.out.println("Second Half:");
            lists[1].display();
        }
    }






