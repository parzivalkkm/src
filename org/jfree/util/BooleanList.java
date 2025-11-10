// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanList.java

package org.jfree.util;


// Referenced classes of package org.jfree.util:
//            AbstractObjectList

public class BooleanList extends AbstractObjectList
{

    public BooleanList()
    {
    }

    public Boolean getBoolean(int index)
    {
        return (Boolean)get(index);
    }

    public void setBoolean(int index, Boolean b)
    {
        set(index, b);
    }

    public boolean equals(Object o)
    {
        if(o instanceof BooleanList)
            return super.equals(o);
        else
            return false;
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    private static final long serialVersionUID = 0x89708fd878cd00a6L;
}
