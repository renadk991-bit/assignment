package CircularLinkedList_assignment;

public class CircularLinkedList<E> {


        private Node<E> tail;
        private int size;

        public CircularLinkedList() {
            tail = null;
            size = 0;
        }

        public void addLast(E data) {
            if (size == 0) {
                Node<E> newNode = new Node<>(data, null);
                tail = newNode;
                newNode.setNext(tail);
            } else {
                Node<E> newNode = new Node<>(data, tail.getNext());
                tail.setNext(newNode);
                tail = newNode;
            }
            size++;
        }

        // Q14
        public E removeAtPosition(int position) {

            if (position < 1 || position > size)
                return null;

            if (position == 1) {
                E delete = tail.getNext().getData();

                if (tail == tail.getNext())
                    tail = null;
                else
                    tail.setNext(tail.getNext().getNext());

                size--;
                return delete;
            }

            Node<E> temp = tail.getNext();

            for (int i = 1; i < position - 1; i++)
                temp = temp.getNext();

            Node<E> deleted = temp.getNext();
            E answer = deleted.getData();

            temp.setNext(deleted.getNext());

            if (deleted == tail)
                tail = temp;

            size--;
            return answer;
        }


        // Q16
        public CircularLinkedList<E>[] split() {

            CircularLinkedList<E> first =
                    new CircularLinkedList<>();

            CircularLinkedList<E> second =
                    new CircularLinkedList<>();

            CircularLinkedList<E>[] result =
                    new CircularLinkedList[2];

            if (tail == null) {
                result[0] = first;
                result[1] = second;
                return result;
            }

            Node<E> temp = tail.getNext();
            int firstSize = (size + 1) / 2;

            for (int i = 0; i < size; i++) {

                if (i < firstSize)
                    first.addLast(temp.getData());
                else
                    second.addLast(temp.getData());

                temp = temp.getNext();
            }

            result[0] = first;
            result[1] = second;

            return result;
        }

        public void display() {
            if (size == 0)
                return;

            Node<E> temp = tail.getNext();

            do {
                System.out.print(temp.getData() + "-->");
                temp = temp.getNext();
            } while (temp != tail.getNext());

            System.out.println("go first " + temp.getData());
        }

        class Node<E> {
            private E data;
            private Node<E> next;

            public Node(E data, Node<E> next) {
                this.data = data;
                this.next = next;
            }

            public E getData() {
                return data;
            }

            public void setData(E data) {
                this.data = data;
            }

            public Node<E> getNext() {
                return next;
            }

            public void setNext(Node<E> next) {
                this.next = next;
            }
        }
    }











