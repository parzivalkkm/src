// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenSetFactory;
import scala.collection.generic.ImmutableSetFactory;
import scala.collection.generic.SetFactory;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            Set, GenTraversable

public final class Set$ extends SetFactory
{

    public Builder newBuilder()
    {
        return scala.collection.immutable.Set$.MODULE$.newBuilder();
    }

    public Set empty()
    {
        return scala.collection.immutable.Set$.MODULE$.empty();
    }

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private Set$()
    {
    }

    public static final Set$ MODULE$ = this;

    static 
    {
        new Set$();
    }
}
