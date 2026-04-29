package org.cache.dll;

public class DoublyLinkedList<K, V>
{
    private Node<K, V> head;
    private Node<K, V> tail;

    public void addToFront(Node<K, V> node)
    {
        node.prev = null;
        node.next = head;

        if (head != null)
        {
            head.prev = node;
        }
        else
        {
            // list was empty
            tail = node;
        }

        head = node;
    }

    public void removeNode(Node<K, V> node)
    {
        if (node.prev != null)
        {
            node.prev.next = node.next;
        }
        else
        {
            // node is head
            head = node.next;
        }

        if (node.next != null)
        {
            node.next.prev = node.prev;
        }
        else
        {
            // node is tail
            tail = node.prev;
        }

        node.prev = null;
        node.next = null;
    }

    public void moveToFront(Node<K, V> node)
    {
        removeNode(node);
        addToFront(node);
    }

    public Node<K, V> removeLast()
    {
        if (tail == null) return null;

        Node<K, V> node = tail;
        removeNode(node);

        return node;
    }
}