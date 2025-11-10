// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichFloat.scala

package scala.runtime;

import scala.math.*;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichFloat

public final class RichFloat$
{

    public final scala.math.Numeric.FloatIsFractional. num$extension(float $this)
    {
        return scala.math.Numeric.FloatIsFractional..MODULE$;
    }

    public final scala.math.Ordering.Float. ord$extension(float $this)
    {
        return scala.math.Ordering.Float..MODULE$;
    }

    public final scala.math.Numeric.FloatAsIfIntegral. integralNum$extension(float $this)
    {
        return scala.math.Numeric.FloatAsIfIntegral..MODULE$;
    }

    public final int round$extension(float $this)
    {
        return package$.MODULE$.round($this);
    }

    public final float ceil$extension(float $this)
    {
        return (float)package$.MODULE$.ceil($this);
    }

    public final float floor$extension(float $this)
    {
        return (float)package$.MODULE$.floor($this);
    }

    public final float toRadians$extension(float $this)
    {
        return (float)package$.MODULE$.toRadians($this);
    }

    public final float toDegrees$extension(float $this)
    {
        return (float)package$.MODULE$.toDegrees($this);
    }

    public final boolean isInfinity$extension(float $this)
    {
        return Float.isInfinite($this);
    }

    public final boolean isPosInfinity$extension(float $this)
    {
        return isInfinity$extension($this) && $this > 0.0F;
    }

    public final boolean isNegInfinity$extension(float $this)
    {
        return isInfinity$extension($this) && $this < 0.0F;
    }

    public final boolean isValidByte$extension(float $this)
    {
        return (float)(byte)(int)$this == $this;
    }

    public final boolean isValidShort$extension(float $this)
    {
        return (float)(short)(int)$this == $this;
    }

    public final boolean isValidChar$extension(float $this)
    {
        return (float)(char)(int)$this == $this;
    }

    public final boolean isValidInt$extension(float $this)
    {
        int i = (int)$this;
        return (float)i == $this && i != 0x7fffffff;
    }

    public final boolean isWhole$extension(float $this)
    {
        long l = (long)$this;
        return (float)l == $this || l == 0x7fffffffffffffffL && $this < (1.0F / 0.0F) || l == 0x8000000000000000L && $this > (-1.0F / 0.0F);
    }

    public final int hashCode$extension(float $this)
    {
        return BoxesRunTime.boxToFloat($this).hashCode();
    }

    public final boolean equals$extension(float $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichFloat)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        float f = ((RichFloat)x$1).self();
        if($this != f) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichFloat$()
    {
    }

    public static final RichFloat$ MODULE$ = this;

    static 
    {
        new RichFloat$();
    }
}
