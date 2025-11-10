// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoFlushingObjectWriter.java

package ch.qos.logback.core.net;

import java.io.IOException;
import java.io.ObjectOutputStream;

// Referenced classes of package ch.qos.logback.core.net:
//            ObjectWriter

public class AutoFlushingObjectWriter
    implements ObjectWriter
{

    public AutoFlushingObjectWriter(ObjectOutputStream objectOutputStream, int resetFrequency)
    {
        writeCounter = 0;
        this.objectOutputStream = objectOutputStream;
        this.resetFrequency = resetFrequency;
    }

    public void write(Object object)
        throws IOException
    {
        objectOutputStream.writeObject(object);
        objectOutputStream.flush();
        preventMemoryLeak();
    }

    private void preventMemoryLeak()
        throws IOException
    {
        if(++writeCounter >= resetFrequency)
        {
            objectOutputStream.reset();
            writeCounter = 0;
        }
    }

    private final ObjectOutputStream objectOutputStream;
    private final int resetFrequency;
    private int writeCounter;
}
