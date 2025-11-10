// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import java.math.BigInteger;

public class IPAddress
{

    public IPAddress()
    {
    }

    public static boolean isValid(String s)
    {
        return isValidIPv4(s) || isValidIPv6(s);
    }

    private static boolean isValidIPv4(String s)
    {
        if(s.length() == 0)
            return false;
        int i = 0;
        String s1 = s + ".";
        int j;
        for(int k = 0; k < s1.length() && (j = s1.indexOf('.', k)) > k;)
        {
            if(i == 4)
                return false;
            BigInteger biginteger;
            try
            {
                biginteger = new BigInteger(s1.substring(k, j));
            }
            catch(NumberFormatException numberformatexception)
            {
                return false;
            }
            if(biginteger.compareTo(ZERO) == -1 || biginteger.compareTo(BigInteger.valueOf(255L)) == 1)
                return false;
            k = j + 1;
            i++;
        }

        return i == 4;
    }

    private static boolean isValidIPv6(String s)
    {
        if(s.length() == 0)
            return false;
        int i = 0;
        String s1 = s + ":";
        int j;
        for(int k = 0; k < s1.length() && (j = s1.indexOf(':', k)) > k;)
        {
            if(i == 8)
                return false;
            BigInteger biginteger;
            try
            {
                biginteger = new BigInteger(s1.substring(k, j), 16);
            }
            catch(NumberFormatException numberformatexception)
            {
                return false;
            }
            if(biginteger.compareTo(ZERO) == -1 || biginteger.compareTo(BigInteger.valueOf(65535L)) == 1)
                return false;
            k = j + 1;
            i++;
        }

        return i == 8;
    }

    private static final BigInteger ZERO = BigInteger.valueOf(0L);

}
