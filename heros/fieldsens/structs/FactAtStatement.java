// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FactAtStatement.java

package heros.fieldsens.structs;


public class FactAtStatement
{

    public FactAtStatement(Object fact, Object stmt)
    {
        this.fact = fact;
        this.stmt = stmt;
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
        FactAtStatement other = (FactAtStatement)obj;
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

    public final Object fact;
    public final Object stmt;
}
