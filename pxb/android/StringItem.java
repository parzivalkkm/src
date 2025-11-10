// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringItem.java

package pxb.android;


public class StringItem
{

    public StringItem()
    {
    }

    public StringItem(String data)
    {
        this.data = data;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        StringItem other = (StringItem)obj;
        if(data == null)
        {
            if(other.data != null)
                return false;
        } else
        if(!data.equals(other.data))
            return false;
        return true;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (data != null ? data.hashCode() : 0);
        return result;
    }

    public String toString()
    {
        return String.format("S%04d %s", new Object[] {
            Integer.valueOf(index), data
        });
    }

    public String data;
    public int dataOffset;
    public int index;
}
