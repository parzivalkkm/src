// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSetFactory.scala

package scala.collection.generic;

import scala.collection.Set;
import scala.collection.mutable.Builder;
import scala.collection.mutable.SetBuilder;

// Referenced classes of package scala.collection.generic:
//            SetFactory, GenericCompanion

public abstract class ImmutableSetFactory extends SetFactory
{

    public Builder newBuilder()
    {
        return new SetBuilder((Set)empty());
    }

    public ImmutableSetFactory()
    {
    }
}
