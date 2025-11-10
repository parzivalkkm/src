// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConnectedComponents.java

package org.graphstream.algorithm;

import java.util.*;
import org.graphstream.graph.*;
import org.graphstream.stream.SinkAdapter;
import org.graphstream.util.*;

// Referenced classes of package org.graphstream.algorithm:
//            FixedArrayList, DynamicAlgorithm

public class ConnectedComponents extends SinkAdapter
    implements DynamicAlgorithm, Iterable
{
    private static class EdgeFilter
        implements Filter
    {

        public boolean isAvailable(Edge e)
        {
            return f.isAvailable(e.getNode0()) && f.isAvailable(e.getNode1());
        }

        public volatile boolean isAvailable(Element x0)
        {
            return isAvailable((Edge)x0);
        }

        Filter f;

        public EdgeFilter(Filter f)
        {
            this.f = f;
        }
    }

    public class ConnectedComponent
        implements Iterable
    {

        public Iterator iterator()
        {
            if(nodeFilter == null)
                nodeFilter = Filters.byAttributeFilter(countAttribute, id);
            return new FilteredNodeIterator(graph, nodeFilter);
        }

        public Iterable getEachNode()
        {
            return this;
        }

        public Iterable getEachEdge()
        {
            if(eachEdge == null)
                eachEdge = new Iterable() {

                    public Iterator iterator()
                    {
                        return getEdgeIterator();
                    }

                    final ConnectedComponent this$1;

                
                {
                    this$1 = ConnectedComponent.this;
                    super();
                }
                }
;
            return eachEdge;
        }

        public Iterator getEdgeIterator()
        {
            if(edgeFilter == null)
            {
                if(nodeFilter == null)
                    nodeFilter = Filters.byAttributeFilter(countAttribute, id);
                edgeFilter = new EdgeFilter(nodeFilter);
            }
            return new FilteredEdgeIterator(graph, edgeFilter);
        }

        public final Integer id;
        Filter nodeFilter;
        Filter edgeFilter;
        Iterable eachEdge;
        final ConnectedComponents this$0;

        public ConnectedComponent(Integer id)
        {
            this$0 = ConnectedComponents.this;
            super();
            this.id = id;
            nodeFilter = null;
            edgeFilter = null;
            eachEdge = null;
        }
    }


    public ConnectedComponents()
    {
        this(null);
    }

    public ConnectedComponents(Graph graph)
    {
        connectedComponents = 0;
        ids = new FixedArrayList();
        components = new FixedArrayList();
        started = false;
        cutAttribute = null;
        countAttribute = null;
        ids.add("");
        if(graph != null)
            init(graph);
    }

    public List getGiantComponent()
    {
        if(!started)
            compute();
        int maxSize = 0x80000000;
        int maxIndex = -1;
        Iterator i$ = connectedComponentsSize.keySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Integer c = (Integer)i$.next();
            if(((Integer)connectedComponentsSize.get(c)).intValue() > maxSize)
            {
                maxSize = ((Integer)connectedComponentsSize.get(c)).intValue();
                maxIndex = c.intValue();
            }
        } while(true);
        if(maxIndex != -1)
        {
            ArrayList giant = new ArrayList();
            Iterator i$ = graph.getNodeSet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node n = (Node)i$.next();
                if(((Integer)connectedComponentsMap.get(n)).intValue() == maxIndex)
                    giant.add(n);
            } while(true);
            return giant;
        } else
        {
            return null;
        }
    }

    public int getConnectedComponentsCount()
    {
        return getConnectedComponentsCount(1);
    }

    public int getConnectedComponentsCount(int sizeThreshold)
    {
        return getConnectedComponentsCount(sizeThreshold, 0);
    }

    public int getConnectedComponentsCount(int sizeThreshold, int sizeCeiling)
    {
        if(!started)
            compute();
        if(sizeThreshold <= 1 && sizeCeiling <= 0)
            return connectedComponents;
        int count = 0;
        Iterator i$ = connectedComponentsSize.keySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Integer c = (Integer)i$.next();
            if(((Integer)connectedComponentsSize.get(c)).intValue() >= sizeThreshold && (sizeCeiling <= 0 || ((Integer)connectedComponentsSize.get(c)).intValue() < sizeCeiling))
                count++;
        } while(true);
        return count;
    }

    public Iterator iterator()
    {
        for(; components.size() > connectedComponents; components.remove(components.getLastIndex()));
        return components.iterator();
    }

    protected int addIdentifier()
    {
        ids.add("");
        return ids.getLastIndex();
    }

    protected void removeIdentifier(int identifier)
    {
        ids.remove(identifier);
    }

    public void setCutAttribute(String cutAttribute)
    {
        this.cutAttribute = cutAttribute;
        compute();
    }

    public void setCountAttribute(String countAttribute)
    {
        removeMarks();
        this.countAttribute = countAttribute;
        remapMarks();
    }

    protected void removeMarks()
    {
        Iterator nodes = graph.getNodeIterator();
        do
        {
            if(!nodes.hasNext())
                break;
            Node node = (Node)nodes.next();
            if(countAttribute == null)
                node.removeAttribute(countAttribute);
        } while(true);
    }

    protected void remapMarks()
    {
        if(countAttribute != null && connectedComponentsMap != null)
        {
            Node v;
            int id;
            for(Iterator nodes = graph.getNodeIterator(); nodes.hasNext(); v.addAttribute(countAttribute, new Object[] {
    Integer.valueOf(id - 1)
}))
            {
                v = (Node)nodes.next();
                id = ((Integer)connectedComponentsMap.get(v)).intValue();
            }

        }
    }

    public void init(Graph graph)
    {
        if(this.graph != null)
            this.graph.removeSink(this);
        this.graph = graph;
        this.graph.addSink(this);
    }

    public void compute()
    {
        connectedComponents = 0;
        started = true;
        ids.clear();
        ids.add("");
        components.add(new ConnectedComponent(Integer.valueOf(0)));
        connectedComponentsMap = new HashMap();
        connectedComponentsSize = new HashMap();
        Iterator nodes;
        for(nodes = graph.getNodeIterator(); nodes.hasNext(); connectedComponentsMap.put(nodes.next(), Integer.valueOf(0)));
        nodes = graph.getNodeIterator();
        do
        {
            if(!nodes.hasNext())
                break;
            Node v = (Node)nodes.next();
            if(((Integer)connectedComponentsMap.get(v)).intValue() == 0)
            {
                connectedComponents++;
                int newIdentifier = addIdentifier();
                int size = computeConnectedComponent(v, newIdentifier, null);
                if(size > 0)
                    components.add(new ConnectedComponent(Integer.valueOf(newIdentifier)));
                connectedComponentsSize.put(Integer.valueOf(newIdentifier), Integer.valueOf(size));
            }
        } while(true);
        remapMarks();
    }

    public void terminate()
    {
        if(graph != null)
        {
            graph.removeSink(this);
            graph = null;
            started = false;
            connectedComponents = 0;
            connectedComponentsSize.clear();
        }
    }

    private int computeConnectedComponent(Node v, int id, Edge exception)
    {
        int size = 0;
        LinkedList open = new LinkedList();
        open.add(v);
        while(!open.isEmpty()) 
        {
            Node n = (Node)open.remove();
            connectedComponentsMap.put(n, Integer.valueOf(id));
            size++;
            markNode(n, id);
            Iterator edges = n.getEdgeIterator();
            while(edges.hasNext()) 
            {
                Edge e = (Edge)edges.next();
                if(e != exception && (cutAttribute == null || !e.hasAttribute(cutAttribute)))
                {
                    Node n2 = e.getOpposite(n);
                    if(((Integer)connectedComponentsMap.get(n2)).intValue() != id)
                    {
                        open.add(n2);
                        connectedComponentsMap.put(n2, Integer.valueOf(id));
                        markNode(n2, id);
                    }
                }
            }
        }
        return size;
    }

    protected void markNode(Node node, int id)
    {
        if(countAttribute != null)
            node.addAttribute(countAttribute, new Object[] {
                Integer.valueOf(id - 1)
            });
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(!started && graph != null)
            compute();
        else
        if(started)
        {
            Edge edge = graph.getEdge(edgeId);
            if(edge != null && !((Integer)connectedComponentsMap.get(edge.getNode0())).equals(connectedComponentsMap.get(edge.getNode1())))
            {
                connectedComponents--;
                int id0 = ((Integer)connectedComponentsMap.get(edge.getNode0())).intValue();
                int id1 = ((Integer)connectedComponentsMap.get(edge.getNode1())).intValue();
                computeConnectedComponent(edge.getNode1(), id0, edge);
                removeIdentifier(id1);
                connectedComponentsSize.put(Integer.valueOf(id0), Integer.valueOf(((Integer)connectedComponentsSize.get(Integer.valueOf(id0))).intValue() + ((Integer)connectedComponentsSize.get(Integer.valueOf(id1))).intValue()));
                connectedComponentsSize.remove(Integer.valueOf(id1));
            }
        }
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        if(!started && graph != null)
            compute();
        else
        if(started)
        {
            Node node = graph.getNode(nodeId);
            if(node != null)
            {
                connectedComponents++;
                int id = addIdentifier();
                connectedComponentsMap.put(node, Integer.valueOf(id));
                markNode(node, id);
                connectedComponentsSize.put(Integer.valueOf(id), Integer.valueOf(1));
            }
        }
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        if(!started && graph != null)
            compute();
        if(started)
        {
            Edge edge = graph.getEdge(edgeId);
            if(edge != null)
            {
                int id = addIdentifier();
                int oldId = ((Integer)connectedComponentsMap.get(edge.getNode0())).intValue();
                int oldSize = ((Integer)connectedComponentsSize.get(Integer.valueOf(oldId))).intValue();
                int newSize = computeConnectedComponent(edge.getNode0(), id, edge);
                if(!((Integer)connectedComponentsMap.get(edge.getNode0())).equals(connectedComponentsMap.get(edge.getNode1())))
                {
                    if(newSize > 0)
                    {
                        connectedComponentsSize.put(Integer.valueOf(id), Integer.valueOf(newSize));
                        connectedComponents++;
                    }
                    if(oldSize - newSize > 0)
                    {
                        connectedComponentsSize.put(Integer.valueOf(oldId), Integer.valueOf(oldSize - newSize));
                    } else
                    {
                        connectedComponentsSize.remove(Integer.valueOf(oldId));
                        connectedComponents--;
                    }
                } else
                {
                    removeIdentifier(oldId);
                    connectedComponentsSize.put(Integer.valueOf(id), connectedComponentsSize.get(Integer.valueOf(oldId)));
                    connectedComponentsSize.remove(Integer.valueOf(oldId));
                }
            }
        }
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        if(!started && graph != null)
            compute();
        if(started)
        {
            Node node = graph.getNode(nodeId);
            if(node != null)
            {
                connectedComponentsSize.remove(connectedComponentsMap.get(node));
                connectedComponents--;
                removeIdentifier(((Integer)connectedComponentsMap.get(node)).intValue());
            }
        }
    }

    public void graphCleared(String graphId, long timeId)
    {
        if(started)
        {
            connectedComponents = 0;
            ids.clear();
            ids.add("");
            components.clear();
            components.add(new ConnectedComponent(Integer.valueOf(0)));
            connectedComponentsMap.clear();
            connectedComponentsSize.clear();
        }
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(cutAttribute != null && attribute.equals(cutAttribute))
        {
            if(!started && graph != null)
                compute();
            Edge edge = graph.getEdge(edgeId);
            int id = addIdentifier();
            int oldId = ((Integer)connectedComponentsMap.get(edge.getNode0())).intValue();
            int oldSize = ((Integer)connectedComponentsSize.get(Integer.valueOf(oldId))).intValue();
            int newSize = computeConnectedComponent(edge.getNode0(), id, edge);
            if(!((Integer)connectedComponentsMap.get(edge.getNode0())).equals(connectedComponentsMap.get(edge.getNode1())))
            {
                if(newSize > 0)
                {
                    connectedComponentsSize.put(Integer.valueOf(id), Integer.valueOf(newSize));
                    connectedComponents++;
                }
                if(oldSize - newSize > 0)
                {
                    connectedComponentsSize.put(Integer.valueOf(oldId), Integer.valueOf(oldSize - newSize));
                } else
                {
                    connectedComponentsSize.remove(Integer.valueOf(oldId));
                    connectedComponents--;
                }
            } else
            {
                removeIdentifier(oldId);
                connectedComponentsSize.put(Integer.valueOf(id), connectedComponentsSize.get(Integer.valueOf(oldId)));
                connectedComponentsSize.remove(Integer.valueOf(oldId));
            }
        }
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        if(cutAttribute != null && attribute.equals(cutAttribute))
        {
            if(!started && graph != null)
                compute();
            Edge edge = graph.getEdge(edgeId);
            if(!((Integer)connectedComponentsMap.get(edge.getNode0())).equals(connectedComponentsMap.get(edge.getNode1())))
            {
                connectedComponents--;
                int id0 = ((Integer)connectedComponentsMap.get(edge.getNode0())).intValue();
                int id1 = ((Integer)connectedComponentsMap.get(edge.getNode1())).intValue();
                computeConnectedComponent(edge.getNode1(), id0, edge);
                removeIdentifier(id1);
                connectedComponentsSize.put(Integer.valueOf(id0), Integer.valueOf(((Integer)connectedComponentsSize.get(Integer.valueOf(id0))).intValue() + ((Integer)connectedComponentsSize.get(Integer.valueOf(id1))).intValue()));
                connectedComponentsSize.remove(Integer.valueOf(id1));
            }
        }
    }

    private HashMap connectedComponentsMap;
    protected Graph graph;
    protected int connectedComponents;
    protected HashMap connectedComponentsSize;
    protected FixedArrayList ids;
    protected FixedArrayList components;
    protected boolean started;
    protected String cutAttribute;
    protected String countAttribute;
}
