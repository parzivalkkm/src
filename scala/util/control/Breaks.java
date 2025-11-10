// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Breaks.scala

package scala.util.control;

import scala.Function0;
import scala.runtime.Nothing$;

// Referenced classes of package scala.util.control:
//            BreakControl

public class Breaks
{
    public interface TryBlock
    {

        public abstract Object catchBreak(Function0 function0);
    }


    public BreakControl scala$util$control$Breaks$$breakException()
    {
        return scala$util$control$Breaks$$breakException;
    }

    public void breakable(Function0 op)
    {
        op.apply$mcV$sp();
        break MISSING_BLOCK_LABEL_20;
        JVM INSTR dup ;
        BreakControl breakcontrol;
        breakcontrol;
        scala$util$control$Breaks$$breakException();
        JVM INSTR if_acmpeq 20;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_18;
_L2:
        break MISSING_BLOCK_LABEL_20;
        throw breakcontrol;
    }

    public TryBlock tryBreakable(Function0 op)
    {
        return new TryBlock(op) {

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
                if(Breaks.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Breaks.this;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
        }
;
    }

    public Nothing$ _mthbreak()
    {
        throw scala$util$control$Breaks$$breakException();
    }

    public Breaks()
    {
    }

    private final BreakControl scala$util$control$Breaks$$breakException = new BreakControl();
}
