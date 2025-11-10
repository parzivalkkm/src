// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceSinkFactory.java

package soot.jimple.infoflow.methodSummary.data.factory;

import soot.ArrayType;
import soot.Type;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;

public class SourceSinkFactory
{

    public SourceSinkFactory(int summaryAPLength)
    {
        this.summaryAPLength = summaryAPLength;
    }

    private AccessPathFragment cutAPLength(AccessPathFragment accessPath)
    {
        if(accessPath == null || accessPath.isEmpty())
            return null;
        else
            return accessPath.prefix(summaryAPLength);
    }

    public FlowSource createParameterSource(int parameterIdx, String baseType)
    {
        return new FlowSource(SourceSinkType.Parameter, parameterIdx, baseType);
    }

    public FlowSource createThisSource(String baseType)
    {
        return new FlowSource(SourceSinkType.Field, baseType);
    }

    public FlowSource createSource(SourceSinkType type, int parameterIdx, AccessPath accessPath, GapDefinition gap)
    {
        return new FlowSource(type, parameterIdx, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), gap);
    }

    public FlowSink createParameterSink(int paraIdx, AccessPath accessPath)
    {
        return createParameterSink(paraIdx, accessPath, null);
    }

    public FlowSink createParameterSink(int paraIdx, AccessPath accessPath, GapDefinition gap)
    {
        if(accessPath.isLocal())
            if(gap == null && !accessPath.getTaintSubFields() && !(accessPath.getBaseType() instanceof ArrayType))
                throw new RuntimeException("Parameter locals cannot directly be sinks");
            else
                return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), accessPath.getTaintSubFields(), gap);
        if(accessPath.getFieldCount() < summaryAPLength)
            return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), new AccessPathFragment(accessPath), accessPath.getTaintSubFields(), gap, false);
        else
            return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), true, gap, false);
    }

    public FlowSink createGapBaseObjectSink(GapDefinition gap, Type baseType)
    {
        return new FlowSink(SourceSinkType.GapBaseObject, -1, baseType.toString(), false, gap);
    }

    public FlowSink createReturnSink(AccessPath accessPath)
    {
        return createReturnSink(accessPath, null);
    }

    public FlowSink createReturnSink(AccessPath accessPath, GapDefinition gap)
    {
        if(accessPath.isLocal())
            return new FlowSink(SourceSinkType.Return, -1, accessPath.getBaseType().toString(), accessPath.getTaintSubFields(), gap);
        if(accessPath.getFieldCount() < summaryAPLength)
            return new FlowSink(SourceSinkType.Return, -1, accessPath.getBaseType().toString(), new AccessPathFragment(accessPath), accessPath.getTaintSubFields(), gap, false);
        else
            return new FlowSink(SourceSinkType.Return, -1, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), true, gap, false);
    }

    public FlowSink createFieldSink(AccessPath accessPath)
    {
        return createFieldSink(accessPath, null);
    }

    public FlowSink createFieldSink(AccessPath accessPath, GapDefinition gap)
    {
        if(accessPath.isLocal())
            return new FlowSink(SourceSinkType.Field, -1, accessPath.getBaseType().toString(), accessPath.getTaintSubFields(), gap);
        if(accessPath.getFieldCount() < summaryAPLength)
            return new FlowSink(SourceSinkType.Field, -1, accessPath.getBaseType().toString(), new AccessPathFragment(accessPath), accessPath.getTaintSubFields(), gap, false);
        else
            return new FlowSink(SourceSinkType.Field, -1, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), true, gap, false);
    }

    public FlowSink createParameterSinkAtGap(int paraIdx, AccessPath accessPath, String gapSignature)
    {
        if(accessPath.isLocal())
            if(!(accessPath.getBaseType() instanceof ArrayType))
                throw new RuntimeException("Parameter locals cannot directly be sinks");
            else
                return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), accessPath.getTaintSubFields());
        if(accessPath.getFieldCount() < summaryAPLength)
            return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), new AccessPathFragment(accessPath), accessPath.getTaintSubFields());
        else
            return new FlowSink(SourceSinkType.Parameter, paraIdx, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), true);
    }

    public FlowSink createCustomSink(int paraIdx, AccessPath accessPath, GapDefinition gap, Object userData)
    {
        if(accessPath.isLocal())
            if(gap == null && !accessPath.getTaintSubFields() && !(accessPath.getBaseType() instanceof ArrayType))
                throw new RuntimeException("Parameter locals cannot directly be sinks");
            else
                return new FlowSink(SourceSinkType.Custom, paraIdx, accessPath.getBaseType().toString(), accessPath.getTaintSubFields(), gap, userData);
        if(accessPath.getFieldCount() < summaryAPLength)
            return new FlowSink(SourceSinkType.Custom, paraIdx, accessPath.getBaseType().toString(), new AccessPathFragment(accessPath), accessPath.getTaintSubFields(), gap, userData, false);
        else
            return new FlowSink(SourceSinkType.Custom, paraIdx, accessPath.getBaseType().toString(), cutAPLength(new AccessPathFragment(accessPath)), true, gap, userData, false);
    }

    private final int summaryAPLength;
}
