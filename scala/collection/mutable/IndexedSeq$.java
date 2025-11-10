// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeq.scala

package scala.collection.mutable;

import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            ArrayBuffer, Builder

public final class IndexedSeq$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ArrayBuffer();
    }

    private IndexedSeq$()
    {
    }

    public static final IndexedSeq$ MODULE$ = this;

    static 
    {
        new IndexedSeq$();
    }
}
