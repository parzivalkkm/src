// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.factories;

import java.io.PrintStream;

public class RomanAlphabetFactory
{

    public RomanAlphabetFactory()
    {
    }

    public static final String getString(int i)
    {
        if(i < 1)
            throw new NumberFormatException("You can't translate a negative number into an alphabetical value.");
        i--;
        int j = 1;
        int k = 0;
        for(int l = 26; i >= l + k; l *= 26)
        {
            j++;
            k += l;
        }

        int i1 = i - k;
        char ac[] = new char[j];
        while(j > 0) 
        {
            ac[--j] = (char)(97 + i1 % 26);
            i1 /= 26;
        }
        return new String(ac);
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
        for(int i = 1; i < 32000; i++)
            System.out.println(getString(i));

    }
}
