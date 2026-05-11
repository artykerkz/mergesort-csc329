package edu.farmingdale.gerstl.mergesort;
/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run Also shows the hash of every java class with the word Test in the
 * name (for a future version, swap that to using ClassGraph too to find classes
 * implementing RunTest) V1.4 IntelliJ Migration
 */

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author gerstl This is somewhat based on the code from Open Data Structures
 * by Pat Morin, Java Edition but with lots of my modifications
 * @param <T>
 */
//public class DLList<T extends Comparable<T> & Cloneable> implements SortTestable<T> , Iterable<T>, Cloneable  {
public class DLList<T extends Comparable<T>> implements SortTestable<T>, Iterable<T> {

    class Node<T> {

        T data;
        Node<T> next;
        Node<T> previous;

    }

    int n; // number of elements
    Node<T> dummy;
    /**
     * default ctor
     */
    public DLList() {
        // FILL IN
        // Remember to create dummy (see above)
        dummy = new Node<>();
        dummy.next = dummy;
        dummy.previous = dummy;
        n = 0;
    }

    /**
     * Copy ctor
     * @param copyMe the list to copy
     */
    public DLList(DLList copyMe) {
        DLList<T> other = copyMe.cloneIsh();
        dummy = other.dummy;
        n = other.n;
    }

