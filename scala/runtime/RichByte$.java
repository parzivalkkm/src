// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichByte.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichByte

public final class RichByte$
{

    public final scala.math.Numeric.ByteIsIntegral. num$extension(byte $this)
    {
        return scala.math.Numeric.ByteIsIntegral..MODULE$;
    }

    public final scala.math.Ordering.Byte. ord$extension(byte $this)
    {
        return scala.math.Ordering.Byte..MODULE$;
    }

    public final int hashCode$extension(byte $this)
    {
        return BoxesRunTime.boxToByte($this).hashCode();
    }

    public final boolean equals$extension(byte $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichByte)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        byte byte0 = ((RichByte)x$1).self();
        if($this != byte0) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichByte$()
    {
    }

    public static final RichByte$ MODULE$ = this;

    static 
    {
        new RichByte$();
    }
}
