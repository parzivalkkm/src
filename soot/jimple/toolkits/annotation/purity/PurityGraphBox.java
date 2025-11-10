// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityGraphBox.java

package soot.jimple.toolkits.annotation.purity;


// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityGraph

public class PurityGraphBox
{

    PurityGraphBox()
    {
        g = new PurityGraph();
    }

    public int hashCode()
    {
        return g.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof PurityGraphBox)
        {
            PurityGraphBox oo = (PurityGraphBox)o;
            return g.equals(oo.g);
        } else
        {
            return false;
        }
    }

    public PurityGraph g;
}
