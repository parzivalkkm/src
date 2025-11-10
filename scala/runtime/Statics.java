// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;


public final class Statics
{

    public Statics()
    {
    }

    public static int mix(int i, int j)
    {
        int k = mixLast(i, j);
        k = Integer.rotateLeft(k, 13);
        return k * 5 + 0xe6546b64;
    }

    public static int mixLast(int i, int j)
    {
        int k = j;
        k *= 0xcc9e2d51;
        k = Integer.rotateLeft(k, 15);
        k *= 0x1b873593;
        return i ^ k;
    }

    public static int finalizeHash(int i, int j)
    {
        return avalanche(i ^ j);
    }

    public static int avalanche(int i)
    {
        i ^= i >>> 16;
        i *= 0x85ebca6b;
        i ^= i >>> 13;
        i *= 0xc2b2ae35;
        i ^= i >>> 16;
        return i;
    }

    public static int longHash(long l)
    {
        if((long)(int)l == l)
            return (int)l;
        else
            return (int)(l ^ l >>> 32);
    }

    public static int doubleHash(double d)
    {
        int i = (int)d;
        if((double)i == d)
            return i;
        float f = (float)d;
        if((double)f == d)
            return Float.floatToIntBits(f);
        long l = (long)d;
        if((double)l == d)
        {
            return (int)l;
        } else
        {
            long l1 = Double.doubleToLongBits(d);
            return (int)(l1 ^ l1 >>> 32);
        }
    }

    public static int floatHash(float f)
    {
        int i = (int)f;
        if((float)i == f)
            return i;
        long l = (long)f;
        if((float)l == f)
            return (int)(l ^ l >>> 32);
        else
            return Float.floatToIntBits(f);
    }

    public static int anyHash(Object obj)
    {
        if(obj == null)
            return 0;
        if(obj instanceof Long)
            return longHash(((Long)obj).longValue());
        if(obj instanceof Double)
            return doubleHash(((Double)obj).doubleValue());
        if(obj instanceof Float)
            return floatHash(((Float)obj).floatValue());
        else
            return obj.hashCode();
    }
}
