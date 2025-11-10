// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LiveLocals.java

package soot.toolkits.scalar;

import java.util.List;
import soot.Unit;
import soot.toolkits.graph.DirectedBodyGraph;

// Referenced classes of package soot.toolkits.scalar:
//            SimpleLiveLocals

public interface LiveLocals
{
    public static final class Factory
    {

        public static LiveLocals newLiveLocals(DirectedBodyGraph graph)
        {
            return new SimpleLiveLocals(graph);
        }

        private Factory()
        {
        }
    }


    public abstract List getLiveLocalsBefore(Unit unit);

    public abstract List getLiveLocalsAfter(Unit unit);
}
