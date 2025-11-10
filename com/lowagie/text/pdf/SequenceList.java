// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.*;

public class SequenceList
{

    protected SequenceList(String s)
    {
        ptr = 0;
        text = s.toCharArray();
    }

    protected char nextChar()
    {
        char c;
        do
        {
            if(ptr >= text.length)
                return '\uFFFF';
            c = text[ptr++];
        } while(c <= ' ');
        return c;
    }

    protected void putBack()
    {
        ptr--;
        if(ptr < 0)
            ptr = 0;
    }

    protected int getType()
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i = 0;
        do
        {
            char c = nextChar();
            if(c == '\uFFFF')
            {
                if(i == 1)
                {
                    number = Integer.parseInt(other = stringbuffer.toString());
                    return 5;
                }
                if(i == 2)
                {
                    other = stringbuffer.toString().toLowerCase();
                    return 4;
                } else
                {
                    return 6;
                }
            }
            switch(i)
            {
            case 0: // '\0'
                switch(c)
                {
                case 33: // '!'
                    return 3;

                case 45: // '-'
                    return 2;

                case 44: // ','
                    return 1;
                }
                stringbuffer.append(c);
                if(c >= '0' && c <= '9')
                    i = 1;
                else
                    i = 2;
                break;

            case 1: // '\001'
                if(c >= '0' && c <= '9')
                {
                    stringbuffer.append(c);
                } else
                {
                    putBack();
                    number = Integer.parseInt(other = stringbuffer.toString());
                    return 5;
                }
                break;

            case 2: // '\002'
                if("-,!0123456789".indexOf(c) < 0)
                {
                    stringbuffer.append(c);
                } else
                {
                    putBack();
                    other = stringbuffer.toString().toLowerCase();
                    return 4;
                }
                break;
            }
        } while(true);
    }

    private void otherProc()
    {
        if(other.equals("odd") || other.equals("o"))
        {
            odd = true;
            even = false;
        } else
        if(other.equals("even") || other.equals("e"))
        {
            odd = false;
            even = true;
        }
    }

    protected boolean getAttributes()
    {
        low = -1;
        high = -1;
        odd = even = inverse = false;
        byte byte0 = 2;
        do
        {
            int i = getType();
            if(i == 6 || i == 1)
            {
                if(byte0 == 1)
                    high = low;
                return i == 6;
            }
            switch(byte0)
            {
            case 2: // '\002'
                switch(i)
                {
                case 3: // '\003'
                    inverse = true;
                    break;

                case 2: // '\002'
                    byte0 = 3;
                    break;

                default:
                    if(i == 5)
                    {
                        low = number;
                        byte0 = 1;
                    } else
                    {
                        otherProc();
                    }
                    break;
                }
                break;

            case 1: // '\001'
                switch(i)
                {
                case 3: // '\003'
                    inverse = true;
                    byte0 = 2;
                    high = low;
                    break;

                case 2: // '\002'
                    byte0 = 3;
                    break;

                default:
                    high = low;
                    byte0 = 2;
                    otherProc();
                    break;
                }
                break;

            case 3: // '\003'
                switch(i)
                {
                case 3: // '\003'
                    inverse = true;
                    byte0 = 2;
                    break;

                case 5: // '\005'
                    high = number;
                    byte0 = 2;
                    break;

                case 4: // '\004'
                default:
                    byte0 = 2;
                    otherProc();
                    break;

                case 2: // '\002'
                    break;
                }
                break;
            }
        } while(true);
    }

    public static List expand(String s, int i)
    {
        SequenceList sequencelist = new SequenceList(s);
        LinkedList linkedlist = new LinkedList();
        boolean flag = false;
label0:
        do
        {
            if(flag)
                break;
            flag = sequencelist.getAttributes();
            if(sequencelist.low == -1 && sequencelist.high == -1 && !sequencelist.even && !sequencelist.odd)
                continue;
            if(sequencelist.low < 1)
                sequencelist.low = 1;
            if(sequencelist.high < 1 || sequencelist.high > i)
                sequencelist.high = i;
            if(sequencelist.low > i)
                sequencelist.low = i;
            int j = 1;
            if(sequencelist.inverse)
            {
                if(sequencelist.low > sequencelist.high)
                {
                    int k = sequencelist.low;
                    sequencelist.low = sequencelist.high;
                    sequencelist.high = k;
                }
                ListIterator listiterator = linkedlist.listIterator();
                do
                {
                    int j1;
                    do
                    {
                        if(!listiterator.hasNext())
                            continue label0;
                        j1 = ((Integer)listiterator.next()).intValue();
                    } while(sequencelist.even && (j1 & 1) == 1 || sequencelist.odd && (j1 & 1) == 0 || j1 < sequencelist.low || j1 > sequencelist.high);
                    listiterator.remove();
                } while(true);
            }
            if(sequencelist.low > sequencelist.high)
            {
                j = -1;
                if(sequencelist.odd || sequencelist.even)
                {
                    j--;
                    if(sequencelist.even)
                        sequencelist.low &= -2;
                    else
                        sequencelist.low -= (sequencelist.low & 1) != 1 ? 1 : 0;
                }
                int l = sequencelist.low;
                while(l >= sequencelist.high) 
                {
                    linkedlist.add(new Integer(l));
                    l += j;
                }
            } else
            {
                if(sequencelist.odd || sequencelist.even)
                {
                    j++;
                    if(sequencelist.odd)
                        sequencelist.low |= 1;
                    else
                        sequencelist.low += (sequencelist.low & 1) != 1 ? 0 : 1;
                }
                int i1 = sequencelist.low;
                while(i1 <= sequencelist.high) 
                {
                    linkedlist.add(new Integer(i1));
                    i1 += j;
                }
            }
        } while(true);
        return linkedlist;
    }

    protected static final int COMMA = 1;
    protected static final int MINUS = 2;
    protected static final int NOT = 3;
    protected static final int TEXT = 4;
    protected static final int NUMBER = 5;
    protected static final int END = 6;
    protected static final char EOT = 65535;
    private static final int FIRST = 0;
    private static final int DIGIT = 1;
    private static final int OTHER = 2;
    private static final int DIGIT2 = 3;
    private static final String NOT_OTHER = "-,!0123456789";
    protected char text[];
    protected int ptr;
    protected int number;
    protected String other;
    protected int low;
    protected int high;
    protected boolean odd;
    protected boolean even;
    protected boolean inverse;
}
