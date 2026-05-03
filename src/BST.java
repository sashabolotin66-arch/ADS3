import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> {
    private Node root;
    private class Node {
        K key;
        V val;
        Node left, right;

        Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }
    private int size;

    public void put(K key, V val) {
        if (root == null) {
            root = new Node(key, val);
            size++;
            return;
        }
        Node node = root;
        while (true) {
            int cmp = key.compareTo(node.key);
            if (cmp < 0) {
                if (node.left == null) {
                    node.left = new Node(key, val);
                    size++;
                    return;
                }
                node = node.left;
            } else if (cmp > 0) {
                if (node.right == null) {
                    node.right = new Node(key, val);
                    size++;
                    return;
                }
                node = node.right;
            } else {
                node.val = val;
                return;
            }
        }
    }

    public V get(K key) {
        Node node = root;
        while (node != null) {
            int cmp = key.compareTo(node.key);
            if (cmp < 0) node = node.left;
            else if (cmp > 0) node = node.right;
            else return node.val;
        }
        return null;
    }

    public void delete(K key) {
        if (root == null) return;

        Node parent = null;
        Node node = root;
        int cmp = 0;

        while (node != null) {
            cmp = key.compareTo(node.key);
            if (cmp == 0) break;
            parent = node;
            node = (cmp < 0) ? node.left : node.right;
        }

        if (node == null) return;

        size--;

        if (node.left == null && node.right == null) {
            if (parent == null) root = null;
            else if (parent.left == node) parent.left = null;
            else parent.right = null;
        } else if (node.left == null) {
            if (parent == null) root = node.right;
            else if (parent.left == node) parent.left = node.right;
            else parent.right = node.right;
        } else if (node.right == null) {
            if (parent == null) root = node.left;
            else if (parent.left == node) parent.left = node.left;
            else parent.right = node.left;
        } else {
            Node minParent = node;
            Node min = node.right;
            while (min.left != null) {
                minParent = min;
                min = min.left;
            }
            node.key = min.key;
            node.val = min.val;
            if (minParent.left == min) minParent.left = min.right;
            else minParent.right = min.right;
        }
    }

    public int size() {
        return size;
    }

    public Iterable<Entry<K, V>> iterator() {
        return new EntryIterable();
    }

    public class Entry<K2, V2> {
        private K2 key;
        private V2 value;

        Entry(K2 key, V2 value) {
            this.key = key;
            this.value = value;
        }

        public K2 getKey() { return key; }
        public V2 getValue() { return value; }
    }

    private class EntryIterable implements Iterable<Entry<K, V>> {
        public Iterator<Entry<K, V>> iterator() {
            return new EntryIterator();
        }
    }

    private class EntryIterator implements Iterator<Entry<K, V>> {
        private Stack<Node> stack = new Stack<>();
        private Node current;

        EntryIterator() {
            pushLeft(root);
        }

        private void pushLeft(Node node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        public boolean hasNext() {
            return !stack.isEmpty();
        }

        public Entry<K, V> next() {
            if (!hasNext()) throw new NoSuchElementException();
            current = stack.pop();
            pushLeft(current.right);
            return new Entry<>(current.key, current.val);
        }
    }
}