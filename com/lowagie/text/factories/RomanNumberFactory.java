// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.factories;

import java.io.PrintStream;

public class RomanNumberFactory
{
    private static class RomanDigit
    {

        public char digit;
        public int value;
        public boolean pre;

        RomanDigit(char c, int i, boolean flag)
        {
            digit = c;
            value = i;
            pre = flag;
        }
    }


    public RomanNumberFactory()
    {
    }

    public static final String getString(int i)
    {
        StringBuffer stringbuffer = new StringBuffer();
        if(i < 0)
        {
            stringbuffer.append('-');
            i = -i;
        }
        if(i > 3000)
        {
            stringbuffer.append('|');
            stringbuffer.append(getString(i / 1000));
            stringbuffer.append('|');
            i -= (i / 1000) * 1000;
        }
        int j = 0;
        do
        {
            RomanDigit romandigit;
            for(romandigit = roman[j]; i >= romandigit.value; i -= romandigit.value)
                stringbuffer.append(romandigit.digit);

            if(i > 0)
            {
                int k;
                for(k = j; !roman[++k].pre;);
                if(i + roman[k].value >= romandigit.value)
                {
                    stringbuffer.append(roman[k].digit).append(romandigit.digit);
                    i -= romandigit.value - roman[k].value;
                }
                j++;
            } else
            {
                return stringbuffer.toString();
            }
        } while(true);
    }

    public static final String getLowerCaseString(int i)
    {
        return getString(i);
    }

    public static final String getUpperCaseString(int i)
    {
        return getString(i).toUpperCase();
    }

    public static final String getString(int i, boolean flag)
    {
        if(flag)
            return getLowerCaseString(i);
        else
            return getUpperCaseString(i);
    }

    public static void main(String args[])
    {
        for(int i = 1; i < 2000; i++)
            System.out.println(getString(i));

    }

    private static final RomanDigit roman[] = {
        new RomanDigit('m', 1000, false), new RomanDigit('d', 500, false), new RomanDigit('c', 100, true), new RomanDigit('l', 50, false), new RomanDigit('x', 10, true), new RomanDigit('v', 5, false), new RomanDigit('i', 1, true)
    };

}
