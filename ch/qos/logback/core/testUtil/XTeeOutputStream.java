// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XTeeOutputStream.java

package ch.qos.logback.core.testUtil;

import java.io.IOException;
import java.io.PrintStream;

// Referenced classes of package ch.qos.logback.core.testUtil:
//            TeeOutputStream

public class XTeeOutputStream extends TeeOutputStream
{

    public XTeeOutputStream(PrintStream targetPS)
    {
        super(targetPS);
        closed = false;
    }

    public void close()
        throws IOException
    {
        closed = true;
        super.close();
    }

    public boolean isClosed()
    {
        return closed;
    }

    boolean closed;
}
