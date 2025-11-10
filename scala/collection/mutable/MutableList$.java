// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableList.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            MutableList, Builder

public final class MutableList$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new MutableList();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private MutableList$()
    {
    }

    public static final MutableList$ MODULE$ = this;

    static 
    {
        new MutableList$();
    }
}
