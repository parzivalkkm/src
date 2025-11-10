// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericParTemplate.scala

package scala.collection.generic;

import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.generic:
//            GenericParTemplate, GenericParMapCompanion

public interface GenericParMapTemplate
    extends GenericParTemplate
{

    public abstract Combiner newCombiner();

    public abstract GenericParMapCompanion mapCompanion();

    public abstract Combiner genericMapCombiner();
}
