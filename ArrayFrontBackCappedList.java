public class ArrayFrontBackCappedList<T> implements FrontBackCappedList<T> {
    private T[] list;
    private int numberOfElements;

    public ArrayFrontBackCappedList(int size) {
        list = (T[]) new Object[size];
        numberOfElements=0;
    }

    @Override
    public String toString() {
        String result = "size=" + numberOfElements + "; capacity=" + list.length + "; [";
        for (int i = 0; i < numberOfElements; i++) {
            result += list[i];
            if (i < numberOfElements - 1) {
                result += ", ";
            }
        }
        return result + "]";
    }

    public boolean addFront(T newEntry) {
        if (numberOfElements < list.length) {
            for (int i = numberOfElements - 1; i >= 0; i--) {
                list[i + 1] = list[i];
            }
            list[0] = newEntry;
            numberOfElements++;
            return true;
        }
        return false;
    }

    public boolean addBack(T newEntry) {
        if (numberOfElements < list.length) {
            list[numberOfElements] = newEntry;
            numberOfElements++;
            return true;
        }
        return false;
    }

    public T removeFront() {
        if (isEmpty()) {
            return null;
        }
        T element = list[0];
        for (int i = 1; i < numberOfElements; i++) {
            list[i - 1] = list[i];
        }
        numberOfElements--;
        list[numberOfElements] = null;
        return element;
    }

    public T removeBack() {
        if (isEmpty()) {
            return null;
        }
        T element = list[numberOfElements - 1];
        list[numberOfElements - 1] = null;
        numberOfElements--;
        return element;
    }

    public void clear() {
        for (int i = 0; i < numberOfElements; i++) {
            list[i] = null;
        }
        numberOfElements = 0;
    }

    public T getEntry(int givenPosition) {
        if (givenPosition < 0 || givenPosition >= numberOfElements) {
            return null;
        }
        return list[givenPosition];
    }

    public int indexOf(T anEntry) {
        for (int i = 0; i < numberOfElements; i++) {
            if (list[i].equals(anEntry)) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(T anEntry) {
        for (int i = numberOfElements - 1; i >= 0; i--) {
            if (list[i].equals(anEntry)) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(T anEntry) {
        return indexOf(anEntry) != -1;
    }

    public int size() {
        return numberOfElements;
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public boolean isFull() {
        return numberOfElements == list.length;
    }
}