// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TObjectHash.java

package gnu.trove.impl.hash;

import gnu.trove.procedure.TObjectProcedure;
import java.io.*;
import java.util.*;

// Referenced classes of package gnu.trove.impl.hash:
//            THash

public abstract class TObjectHash extends THash
{

    public TObjectHash()
    {
    }

    public TObjectHash(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TObjectHash(int initialCapacity, float loadFactor)
    {
        super(initialCapacity, loadFactor);
    }

    public int capacity()
    {
        return _set.length;
    }

    protected void removeAt(int index)
    {
        _set[index] = REMOVED;
        super.removeAt(index);
    }

    public int setUp(int initialCapacity)
    {
        int capacity = super.setUp(initialCapacity);
        _set = new Object[capacity];
        Arrays.fill(_set, FREE);
        return capacity;
    }

    public boolean forEach(TObjectProcedure procedure)
    {
        Object set[] = _set;
        for(int i = set.length; i-- > 0;)
            if(set[i] != FREE && set[i] != REMOVED && !procedure.execute(set[i]))
                return false;

        return true;
    }

    public boolean contains(Object obj)
    {
        return index(obj) >= 0;
    }

    protected int index(Object obj)
    {
        if(obj == null)
            return indexForNull();
        int hash = hash(obj) & 0x7fffffff;
        int index = hash % _set.length;
        Object cur = _set[index];
        if(cur == FREE)
            return -1;
        if(cur == obj || equals(obj, cur))
            return index;
        else
            return indexRehashed(obj, index, hash, cur);
    }

    private int indexRehashed(Object obj, int index, int hash, Object cur)
    {
        Object set[] = _set;
        int length = set.length;
        int probe = 1 + hash % (length - 2);
        int loopIndex = index;
        do
        {
            index -= probe;
            if(index < 0)
                index += length;
            cur = set[index];
            if(cur == FREE)
                return -1;
            if(cur == obj || equals(obj, cur))
                return index;
        } while(index != loopIndex);
        return -1;
    }

    private int indexForNull()
    {
        int index = 0;
        Object arr$[] = _set;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object o = arr$[i$];
            if(o == null)
                return index;
            if(o == FREE)
                return -1;
            index++;
        }

        return -1;
    }

    /**
     * @deprecated Method insertionIndex is deprecated
     */

    protected int insertionIndex(Object obj)
    {
        return insertKey(obj);
    }

    protected int insertKey(Object key)
    {
        consumeFreeSlot = false;
        if(key == null)
            return insertKeyForNull();
        int hash = hash(key) & 0x7fffffff;
        int index = hash % _set.length;
        Object cur = _set[index];
        if(cur == FREE)
        {
            consumeFreeSlot = true;
            _set[index] = key;
            return index;
        }
        if(cur == key || equals(key, cur))
            return -index - 1;
        else
            return insertKeyRehash(key, index, hash, cur);
    }

    private int insertKeyRehash(Object key, int index, int hash, Object cur)
    {
        Object set[] = _set;
        int length = set.length;
        int probe = 1 + hash % (length - 2);
        int loopIndex = index;
        int firstRemoved = -1;
        do
        {
            if(cur == REMOVED && firstRemoved == -1)
                firstRemoved = index;
            index -= probe;
            if(index < 0)
                index += length;
            cur = set[index];
            if(cur == FREE)
                if(firstRemoved != -1)
                {
                    _set[firstRemoved] = key;
                    return firstRemoved;
                } else
                {
                    consumeFreeSlot = true;
                    _set[index] = key;
                    return index;
                }
            if(cur == key || equals(key, cur))
                return -index - 1;
        } while(index != loopIndex);
        if(firstRemoved != -1)
        {
            _set[firstRemoved] = key;
            return firstRemoved;
        } else
        {
            throw new IllegalStateException("No free or removed slots available. Key set full?!!");
        }
    }

    private int insertKeyForNull()
    {
        int index = 0;
        int firstRemoved = -1;
        Object arr$[] = _set;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object o = arr$[i$];
            if(o == REMOVED && firstRemoved == -1)
                firstRemoved = index;
            if(o == FREE)
                if(firstRemoved != -1)
                {
                    _set[firstRemoved] = null;
                    return firstRemoved;
                } else
                {
                    consumeFreeSlot = true;
                    _set[index] = null;
                    return index;
                }
            if(o == null)
                return -index - 1;
            index++;
        }

