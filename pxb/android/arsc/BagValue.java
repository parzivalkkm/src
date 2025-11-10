// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BagValue.java

package pxb.android.arsc;

import java.util.*;

public class BagValue
{

    public BagValue(int parent)
    {
        map = new ArrayList();
        this.parent = parent;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(!(obj instanceof BagValue))
            return false;
        BagValue other = (BagValue)obj;
        if(map == null)
        {
            if(other.map != null)
                return false;
        } else
        if(!map.equals(other.map))
            return false;
        return parent == other.parent;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (map != null ? map.hashCode() : 0);
        result = 31 * result + parent;
        return result;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("{bag%08x", new Object[] {
            Integer.valueOf(parent)
        }));
        java.util.Map.Entry e;
        for(Iterator iterator = map.iterator(); iterator.hasNext(); sb.append(e.getValue()))
        {
            e = (java.util.Map.Entry)iterator.next();
            sb.append(",").append(String.format("0x%08x", new Object[] {
                e.getKey()
            }));
            sb.append("=");
        }

        return sb.append("}").toString();
    }

    public List map;
    public final int parent;
}
