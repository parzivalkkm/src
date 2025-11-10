// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharArrayString.java

package com.sun.xml.fastinfoset.util;


// Referenced classes of package com.sun.xml.fastinfoset.util:
//            CharArray

public class CharArrayString extends CharArray
{

    public CharArrayString(String s)
    {
        this(s, true);
    }

    public CharArrayString(String s, boolean createArray)
    {
        _s = s;
        if(createArray)
        {
            ch = _s.toCharArray();
            start = 0;
            length = ch.length;
        }
    }

    public String toString()
    {
        return _s;
    }

    public int hashCode()
    {
        return _s.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj instanceof CharArrayString)
        {
            CharArrayString chas = (CharArrayString)obj;
            return _s.equals(chas._s);
        }
        if(obj instanceof CharArray)
        {
            CharArray cha = (CharArray)obj;
            if(length == cha.length)
            {
                int n = length;
                int i = start;
                int j = cha.start;
                while(n-- != 0) 
                    if(ch[i++] != cha.ch[j++])
                        return false;
                return true;
            }
        }
        return false;
    }

    protected String _s;
}
