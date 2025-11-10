// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GapDefinition.java

package soot.jimple.infoflow.methodSummary.data.summary;


public class GapDefinition
{

    public GapDefinition(int id, String signature)
    {
        this.id = id;
        this.signature = signature;
    }

    public GapDefinition(int id)
    {
        this.id = id;
    }

    public int getID()
    {
        return id;
    }

    public String getSignature()
    {
        return signature;
    }

    public void setSignature(String signature)
    {
        this.signature = signature;
    }

    public GapDefinition clone()
    {
        return new GapDefinition(id, signature);
    }

    public GapDefinition renumber(int newID)
    {
        return new GapDefinition(newID, signature);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + id;
        result = 31 * result + (signature != null ? signature.hashCode() : 0);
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
        GapDefinition other = (GapDefinition)obj;
        if(id != other.id)
            return false;
        if(signature == null)
        {
            if(other.signature != null)
                return false;
        } else
        if(!signature.equals(other.signature))
            return false;
        return true;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Gap ").append(id).append(" in ").append(signature).toString();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private final int id;
    private String signature;
}
