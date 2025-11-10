// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traversable.scala

package scala.collection.immutable;

import scala.collection.generic.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;

public final class Traversable$ extends GenTraversableFactory
    implements TraversableFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ListBuffer();
    }

    private Traversable$()
    {
    }

    public static final Traversable$ MODULE$ = this;

    static 
    {
        new Traversable$();
    }
}
