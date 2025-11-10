// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichDouble.scala

package scala.runtime;

import scala.math.*;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichDouble

public final class RichDouble$
{

    public final scala.math.Numeric.DoubleIsFractional. num$extension(double $this)
    {
        return scala.math.Numeric.DoubleIsFractional..MODULE$;
    }

    public final scala.math.Ordering.Double. ord$extension(double $this)
    {
        return scala.math.Ordering.Double..MODULE$;
    }

    public final scala.math.Numeric.DoubleAsIfIntegral. integralNum$extension(double $this)
    {
        return scala.math.Numeric.DoubleAsIfIntegral..MODULE$;
    }

    public final long round$extension(double $this)
    {
        return package$.MODULE$.round($this);
    }

    public final double ceil$extension(double $this)
    {
        return package$.MODULE$.ceil($this);
    }

    public final double floor$extension(double $this)
    {
        return package$.MODULE$.floor($this);
    }

    public final double toRadians$extension(double $this)
    {
        return package$.MODULE$.toRadians($this);
    }

    public final double toDegrees$extension(double $this)
    {
        return package$.MODULE$.toDegrees($this);
    }

    public final boolean isInfinity$extension(double $this)
    {
        return Double.isInfinite($this);
    }

    public final boolean isPosInfinity$extension(double $this)
    {
        return isInfinity$extension($this) && $this > 0.0D;
    }

    public final boolean isNegInfinity$extension(double $this)
    {
        return isInfinity$extension($this) && $this < 0.0D;
    }

    public final boolean isValidByte$extension(double $this)
    {
        return (double)(byte)(int)$this == $this;
    }

    public final boolean isValidShort$extension(double $this)
    {
        return (double)(short)(int)$this == $this;
    }

    public final boolean isValidChar$extension(double $this)
    {
        return (double)(char)(int)$this == $this;
    }

    public final boolean isValidInt$extension(double $this)
    {
        return (double)(int)$this == $this;
    }

    public final boolean isWhole$extension(double $this)
    {
        long l = (long)$this;
        return (double)l == $this || l == 0x7fffffffffffffffL && $this < (1.0D / 0.0D) || l == 0x8000000000000000L && $this > (-1.0D / 0.0D);
    }

    public final int hashCode$extension(double $this)
    {
        return BoxesRunTime.boxToDouble($this).hashCode();
    }

    public final boolean equals$extension(double $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichDouble)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        double d = ((RichDouble)x$1).self();
        if($this != d) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichDouble$()
    {
    }

    public static final RichDouble$ MODULE$ = this;

    static 
    {
        new RichDouble$();
    }
}
