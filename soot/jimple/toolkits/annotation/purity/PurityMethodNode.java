// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityMethodNode.java

package soot.jimple.toolkits.annotation.purity;

import java.util.HashMap;
import java.util.Map;
import soot.SootMethod;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode

public class PurityMethodNode
    implements PurityNode
{

    PurityMethodNode(SootMethod id)
    {
        this.id = id;
        if(!nMap.containsKey(id))
        {
            nMap.put(id, Integer.valueOf(n));
            n++;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("M_").append(nMap.get(id)).toString();
    }

    public int hashCode()
    {
        return id.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof PurityMethodNode)
        {
            PurityMethodNode oo = (PurityMethodNode)o;
            return id.equals(oo.id);
        } else
        {
            return false;
        }
    }

    public boolean isInside()
    {
        return true;
    }

    public boolean isLoad()
    {
        return false;
    }

    public boolean isParam()
    {
        return false;
    }

    private static final Map nMap = new HashMap();
    private static int n = 0;
    private SootMethod id;

}
