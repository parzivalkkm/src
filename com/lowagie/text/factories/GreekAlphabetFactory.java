// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.factories;

import com.lowagie.text.SpecialSymbol;
import java.io.PrintStream;

public class GreekAlphabetFactory
{

    public GreekAlphabetFactory()
    {
    }

    public static final String getString(int i)
    {
        return getString(i, true);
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
        if(i < 1)
            return "";
        i--;
        int j = 1;
        int k = 0;
        for(int l = 24; i >= l + k; l *= 24)
        {
            j++;
            k += l;
        }

        int i1 = i - k;
        char ac[] = new char[j];
        while(j > 0) 
        {
            j--;
            ac[j] = (char)(i1 % 24);
            if(ac[j] > '\020')
                ac[j]++;
            ac[j] += flag ? '\u03B1' : '\u0391';
            ac[j] = SpecialSymbol.getCorrespondingSymbol(ac[j]);
            i1 /= 24;
        }
        return String.valueOf(ac);
    }

    public static void main(String args[])
    {
        for(int i = 1; i < 1000; i++)
            System.out.println(getString(i));

    }
}
