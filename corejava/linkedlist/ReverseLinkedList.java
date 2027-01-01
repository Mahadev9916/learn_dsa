package org.example.corejava.linkedlist;

public class ReverseLinkedList {

        static class Node {
            int data;
            Node next;

            Node(int data) { this.data = data; }
        }

        // Iterative (preferred)
        static Node reverse(Node head) {
            Node prev = null;
            Node current = head;

            while (current != null) {
                Node next = current.next; // save the rest of the list
                current.next = prev;      // reverse the link
                prev = current;           // move prev forward
                current = next;           // move current forward
            }
            return prev;                  // new head
        }

        // Recursive
        static Node reverseRecursive(Node head) {
            if (head == null || head.next == null) return head;

            Node newHead = reverseRecursive(head.next);
            head.next.next = head;
            head.next = null;
            return newHead;
        }

        static void print(Node head) {
            for (Node n = head; n != null; n = n.next) {
                System.out.print(n.data + " -> ");
            }
            System.out.println("null");
        }

        public static void main(String[] args) {
            Node head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(3);

            print(head);                   // 1 -> 2 -> 3 -> null
            head = reverse(head);
            print(head);                   // 3 -> 2 -> 1 -> null
            head = reverseRecursive(head);
            print(head);                   // 1 -> 2 -> 3 -> null
        }
    }
