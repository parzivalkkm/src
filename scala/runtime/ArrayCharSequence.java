// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqCharSequence.scala

package scala.runtime;

import scala.Predef$;
import scala.collection.mutable.ArrayOps;
import scala.math.package$;

public final class ArrayCharSequence
    implements CharSequence
{

    public char[] xs()
    {
        return xs;
    }

    public int length()
    {
        return package$.MODULE$.max(0, end - start);
    }

    public char charAt(int index)
    {
        if(0 <= index && index < length())
            return xs()[start + index];
        else
            throw new ArrayIndexOutOfBoundsException(index);
    }

    public CharSequence subSequence(int start0, int end0)
    {
        if(start0 < 0)
            throw new ArrayIndexOutOfBoundsException(start0);
        if(end0 > length())
            throw new ArrayIndexOutOfBoundsException(end0);
        if(end0 > start0) goto _L2; else goto _L1
_L1:
        new ArrayCharSequence(xs(), 0, 0);
          goto _L3
_L2:
        int newlen;
        int start1;
        newlen = end0 - start0;
        start1 = start + start0;
        new ArrayCharSequence(xs(), start1, start1 + newlen);
_L3:
        return;
    }

    public String toString()
    {
        return Predef$.MODULE$.charArrayOps((char[])Predef$.MODULE$.charArrayOps((char[])Predef$.MODULE$.charArrayOps(xs()).drop(start)).take(length())).mkString("");
    }

    public ArrayCharSequence(char xs[], int start, int end)
    {
        this.xs = xs;
        this.start = start;
        this.end = end;
        super();
    }

    private final char xs[];
    private final int start;
    private final int end;
}
