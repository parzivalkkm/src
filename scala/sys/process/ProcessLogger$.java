// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessLogger.scala

package scala.sys.process;

import java.io.File;
import scala.Function0;
import scala.Function1;

// Referenced classes of package scala.sys.process:
//            FileProcessLogger, ProcessLogger

public final class ProcessLogger$
{

    public FileProcessLogger apply(File file)
    {
        return new FileProcessLogger(file);
    }

    public ProcessLogger apply(Function1 fn)
    {
        return new ProcessLogger(fn, fn) {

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
;
    }

    public ProcessLogger apply(Function1 fout, Function1 ferr)
    {
        return new anon._cls1(fout, ferr);
    }

    private ProcessLogger$()
    {
    }

    public static final ProcessLogger$ MODULE$ = this;

    static 
    {
        new ProcessLogger$();
    }
}
