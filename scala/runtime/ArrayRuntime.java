// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;


class ArrayRuntime
{

    ArrayRuntime()
    {
    }

    static boolean[] cloneArray(boolean aflag[])
    {
        return (boolean[])aflag.clone();
    }

    static byte[] cloneArray(byte abyte0[])
    {
        return (byte[])abyte0.clone();
    }

    static short[] cloneArray(short aword0[])
    {
        return (short[])aword0.clone();
    }

    static char[] cloneArray(char ac[])
    {
        return (char[])ac.clone();
    }

    static int[] cloneArray(int ai[])
    {
        return (int[])ai.clone();
    }

    static long[] cloneArray(long al[])
    {
        return (long[])al.clone();
    }

    static float[] cloneArray(float af[])
    {
        return (float[])af.clone();
    }

    static double[] cloneArray(double ad[])
    {
        return (double[])ad.clone();
    }

    static Object[] cloneArray(Object aobj[])
    {
        return (Object[])((Object []) (aobj)).clone();
    }
}
