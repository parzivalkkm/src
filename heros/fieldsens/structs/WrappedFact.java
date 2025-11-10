// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedFact.java

package heros.fieldsens.structs;

import heros.fieldsens.*;

public class WrappedFact
{

    public WrappedFact(Object fact, AccessPath accessPath, Resolver resolver)
    {
        if(!$assertionsDisabled && fact == null)
            throw new AssertionError();
        if(!$assertionsDisabled && accessPath == null)
            throw new AssertionError();
        if(!$assertionsDisabled && resolver == null)
        {
            throw new AssertionError();
        } else
        {
            this.fact = fact;
            this.accessPath = accessPath;
            this.resolver = resolver;
            return;
        }
    }

    public Object getFact()
    {
        return fact;
    }

    public WrappedFact applyDelta(heros.fieldsens.AccessPath.Delta delta)
    {
        return new WrappedFact(fact, delta.applyTo(accessPath), resolver);
    }

    public AccessPath getAccessPath()
    {
        return accessPath;
    }

    public WrappedFact applyConstraint(heros.fieldsens.FlowFunction.Constraint constraint, Object zeroValue)
    {
        if(fact.equals(zeroValue))
            return this;
        else
            return new WrappedFact(fact, constraint.applyToAccessPath(accessPath), resolver);
    }

    public String toString()
    {
        String result = (new StringBuilder()).append(fact.toString()).append(accessPath).toString();
        if(resolver != null)
            result = (new StringBuilder()).append(result).append(resolver.toString()).toString();
        return result;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (accessPath != null ? accessPath.hashCode() : 0);
        result = 31 * result + (fact != null ? fact.hashCode() : 0);
        result = 31 * result + (resolver != null ? resolver.hashCode() : 0);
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
        WrappedFact other = (WrappedFact)obj;
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.equals(other.accessPath))
            return false;
        if(fact == null)
        {
            if(other.fact != null)
                return false;
        } else
        if(!fact.equals(other.fact))
            return false;
        if(resolver == null)
        {
            if(other.resolver != null)
                return false;
        } else
        if(!resolver.equals(other.resolver))
            return false;
        return true;
    }

    public Resolver getResolver()
    {
        return resolver;
    }

    private final Object fact;
    private final AccessPath accessPath;
    private final Resolver resolver;
    static final boolean $assertionsDisabled = !heros/fieldsens/structs/WrappedFact.desiredAssertionStatus();

}
