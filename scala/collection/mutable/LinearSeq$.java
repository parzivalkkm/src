// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeq.scala

package scala.collection.mutable;

import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            MutableList, Builder

public final class LinearSeq$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new MutableList();
    }

    private LinearSeq$()
    {
    }

    public static final LinearSeq$ MODULE$ = this;

    static 
    {
        new LinearSeq$();
    }
}
