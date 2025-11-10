// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharArray.java

package com.sun.xml.fastinfoset.util;


public class CharArray
    implements CharSequence
{

    protected CharArray()
    {
    }

    public CharArray(char _ch[], int _start, int _length, boolean copy)
    {
        set(_ch, _start, _length, copy);
    }

    public final void set(char _ch[], int _start, int _length, boolean copy)
    {
        if(copy)
        {
            ch = new char[_length];
            start = 0;
            length = _length;
            System.arraycopy(_ch, _start, ch, 0, _length);
        } else
        {
            ch = _ch;
            start = _start;
            length = _length;
        }
        _hash = 0;
    }

    public final void cloneArray()
    {
        char _ch[] = new char[length];
        System.arraycopy(ch, start, _ch, 0, length);
        ch = _ch;
        start = 0;
    }

    public String toString()
    {
        return new String(ch, start, length);
    }

    public int hashCode()
    {
        if(_hash == 0)
        {
            for(int i = start; i < start + length; i++)
                _hash = 31 * _hash + ch[i];

        }
        return _hash;
    }

    public static final int hashCode(char ch[], int start, int length)
    {
        int hash = 0;
        for(int i = start; i < start + length; i++)
            hash = 31 * hash + ch[i];

        return hash;
    }

    public final boolean equalsCharArray(CharArray cha)
    {
        if(this == cha)
            return true;
        if(length == cha.length)
        {
            int n = length;
            int i = start;
            int j = cha.start;
            while(n-- != 0) 
                if(ch[i++] != cha.ch[j++])
                    return false;
            return true;
        } else
        {
            return false;
        }
    }

    public final boolean equalsCharArray(char ch[], int start, int length)
    {
        if(this.length == length)
        {
            int n = this.length;
            int i = this.start;
            int j = start;
            while(n-- != 0) 
                if(this.ch[i++] != ch[j++])
                    return false;
            return true;
        } else
        {
            return false;
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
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

    public final int length()
    {
        return length;
    }

    public final char charAt(int index)
    {
        return ch[start + index];
    }

    public final CharSequence subSequence(int start, int end)
    {
        return new CharArray(ch, this.start + start, end - start, false);
    }

    public char ch[];
    public int start;
    public int length;
    protected int _hash;
}
