// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessLogger.scala

package scala.sys.process;

import java.io.*;
import scala.Function0;

// Referenced classes of package scala.sys.process:
//            ProcessLogger

public class FileProcessLogger
    implements ProcessLogger, Closeable, Flushable
{

    private PrintWriter writer()
    {
        return writer;
    }

    public void out(Function0 s)
    {
        writer().println((String)s.apply());
    }

    public void err(Function0 s)
    {
        writer().println((String)s.apply());
    }

    public Object buffer(Function0 f)
    {
        return f.apply();
    }

    public void close()
    {
        writer().close();
    }

    public void flush()
    {
        writer().flush();
    }

    public FileProcessLogger(File file)
    {
        writer = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true))));
    }

    private final PrintWriter writer;
}
