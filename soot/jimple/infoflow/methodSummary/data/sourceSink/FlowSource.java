// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowSource.java

package soot.jimple.infoflow.methodSummary.data.sourceSink;

import java.util.Map;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.sourceSink:
//            AbstractFlowSinkSource, InvalidFlowSpecificationException

public class FlowSource extends AbstractFlowSinkSource
    implements Cloneable
{

    public FlowSource(SourceSinkType type, String baseType)
    {
        super(type, -1, baseType, null, null, false);
    }

    public FlowSource(SourceSinkType type, String baseType, GapDefinition gap)
    {
        super(type, -1, baseType, null, gap, null, false);
    }

    public FlowSource(SourceSinkType type, String baseType, GapDefinition gap, boolean matchStrict)
    {
        super(type, -1, baseType, null, gap, null, matchStrict);
    }

    public FlowSource(SourceSinkType type, String baseType, AccessPathFragment accessPath)
    {
        super(type, -1, baseType, accessPath, false);
    }

    public FlowSource(SourceSinkType type, String baseType, AccessPathFragment accessPath, GapDefinition gap)
    {
        super(type, -1, baseType, accessPath, gap, false);
    }

    public FlowSource(SourceSinkType type, String baseType, AccessPathFragment accessPath, GapDefinition gap, boolean matchStrict)
    {
        super(type, -1, baseType, accessPath, gap, matchStrict);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType)
    {
        super(type, parameterIdx, baseType, null, null, false);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType, GapDefinition gap)
    {
        super(type, parameterIdx, baseType, null, gap, null, false);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath)
    {
        super(type, parameterIdx, baseType, accessPath, false);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap)
    {
        super(type, parameterIdx, baseType, accessPath, gap, false);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap, boolean matchStrict)
    {
        super(type, parameterIdx, baseType, accessPath, gap, matchStrict);
    }

    public FlowSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap, Object userData, boolean matchStrict)
    {
        super(type, parameterIdx, baseType, accessPath, gap, userData, matchStrict);
    }

    public String toString()
    {
        String gapString = getGap() != null ? (new StringBuilder()).append("Gap ").append(getGap().getSignature()).append(" ").toString() : "";
        if(isParameter())
            return (new StringBuilder()).append(gapString).append("Parameter ").append(getParameterIndex()).append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").toString();
        if(isField())
            return (new StringBuilder()).append(gapString).append("Field").append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").toString();
        if(isThis())
            return "THIS";
        if(isReturn() && gap != null)
            return (new StringBuilder()).append("Return value of gap ").append(gap.getSignature()).append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").toString();
        if(isCustom())
            return (new StringBuilder()).append("CUSTOM ").append(gapString).append("Parameter ").append(getParameterIndex()).append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").toString();
        else
            return "<unknown>";
    }

    public void validate(String methodName)
    {
        if(getType() == SourceSinkType.Return && getGap() == null)
            throw new InvalidFlowSpecificationException((new StringBuilder()).append("Return values cannot be sources. Offending method: ").append(methodName).toString(), this);
        else
            return;
    }

    public FlowSource replaceGaps(Map replacementMap)
    {
        if(gap == null)
            return this;
        GapDefinition newGap = (GapDefinition)replacementMap.get(Integer.valueOf(gap.getID()));
        if(newGap == null)
            return this;
        else
            return new FlowSource(type, parameterIdx, baseType, accessPath, newGap, matchStrict);
    }

    protected Object clone()
        throws CloneNotSupportedException
    {
        return new FlowSource(type, parameterIdx, baseType, accessPath, gap, userData, matchStrict);
    }

    public volatile AbstractFlowSinkSource replaceGaps(Map map)
    {
        return replaceGaps(map);
    }
}
