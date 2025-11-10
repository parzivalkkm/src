// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityStmtNode.java

package soot.jimple.toolkits.annotation.purity;

import java.util.HashMap;
import java.util.Map;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode

public class PurityStmtNode
    implements PurityNode
{

    PurityStmtNode(Stmt id, boolean inside)
    {
        this.id = id;
        this.inside = inside;
        if(!nMap.containsKey(id))
        {
            nMap.put(id, Integer.valueOf(n));
            n++;
        }
    }

    public String toString()
    {
        return inside ? (new StringBuilder()).append("I_").append(nMap.get(id)).toString() : (new StringBuilder()).append("L_").append(nMap.get(id)).toString();
    }

    public int hashCode()
    {
        return id.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof PurityStmtNode)
        {
            PurityStmtNode oo = (PurityStmtNode)o;
            return id.equals(oo.id) && inside == oo.inside;
        } else
        {
            return false;
        }
    }

    public boolean isInside()
    {
        return inside;
    }

    public boolean isLoad()
    {
        return !inside;
    }

    public boolean isParam()
    {
        return false;
    }

    private static final Map nMap = new HashMap();
    private static int n = 0;
    private final Stmt id;
    private final boolean inside;

}
