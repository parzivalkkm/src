// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import org.xml.sax.Attributes;

public class AttributesImpl
    implements Attributes
{

    public AttributesImpl()
    {
        length = 0;
        data = null;
    }

    public AttributesImpl(Attributes attributes)
    {
        setAttributes(attributes);
    }

    public int getLength()
    {
        return length;
    }

    public String getURI(int i)
    {
        if(i >= 0 && i < length)
            return data[i * 5];
        else
            return null;
    }

    public String getLocalName(int i)
    {
        if(i >= 0 && i < length)
            return data[i * 5 + 1];
        else
            return null;
    }

    public String getQName(int i)
    {
        if(i >= 0 && i < length)
            return data[i * 5 + 2];
        else
            return null;
    }

    public String getType(int i)
    {
        if(i >= 0 && i < length)
            return data[i * 5 + 3];
        else
            return null;
    }

    public String getValue(int i)
    {
        if(i >= 0 && i < length)
            return data[i * 5 + 4];
        else
            return null;
    }

    public int getIndex(String s, String s1)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j].equals(s) && data[j + 1].equals(s1))
                return j / 5;

        return -1;
    }

    public int getIndex(String s)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j + 2].equals(s))
                return j / 5;

        return -1;
    }

    public String getType(String s, String s1)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j].equals(s) && data[j + 1].equals(s1))
                return data[j + 3];

        return null;
    }

    public String getType(String s)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j + 2].equals(s))
                return data[j + 3];

        return null;
    }

    public String getValue(String s, String s1)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j].equals(s) && data[j + 1].equals(s1))
                return data[j + 4];

        return null;
    }

    public String getValue(String s)
    {
        int i = length * 5;
        for(int j = 0; j < i; j += 5)
            if(data[j + 2].equals(s))
                return data[j + 4];

        return null;
    }

    public void clear()
    {
        if(data != null)
        {
            for(int i = 0; i < length * 5; i++)
                data[i] = null;

        }
        length = 0;
    }

    public void setAttributes(Attributes attributes)
    {
        clear();
        length = attributes.getLength();
        if(length > 0)
        {
            data = new String[length * 5];
            for(int i = 0; i < length; i++)
            {
                data[i * 5] = attributes.getURI(i);
                data[i * 5 + 1] = attributes.getLocalName(i);
                data[i * 5 + 2] = attributes.getQName(i);
                data[i * 5 + 3] = attributes.getType(i);
                data[i * 5 + 4] = attributes.getValue(i);
            }

        }
    }

    public void addAttribute(String s, String s1, String s2, String s3, String s4)
    {
        ensureCapacity(length + 1);
        data[length * 5] = s;
        data[length * 5 + 1] = s1;
        data[length * 5 + 2] = s2;
        data[length * 5 + 3] = s3;
        data[length * 5 + 4] = s4;
        length++;
    }

    public void setAttribute(int i, String s, String s1, String s2, String s3, String s4)
    {
        if(i >= 0 && i < length)
        {
            data[i * 5] = s;
            data[i * 5 + 1] = s1;
            data[i * 5 + 2] = s2;
            data[i * 5 + 3] = s3;
            data[i * 5 + 4] = s4;
        } else
        {
            badIndex(i);
        }
    }

    public void removeAttribute(int i)
    {
        if(i >= 0 && i < length)
        {
            if(i < length - 1)
                System.arraycopy(data, (i + 1) * 5, data, i * 5, (length - i - 1) * 5);
            i = (length - 1) * 5;
            data[i++] = null;
            data[i++] = null;
            data[i++] = null;
            data[i++] = null;
            data[i] = null;
            length--;
        } else
        {
            badIndex(i);
        }
    }

    public void setURI(int i, String s)
    {
        if(i >= 0 && i < length)
            data[i * 5] = s;
        else
            badIndex(i);
    }

    public void setLocalName(int i, String s)
    {
        if(i >= 0 && i < length)
            data[i * 5 + 1] = s;
        else
            badIndex(i);
    }

    public void setQName(int i, String s)
    {
        if(i >= 0 && i < length)
            data[i * 5 + 2] = s;
        else
            badIndex(i);
    }

    public void setType(int i, String s)
    {
        if(i >= 0 && i < length)
            data[i * 5 + 3] = s;
        else
            badIndex(i);
    }

    public void setValue(int i, String s)
    {
        if(i >= 0 && i < length)
            data[i * 5 + 4] = s;
        else
            badIndex(i);
    }

    private void ensureCapacity(int i)
    {
        if(i <= 0)
            return;
        int j;
        if(data == null || data.length == 0)
        {
            j = 25;
        } else
        {
            if(data.length >= i * 5)
                return;
            j = data.length;
        }
        for(; j < i * 5; j *= 2);
        String as[] = new String[j];
        if(length > 0)
            System.arraycopy(data, 0, as, 0, length * 5);
        data = as;
    }

    private void badIndex(int i)
        throws ArrayIndexOutOfBoundsException
    {
        String s = "Attempt to modify attribute at illegal index: " + i;
        throw new ArrayIndexOutOfBoundsException(s);
    }

    int length;
    String data[];
}
