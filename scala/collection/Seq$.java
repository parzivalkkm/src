// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Seq.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.SeqFactory;
import scala.collection.mutable.Builder;

public final class Seq$ extends SeqFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return scala.collection.immutable.Seq$.MODULE$.newBuilder();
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
