// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            IdleSignalling$

public final class IdleSignalling
{

    public static void abort()
    {
        IdleSignalling$.MODULE$.abort();
    }

    public static boolean isAborted()
    {
        return IdleSignalling$.MODULE$.isAborted();
    }

    public static int tag()
    {
        return IdleSignalling$.MODULE$.tag();
    }

    public static void setIndexFlagIfLesser(int i)
    {
        IdleSignalling$.MODULE$.setIndexFlagIfLesser(i);
    }

    public static void setIndexFlagIfGreater(int i)
    {
        IdleSignalling$.MODULE$.setIndexFlagIfGreater(i);
    }

    public static void setIndexFlag(int i)
    {
        IdleSignalling$.MODULE$.setIndexFlag(i);
    }

    public static int indexFlag()
    {
        return IdleSignalling$.MODULE$.indexFlag();
    }
}
