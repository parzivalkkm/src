// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterable.scala

package scala.collection.mutable;

import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            ArrayBuffer, Builder

public final class Iterable$ extends GenTraversableFactory
    implements TraversableFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ArrayBuffer();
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
