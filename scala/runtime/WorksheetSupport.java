// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WorksheetSupport.scala

package scala.runtime;

import java.io.OutputStream;
import scala.*;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.runtime:
//            WorksheetSupport$, Nothing$, RichInt$, BoxesRunTime, 
//            BoxedUnit, StopException

public final class WorksheetSupport
{
    public static class FlushedOutputStream extends OutputStream
    {

        public long flushInterval()
        {
            return 0x1c9c380L;
        }

        public int width()
        {
            return 80;
        }

        public int tabInc()
        {
            return 8;
        }

        private long lastFlush()
        {
            return lastFlush;
        }

        private void lastFlush_$eq(long x$1)
        {
            lastFlush = x$1;
        }

        private int col()
        {
            return col;
        }

        private void col_$eq(int x$1)
        {
            col = x$1;
        }

        public void write(byte b[], int off, int len)
        {
            Predef$ predef$ = Predef$.MODULE$;
            int i = off + len;
            Predef$ predef$1 = Predef$.MODULE$;
            int j = RichInt$.MODULE$.min$extension(i, b.length);
            Range$ range$ = Range$.MODULE$;
            Serializable serializable;
            Range range;
            Range range1 = new Range(off, j, 1);
            serializable = new Serializable(b) {

                public final void apply(int idx)
                {
                    $outer.writeOne(b$1[idx]);
                }

                public void apply$mcVI$sp(int idx)
                {
                    $outer.writeOne(b$1[idx]);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final FlushedOutputStream $outer;
                public final byte b$1[];

                public 
                {
                    if(FlushedOutputStream.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FlushedOutputStream.this;
                        this.b$1 = b$1;
                        super();
                        return;
                    }
                }
            }
;
            range = range1;
            if(range1.validateRangeBoundaries(serializable))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                    writeOne(b[i1]);

            }
            flush();
        }

        public void write(int c)
        {
            writeOne(c);
            flush();
        }

        public void flush()
        {
            long current = System.nanoTime();
            if(current - lastFlush() >= flushInterval())
            {
                out.flush();
                lastFlush_$eq(current);
            }
        }

        public void writeOne(int c)
        {
            if(col() < 0)
            {
                col_$eq(0);
                write((new StringBuilder()).append(WorksheetSupport$.MODULE$.scala$runtime$WorksheetSupport$$currentOffset()).append(" ").toString().getBytes());
            }
            out.write(c);
            col_$eq(c != 10 ? c != 9 ? col() + 1 : (col() / tabInc()) * tabInc() + tabInc() : -1);
            if(col() >= width())
                writeOne(10);
        }

        public void ensureNewLine()
        {
            if(col() > 0)
                writeOne(10);
        }

        private final OutputStream out;
        private long lastFlush;
        private int col;

        public FlushedOutputStream(OutputStream out)
        {
            this.out = out;
            super();
            lastFlush = 0L;
            col = -1;
        }
    }


    public static String $show(Object obj)
    {
        return WorksheetSupport$.MODULE$.$show(obj);
    }

    public static Nothing$ $stop()
    {
        return WorksheetSupport$.MODULE$.$stop();
    }

    public static void $skip(int i)
    {
        WorksheetSupport$.MODULE$.$skip(i);
    }

    public static void $execute(Function0 function0)
    {
        WorksheetSupport$.MODULE$.$execute(function0);
    }

    // Unreferenced inner class scala/runtime/WorksheetSupport$$anonfun$$execute$1

/* anonymous class */
    public static class .anonfun..execute._cls1 extends AbstractFunction0.mcV.sp
        implements Serializable
    {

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

}
