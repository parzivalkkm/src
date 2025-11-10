// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterable.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.TraversableFactory;
import scala.collection.mutable.Builder;

public final class Iterable$ extends GenTraversableFactory
    implements TraversableFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return scala.collection.immutable.Iterable$.MODULE$.newBuilder();
    }

    private Iterable$()
    {
    }

    public static final Iterable$ MODULE$ = this;

    static 
    {
        new Iterable$();
    }
}
