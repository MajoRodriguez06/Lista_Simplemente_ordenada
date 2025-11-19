package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

/**
 * Lista simplemente enlazada que mantiene los elementos ordenados de forma creciente.
 */
public class OrderedSinglyList<T extends Comparable<? super T>> implements Iterable<T> {
    // Nodo interno
    private static class Node<E> {
        E value;
        Node<E> next;
        Node(E value) { this.value = value; }
    }

    private Node<T> head;
    private int size = 0;

    public OrderedSinglyList() {}

    public boolean isEmpty() { return size == 0; }

    public int size() { return size; }

    /** Inserta el valor en la posición que mantiene el orden creciente. */
    public void add(T value) {
        if (value == null) throw new IllegalArgumentException("No se permiten valores nulos");

        if (head == null || value.compareTo(head.value) <= 0) {
            Node<T> n = new Node<>(value);
            n.next = head;
            head = n;
            size++;
            return;
        }

        Node<T> prev = head;
        Node<T> current = head.next;
        while (current != null && current.value.compareTo(value) <= 0) {
            prev = current;
            current = current.next;
        }

        Node<T> n = new Node<>(value);
        prev.next = n;
        n.next = current;
        size++;
    }

    /** Elimina la primera ocurrencia del valor; devuelve true si se eliminó. */
    @SuppressWarnings("UnusedReturnValue")
    public boolean remove(T value) {
        if (head == null) return false;
        if (head.value.equals(value)) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> prev = head;
        Node<T> current = head.next;
        while (current != null) {
            if (current.value.equals(value)) {
                prev.next = current.next;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public boolean contains(T value) {
        Node<T> current = head;
        while (current != null) {
            if (current.value.equals(value)) return true;
            current = current.next;
        }
        return false;
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(" -> ");
        Node<T> current = head;
        while (current != null) {
            sj.add(String.valueOf(current.value));
            current = current.next;
        }
        return sj.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> curr = head;
            @Override public boolean hasNext() { return curr != null; }
            @Override public T next() {
                if (curr == null) throw new NoSuchElementException();
                T v = curr.value;
                curr = curr.next;
                return v;
            }
        };
    }
}
