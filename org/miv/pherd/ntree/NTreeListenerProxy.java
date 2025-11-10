// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NTreeListenerProxy.java

package org.miv.pherd.ntree;

import java.util.ArrayList;
import java.util.Iterator;
import org.miv.mbox.MBoxListener;
import org.miv.mbox.MBoxStandalone;

// Referenced classes of package org.miv.pherd.ntree:
//            Anchor, NTreeListener, NTree, Cell, 
//            CellSpace

public class NTreeListenerProxy
    implements NTreeListener, MBoxListener
{

    public NTreeListenerProxy(NTree tree, boolean replay)
    {
        listeners = new ArrayList();
        events = new MBoxStandalone(this);
        connect(tree, replay);
    }

    public void disconnect(NTree tree)
    {
        tree.removeListener(this);
    }

    public void connect(NTree tree, boolean replay)
    {
        tree.addListener(this);
        if(replay)
            replayTree(tree);
    }

    protected void replayTree(NTree tree)
    {
        replayTree(tree.getRootCell());
    }

    protected void replayTree(Cell cell)
    {
        cellAdded(cell.getId(), cell.getParent() == null ? null : ((Object) (cell.getParent().getId())), cell.getSpace().getLoAnchor(), cell.getSpace().getHiAnchor(), cell.getDepth(), cell.getIndex());
        if(!cell.isLeaf())
        {
            int n = cell.getSpace().getDivisions();
            for(int i = 0; i < n; i++)
                replayTree(cell.getSub(i));

        }
    }

    public void addNTreeListener(NTreeListener listener)
    {
        listeners.add(listener);
    }

    public void removeNTReeListener(NTreeListener listener)
    {
        int index = listeners.indexOf(listener);
        if(index >= 0)
            listeners.remove(index);
    }

    public void checkEvents()
    {
        events.processMessages();
    }

    public void processMessage(String from, Object data[])
    {
        if(data.length > 0)
            if(data[0].equals("CA"))
            {
                Anchor lo = (Anchor)data[3];
                Anchor hi = (Anchor)data[4];
                int depth = ((Number)data[5]).intValue();
                int index = ((Number)data[6]).intValue();
                NTreeListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.cellAdded(data[1], data[2], lo, hi, depth, index))
                    listener = (NTreeListener)i$.next();

            } else
            if(data[0].equals("CD"))
            {
                String msg = (String)data[2];
                NTreeListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.cellData(data[1], msg, data[3]))
                    listener = (NTreeListener)i$.next();

            } else
            if(data[0].equals("CR"))
            {
                NTreeListener listener;
                for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.cellRemoved(data[1]))
                    listener = (NTreeListener)i$.next();

            } else
            if(data.length > 0 && (data[0] instanceof String))
                throw new RuntimeException((new StringBuilder()).append("NTReeListenerProxy: uncaught message from ").append(from).append(" : ").append(data[0]).append("[").append(data.length).append("]").toString());
            else
                throw new RuntimeException((new StringBuilder()).append("NTreeListenerProxy: uncaught message from ").append(from).append(" : [").append(data.length).append("]").toString());
    }

    public void cellAdded(Object id, Object parentId, Anchor lo, Anchor hi, int depth, int index)
    {
        events.post("me", new Object[] {
            "CA", id, parentId, lo, hi, Integer.valueOf(depth), Integer.valueOf(index)
        });
    }

    public void cellData(Object id, String message, Object data)
    {
        events.post("me", new Object[] {
            "CD", id, message, data
        });
    }

    public void cellRemoved(Object id)
    {
        events.post("me", new Object[] {
            "CR", id
        });
    }

    protected MBoxStandalone events;
    protected ArrayList listeners;
}
