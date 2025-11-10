// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepCounter.java

package org.graphstream.util;

import java.io.IOException;
import org.graphstream.stream.SinkAdapter;
import org.graphstream.stream.file.FileSource;
import org.graphstream.stream.file.FileSourceFactory;

public class StepCounter extends SinkAdapter
{

    public static int countStepInFile(String path)
        throws IOException
    {
        StepCounter counter = new StepCounter();
        FileSource source = FileSourceFactory.sourceFor(path);
        source.addElementSink(counter);
        source.readAll(path);
        return counter.getStepCount();
    }

    public StepCounter()
    {
        reset();
    }

    public void reset()
    {
        step = 0;
    }

    public int getStepCount()
    {
        return step;
    }

    public void stepBegins(String sourceId, long timeId, double time)
    {
        step++;
    }

    protected int step;
}
