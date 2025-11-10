// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphReplay.java

package org.graphstream.stream;

import java.util.Collection;
import java.util.Iterator;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.stream:
//            SourceBase, Source

public class GraphReplay extends SourceBase
    implements Source
{

    public GraphReplay(String id)
    {
        super(id);
    }

    public void replay(Graph graph)
    {
        Iterator i$;
        String key;
        for(i$ = graph.getAttributeKeySet().iterator(); i$.hasNext(); sendGraphAttributeAdded(sourceId, key, graph.getAttribute(key)))
            key = (String)i$.next();

        i$ = graph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            String nodeId = node.getId();
            sendNodeAdded(sourceId, nodeId);
            if(node.getAttributeCount() > 0)
            {
                Iterator i$ = node.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    sendNodeAttributeAdded(sourceId, nodeId, key, node.getAttribute(key));
                }
            }
        } while(true);
        i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            String edgeId = edge.getId();
            sendEdgeAdded(sourceId, edgeId, edge.getNode0().getId(), edge.getNode1().getId(), edge.isDirected());
            if(edge.getAttributeCount() > 0)
            {
                Iterator i$ = edge.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    sendEdgeAttributeAdded(sourceId, edgeId, key, edge.getAttribute(key));
                }
            }
        } while(true);
    }
}
