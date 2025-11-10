// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityKey.java

package polyglot.util;


public class IdentityKey
{

    public IdentityKey(Object obj)
    {
        this.obj = obj;
    }

    public Object object()
    {
        return obj;
    }

    public int hashCode()
    {
        return System.identityHashCode(obj);
    }

    public boolean equals(Object other)
    {
        return (other instanceof IdentityKey) && ((IdentityKey)other).obj == obj;
    }

    public String toString()
    {
        return "Id(" + obj + ")";
    }

    Object obj;
}
