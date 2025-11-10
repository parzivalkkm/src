// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringTrie.java

package soot.jbco.util;


public class StringTrie
{

    public StringTrie()
    {
        startChars = new char[0];
        tries = new StringTrie[0];
    }

    public void add(char chars[], int index)
    {
        if(chars.length == index)
            return;
        if(startChars.length == 0)
        {
            startChars = new char[1];
            startChars[0] = chars[0];
            tries = new StringTrie[1];
            tries[0].add(chars, index++);
        } else
        {
            int i = findStart(chars[index], 0, startChars.length - 1);
            if(i >= 0)
            {
                tries[i].add(chars, index++);
            } else
            {
                i = addChar(chars[index]);
                tries[i].add(chars, index++);
            }
        }
    }

    private int addChar(char c)
    {
        int oldLength = startChars.length;
        int i = findSpot(c, 0, oldLength - 1);
        char tmp[] = (char[])startChars.clone();
        StringTrie t[] = (StringTrie[])tries.clone();
        startChars = new char[oldLength + 1];
        tries = new StringTrie[oldLength + 1];
        if(i > 0)
        {
            System.arraycopy(tmp, 0, startChars, 0, i);
            System.arraycopy(t, 0, tries, 0, i);
        }
        if(i < oldLength)
        {
            System.arraycopy(tmp, i, startChars, i + 1, oldLength - i);
            System.arraycopy(t, i, tries, i + 1, oldLength - i);
        }
        startChars[i] = c;
        tries[i] = new StringTrie();
        return i;
    }

    private int findSpot(char c, int first, int last)
    {
        int diff = last - first;
        if(diff == 1)
            return c >= startChars[first] ? c >= startChars[last] ? last + 1 : last : first;
        diff /= 2;
        if(startChars[first + diff] < c)
            return findSpot(c, first + diff, last);
        else
            return findSpot(c, first, last - diff);
    }

    public boolean contains(char chars[], int index)
    {
        if(chars.length == index)
            return true;
        if(startChars.length == 0)
            return false;
        int i = findStart(chars[index], 0, startChars.length - 1);
        if(i >= 0)
            return tries[i].contains(chars, index++);
        else
            return false;
    }

    private int findStart(char c, int first, int last)
    {
        int diff = last - first;
        if(diff <= 1)
            return c != startChars[first] ? c != startChars[last] ? -1 : last : first;
        diff /= 2;
        if(startChars[first + diff] <= c)
            return findStart(c, first + diff, last);
        else
            return findStart(c, first, last - diff);
    }

    private char startChars[];
    private StringTrie tries[];
}
