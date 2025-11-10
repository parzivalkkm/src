// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodClear.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Map;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowClear;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            AbstractMethodSummary

public class MethodClear extends AbstractMethodSummary
{

    public MethodClear(String methodSig, FlowClear clearDefinition)
    {
        super(methodSig);
        this.clearDefinition = clearDefinition;
    }

    public FlowClear getClearDefinition()
    {
        return clearDefinition;
    }

    public MethodClear replaceGaps(Map replacementMap)
    {
        if(replacementMap == null)
            return this;
        else
            return new MethodClear(methodSig, clearDefinition.replaceGaps(replacementMap));
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (clearDefinition != null ? clearDefinition.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        MethodClear other = (MethodClear)obj;
        if(clearDefinition == null)
        {
            if(other.clearDefinition != null)
                return false;
        } else
        if(!clearDefinition.equals(other.clearDefinition))
            return false;
        return true;
    }

    public volatile AbstractMethodSummary replaceGaps(Map map)
    {
        return replaceGaps(map);
    }

    public volatile String methodSig()
    {
        return super.methodSig();
    }

    private final FlowClear clearDefinition;
}
