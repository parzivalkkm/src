// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZeroCallEdgeResolver.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFactAtStatement;

// Referenced classes of package heros.fieldsens:
//            CallEdgeResolver, AccessPath, ZeroHandler, InterestCallback, 
//            FlowFunction, PerAccessPathMethodAnalyzer, Debugger, Resolver, 
//            ResolverTemplate

public class ZeroCallEdgeResolver extends CallEdgeResolver
{

    public ZeroCallEdgeResolver(PerAccessPathMethodAnalyzer analyzer, ZeroHandler zeroHandler, Debugger debugger)
    {
        super(analyzer, debugger);
        this.zeroHandler = zeroHandler;
    }

    ZeroCallEdgeResolver copyWithAnalyzer(PerAccessPathMethodAnalyzer analyzer)
    {
        return new ZeroCallEdgeResolver(analyzer, zeroHandler, debugger);
    }

    public void resolve(FlowFunction.Constraint constraint, InterestCallback callback)
    {
        if(zeroHandler.shouldGenerateAccessPath(constraint.applyToAccessPath(new AccessPath())))
            callback.interest(analyzer, this);
    }

    public void interest(Resolver resolver1)
    {
    }

    protected ZeroCallEdgeResolver getOrCreateNestedResolver(AccessPath newAccPath)
    {
        return this;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[0-Resolver").append(super.toString()).append("]").toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (zeroHandler != null ? zeroHandler.hashCode() : 0);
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
        ZeroCallEdgeResolver other = (ZeroCallEdgeResolver)obj;
        if(zeroHandler == null)
        {
            if(other.zeroHandler != null)
                return false;
        } else
        if(!zeroHandler.equals(other.zeroHandler))
            return false;
        return true;
    }

    public volatile boolean hasIncomingEdges()
    {
        return super.hasIncomingEdges();
    }

    public volatile void applySummaries(WrappedFactAtStatement wrappedfactatstatement)
    {
        super.applySummaries(wrappedfactatstatement);
    }

    protected volatile ResolverTemplate getOrCreateNestedResolver(AccessPath accesspath)
    {
        return getOrCreateNestedResolver(accesspath);
    }

    private ZeroHandler zeroHandler;
}
