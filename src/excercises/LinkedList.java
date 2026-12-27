package src.excercises;

public class LinkedList {
    public static void main(String[] args) {
        // Exercise 1: Creating and Displaying a Linked List
        java.util.LinkedList<String> linkedList = new java.util.LinkedList<>();
        linkedList.add("apple");
        linkedList.add("banana");
        linkedList.add("cherry");

        System.out.println("Original List:");
        for (String element : linkedList) {
            System.out.println(element);
        }

        linkedList.addFirst("orange");
        System.out.println("\nAfter adding orange:");
        for (String element : linkedList) {
            System.out.println(element);
        }

        linkedList.remove(2);
        System.out.println("\nAfter removing banana:");
        for (String element : linkedList) {
            System.out.println(element);
        }

        System.out.println("\nElement at index 1: " + linkedList.get(1));
        System.out.println("Size of the linked list: " + linkedList.size());
    }
}
