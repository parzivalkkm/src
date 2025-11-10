// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Seq.scala

package scala.collection.immutable;

import scala.collection.generic.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;

public final class Seq$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ListBuffer();
    }

    private Seq$()
    {
    }

    public static final Seq$ MODULE$ = this;

    static 
    {
        new Seq$();
    }
}
