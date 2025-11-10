// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CyclicBufferTracker.java

package ch.qos.logback.core.spi;

import ch.qos.logback.core.helpers.CyclicBuffer;
import java.util.*;

// Referenced classes of package ch.qos.logback.core.spi:
//            AbstractComponentTracker

public class CyclicBufferTracker extends AbstractComponentTracker
{

    public CyclicBufferTracker()
    {
        bufferSize = 256;
        setMaxComponents(64);
    }

    public int getBufferSize()
    {
        return bufferSize;
    }

    public void setBufferSize(int bufferSize)
    {
        this.bufferSize = bufferSize;
    }

    protected void processPriorToRemoval(CyclicBuffer component)
    {
        component.clear();
    }

    protected CyclicBuffer buildComponent(String key)
    {
        return new CyclicBuffer(bufferSize);
    }

    protected boolean isComponentStale(CyclicBuffer eCyclicBuffer)
    {
        return false;
    }

    List liveKeysAsOrderedList()
    {
        return new ArrayList(liveMap.keySet());
    }

    List lingererKeysAsOrderedList()
    {
        return new ArrayList(lingerersMap.keySet());
    }

    protected volatile boolean isComponentStale(Object obj)
    {
        return isComponentStale((CyclicBuffer)obj);
    }

    protected volatile Object buildComponent(String s)
    {
        return buildComponent(s);
    }

    protected volatile void processPriorToRemoval(Object obj)
    {
        processPriorToRemoval((CyclicBuffer)obj);
    }

    static final int DEFAULT_NUMBER_OF_BUFFERS = 64;
    static final int DEFAULT_BUFFER_SIZE = 256;
    int bufferSize;
}
