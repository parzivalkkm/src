// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SinkInfo.java

package soot.jimple.infoflow.sourcesSinks.manager;

import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            AbstractSourceSinkInfo

public class SinkInfo extends AbstractSourceSinkInfo
{

    public SinkInfo(ISourceSinkDefinition definition, Object userData)
    {
        super(definition, userData);
    }

    public SinkInfo(ISourceSinkDefinition definition)
    {
        super(definition);
    }

    public volatile ISourceSinkDefinition getDefinition()
    {
        return super.getDefinition();
    }

    public volatile Object getUserData()
    {
        return super.getUserData();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }
}
