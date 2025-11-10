// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalUses.java

package soot.toolkits.scalar;

import java.util.List;
import soot.*;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.scalar:
//            SimpleLocalUses, LocalDefsFactory, LocalDefs

public interface LocalUses
{
    public static final class Factory
    {

        public static LocalUses newLocalUses(Body body, LocalDefs localDefs)
        {
            return new SimpleLocalUses(body, localDefs);
        }

        public static LocalUses newLocalUses(UnitGraph graph, LocalDefs localDefs)
        {
            return newLocalUses(graph.getBody(), localDefs);
        }

        public static LocalUses newLocalUses(Body body)
        {
            return newLocalUses(body, G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(body));
        }

        public static LocalUses newLocalUses(UnitGraph graph)
        {
            return newLocalUses(graph.getBody(), G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(graph));
        }

        private Factory()
        {
        }
    }


    public abstract List getUsesOf(Unit unit);
}
