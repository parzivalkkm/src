// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericCompanion.scala

package scala.collection.generic;

import scala.collection.GenTraversable;
import scala.collection.Seq;
import scala.collection.mutable.Builder;

public abstract class GenericCompanion
{

    public abstract Builder newBuilder();

    public GenTraversable empty()
    {
        return (GenTraversable)newBuilder().result();
    }

    public GenTraversable apply(Seq elems)
    {
        if(!elems.isEmpty()) goto _L2; else goto _L1
_L1:
        empty();
          goto _L3
_L2:
        Builder b;
        b = newBuilder();
        b.$plus$plus$eq(elems);
        (GenTraversable)b.result();
_L3:
        return;
    }

    public GenericCompanion()
    {
    }
}
