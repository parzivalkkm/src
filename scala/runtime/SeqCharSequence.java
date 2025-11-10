// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqCharSequence.scala

package scala.runtime;

import scala.collection.IndexedSeq;

// Referenced classes of package scala.runtime:
//            BoxesRunTime

public final class SeqCharSequence
    implements CharSequence
{

    public IndexedSeq xs()
    {
        return xs;
    }

    public int length()
    {
        return xs().length();
    }

    public char charAt(int index)
    {
        return BoxesRunTime.unboxToChar(xs().apply(index));
    }

    public CharSequence subSequence(int start, int end)
    {
        return new SeqCharSequence((IndexedSeq)xs().slice(start, end));
    }

    public String toString()
    {
        return xs().mkString("");
    }

    public SeqCharSequence(IndexedSeq xs)
    {
        this.xs = xs;
        super();
    }

    private final IndexedSeq xs;
}
