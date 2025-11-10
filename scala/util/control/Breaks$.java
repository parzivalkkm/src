// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Breaks.scala

package scala.util.control;

import scala.Function0;

// Referenced classes of package scala.util.control:
//            Breaks, BreakControl

public final class Breaks$ extends Breaks
{

    private Breaks$()
    {
    }

    public static final Breaks$ MODULE$ = this;

    static 
    {
        new Breaks$();
    }

    // Unreferenced inner class scala/util/control/Breaks$$anon$1

/* anonymous class */
    public class anon._cls1
        implements Breaks.TryBlock
    {

        public Object catchBreak(Function0 onBreak)
        {
            op$1.apply();
              goto _L1
            JVM INSTR dup ;
            BreakControl breakcontrol;
            breakcontrol;
            $outer.scala$util$control$Breaks$$breakException();
            JVM INSTR if_acmpeq 26;
               goto _L2 _L3
_L2:
            break MISSING_BLOCK_LABEL_24;
_L3:
            break MISSING_BLOCK_LABEL_26;
            throw breakcontrol;
            onBreak.apply();
_L1:
            return;
        }

        public final Breaks $outer;
        public final Function0 op$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
    }

}
