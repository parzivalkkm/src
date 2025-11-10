// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityWrapper.java

package soot.jimple.infoflow.collect;


class IdentityWrapper
{

    public IdentityWrapper(Object abs)
    {
        contents = abs;
    }

    public Object getContents()
    {
        return contents;
    }

    public String toString()
    {
        return contents.toString();
    }

    public boolean equals(Object other)
    {
        if(other == null)
            return false;
        if(other == this)
            return true;
        if(getClass() != other.getClass())
            return false;
        else
            return contents == ((IdentityWrapper)other).contents;
    }

    public int hashCode()
    {
        return System.identityHashCode(contents);
    }

    private final Object contents;
}
