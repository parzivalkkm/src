// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericOrderedTraversableTemplate.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.generic:
//            HasNewBuilder, GenericOrderedCompanion

public interface GenericOrderedTraversableTemplate
    extends HasNewBuilder
{

    public abstract Ordering ord();

    public abstract GenericOrderedCompanion orderedCompanion();

    public abstract Builder genericOrderedBuilder(Ordering ordering);
}
