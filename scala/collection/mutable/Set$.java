// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection.mutable;

import scala.collection.GenTraversable;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            HashSet$, Set

public final class Set$ extends MutableSetFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public Set empty()
    {
        return HashSet$.MODULE$.empty();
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
