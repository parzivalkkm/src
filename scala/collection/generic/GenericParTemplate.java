// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericParTemplate.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.generic:
//            GenericTraversableTemplate, HasNewCombiner, GenericCompanion

public interface GenericParTemplate
    extends GenericTraversableTemplate, HasNewCombiner
{

    public abstract GenericCompanion companion();

    public abstract Builder newBuilder();

    public abstract Combiner newCombiner();

    public abstract Combiner genericBuilder();

    public abstract Combiner genericCombiner();
}
