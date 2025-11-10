// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WorksheetSupport.scala

package scala.runtime;

import java.io.PrintStream;
import scala.*;

// Referenced classes of package scala.runtime:
//            StopException, ScalaRunTime$, WorksheetSupport, Nothing$, 
//            BoxedUnit

/**
 * @deprecated Class WorksheetSupport$ is deprecated
 */

public final class WorksheetSupport$
{

    public int scala$runtime$WorksheetSupport$$currentOffset()
    {
        return scala$runtime$WorksheetSupport$$currentOffset;
    }

    private void scala$runtime$WorksheetSupport$$currentOffset_$eq(int x$1)
    {
        scala$runtime$WorksheetSupport$$currentOffset = x$1;
    }

    private WorksheetSupport.FlushedOutputStream flushedOut()
    {
        return flushedOut;
    }

    private PrintStream printOut()
    {
        return printOut;
    }

    private void redirected(Function0 op)
    {
        PrintStream oldSysOut;
        PrintStream oldSysErr;
        PrintStream oldConsOut;
        PrintStream oldConsErr;
        oldSysOut = System.out;
        oldSysErr = System.err;
        oldConsOut = Console$.MODULE$.out();
        oldConsErr = Console$.MODULE$.err();
        System.setOut(printOut());
        System.setErr(printOut());
        Console$.MODULE$.setOut(printOut());
        Console$.MODULE$.setErr(printOut());
        op.apply$mcV$sp();
        printOut().close();
        System.setOut(oldSysOut);
        System.setErr(oldSysErr);
        Console$.MODULE$.setOut(oldConsOut);
        Console$.MODULE$.setErr(oldConsErr);
        return;
        Exception exception;
        exception;
        printOut().close();
        System.setOut(oldSysOut);
        System.setErr(oldSysErr);
        Console$.MODULE$.setOut(oldConsOut);
        Console$.MODULE$.setErr(oldConsErr);
        throw exception;
    }

    public void $execute(Function0 op)
    {
        redirected(new Serializable(op) {

            public final void apply()
            {
                apply$mcV$sp();
            }

            public void apply$mcV$sp()
            {
                try
                {
                    op$1.apply$mcV$sp();
                }
                catch(StopException _ex) { }
                break MISSING_BLOCK_LABEL_19;
                printStackTrace();
            }

            public final volatile Object apply()
            {
                apply();
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Function0 op$1;

            public 
            {
                this.op$1 = op$1;
                super();
            }
        }
);
    }

    public void $skip(int n)
    {
        flushedOut().ensureNewLine();
        scala$runtime$WorksheetSupport$$currentOffset_$eq(scala$runtime$WorksheetSupport$$currentOffset() + n);
    }

    public Nothing$ $stop()
    {
        throw new StopException();
    }

    public String $show(Object x)
    {
        return ScalaRunTime$.MODULE$.stringOf(x);
    }

    private WorksheetSupport$()
    {
        scala$runtime$WorksheetSupport$$currentOffset = 0;
        flushedOut = new WorksheetSupport.FlushedOutputStream(System.out);
    }

    public static final WorksheetSupport$ MODULE$ = this;
    private int scala$runtime$WorksheetSupport$$currentOffset;
    private final WorksheetSupport.FlushedOutputStream flushedOut;
    private final PrintStream printOut = new PrintStream(flushedOut());

    static 
    {
        new WorksheetSupport$();
    }
}