    /**
     *
     * @return String representation of the list. Note that this uses the
     * iterator, so that must be implemented. Format returned mirrors
     * that returned by ArrayList<>.toString()
     */
    @Override
    public String toString() {
        Iterator<T> iter = iterator();
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        while (iter.hasNext()) {
            sb.append(iter.next());
            if (iter.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Produces a possible deep copy. See
     * https://www.baeldung.com/java-deep-copy and
     * https://stackoverflow.com/questions/1138769/why-is-the-clone-method-protected-in-java-lang-object
     * for some flavor on this.
     * NOTE THAT THIS IS NOT REALLY TESTED WELL
     * @return Another DLList with the same items
     */
    public DLList<T> cloneIsh() {
        DLList<T> rv = new DLList<>();
        Iterator<T> otherIterator = iterator();
        // See the first article above
        Gson gson = new Gson();
        while (otherIterator.hasNext()) {
            // O(1) operation
            T otherItem = otherIterator.next();
            var typeOfT = new TypeToken<T>(){}.getType();
            T otherItemCopy = gson.fromJson(gson.toJson(otherItem), typeOfT);
            rv.append(otherItemCopy);
        }
        return rv;
    }

    /**
     *
     * @return an iterator implementing next() and hasNext(). Extra credit for
     * implementing remove() [see the assignment sheet]
     */
    @Override
    public Iterator<T> iterator() {
        Iterator<T> iterRv; // anon inner class iterator
        iterRv = new Iterator<T>() {
            Node<T> current = dummy.next;
            Node<T> lastReturned = null;
            @Override
            public boolean hasNext() {
                // FILL IN
                return current != dummy;
            } // hasNext()

            @Override
            public T next() {
                // FILL IN
                lastReturned = current;
                current = current.next;
                return lastReturned.data;
            } // next()

            // note that remove removes the prior element (i.e., you must
            // call next() first, then remove will remove the element that
            // next pointed to in that prior call

            @Override
            public void remove() {
                // FILL IN
                if (lastReturned == null) throw new IllegalStateException();;
                lastReturned.previous.next = lastReturned.next;
                lastReturned.next.previous = lastReturned.previous;
                n--;
                lastReturned = null;
                // make sure there is an element to move
                // (next() must have been called)
                // or throw new IllegalStateException();
            } // remove()
        };
        return iterRv;
    }

    /**
     *
     * @return true iff the item is in the list
     */
    public boolean contains(T findMe) {
        return (-1 != indexOf(findMe));
    }

    /**
     *
     * @return first index of item in the list, -1 if not found. Note that the
     * first actual item (not dummy) is 0.
     */
    public int indexOf(T findMe) {
        // FILL IN
        Node<T> cur = dummy.next;
        int i = 0;

        while (cur != dummy) {
            if (cur.data.equals(findMe)) return i;
            cur = cur.next;
            i++;
        }
        return -1;
    }


    /**
     *
     * @return last index of item in the list, -1 if not found. Note that the
     * first actual item (not dummy) is 0.
     */
    public int lastIndexOf(T findMe) {
        // FILL IN
        Node<T> cur = dummy.previous;
        int i = n - 1;

        while (cur != dummy) {
            if (cur.data.equals(findMe)) return i;
            cur = cur.previous;
            i--;
        }
        return -1;
    }

    /**
     *
     * @return true iff the item was found and removed
     */
    public boolean remove(T removeMe) {
        // FILL IN
        Node<T> cur = dummy.next;

        while (cur != dummy) {
            if (cur.data.equals(removeMe)) {
                cur.previous.next = cur.next;
                cur.next.previous = cur.previous;
                n--;
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    /**
     *
     * @return The data at position. Note that the first actual item (not dummy)
     * is 0.
     */
    public T getItemAt(int position) {
        // FILL IN
        if (position < 0 || position >= n) return null;

        Node<T> cur = dummy.next;
        for (int i = 0; i < position; i++) {
            cur = cur.next;
        }
        return cur.data;
    }

    /**
     *
     * Changes the data stored in the existing item at position (undefined if
     * that item doesn't exist)
     *
     * @return The data previously stored at that position
     */
    public T setDataInNodeAt(int position, T newData) {
        // FILL IN
        if (position < 0 || position >= n) return null;

        Node<T> cur = dummy.next;
        for (int i = 0; i < position; i++) {
            cur = cur.next;
        }

        T old = cur.data;
        cur.data = newData;
        return old;
    }

    /**
     *
     * @return The number of items in the list
     */
    public int size() {
        return n;
    }

    // required by SortTestable.
    public int getCount() {
        return size();
    }

    /**
     * Adds a new data item so it will be at position (displacing all later
     * items).
     *
     * @return true if the item was added (you can't add a node to position
     * "position" if that position will not exist when you add the item
     */
    public boolean addAt(int position, T addMe) {
        // FILL IN
        if (position < 0 || position > n) return false;

        Node<T> cur = dummy;
        for (int i = 0; i < position; i++) {
            cur = cur.next;
        }

        Node<T> node = new Node<>();
        node.data = addMe;

        node.next = cur.next;
        node.previous = cur;

        cur.next.previous = node;
        cur.next = node;

        n++;
        return true;
    }

    /**
     *
     * Remove the item at position
     * @return The data previously stored at that position (null if not successful)
     */
    public T removeAt(int position) {
        // FILL IN
        if (position < 0 || position >= n) return null;

        Node<T> cur = dummy.next;
        for (int i = 0; i < position; i++) {
            cur = cur.next;
        }

        cur.previous.next = cur.next;
        cur.next.previous = cur.previous;

        n--;
        return cur.data;
    }

    // all this should be the MERGESORT assignment. AddAtTail, equals (arrayList)
    // added by me for sorting.
    public void append(T addMe) {
        // FILL IN
        Node<T> node = new Node<>();
        node.data = addMe;

        node.previous = dummy.previous;
        node.next = dummy;

        dummy.previous.next = node;
        dummy.previous = node;

        n++;
    }

    /**
     *
     * add to the beginning of the list
     *
     */
    public void prepend(T addMe) {
        // FILL IN
        Node<T> node = new Node<>();
        node.data = addMe;

        node.next = dummy.next;
        node.previous = dummy;

        dummy.next.previous = node;
        dummy.next = node;

        n++;
    }

    /**
     *
     * Note that this requires working iterators
     *
     * @param compareWith the ArrayList to compare with
     * @return true iff the ArrayList and DLL contain the same data in the same
     * order
     */
    public boolean sameContentsAs(ArrayList<T> compareWith) {
        // O(1) check--if they are not the same length, they are not
        // the same
        if (compareWith.size() != n) {
            return false;
        }
        Iterator<T> myIterator = iterator();
        Iterator<T> cwIterator = compareWith.iterator();
        // now element by element
        // note that we start at the pre- for cwIterator, but in the element
        // for llIterator. We need to do this to process a 1 element correctly
        while (myIterator.hasNext() && cwIterator.hasNext()) {
            // get and advance the cw iterator
            T cwElement = cwIterator.next();
            T llElement = myIterator.next();
            if (!cwElement.equals(llElement)) {
                return false;
            }
        }
        // if we get here, we found no differences
        return true;
    }

    /**
     *
     * Note that this requires working iterators
     *
     * @param  otherDll the DLList to compare with
     * @return true iff both us and the param contain the same data in the same
     * order
     */
    public boolean sameContentsAs(DLList<T> otherDll) {
        if (this == otherDll) {
            return true;
        }
        // FILL IN
        if (otherDll == null || this.n != otherDll.n) {
            return false;
        }

        Node<T> a = this.dummy.next;
        Node<T> b = otherDll.dummy.next;

        while (a != dummy) {
            if (!a.data.equals(b.data)) {
                return false;
            }
            a = a.next;
            b = b.next;
        }

        return true;
    }

    /**
     *
     * @return
     */
    @Override
    public int hashCode() {
        // just hash the data.
        int rv = 0;
        Iterator i = iterator();
        while (i.hasNext()) {
            rv += i.next().hashCode();
        }
        return rv;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final DLList<?> other = (DLList<?>) obj;
        if (this.n != other.n) {
            return false;
        }
        return sameContentsAs((DLList<T>) other);
    }

    /**
     * This is for the Mergesort Module (M5) only. Implement mergesort on the list
     */
    @Override
    public void sort() {
        // FI:: IN
        if (n <= 1) return;

        Node<T> head = dummy.next;
        Node<T> tail = dummy.previous;

        head.previous = null;
        tail.next = null;

        head = mergeSort(head);

        dummy.next = head;

        Node<T> cur = head;
        Node<T> prev = dummy;

        while (cur != null) {
            cur.previous = prev;
            prev.next = cur;
            prev = cur;
            cur = cur.next;
        }

        prev.next = dummy;
        dummy.previous = prev;
    }

    private Node<T> mergeSort(Node<T> head) {
        if (head == null || head.next == null) return head;

        Node<T> mid = getMiddle(head);
        Node<T> right = mid.next;
        mid.next = null;

        Node<T> left = mergeSort(head);
        Node<T> rightSorted = mergeSort(right);

        return merge(left, rightSorted);
    }

    private Node<T> getMiddle(Node<T> head) {
        Node<T> slow = head;
        Node<T> fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private Node<T> merge(Node<T> a, Node<T> b) {
        Node<T> temp = new Node<>();
        Node<T> tail = temp;

        while (a != null && b != null) {
            if (a.data.compareTo(b.data) <= 0) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        tail.next = (a != null) ? a : b;
        return temp.next;
    }
}