// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleHash.java

package gnu.trove.impl.hash;

import gnu.trove.impl.Constants;
import gnu.trove.impl.HashFunctions;
import gnu.trove.procedure.TDoubleProcedure;
import java.util.Arrays;

// Referenced classes of package gnu.trove.impl.hash:
//            TPrimitiveHash

public abstract class TDoubleHash extends TPrimitiveHash
{

    public TDoubleHash()
    {
        no_entry_value = Constants.DEFAULT_DOUBLE_NO_ENTRY_VALUE;
        if(no_entry_value != 0.0D)
            Arrays.fill(_set, no_entry_value);
    }

    public TDoubleHash(int initialCapacity)
    {
        super(initialCapacity);
        no_entry_value = Constants.DEFAULT_DOUBLE_NO_ENTRY_VALUE;
        if(no_entry_value != 0.0D)
            Arrays.fill(_set, no_entry_value);
    }

    public TDoubleHash(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
        no_entry_value = Constants.DEFAULT_DOUBLE_NO_ENTRY_VALUE;
        if(no_entry_value != 0.0D)
            Arrays.fill(_set, no_entry_value);
    }

    public TDoubleHash(int initialCapacity, float loadFactor, double no_entry_value)
    {
        super(initialCapacity, loadFactor);
        this.no_entry_value = no_entry_value;
        if(no_entry_value != 0.0D)
            Arrays.fill(_set, no_entry_value);
    }

    public double getNoEntryValue()
    {
        return no_entry_value;
    }

    protected int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _set = new double[capacity];
        return capacity;
    }

    public boolean contains(double val)
    {
        return index(val) >= 0;
    }

    public boolean forEach(TDoubleProcedure procedure)
    {
        byte states[] = _states;
        double set[] = _set;
        for(int i = set.length; i-- > 0;)
            if(states[i] == 1 && !procedure.execute(set[i]))
                return false;

        return true;
    }

    protected void removeAt(int index)
    {
        _set[index] = no_entry_value;
        super.removeAt(index);
    }

    protected int index(double val)
    {
        byte states[] = _states;
        double set[] = _set;
        int length = states.length;
        int hash = HashFunctions.hash(val) & 0x7fffffff;
        int index = hash % length;
        byte state = states[index];
        if(state == 0)
            return -1;
        if(state == 1 && set[index] == val)
            return index;
        else
            return indexRehashed(val, index, hash, state);
    }

    int indexRehashed(double key, int index, int hash, byte state)
    {
        int length = _set.length;
        int probe = 1 + hash % (length - 2);
        int loopIndex = index;
        do
        {
            index -= probe;
            if(index < 0)
                index += length;
            state = _states[index];
            if(state == 0)
                return -1;
            if(key == _set[index] && state != 2)
                return index;
        } while(index != loopIndex);
        return -1;
    }

    protected int insertKey(double val)
    {
        int hash = HashFunctions.hash(val) & 0x7fffffff;
        int index = hash % _states.length;
        byte state = _states[index];
        consumeFreeSlot = false;
        if(state == 0)
        {
            consumeFreeSlot = true;
            insertKeyAt(index, val);
            return index;
        }
        if(state == 1 && _set[index] == val)
            return -index - 1;
        else
            return insertKeyRehash(val, index, hash, state);
    }

    int insertKeyRehash(double val, int index, int hash, byte state)
    {
        int length = _set.length;
        int probe = 1 + hash % (length - 2);
        int loopIndex = index;
        int firstRemoved = -1;
        do
        {
            if(state == 2 && firstRemoved == -1)
                firstRemoved = index;
            index -= probe;
            if(index < 0)
                index += length;
            state = _states[index];
            if(state == 0)
                if(firstRemoved != -1)
                {
                    insertKeyAt(firstRemoved, val);
                    return firstRemoved;
                } else
                {
                    consumeFreeSlot = true;
                    insertKeyAt(index, val);
                    return index;
                }
            if(state == 1 && _set[index] == val)
                return -index - 1;
        } while(index != loopIndex);
        if(firstRemoved != -1)
        {
            insertKeyAt(firstRemoved, val);
            return firstRemoved;
        } else
        {
            throw new IllegalStateException("No free or removed slots available. Key set full?!!");
        }
    }

    void insertKeyAt(int index, double val)
    {
        _set[index] = val;
        _states[index] = 1;
    }

    static final long serialVersionUID = 1L;
    public transient double _set[];
    protected double no_entry_value;
    protected boolean consumeFreeSlot;
}
