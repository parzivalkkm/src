// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichShort.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichShort

public final class RichShort$
{

    public final scala.math.Numeric.ShortIsIntegral. num$extension(short $this)
    {
        return scala.math.Numeric.ShortIsIntegral..MODULE$;
    }

    public final scala.math.Ordering.Short. ord$extension(short $this)
    {
        return scala.math.Ordering.Short..MODULE$;
    }

    public final int hashCode$extension(short $this)
    {
        return BoxesRunTime.boxToShort($this).hashCode();
    }

    public final boolean equals$extension(short $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichShort)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        short word0 = ((RichShort)x$1).self();
        if($this != word0) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichShort$()
    {
    }

    public static final RichShort$ MODULE$ = this;

    static 
    {
        new RichShort$();
    }
}
