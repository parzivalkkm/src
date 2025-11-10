// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBuffer.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.mutable:
//            ArrayBuffer, Builder

public final class ArrayBuffer$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ArrayBuffer();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ArrayBuffer$()
    {
    }

    public static final ArrayBuffer$ MODULE$ = this;

    static 
    {
        new ArrayBuffer$();
    }
}
