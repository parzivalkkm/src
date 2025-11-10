// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowClear.java

package soot.jimple.infoflow.methodSummary.data.sourceSink;

import java.util.Map;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.sourceSink:
//            AbstractFlowSinkSource

public class FlowClear extends AbstractFlowSinkSource
    implements Cloneable
{

    public FlowClear(SourceSinkType type, String baseType)
    {
        super(type, -1, baseType, null, null, false);
    }

    public FlowClear(SourceSinkType type, String baseType, GapDefinition gap)
    {
        super(type, -1, baseType, null, null, gap, false);
    }

    public FlowClear(SourceSinkType type, String baseType, AccessPathFragment accessPath)
    {
        super(type, -1, baseType, accessPath, false);
    }

    public FlowClear(SourceSinkType type, String baseType, AccessPathFragment accessPath, GapDefinition gap)
    {
        super(type, -1, baseType, accessPath, gap, false);
    }

    public FlowClear(SourceSinkType type, int parameterIdx, String baseType)
    {
        super(type, parameterIdx, baseType, null, null, false);
    }

    public FlowClear(SourceSinkType type, int parameterIdx, String baseType, GapDefinition gap)
    {
        super(type, parameterIdx, baseType, null, null, gap, false);
    }

    public FlowClear(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath)
    {
        super(type, parameterIdx, baseType, accessPath, false);
    }

    public FlowClear(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap)
    {
        super(type, parameterIdx, baseType, accessPath, gap, false);
    }

    public FlowClear(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap, Object userData)
    {
        super(type, parameterIdx, baseType, accessPath, gap, userData, false);
    }

    public FlowClear replaceGaps(Map replacementMap)
    {
        if(gap == null)
            return this;
        GapDefinition newGap = (GapDefinition)replacementMap.get(Integer.valueOf(gap.getID()));
        if(newGap == null)
            return this;
        else
            return new FlowClear(type, parameterIdx, baseType, accessPath, newGap);
    }

    protected Object clone()
        throws CloneNotSupportedException
    {
        return new FlowClear(type, parameterIdx, baseType, accessPath, gap, userData);
    }

    public volatile AbstractFlowSinkSource replaceGaps(Map map)
    {
        return replaceGaps(map);
    }
}
