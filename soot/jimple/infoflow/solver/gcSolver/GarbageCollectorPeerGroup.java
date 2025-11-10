// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GarbageCollectorPeerGroup.java

package soot.jimple.infoflow.solver.gcSolver;

import java.util.*;
import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            IGarbageCollectorPeer

public class GarbageCollectorPeerGroup
    implements IGarbageCollectorPeer
{

    public GarbageCollectorPeerGroup()
    {
        peers = new HashSet();
    }

    public GarbageCollectorPeerGroup(Collection peers)
    {
        this.peers = peers;
    }

    public boolean hasActiveDependencies(SootMethod method)
    {
        for(Iterator iterator = peers.iterator(); iterator.hasNext();)
        {
            IGarbageCollectorPeer peer = (IGarbageCollectorPeer)iterator.next();
            if(peer.hasActiveDependencies(method))
                return true;
        }

        return false;
    }

    public void addGarbageCollector(IGarbageCollectorPeer peer)
    {
        peers.add(peer);
    }

    private final Collection peers;
}
