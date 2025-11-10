// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryIdentitySet.java

package soot.toolkits.scalar;


public class BinaryIdentitySet
{

    public BinaryIdentitySet(Object o1, Object o2)
    {
        this.o1 = o1;
        this.o2 = o2;
    }

    public int hashCode()
    {
        return hashCode;
    }

    private int computeHashCode()
    {
        int result = 1;
        result += System.identityHashCode(o1);
        result += System.identityHashCode(o2);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            BinaryIdentitySet other = (BinaryIdentitySet)obj;
            return (o1 == other.o1 || o1 == other.o2) && (o2 == other.o2 || o2 == other.o1);
        }
    }

    public Object getO1()
    {
        return o1;
    }

    public Object getO2()
    {
        return o2;
    }

    public String toString()
    {
        return (new StringBuilder()).append("IdentityPair ").append(o1).append(",").append(o2).toString();
    }

    protected final Object o1;
    protected final Object o2;
    protected final int hashCode = computeHashCode();
}
