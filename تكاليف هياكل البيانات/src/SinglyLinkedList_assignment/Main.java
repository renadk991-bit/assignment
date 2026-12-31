package SinglyLinkedList_assignment;

public class Main {
    public static void main(String[] args) {
        //Q6
        SinglyLinkedList list = new SinglyLinkedList();

            list.addLast(10);
            list.addLast(20);
            list.addLast(30);
            list.addLast(40);
            list.addLast(50);

            System.out.println("base List:");
            list.display();

            list.rotateRight(2);

            System.out.println("After Rotate Right:");
            list.display();

        System.out.println("-----------------------------------------------------");

        //Q8
        System.out.println("Index of 30: "+ list.findIndex(30));
        System.out.println("Index of 100: "+ list.findIndex(100));
}
}
