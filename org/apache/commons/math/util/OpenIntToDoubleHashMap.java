// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenIntToDoubleHashMap.java

package org.apache.commons.math.util;

import java.io.*;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import org.apache.commons.math.MathRuntimeException;

public class OpenIntToDoubleHashMap
    implements Serializable
{
    public class Iterator
    {

        public boolean hasNext()
        {
            return next >= 0;
        }

        public int key()
            throws ConcurrentModificationException, NoSuchElementException
        {
            if(referenceCount != count)
                throw MathRuntimeException.createConcurrentModificationException("map has been modified while iterating", new Object[0]);
            if(current < 0)
                throw MathRuntimeException.createNoSuchElementException("iterator exhausted", new Object[0]);
            else
                return keys[current];
        }

        public double value()
            throws ConcurrentModificationException, NoSuchElementException
        {
            if(referenceCount != count)
                throw MathRuntimeException.createConcurrentModificationException("map has been modified while iterating", new Object[0]);
            if(current < 0)
                throw MathRuntimeException.createNoSuchElementException("iterator exhausted", new Object[0]);
            else
                return values[current];
        }

        public void advance()
            throws ConcurrentModificationException, NoSuchElementException
        {
            if(referenceCount != count)
                throw MathRuntimeException.createConcurrentModificationException("map has been modified while iterating", new Object[0]);
            current = next;
            try
            {
                while(states[++next] != 1) ;
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                next = -2;
                if(current < 0)
                    throw MathRuntimeException.createNoSuchElementException("iterator exhausted", new Object[0]);
            }
        }

        private final int referenceCount;
        private int current;
        private int next;
        final OpenIntToDoubleHashMap this$0;

        private Iterator()
        {
            this$0 = OpenIntToDoubleHashMap.this;
            super();
            referenceCount = count;
            next = -1;
            try
            {
                advance();
            }
            catch(NoSuchElementException nsee) { }
        }

    }


    public OpenIntToDoubleHashMap()
    {
        this(16, (0.0D / 0.0D));
    }

    public OpenIntToDoubleHashMap(double missingEntries)
    {
        this(16, missingEntries);
    }

    public OpenIntToDoubleHashMap(int expectedSize)
    {
        this(expectedSize, (0.0D / 0.0D));
    }

    public OpenIntToDoubleHashMap(int expectedSize, double missingEntries)
    {
        int capacity = computeCapacity(expectedSize);
        keys = new int[capacity];
        values = new double[capacity];
        states = new byte[capacity];
        this.missingEntries = missingEntries;
        mask = capacity - 1;
    }

    public OpenIntToDoubleHashMap(OpenIntToDoubleHashMap source)
    {
        int length = source.keys.length;
        keys = new int[length];
        System.arraycopy(source.keys, 0, keys, 0, length);
        values = new double[length];
        System.arraycopy(source.values, 0, values, 0, length);
        states = new byte[length];
        System.arraycopy(source.states, 0, states, 0, length);
        missingEntries = source.missingEntries;
        size = source.size;
        mask = source.mask;
        count = source.count;
    }

    private static int computeCapacity(int expectedSize)
    {
        if(expectedSize == 0)
            return 1;
        int capacity = (int)Math.ceil((float)expectedSize / 0.5F);
        int powerOfTwo = Integer.highestOneBit(capacity);
        if(powerOfTwo == capacity)
            return capacity;
        else
            return nextPowerOfTwo(capacity);
    }

    private static int nextPowerOfTwo(int i)
    {
        return Integer.highestOneBit(i) << 1;
    }

    public double get(int key)
    {
        int hash = hashOf(key);
        int index = hash & mask;
        if(containsKey(key, index))
            return values[index];
        if(states[index] == 0)
            return missingEntries;
        int j = index;
        for(int perturb = perturb(hash); states[index] != 0; perturb >>= 5)
        {
            j = probe(perturb, j);
            index = j & mask;
            if(containsKey(key, index))
                return values[index];
        }

        return missingEntries;
    }

    public boolean containsKey(int key)
    {
        int hash = hashOf(key);
        int index = hash & mask;
        if(containsKey(key, index))
            return true;
        if(states[index] == 0)
            return false;
        int j = index;
        for(int perturb = perturb(hash); states[index] != 0; perturb >>= 5)
        {
            j = probe(perturb, j);
            index = j & mask;
            if(containsKey(key, index))
                return true;
        }

        return false;
    }

    public Iterator iterator()
    {
        return new Iterator();
    }

    private static int perturb(int hash)
    {
        return hash & 0x7fffffff;
    }

    private int findInsertionIndex(int key)
    {
        return findInsertionIndex(keys, states, key, mask);
    }

    private static int findInsertionIndex(int keys[], byte states[], int key, int mask)
    {
        int hash = hashOf(key);
        int index = hash & mask;
        if(states[index] == 0)
            return index;
        if(states[index] == 1 && keys[index] == key)
            return changeIndexSign(index);
        int perturb = perturb(hash);
        int j = index;
        if(states[index] == 1)
            do
            {
                j = probe(perturb, j);
                index = j & mask;
                perturb >>= 5;
            } while(states[index] == 1 && keys[index] != key);
        if(states[index] == 0)
            return index;
        if(states[index] == 1)
            return changeIndexSign(index);
        int firstRemoved = index;
        do
        {
            j = probe(perturb, j);
            index = j & mask;
            if(states[index] == 0)
                return firstRemoved;
            if(states[index] == 1 && keys[index] == key)
                return changeIndexSign(index);
            perturb >>= 5;
        } while(true);
    }

    private static int probe(int perturb, int j)
    {
        return (j << 2) + j + perturb + 1;
    }

    private static int changeIndexSign(int index)
    {
        return -index - 1;
    }

    public int size()
    {
        return size;
    }

    public double remove(int key)
    {
        int hash = hashOf(key);
        int index = hash & mask;
        if(containsKey(key, index))
            return doRemove(index);
        if(states[index] == 0)
            return missingEntries;
        int j = index;
        for(int perturb = perturb(hash); states[index] != 0; perturb >>= 5)
        {
            j = probe(perturb, j);
            index = j & mask;
            if(containsKey(key, index))
                return doRemove(index);
        }

        return missingEntries;
    }

    private boolean containsKey(int key, int index)
    {
        return (key != 0 || states[index] == 1) && keys[index] == key;
    }

    private double doRemove(int index)
    {
        keys[index] = 0;
        states[index] = 2;
        double previous = values[index];
        values[index] = missingEntries;
        size--;
        count++;
        return previous;
    }

    public double put(int key, double value)
    {
        int index = findInsertionIndex(key);
        double previous = missingEntries;
        boolean newMapping = true;
        if(index < 0)
        {
            index = changeIndexSign(index);
            previous = values[index];
            newMapping = false;
        }
        keys[index] = key;
        states[index] = 1;
        values[index] = value;
        if(newMapping)
        {
            size++;
            if(shouldGrowTable())
                growTable();
            count++;
        }
        return previous;
    }

    private void growTable()
    {
        int oldLength = states.length;
        int oldKeys[] = keys;
        double oldValues[] = values;
        byte oldStates[] = states;
        int newLength = 2 * oldLength;
        int newKeys[] = new int[newLength];
        double newValues[] = new double[newLength];
        byte newStates[] = new byte[newLength];
        int newMask = newLength - 1;
        for(int i = 0; i < oldLength; i++)
            if(oldStates[i] == 1)
            {
                int key = oldKeys[i];
                int index = findInsertionIndex(newKeys, newStates, key, newMask);
                newKeys[index] = key;
                newValues[index] = oldValues[i];
                newStates[index] = 1;
            }

        mask = newMask;
        keys = newKeys;
        values = newValues;
        states = newStates;
    }

    private boolean shouldGrowTable()
    {
        return (float)size > (float)(mask + 1) * 0.5F;
    }

    private static int hashOf(int key)
    {
        int h = key ^ (key >>> 20 ^ key >>> 12);
        return h ^ h >>> 7 ^ h >>> 4;
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        count = 0;
    }

    protected static final byte FREE = 0;
    protected static final byte FULL = 1;
    protected static final byte REMOVED = 2;
    private static final long serialVersionUID = 0xcd659bc4eeafe20fL;
    private static final String CONCURRENT_MODIFICATION_MESSAGE = "map has been modified while iterating";
    private static final String EXHAUSTED_ITERATOR_MESSAGE = "iterator exhausted";
    private static final float LOAD_FACTOR = 0.5F;
    private static final int DEFAULT_EXPECTED_SIZE = 16;
    private static final int RESIZE_MULTIPLIER = 2;
    private static final int PERTURB_SHIFT = 5;
    private int keys[];
    private double values[];
    private byte states[];
    private final double missingEntries;
    private int size;
    private int mask;
    private transient int count;




}
