// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowSink.java

package soot.jimple.infoflow.methodSummary.data.sourceSink;

import java.util.Map;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;
import soot.jimple.infoflow.methodSummary.xml.XMLConstants;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.sourceSink:
//            AbstractFlowSinkSource, InvalidFlowSpecificationException

public class FlowSink extends AbstractFlowSinkSource
    implements Cloneable
{

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields)
    {
        super(type, paramterIdx, baseType, accessPath, false);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields, GapDefinition gap)
    {
        super(type, paramterIdx, baseType, accessPath, gap, false);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields, GapDefinition gap, boolean matchStrict)
    {
        super(type, paramterIdx, baseType, accessPath, gap, matchStrict);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields, GapDefinition gap, Object userData, 
            boolean matchStrict)
    {
        super(type, paramterIdx, baseType, accessPath, gap, userData, matchStrict);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, boolean taintSubFields)
    {
        super(type, paramterIdx, baseType, null, null, false);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, boolean taintSubFields, GapDefinition gap)
    {
        super(type, paramterIdx, baseType, null, gap, null, false);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, int paramterIdx, String baseType, boolean taintSubFields, GapDefinition gap, Object userData)
    {
        super(type, paramterIdx, baseType, null, gap, userData, false);
        this.taintSubFields = taintSubFields;
    }

    public FlowSink(SourceSinkType type, String baseType, AccessPathFragment accessPath, boolean taintSubFields2, boolean matchStrict)
    {
        super(type, -1, baseType, accessPath, matchStrict);
        taintSubFields = taintSubFields2 || accessPath != null && accessPath.length() > this.accessPath.length();
    }

    public FlowSink(SourceSinkType type, String baseType, AccessPathFragment accessPath, boolean taintSubFields2, GapDefinition gap, boolean matchStrict)
    {
        super(type, -1, baseType, accessPath, gap, matchStrict);
        taintSubFields = taintSubFields2 || accessPath != null && accessPath.length() > this.accessPath.length();
    }

    public boolean taintSubFields()
    {
        return taintSubFields;
    }

    public boolean isCoarserThan(AbstractFlowSinkSource other)
    {
        return super.isCoarserThan(other) && (other instanceof FlowSink) && taintSubFields;
    }

    public Map xmlAttributes()
    {
        Map res = super.xmlAttributes();
        res.put("taintSubFields", (new StringBuilder()).append(taintSubFields()).append("").toString());
        return res;
    }

    public String toString()
    {
        if(isGapBaseObject() && getGap() != null)
            return (new StringBuilder()).append("Gap base for ").append(getGap().getSignature()).toString();
        String gapString = getGap() != null ? (new StringBuilder()).append("Gap ").append(getGap().getSignature()).append(" ").toString() : "";
        if(isParameter())
            return (new StringBuilder()).append(gapString).append("Parameter ").append(getParameterIndex()).append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").append(" ").append(taintSubFields()).toString();
        if(isField())
            return (new StringBuilder()).append(gapString).append("Field").append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").append(" ").append(taintSubFields()).toString();
        if(isReturn())
            return (new StringBuilder()).append(gapString).append("Return").append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").append(" ").append(taintSubFields()).toString();
        if(isCustom())
            return (new StringBuilder()).append("CUSTOM ").append(gapString).append("Parameter ").append(getParameterIndex()).append(accessPath != null ? (new StringBuilder()).append(" ").append(AccessPathFragment.toString(accessPath)).toString() : "").toString();
        else
            return "invalid sink";
    }

    public int hashCode()
    {
        return super.hashCode() + 31 * (taintSubFields ? 1 : 0);
    }

    public boolean equals(Object obj)
    {
        if(!super.equals(obj))
            return false;
        else
            return taintSubFields == ((FlowSink)obj).taintSubFields;
    }

    public void validate(String methodName)
    {
        if(getType() == SourceSinkType.GapBaseObject && getGap() == null)
            throw new InvalidFlowSpecificationException((new StringBuilder()).append("Gap base flows must always be linked with gaps. Offending method: ").append(methodName).toString(), this);
        if(getType() == SourceSinkType.Parameter && getGap() == null)
            throw new InvalidFlowSpecificationException("Parameters may only be sinks when referencing gaps", this);
        else
            return;
    }

    public FlowSink replaceGaps(Map replacementMap)
    {
        if(gap == null)
            return this;
        GapDefinition newGap = (GapDefinition)replacementMap.get(Integer.valueOf(gap.getID()));
        if(newGap == null)
            return this;
        else
            return new FlowSink(type, parameterIdx, baseType, accessPath, taintSubFields, newGap, matchStrict);
    }

    protected Object clone()
        throws CloneNotSupportedException
    {
        return new FlowSink(type, parameterIdx, baseType, accessPath, taintSubFields, gap, userData, matchStrict);
    }

    public volatile AbstractFlowSinkSource replaceGaps(Map map)
    {
        return replaceGaps(map);
    }

    protected final boolean taintSubFields;
}
