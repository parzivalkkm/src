// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeq.scala

package scala.collection.immutable;

import scala.collection.generic.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;

public final class LinearSeq$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ListBuffer();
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
