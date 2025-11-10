// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenIterable.scala

package scala.collection;

import scala.collection.generic.GenTraversableFactory;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            Iterable$

public final class GenIterable$ extends GenTraversableFactory
{

    public scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return Iterable$.MODULE$.newBuilder();
    }

    private GenIterable$()
    {
    }

    public static final GenIterable$ MODULE$ = this;

    static 
    {
        new GenIterable$();
    }
}
