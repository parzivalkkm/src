// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableSetFactory.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.collection.mutable.GrowingBuilder;

// Referenced classes of package scala.collection.generic:
//            SetFactory, GenericCompanion, Growable

public abstract class MutableSetFactory extends SetFactory
{

    public Builder newBuilder()
    {
        return new GrowingBuilder((Growable)empty());
    }

    public MutableSetFactory()
    {
    }
}
