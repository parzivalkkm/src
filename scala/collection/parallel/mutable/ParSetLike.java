// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSetLike.scala

package scala.collection.parallel.mutable;

import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.mutable.Cloneable;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParSet

public interface ParSetLike
    extends scala.collection.parallel.ParSetLike, Growable, Shrinkable, Cloneable
{

    public abstract ParSet empty();

    public abstract ParSetLike $plus$eq(Object obj);

    public abstract ParSetLike $minus$eq(Object obj);

    public abstract ParSet $plus(Object obj);

    public abstract ParSet $minus(Object obj);
}
