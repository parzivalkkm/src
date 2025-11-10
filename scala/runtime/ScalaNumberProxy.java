// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaNumberProxy.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.ScalaNumericAnyConversions;

// Referenced classes of package scala.runtime:
//            OrderedProxy

public interface ScalaNumberProxy
    extends ScalaNumericAnyConversions, OrderedProxy
{

    public abstract Numeric num();

    public abstract Object underlying();

    public abstract double doubleValue();

    public abstract float floatValue();

    public abstract long longValue();

    public abstract int intValue();

    public abstract byte byteValue();

    public abstract short shortValue();

    public abstract Object min(Object obj);

    public abstract Object max(Object obj);

    public abstract Object abs();

    public abstract int signum();
}
