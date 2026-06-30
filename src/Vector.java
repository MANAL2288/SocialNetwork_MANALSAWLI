package project;

/**
 * project.Vector class implements a simple dynamic array structure.
 * Supports adding, removing, accessing, and manipulating elements.
 *
 *  Manal Sawli
 */
public class Vector {

    /** Array to store elements */
    private Object[] data;

    /** Number of elements currently in the vector */
    private int count;

    /**
     * Constructor with initial capacity
     *
     * @param capacity initial capacity of the vector
     */
    public Vector(int capacity) {
        data = new Object[capacity];
        count = 0;
    }

    /** Default constructor with capacity 10 */
    public Vector() {
        this(10);
    }

    /** @return Number of elements in the vector */
    public int size() {
        return count;
    }

    /** @return True if the vector is empty */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Gets the element at a specific index
     *
     * @param index index of the element
     * @return The element at the index or null if invalid
     */
    public Object get(int index) {
        if (index < 0 || index >= count) return null;
        return data[index];
    }

    /**
     * Sets the element at a specific index
     *
     * @param index index of the element
     * @param obj value to set
     */
    public void set(int index, Object obj) {
        if (index < 0 || index >= count) return;
        data[index] = obj;
    }

    /**
     * Checks if the vector contains a specific object
     *
     * @param obj object to check
     * @return True if object exists in vector
     */
    public boolean contains(Object obj) {
        for (int i = 0; i < count; i++) {
            if (data[i] == obj) return true;
        }
        return false;
    }

    /** Adds an element at the beginning of the vector */
    public void addFirst(Object item) {
        if (count == data.length) extendCapacity();
        for (int i = count; i > 0; i--) {
            data[i] = data[i - 1];
        }
        data[0] = item;
        count++;
    }

    /** Adds an element at the end of the vector */
    public void addLast(Object o) {
        if (count == data.length) extendCapacity();
        data[count] = o;
        count++;
    }

    /** @return First element of the vector */
    public Object getFirst() {
        if (isEmpty()) return null;
        return data[0];
    }

    /** @return Last element of the vector */
    public Object getLast() {
        if (isEmpty()) return null;
        return data[count - 1];
    }

    /**
     * Removes and returns the last element of the vector
     * @return The last element, or null if the vector is empty
     */
    public Object removeLast() {
        if (isEmpty()) return null;
        Object last = data[count - 1];
        data[count - 1] = null;
        count--;
        return last;
    }

    /**
     * Removes and returns the first element of the vector
     * @return The first element, or null if the vector is empty
     */
    public Object removeFirst() {
        if (isEmpty()) return null;
        Object first = data[0];  // Save the element to return
        for (int i = 0; i < count - 1; i++) {
            data[i] = data[i + 1];
        }
        data[count - 1] = null;
        count--;
        return first;  // Return the removed element
    }
    /** @return String representation of the vector */
    @Override
    public String toString() {
        if (isEmpty()) return "[ ]";
        String result = "[";
        for (int i = 0; i < count; i++) {
            result += data[i] + " ";
        }
        result += "]";
        return result;
    }

    /**
     * Returns a new vector with each element repeated twice
     * Time Complexity: O(n)
     */
    public Vector repeat() {
        Vector result = new Vector(count * 2);
        for (int i = 0; i < count; i++) {
            result.addLast(data[i]);
            result.addLast(data[i]);
        }
        return result;
    }

    /**
     * Interleaves this vector with another vector of same size
     * Complexity: O(n)
     *
     * @param v2 Another vector to interleave
     * @return New interleaved vector
     */
    public Vector interleave(Vector v2) {
        if (this.count != v2.count) {
            throw new IllegalArgumentException("project.Vector must have the same size");
        }
        Vector result = new Vector(this.count * 2);
        for (int i = 0; i < count; i++) {
            result.addLast(this.data[i]);
            result.addLast(v2.data[i]);
        }
        return result;
    }

    /** Reverses the elements of the vector in-place */
    public void reverse() {
        int start = 0;
        int end = count - 1;
        while (start < end) {
            Object temp = data[start];
            data[start] = data[end];
            data[end] = temp;
            start++;
            end--;
        }
    }

    /** Doubles the capacity of the internal array */
    private void extendCapacity() {
        Object[] data2 = new Object[data.length * 2];
        for (int i = 0; i < count; i++) {
            data2[i] = data[i];
        }
        data = data2;
    }

    /**
     * Returns the index of the object in the vector, or -1 if not found
     *
     * @param obj object to find
     * @return index of object or -1
     */
    public int find(Object obj) {
        for (int i = 0; i < count; i++) {
            if (data[i] == obj || (data[i] != null && data[i].equals(obj))) {
                return i;
            }
        }
        return -1;
    }
}
