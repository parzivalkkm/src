// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedFactAtStatement.java

package heros.fieldsens.structs;

import heros.fieldsens.AccessPath;
import heros.fieldsens.Resolver;

// Referenced classes of package heros.fieldsens.structs:
//            FactAtStatement, WrappedFact

public class WrappedFactAtStatement
{

    public WrappedFactAtStatement(Object stmt, WrappedFact fact)
    {
        this.stmt = stmt;
        this.fact = fact;
    }

    public WrappedFact getWrappedFact()
    {
        return fact;
    }

    public Object getFact()
    {
        return fact.getFact();
    }

    public AccessPath getAccessPath()
    {
        return fact.getAccessPath();
    }

    public Resolver getResolver()
    {
        return fact.getResolver();
    }

    public Object getStatement()
    {
        return stmt;
    }

    public FactAtStatement getAsFactAtStatement()
    {
        return new FactAtStatement(fact.getFact(), stmt);
    }

    public boolean canDeltaBeApplied(heros.fieldsens.AccessPath.Delta delta)
    {
        return delta.canBeAppliedTo(fact.getAccessPath());
    }

    public String toString()
    {
        return (new StringBuilder()).append(fact).append(" @ ").append(stmt).toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (fact != null ? fact.hashCode() : 0);
        result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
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
        WrappedFactAtStatement other = (WrappedFactAtStatement)obj;
        if(fact == null)
        {
            if(other.fact != null)
                return false;
        } else
        if(!fact.equals(other.fact))
            return false;
        if(stmt == null)
        {
            if(other.stmt != null)
                return false;
        } else
        if(!stmt.equals(other.stmt))
            return false;
        return true;
    }

    private WrappedFact fact;
    private Object stmt;
}
