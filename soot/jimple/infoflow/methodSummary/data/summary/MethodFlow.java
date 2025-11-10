// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodFlow.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Map;
import soot.*;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            AbstractMethodSummary, SourceSinkType, GapDefinition

public class MethodFlow extends AbstractMethodSummary
{

    public MethodFlow(String methodSig, FlowSource from, FlowSink to, boolean isAlias, Boolean typeChecking, Boolean ignoreTypes, Boolean cutSubFields)
    {
        super(methodSig);
        this.from = from;
        this.to = to;
        this.isAlias = isAlias;
        this.typeChecking = typeChecking;
        this.ignoreTypes = ignoreTypes;
        this.cutSubFields = cutSubFields;
    }

    public FlowSource source()
    {
        return from;
    }

    public FlowSink sink()
    {
        return to;
    }

    public boolean isCoarserThan(MethodFlow flow)
    {
        if(flow.equals(this))
            return true;
        else
            return from.isCoarserThan(flow.source()) && to.isCoarserThan(flow.sink());
    }

    public MethodFlow reverse()
    {
        boolean taintSubFields = to.taintSubFields();
        SourceSinkType fromType = to.getType();
        SourceSinkType toType = from.getType();
        if(from.getType() == SourceSinkType.Field && !from.hasAccessPath() && from.hasGap())
        {
            toType = SourceSinkType.GapBaseObject;
            taintSubFields = false;
        }
        if(to.isGapBaseObject())
        {
            fromType = SourceSinkType.Field;
            taintSubFields = true;
        }
        FlowSource reverseSource = new FlowSource(fromType, to.getParameterIndex(), to.getBaseType(), to.getAccessPath(), to.getGap(), to.isMatchStrict());
        FlowSink reverseSink = new FlowSink(toType, from.getParameterIndex(), from.getBaseType(), from.getAccessPath(), taintSubFields, from.getGap(), from.isMatchStrict());
        return new MethodFlow(methodSig, reverseSource, reverseSink, isAlias, typeChecking, ignoreTypes, cutSubFields);
    }

    public boolean isAlias()
    {
        return isAlias;
    }

    public Boolean getTypeChecking()
    {
        return typeChecking;
    }

    public Boolean getCutSubFields()
    {
        return cutSubFields;
    }

    public boolean isCustom()
    {
        return from.isCustom() || to.isCustom();
    }

    public MethodFlow replaceGaps(Map replacementMap)
    {
        if(replacementMap == null)
            return this;
        else
            return new MethodFlow(methodSig, from.replaceGaps(replacementMap), to.replaceGaps(replacementMap), isAlias, typeChecking, ignoreTypes, cutSubFields);
    }

    public void validate()
    {
        source().validate(methodSig);
        sink().validate(methodSig);
        if(sink().getType() == SourceSinkType.GapBaseObject && sink().getGap() != null)
        {
            String sinkType = SootMethodRepresentationParser.v().parseSootMethodString(sink().getGap().getSignature()).getClassName();
            soot.Type t1 = RefType.v(sink().getBaseType());
            soot.Type t2 = RefType.v(sinkType);
            if(!Scene.v().getFastHierarchy().canStoreType(t1, t2) && !Scene.v().getFastHierarchy().canStoreType(t2, t1))
                throw new RuntimeException("Target type of gap base flow is invalid");
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        MethodFlow other = (MethodFlow)obj;
        if(cutSubFields == null)
        {
            if(other.cutSubFields != null)
                return false;
        } else
        if(!cutSubFields.equals(other.cutSubFields))
            return false;
        if(from == null)
        {
            if(other.from != null)
                return false;
        } else
        if(!from.equals(other.from))
            return false;
        if(isAlias != other.isAlias)
            return false;
        if(to == null)
        {
            if(other.to != null)
                return false;
        } else
        if(!to.equals(other.to))
            return false;
        if(typeChecking == null)
        {
            if(other.typeChecking != null)
                return false;
        } else
        if(!typeChecking.equals(other.typeChecking))
            return false;
        return true;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (cutSubFields != null ? cutSubFields.hashCode() : 0);
        result = 31 * result + (from != null ? from.hashCode() : 0);
        result = 31 * result + (isAlias ? 1231 : '\u04D5');
        result = 31 * result + (to != null ? to.hashCode() : 0);
        result = 31 * result + (typeChecking != null ? typeChecking.hashCode() : 0);
        return result;
    }

    public String toString()
    {
        return (new StringBuilder()).append("{").append(methodSig).append(" Source: [").append(from.toString()).append("] Sink: [").append(to.toString()).append("]}").toString();
    }

    public boolean getIgnoreTypes()
    {
        if(ignoreTypes == null)
            return typeChecking != null && !typeChecking.booleanValue() && "java.lang.Object[]".equals(to.getLastFieldType());
        else
            return ignoreTypes.booleanValue();
    }

    public volatile AbstractMethodSummary replaceGaps(Map map)
    {
        return replaceGaps(map);
    }

    public volatile String methodSig()
    {
        return super.methodSig();
    }

    private final FlowSource from;
    private final FlowSink to;
    private final boolean isAlias;
    private final Boolean typeChecking;
    private final Boolean ignoreTypes;
    private final Boolean cutSubFields;
}
