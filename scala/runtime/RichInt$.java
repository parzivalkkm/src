// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichInt.scala

package scala.runtime;

import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichInt

public final class RichInt$
{

    public final scala.math.Numeric.IntIsIntegral. num$extension(int $this)
    {
        return scala.math.Numeric.IntIsIntegral..MODULE$;
    }

    public final scala.math.Ordering.Int. ord$extension(int $this)
    {
        return scala.math.Ordering.Int..MODULE$;
    }

    public final boolean isWhole$extension(int $this)
    {
        return true;
    }

    public final Range until$extension0(int $this, int end)
    {
        return Range$.MODULE$.apply($this, end);
    }

    public final Range until$extension1(int $this, int end, int step)
    {
        return Range$.MODULE$.apply($this, end, step);
    }

    public final scala.collection.immutable.Range.Inclusive to$extension0(int $this, int end)
    {
        return Range$.MODULE$.inclusive($this, end);
    }

    public final scala.collection.immutable.Range.Inclusive to$extension1(int $this, int end, int step)
    {
        return Range$.MODULE$.inclusive($this, end, step);
    }

    public final int min$extension(int $this, int that)
    {
        return $this >= that ? that : $this;
    }

    public final int max$extension(int $this, int that)
    {
        return $this <= that ? that : $this;
    }

    public final int abs$extension(int $this)
    {
        return $this >= 0 ? $this : -$this;
    }

    public final String toBinaryString$extension(int $this)
    {
        return Integer.toBinaryString($this);
    }

    public final String toHexString$extension(int $this)
    {
        return Integer.toHexString($this);
    }

    public final String toOctalString$extension(int $this)
    {
        return Integer.toOctalString($this);
    }

    public final int hashCode$extension(int $this)
    {
        return BoxesRunTime.boxToInteger($this).hashCode();
    }

    public final boolean equals$extension(int $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichInt)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        int i = ((RichInt)x$1).self();
        if($this != i) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichInt$()
    {
    }

    public static final RichInt$ MODULE$ = this;

    static 
    {
        new RichInt$();
    }
}
