// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversable.scala

package scala.collection;

import scala.collection.generic.GenTraversableFactory;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            Traversable$

public final class GenTraversable$ extends GenTraversableFactory
{

    public scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return Traversable$.MODULE$.newBuilder();
    }

    private GenTraversable$()
    {
    }

    public static final GenTraversable$ MODULE$ = this;

    static 
    {
        new GenTraversable$();
    }
}
