// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;


public final class Arrays
{

    private Arrays()
    {
    }

    public static boolean areEqual(byte abyte0[], byte abyte1[])
    {
        if(abyte0 == abyte1)
            return true;
        if(abyte0 == null || abyte1 == null)
            return false;
        if(abyte0.length != abyte1.length)
            return false;
        for(int i = 0; i != abyte0.length; i++)
            if(abyte0[i] != abyte1[i])
                return false;

        return true;
    }

    public static boolean areEqual(int ai[], int ai1[])
    {
        if(ai == ai1)
            return true;
        if(ai == null || ai1 == null)
            return false;
        if(ai.length != ai1.length)
            return false;
        for(int i = 0; i != ai.length; i++)
            if(ai[i] != ai1[i])
                return false;

        return true;
    }

    public static void fill(byte abyte0[], byte byte0)
    {
        for(int i = 0; i < abyte0.length; i++)
            abyte0[i] = byte0;

    }

    public static void fill(long al[], long l)
    {
        for(int i = 0; i < al.length; i++)
            al[i] = l;

    }

    public static void fill(short aword0[], short word0)
    {
        for(int i = 0; i < aword0.length; i++)
            aword0[i] = word0;

    }

    public static int hashCode(byte abyte0[])
    {
        int i = 0;
        if(abyte0 != null)
        {
            for(int j = 0; j != abyte0.length; j++)
                i ^= (abyte0[j] & 0xff) << j % 4;

        }
        return i;
    }

    public static byte[] clone(byte abyte0[])
    {
        byte abyte1[] = new byte[abyte0.length];
        System.arraycopy(abyte0, 0, abyte1, 0, abyte0.length);
        return abyte1;
    }

    public static int[] clone(int ai[])
    {
        int ai1[] = new int[ai.length];
        System.arraycopy(ai, 0, ai1, 0, ai.length);
        return ai1;
    }
}
