package DoublyLinkedList_assignment;

public class DoublyLinkedList<E> {

        private Node<E> header;
        private Node<E> trailer;
        private int size = 0;
        public DoublyLinkedList() {
            header = new Node<>(null, null, null);
            trailer = new Node<>(null, header, null);
            header.setNext(trailer);
        }
        public int size() {
            return size;
        }
        public boolean isEmpty() {
            return size() == 0;
        }
        private void addBetween(Node<E> p, E data, Node<E> n) {
            Node<E> newNode = new Node<>(data, p, n);
            p.setNext(newNode);
            n.setPrev(newNode);
            size++;
        }
        public void addFirst(E data) {
            addBetween(header, data, header.getNext());
        }
        public void addLast(E data) {
            addBetween(trailer.getPrev(), data, trailer);
        }
        public E getFirst() {
            if (isEmpty()) return null;
            return header.getNext().getData();
        }
        public E getLast() {
            if (isEmpty()) return null;
            return trailer.getPrev().getData();
        }
        private E remove(Node<E> deletedNode) {
            if (isEmpty()) return null;
            E delete = deletedNode.getData();
            Node<E> p = deletedNode.getPrev();
            Node<E> n = deletedNode.getNext();
            p.setNext(n);
            n.setPrev(p);
            size--;
            return delete;
        }
        public E removeFirst() {
            return remove(header.getNext());
        }
        public E removeLast() {
            return remove(trailer.getPrev());
        }
        public void display() {
            Node<E> temp = header.getNext();
            while (temp != trailer) {
                System.out.print(temp.getData() + " <-> ");
                temp = temp.getNext();
            }
            System.out.println("trailer --> null");
        }
        // Question 10: Remove Duplicates
        public void removeDuplicates() {
            Node<E> current = header.getNext();
            while (current != trailer) {
                Node<E> temp = current.getNext();
                while (temp != trailer) {
                    if (current.getData().equals(temp.getData())) {
                        Node<E> next = temp.getNext();
                        remove(temp);
                        temp = next;
                    } else {
                        temp = temp.getNext();
                    }
                }
                current = current.getNext();
            }
        }
        // Question 12: Search Element
        public boolean search(E data) {
            Node<E> temp = header.getNext();
            while (temp != trailer) {
                if (temp.getData().equals(data))
                    return true;
                temp = temp.getNext();
            }
            return false;
        }
        class Node<E> {
            private E data;
            private Node<E> prev;
            private Node<E> next;
            public Node(E data, Node<E> prev, Node<E> next) {
                this.data = data;
                this.prev = prev;
                this.next = next;
            }
            public E getData() {
                return data;
            }
            public Node<E> getPrev() {
                return prev;
            }
            public void setPrev(Node<E> prev) {
                this.prev = prev;
            }
            public Node<E> getNext() {
                return next;
            }
            public void setNext(Node<E> next) {
                this.next = next;
            }
        }
    }

