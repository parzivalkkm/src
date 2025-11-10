// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectWriterFactory.java

package ch.qos.logback.core.net;

import ch.qos.logback.core.CoreConstants;
import java.io.*;

// Referenced classes of package ch.qos.logback.core.net:
//            AutoFlushingObjectWriter

public class ObjectWriterFactory
{

    public ObjectWriterFactory()
    {
    }

    public AutoFlushingObjectWriter newAutoFlushingObjectWriter(OutputStream outputStream)
        throws IOException
    {
        return new AutoFlushingObjectWriter(new ObjectOutputStream(outputStream), 70);
    }
}
