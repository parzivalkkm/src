// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversable.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericTraversableTemplate;

// Referenced classes of package scala.collection:
//            GenTraversableLike, Traversable

public interface GenTraversable
    extends GenTraversableLike, GenericTraversableTemplate
{

    public abstract Traversable seq();

    public abstract GenericCompanion companion();
}
