package adt;

@SuppressWarnings("unchecked")
public class ArrayList<T> implements ListInterface<T> {

    private T[] array; 
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 10;

    public ArrayList() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayList(int initialCapacity) {
        if (initialCapacity < 2) initialCapacity = 2;
        array = (T[]) new Object[initialCapacity + 1]; 
        numberOfEntries = 0;
    }

    @Override
    public boolean add(T newEntry) {
        ensureCapacity();
        array[++numberOfEntries] = newEntry;
        return true;
    }

    @Override
    public boolean add(int newPosition, T newEntry) {
        if (!isValidAddPosition(newPosition)) return false;
        ensureCapacity();
        for (int i = numberOfEntries; i >= newPosition; i--) {
            array[i + 1] = array[i];
        }
        array[newPosition] = newEntry;
        numberOfEntries++;
        return true;
    }

    @Override
    public T remove(int givenPosition) {
        if (!isValidPosition(givenPosition)) return null;
        T result = array[givenPosition];
        for (int i = givenPosition; i < numberOfEntries; i++) {
            array[i] = array[i + 1];
        }
        array[numberOfEntries] = null;
        numberOfEntries--;
        return result;
    }

    @Override
    public T replace(int givenPosition, T newEntry) {
        if (!isValidPosition(givenPosition)) return null;
        T old = array[givenPosition];
        array[givenPosition] = newEntry;
        return old;
    }

    @Override
    public T getEntry(int givenPosition) {
        if (!isValidPosition(givenPosition)) return null;
        return array[givenPosition];
    }

    @Override
    public boolean contains(T anEntry) {
        for (int i = 1; i <= numberOfEntries; i++) {
            if (array[i].equals(anEntry)) return true;
        }
        return false;
    }

    @Override
    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public boolean isFull() {
        return numberOfEntries >= array.length - 1;
    }

    @Override
    public void clear() {
        for (int i = 1; i <= numberOfEntries; i++) array[i] = null;
        numberOfEntries = 0;
    }

   
    private boolean isValidPosition(int position) {
        return position >= 1 && position <= numberOfEntries;
    }

    private boolean isValidAddPosition(int position) {
        return position >= 1 && position <= numberOfEntries + 1;
    }

    private void ensureCapacity() {
        if (!isFull()) return;
        T[] old = array;
        array = (T[]) new Object[(old.length - 1) * 2 + 1]; 
        for (int i = 1; i <= numberOfEntries; i++) {
            array[i] = old[i];
        }
    }
}
