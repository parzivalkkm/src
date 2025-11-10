// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedDirectedEdge.java

package soot.jimple.toolkits.annotation.arraycheck;


class WeightedDirectedEdge
{

    public WeightedDirectedEdge(Object from, Object to, int weight)
    {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public int hashCode()
    {
        return from.hashCode() + to.hashCode() + weight;
    }

    public boolean equals(Object other)
    {
        if(other instanceof WeightedDirectedEdge)
        {
            WeightedDirectedEdge another = (WeightedDirectedEdge)other;
            return from == another.from && to == another.to && weight == another.weight;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(from).append("->").append(to).append("=").append(weight).toString();
    }

    Object from;
    Object to;
    int weight;
}