        if(firstRemoved != -1)
        {
            _set[firstRemoved] = null;
            return firstRemoved;
        } else
        {
            throw new IllegalStateException("Could not find insertion index for null key. Key set full!?!!");
        }
    }

    protected final void throwObjectContractViolation(Object o1, Object o2)
        throws IllegalArgumentException
    {
        throw buildObjectContractViolation(o1, o2, "");
    }

    protected final void throwObjectContractViolation(Object o1, Object o2, int size, int oldSize, Object oldKeys[])
        throws IllegalArgumentException
    {
        String extra = dumpExtraInfo(o1, o2, size(), oldSize, oldKeys);
        throw buildObjectContractViolation(o1, o2, extra);
    }

    protected final IllegalArgumentException buildObjectContractViolation(Object o1, Object o2, String extra)
    {
        return new IllegalArgumentException((new StringBuilder()).append("Equal objects must have equal hashcodes. During rehashing, Trove discovered that the following two objects claim to be equal (as in java.lang.Object.equals()) but their hashCodes (or those calculated by your TObjectHashingStrategy) are not equal.This violates the general contract of java.lang.Object.hashCode().  See bullet point two in that method's documentation. object #1 =").append(objectInfo(o1)).append("; object #2 =").append(objectInfo(o2)).append("\n").append(extra).toString());
    }

    protected boolean equals(Object notnull, Object two)
    {
        if(two == null || two == REMOVED)
            return false;
        else
            return notnull.equals(two);
    }

    protected int hash(Object notnull)
    {
        return notnull.hashCode();
    }

    protected static String reportPotentialConcurrentMod(int newSize, int oldSize)
    {
        if(newSize != oldSize)
            return (new StringBuilder()).append("[Warning] apparent concurrent modification of the key set. Size before and after rehash() do not match ").append(oldSize).append(" vs ").append(newSize).toString();
        else
            return "";
    }

    protected String dumpExtraInfo(Object newVal, Object oldVal, int currentSize, int oldSize, Object oldKeys[])
    {
        StringBuilder b = new StringBuilder();
        b.append(dumpKeyTypes(newVal, oldVal));
        b.append(reportPotentialConcurrentMod(currentSize, oldSize));
        b.append(detectKeyLoss(oldKeys, oldSize));
        if(newVal == oldVal)
            b.append("Inserting same object twice, rehashing bug. Object= ").append(oldVal);
        return b.toString();
    }

    private static String detectKeyLoss(Object keys[], int oldSize)
    {
        StringBuilder buf = new StringBuilder();
        Set k = makeKeySet(keys);
        if(k.size() != oldSize)
        {
            buf.append("\nhashCode() and/or equals() have inconsistent implementation");
            buf.append("\nKey set lost entries, now got ").append(k.size()).append(" instead of ").append(oldSize);
            buf.append(". This can manifest itself as an apparent duplicate key.");
        }
        return buf.toString();
    }

    private static Set makeKeySet(Object keys[])
    {
        Set types = new HashSet();
        Object arr$[] = keys;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object o = arr$[i$];
            if(o != FREE && o != REMOVED)
                types.add(o);
        }

        return types;
    }

    private static String equalsSymmetryInfo(Object a, Object b)
    {
        StringBuilder buf = new StringBuilder();
        if(a == b)
            return "a == b";
        if(a.getClass() != b.getClass())
        {
            buf.append("Class of objects differ a=").append(a.getClass()).append(" vs b=").append(b.getClass());
            boolean aEb = a.equals(b);
            boolean bEa = b.equals(a);
            if(aEb != bEa)
            {
                buf.append("\nequals() of a or b object are asymmetric");
                buf.append("\na.equals(b) =").append(aEb);
                buf.append("\nb.equals(a) =").append(bEa);
            }
        }
        return buf.toString();
    }

    protected static String objectInfo(Object o)
    {
        return (new StringBuilder()).append(o != null ? ((Object) (o.getClass())) : "class null").append(" id= ").append(System.identityHashCode(o)).append(" hashCode= ").append(o != null ? o.hashCode() : 0).append(" toString= ").append(String.valueOf(o)).toString();
    }

    private String dumpKeyTypes(Object newVal, Object oldVal)
    {
        StringBuilder buf = new StringBuilder();
        Set types = new HashSet();
        Object arr$[] = _set;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Object o = arr$[i$];
            if(o == FREE || o == REMOVED)
                continue;
            if(o != null)
                types.add(o.getClass());
            else
                types.add(null);
        }

        if(types.size() > 1)
        {
            buf.append("\nMore than one type used for keys. Watch out for asymmetric equals(). Read about the 'Liskov substitution principle' and the implications for equals() in java.");
            buf.append("\nKey types: ").append(types);
            buf.append(equalsSymmetryInfo(newVal, oldVal));
        }
        return buf.toString();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        super.writeExternal(out);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        super.readExternal(in);
    }

    static final long serialVersionUID = 0xcff7a879ab9dbe31L;
    public transient Object _set[];
    public static final Object REMOVED = new Object();
    public static final Object FREE = new Object();
    protected boolean consumeFreeSlot;

}
