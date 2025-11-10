// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessLogger.scala

package scala.sys.process;

import scala.Function0;
import scala.Function1;

// Referenced classes of package scala.sys.process:
//            ProcessLogger$

public interface ProcessLogger
{

    public abstract void out(Function0 function0);

    public abstract void err(Function0 function0);

    public abstract Object buffer(Function0 function0);

    // Unreferenced inner class scala/sys/process/ProcessLogger$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ProcessLogger
    {

        public void out(Function0 s)
        {
            fout$1.apply(s.apply());
        }

        public void err(Function0 s)
        {
            ferr$1.apply(s.apply());
        }

        public Object buffer(Function0 f)
        {
            return f.apply();
        }

        private final Function1 fout$1;
        private final Function1 ferr$1;

            public 
            {
                this.fout$1 = fout$1;
                this.ferr$1 = ferr$1;
                super();
            }
    }

}
