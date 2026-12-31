package SinglyLinkedList_assignment;

public class SinglyLinkedList {
        private Node head = null;
        private Node tail = null;
        private int size = 0;

        private static class Node {
            int data;
            Node next;

            public Node(int data, Node next) {
                this.data = data;
                this.next = next;
            }
        }


        public void addLast(int data) {
            Node newest = new Node(data, null);

            if (size == 0)
                head = newest;
            else
                tail.next = newest;

            tail = newest;
            size++;
        }


        // Q6
        public void rotateRight(int k) {

            if (head == null || k == 0)
                return;

            k = k % size;

            if (k == 0)
                return;

            for (int i = 0; i < k; i++) {

                Node current = head;

                while (current.next != tail) {
                    current = current.next;
                }

                tail.next = head;
                head = tail;
                tail = current;
                tail.next = null;
            }
        }

        // Q8
        public int findIndex(int data) {

            Node current = head;
            int index = 0;

            while (current != null) {

                if (current.data == data)
                    return index;

                current = current.next;
                index++;
            }

            return -1;
        }

        public void display() {
            Node current = head;

            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }

            System.out.println();
        }
    }



























