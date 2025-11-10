// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSet.scala

package scala.collection.parallel.mutable;

import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Set;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParIterable, ParSetLike

public interface ParSet
    extends ParIterable, scala.collection.parallel.ParSet, ParSetLike
{

    public abstract GenericCompanion companion();

    public abstract ParSet empty();

    public abstract Set seq();
}
