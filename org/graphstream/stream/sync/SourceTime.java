// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceTime.java

package org.graphstream.stream.sync;


// Referenced classes of package org.graphstream.stream.sync:
//            SinkTime

public class SourceTime
{

    public SourceTime()
    {
        this(0L);
    }

    public SourceTime(long currentTimeId)
    {
        this(null, currentTimeId, null);
    }

    public SourceTime(String sourceId)
    {
        this(sourceId, 0L, null);
    }

    public SourceTime(String sourceId, SinkTime sinkTime)
    {
        this(sourceId, 0L, sinkTime);
    }

    public SourceTime(String sourceId, long currentTimeId)
    {
        this(sourceId, currentTimeId, null);
    }

    public SourceTime(String sourceId, long currentTimeId, SinkTime sinkTime)
    {
        this.sourceId = sourceId;
        this.currentTimeId = currentTimeId;
        this.sinkTime = sinkTime;
    }

    public SinkTime getSinkTime()
    {
        return sinkTime;
    }

    public String getSourceId()
    {
        return sourceId;
    }

    public void setSourceId(String sourceId)
    {
        this.sourceId = sourceId;
    }

    public void setSinkTime(SinkTime st)
    {
        sinkTime = st;
    }

    public long newEvent()
    {
        currentTimeId++;
        if(sinkTime != null)
            sinkTime.setTimeFor(sourceId, currentTimeId);
        return currentTimeId;
    }

    protected String sourceId;
    protected long currentTimeId;
    protected SinkTime sinkTime;
}
