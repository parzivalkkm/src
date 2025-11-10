// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Taint.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers:
//            AccessPathFragment

public class Taint extends FlowSink
    implements Cloneable
{

    public Taint(SourceSinkType type, int paramterIdx, String baseType, boolean taintSubFields)
    {
        super(type, paramterIdx, baseType, taintSubFields);
    }

    public Taint(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields)
    {
        super(type, paramterIdx, baseType, accessPath, taintSubFields);
    }

    public Taint(SourceSinkType type, int paramterIdx, String baseType, AccessPathFragment accessPath, boolean taintSubFields, GapDefinition gap)
    {
        super(type, paramterIdx, baseType, accessPath, taintSubFields, gap);
    }

    public Taint clone()
    {
        return new Taint(type, parameterIdx, baseType, accessPath, taintSubFields);
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }
}
