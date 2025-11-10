// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CloseShieldWriter.java

package org.apache.commons.io.output;

import java.io.Writer;

// Referenced classes of package org.apache.commons.io.output:
//            ProxyWriter, ClosedWriter

public class CloseShieldWriter extends ProxyWriter
{

    public CloseShieldWriter(Writer out)
    {
        super(out);
    }

    public void close()
    {
        out = ClosedWriter.CLOSED_WRITER;
    }
}
