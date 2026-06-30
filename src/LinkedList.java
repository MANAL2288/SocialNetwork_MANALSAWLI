package project;

/**
 * project.LinkedList class implements a linked list.
 *
 *Manal Sawli
 */
public class LinkedList {

    /**
     * Inner class representing an element of the linked list.
     */
    private class ListElement {
        /** The value stored in this element */
        private Object el1;

        /** Reference to the next element in the list */
        private ListElement el2;

        /**
         * Constructor with value and next element
         *
         * @param el The value of the element
         * @param nextElement The next element in the list
         */
        public ListElement(Object el, ListElement nextElement) {
            el1 = el;
            el2 = nextElement;
        }

        /**
         * Constructor with value only
         *
         * @param el The value of the element
         */
        public ListElement(Object el) {
            this(el, null);
        }

        /** @return The value of this element */
        public Object first() {
            return el1;
        }

        /** @return The next element in the list */
        public ListElement rest() {
            return el2;
        }

        /** Sets the value of this element */
        public void setFirst(Object value) {
            el1 = value;
        }

        /** Sets the next element in the list */
        public void setRest(ListElement value) {
            el2 = value;
        }
    }

    /** Head of the linked list */
    private ListElement head;

    /** Tail of the linked list */
    private ListElement tail;

    /** Number of elements in the list */
    private int size;

    /** Constructs an empty linked list */
    public LinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Adds a value at the beginning of the list
     *
     * @param o The value to add
     */
    public void addFirst(Object o) {
        head = new ListElement(o, head);
        size++;
    }

    /**
     * Adds a value at the end of the list
     *
     * @param o The value to add
     */
    public void addLast(Object o) {
        ListElement newNode = new ListElement(o, null);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setRest(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Returns the value at a specific index
     *
     * @param index The index of the value
     * @return The value at the index, or null if index is invalid
     */
    public Object get(int index) {
        if (index < 0 || index >= size) return null;

        ListElement current = head;
        for (int i = 0; i < index; i++) {
            current = current.rest();
        }
        return current.first();
    }

    /**
     * Sets the value at a specific index
     *
     * @param index The index to update
     * @param value The new value
     */
    public void set(int index, Object value) {
        if (index < 0 || index >= size) return;

        ListElement current = head;
        for (int i = 0; i < index; i++) {
            current = current.rest();
        }
        current.setFirst(value);
    }

    /** @return The number of elements in the list */
    public int size() {
        return size;
    }

    /** @return True if the list is empty */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns a string representation of the list
     *
     * @return The list as a string
     */
    @Override
    public String toString() {
        String s = "(";
        ListElement d = head;
        while (d != null) {
            s += d.first().toString() + " ";
            d = d.rest();
        }
        s += ")";
        return s;
    }
}
