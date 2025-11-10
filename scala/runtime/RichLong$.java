// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichLong.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichLong

public final class RichLong$
{

    public final scala.math.Numeric.LongIsIntegral. num$extension(long $this)
    {
        return scala.math.Numeric.LongIsIntegral..MODULE$;
    }

    public final scala.math.Ordering.Long. ord$extension(long $this)
    {
        return scala.math.Ordering.Long..MODULE$;
    }

    public final String toBinaryString$extension(long $this)
    {
        return Long.toBinaryString($this);
    }

    public final String toHexString$extension(long $this)
    {
        return Long.toHexString($this);
    }

    public final String toOctalString$extension(long $this)
    {
        return Long.toOctalString($this);
    }

    public final boolean isValidByte$extension(long $this)
    {
        return (long)(byte)(int)$this == $this;
    }

    public final boolean isValidShort$extension(long $this)
    {
        return (long)(short)(int)$this == $this;
    }

    public final boolean isValidChar$extension(long $this)
    {
        return (long)(char)(int)$this == $this;
    }

    public final boolean isValidInt$extension(long $this)
    {
        return (long)(int)$this == $this;
    }

    public final int hashCode$extension(long $this)
    {
        return BoxesRunTime.boxToLong($this).hashCode();
    }

    public final boolean equals$extension(long $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichLong)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        long l = ((RichLong)x$1).self();
        if($this != l) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichLong$()
    {
    }

    public static final RichLong$ MODULE$ = this;

    static 
    {
        new RichLong$();
    }
}
