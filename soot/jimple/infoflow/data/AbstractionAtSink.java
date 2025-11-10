// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractionAtSink.java

package soot.jimple.infoflow.data;

import soot.jimple.Stmt;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.data:
//            Abstraction

public class AbstractionAtSink
{

    public AbstractionAtSink(ISourceSinkDefinition sinkDefinition, Abstraction abstraction, Stmt sinkStmt)
    {
        this.sinkDefinition = sinkDefinition;
        this.abstraction = abstraction;
        this.sinkStmt = sinkStmt;
    }

    public ISourceSinkDefinition getSinkDefinition()
    {
        return sinkDefinition;
    }

    public Abstraction getAbstraction()
    {
        return abstraction;
    }

    public Stmt getSinkStmt()
    {
        return sinkStmt;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (abstraction != null ? abstraction.hashCode() : 0);
        result = 31 * result + (sinkDefinition != null ? sinkDefinition.hashCode() : 0);
        result = 31 * result + (sinkStmt != null ? sinkStmt.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AbstractionAtSink other = (AbstractionAtSink)obj;
        if(abstraction == null)
        {
            if(other.abstraction != null)
                return false;
        } else
        if(!abstraction.equals(other.abstraction))
            return false;
        if(sinkDefinition == null)
        {
            if(other.sinkDefinition != null)
                return false;
        } else
        if(!sinkDefinition.equals(other.sinkDefinition))
            return false;
        if(sinkStmt == null)
        {
            if(other.sinkStmt != null)
                return false;
        } else
        if(!sinkStmt.equals(other.sinkStmt))
            return false;
        return true;
    }

    public String toString()
    {
        return (new StringBuilder()).append(abstraction).append(" at ").append(sinkStmt).toString();
    }

    private final ISourceSinkDefinition sinkDefinition;
    private final Abstraction abstraction;
    private final Stmt sinkStmt;
}
