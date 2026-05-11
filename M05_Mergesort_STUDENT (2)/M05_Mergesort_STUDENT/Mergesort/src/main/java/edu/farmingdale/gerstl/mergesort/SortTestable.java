package edu.farmingdale.gerstl.mergesort;
/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run Also shows the hash of every java class with the word Test in the
 * name (for a future version, swap that to using ClassGraph too to find classes
 * implementing RunTest) V1.4 IntelliJ Migration
 *//**
 * Interface to define a minimal set of methods to test a sort
 * @author gerstl
 */
public interface SortTestable<T extends Comparable<T>> {
    /**
     * Appends an item to the current set of items
     * @param newItem the item to add
     */
    public void append(T newItem);
    /**
     * Sort the items
     */
    public void sort();
    /**
     * Get the count of items
     * @return number of items in the container
     */
    public int getCount();
    /**
     * Get the item at a location
     * @param index Location of the item (0...getCount()-1)
     * @return The item at location index
     */
    public T getItemAt(int index);
}