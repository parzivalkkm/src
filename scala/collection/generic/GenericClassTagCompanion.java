// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericClassTagCompanion.scala

package scala.collection.generic;

import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.mutable.Builder;
import scala.reflect.ClassTag;

public abstract class GenericClassTagCompanion
{

    public abstract Builder newBuilder(ClassTag classtag);

    public Traversable empty(ClassTag evidence$1)
    {
        return (Traversable)newBuilder(evidence$1).result();
    }

    public Traversable apply(Seq elems, ClassTag ord)
    {
        Builder b = newBuilder(ord);
        b.$plus$plus$eq(elems);
        return (Traversable)b.result();
    }

    public GenericClassTagCompanion()
    {
    }
}
