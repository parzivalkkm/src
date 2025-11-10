// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnEdge.java

package heros.fieldsens.structs;

import heros.fieldsens.AccessPath;
import heros.fieldsens.Resolver;

// Referenced classes of package heros.fieldsens.structs:
//            WrappedFact

public class ReturnEdge
{

    public ReturnEdge(WrappedFact fact, Resolver resolverAtCaller, heros.fieldsens.AccessPath.Delta callDelta)
    {
        this(fact.getFact(), fact.getAccessPath(), fact.getResolver(), resolverAtCaller, callDelta, heros.fieldsens.AccessPath.Delta.empty());
    }

    private ReturnEdge(Object incFact, AccessPath incAccessPath, Resolver incResolver, Resolver resolverAtCaller, heros.fieldsens.AccessPath.Delta callDelta, heros.fieldsens.AccessPath.Delta usedAccessPathOfIncResolver)
    {
        this.incFact = incFact;
        this.incAccessPath = incAccessPath;
        this.incResolver = incResolver;
        this.resolverAtCaller = resolverAtCaller;
        this.callDelta = callDelta;
        this.usedAccessPathOfIncResolver = usedAccessPathOfIncResolver;
    }

    public ReturnEdge copyWithIncomingResolver(Resolver incResolver, heros.fieldsens.AccessPath.Delta usedAccessPathOfIncResolver)
    {
        return new ReturnEdge(incFact, incAccessPath, incResolver, resolverAtCaller, callDelta, usedAccessPathOfIncResolver);
    }

    public ReturnEdge copyWithResolverAtCaller(Resolver resolverAtCaller, heros.fieldsens.AccessPath.Delta usedAccessPathOfIncResolver)
    {
        return new ReturnEdge(incFact, incAccessPath, null, resolverAtCaller, callDelta, usedAccessPathOfIncResolver);
    }

    public String toString()
    {
        return String.format("IncFact: %s%s, Delta: %s, IncResolver: <%s:%s>, ResolverAtCallSite: %s", new Object[] {
            incFact, incAccessPath, callDelta, usedAccessPathOfIncResolver, incResolver, resolverAtCaller
        });
    }

    public final Object incFact;
    public final Resolver resolverAtCaller;
    public final heros.fieldsens.AccessPath.Delta callDelta;
    public final AccessPath incAccessPath;
    public final Resolver incResolver;
    public final heros.fieldsens.AccessPath.Delta usedAccessPathOfIncResolver;
}
