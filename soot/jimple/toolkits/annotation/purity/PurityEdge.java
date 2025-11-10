// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityEdge.java

package soot.jimple.toolkits.annotation.purity;


// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode

public class PurityEdge
{

    PurityEdge(PurityNode source, String field, PurityNode target, boolean inside)
    {
        this.source = source;
        this.field = field;
        this.target = target;
        this.inside = inside;
    }

    public String getField()
    {
        return field;
    }

    public PurityNode getTarget()
    {
        return target;
    }

    public PurityNode getSource()
    {
        return source;
    }

    public boolean isInside()
    {
        return inside;
    }

    public int hashCode()
    {
        return field.hashCode() + target.hashCode() + source.hashCode() + (inside ? 69 : 0);
    }

    public boolean equals(Object o)
    {
        if(!(o instanceof PurityEdge))
        {
            return false;
        } else
        {
            PurityEdge e = (PurityEdge)o;
            return source.equals(e.source) && field.equals(e.field) && target.equals(e.target) && inside == e.inside;
        }
    }

    public String toString()
    {
        if(inside)
            return (new StringBuilder()).append(source.toString()).append(" = ").append(field).append(" => ").append(target.toString()).toString();
        else
            return (new StringBuilder()).append(source.toString()).append(" - ").append(field).append(" -> ").append(target.toString()).toString();
    }

    private final String field;
    private final PurityNode source;
    private final PurityNode target;
    private final boolean inside;
}
