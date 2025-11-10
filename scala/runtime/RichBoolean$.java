// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichBoolean.scala

package scala.runtime;

import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichBoolean

public final class RichBoolean$
{

    public final scala.math.Ordering.Boolean. ord$extension(boolean $this)
    {
        return scala.math.Ordering.Boolean..MODULE$;
    }

    public final int hashCode$extension(boolean $this)
    {
        return BoxesRunTime.boxToBoolean($this).hashCode();
    }

    public final boolean equals$extension(boolean $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichBoolean)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        boolean flag1 = ((RichBoolean)x$1).self();
        if($this != flag1) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichBoolean$()
    {
    }

    public static final RichBoolean$ MODULE$ = this;

    static 
    {
        new RichBoolean$();
    }
}
