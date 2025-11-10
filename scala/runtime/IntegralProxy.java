// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaNumberProxy.scala

package scala.runtime;

import scala.collection.immutable.NumericRange;
import scala.math.Integral;

// Referenced classes of package scala.runtime:
//            ScalaWholeNumberProxy, RangedProxy

public interface IntegralProxy
    extends ScalaWholeNumberProxy, RangedProxy
{

    public abstract Integral num();

    public abstract scala.collection.immutable.NumericRange.Exclusive until(Object obj);

    public abstract scala.collection.immutable.NumericRange.Exclusive until(Object obj, Object obj1);

    public abstract scala.collection.immutable.NumericRange.Inclusive to(Object obj);

    public abstract scala.collection.immutable.NumericRange.Inclusive to(Object obj, Object obj1);
}
