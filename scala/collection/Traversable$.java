// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traversable.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.TraversableFactory;
import scala.collection.mutable.Builder;
import scala.util.control.Breaks;

public final class Traversable$ extends GenTraversableFactory
    implements TraversableFactory
{

    public Breaks breaks()
    {
        return breaks;
    }

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return scala.collection.immutable.Traversable$.MODULE$.newBuilder();
    }

    private Traversable$()
    {
    }

    public static final Traversable$ MODULE$ = this;
    private final Breaks breaks = new Breaks();

    static 
    {
        new Traversable$();
    }
}
