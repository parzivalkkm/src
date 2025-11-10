// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomWalk.java

package org.graphstream.algorithm.randomWalk;

import java.io.PrintStream;
import java.util.*;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.*;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm.randomWalk:
//            TabuEntity, Entity

public class RandomWalk extends SinkAdapter
    implements DynamicAlgorithm
{
    public class Context
    {

        public String getPassesAttribute()
        {
            return passesAttribute;
        }

        public String getWeightAttribute()
        {
            return weightAttribute;
        }

        public Random getRandom()
        {
            return random;
        }

        public int getEntityMemory()
        {
            return entityMemory;
        }

        protected Graph graph;
        protected String passesAttribute;
        protected String weightAttribute;
        protected Random random;
        protected int entityMemory;
        protected int jumpCount;
        protected int goCount;
        protected int waitCount;
        final RandomWalk this$0;

        public Context()
        {
            this$0 = RandomWalk.this;
            super();
            passesAttribute = "passes";
            weightAttribute = null;
            entityMemory = 0;
            jumpCount = 0;
            goCount = 0;
            waitCount = 0;
        }
    }


    public RandomWalk()
    {
        this(System.currentTimeMillis());
    }

    public RandomWalk(long randomSeed)
    {
        context = new Context();
        entityClass = org/graphstream/algorithm/randomWalk/TabuEntity.getName();
        entities = new ArrayList();
        entityCount = 100;
        evaporation = 1.0D;
        doNodes = true;
        doEdges = true;
        this.randomSeed = randomSeed;
        context.random = new Random(randomSeed);
    }

    public String getPassesAttribute()
    {
        return context.passesAttribute;
    }

    public void setEntityClass(String name)
    {
        if(name == null)
            entityClass = org/graphstream/algorithm/randomWalk/TabuEntity.getName();
        else
            entityClass = name;
    }

    public void setEntityMemory(int size)
    {
        if(size < 0)
            size = 0;
        context.entityMemory = size;
    }

    public void setEvaporation(double evaporation)
    {
        if(evaporation >= 0.0D && evaporation < 1.0D)
            this.evaporation = evaporation;
    }

    public double getEvaporation()
    {
        return evaporation;
    }

    public long getRandomSeed()
    {
        return randomSeed;
    }

    public int getEntityCount()
    {
        return entities.size();
    }

    public int getJumpCount()
    {
        return context.jumpCount;
    }

    public int getWaitCount()
    {
        return context.waitCount;
    }

    public int getGoCount()
    {
        return context.goCount;
    }

    public double getJumpRatio()
    {
        return (double)context.jumpCount / (double)entities.size();
    }

    public void setWeightAttribute(String name)
    {
        context.weightAttribute = name;
    }

    public void setPassesAttribute(String name)
    {
        if(context.graph != null)
        {
            Edge e;
            for(Iterator i$ = context.graph.getEachEdge().iterator(); i$.hasNext(); e.removeAttribute(context.passesAttribute))
            {
                e = (Edge)i$.next();
                e.addAttribute(name, new Object[] {
                    Double.valueOf(e.getNumber(context.passesAttribute))
                });
            }

            Node n;
            for(Iterator i$ = context.graph.iterator(); i$.hasNext(); n.removeAttribute(context.passesAttribute))
            {
                n = (Node)i$.next();
                n.addAttribute(name, new Object[] {
                    Double.valueOf(n.getNumber(context.passesAttribute))
                });
            }

        }
        context.passesAttribute = name;
    }

    public double getPasses(Edge edge)
    {
        return edge.getNumber(context.passesAttribute);
    }

    public double getPasses(Node node)
    {
        return node.getNumber(context.passesAttribute);
    }

    public void setEntityCount(int entityCount)
    {
        this.entityCount = entityCount;
    }

    public void computeEdgesPasses(boolean on)
    {
        doEdges = on;
    }

    public void computeNodePasses(boolean on)
    {
        doNodes = on;
    }

    public Entity createEntity()
    {
        Object o;
        o = Class.forName(entityClass).newInstance();
        if(o instanceof Entity)
        {
            Entity e = (Entity)o;
            e.init(context, Toolkit.randomNode(context.graph, context.random));
            return e;
        }
        try
        {
            System.err.printf("Object %s  pointed at by class name '%s' does not implement Entity.%n", new Object[] {
                o.getClass().getName(), entityClass
            });
        }
        catch(Exception e)
        {
            System.err.printf("Error: %s%n", new Object[] {
                e.getMessage()
            });
            e.printStackTrace();
        }
        return null;
    }

    public void init(Graph graph)
    {
        if(context.graph != null)
            throw new RuntimeException("cannot begin a random walk if the previous one was not finished, use end().");
        context.graph = graph;
        entities.clear();
        for(int i = 0; i < entityCount; i++)
            entities.add(createEntity());

        equipGraph();
        graph.addElementSink(this);
    }

    public void compute()
    {
        context.jumpCount = 0;
        context.goCount = 0;
        context.waitCount = 0;
        Entity entity;
        for(Iterator i$ = entities.iterator(); i$.hasNext(); entity.step())
            entity = (Entity)i$.next();

        if(evaporation < 1.0D)
            evaporate();
    }

    protected void evaporate()
    {
        Edge edge;
        for(Iterator i$ = context.graph.getEachEdge().iterator(); i$.hasNext(); edge.setAttribute(context.passesAttribute, new Object[] {
    Double.valueOf(edge.getNumber(context.passesAttribute) * evaporation)
}))
            edge = (Edge)i$.next();

        Node node;
        for(Iterator i$ = context.graph.iterator(); i$.hasNext(); node.setAttribute(context.passesAttribute, new Object[] {
    Double.valueOf(node.getNumber(context.passesAttribute) * evaporation)
}))
            node = (Node)i$.next();

    }

    public void terminate()
    {
        entities.clear();
        context.graph.removeElementSink(this);
        context.graph = null;
    }

    protected void equipGraph()
    {
        Edge e;
        for(Iterator i$ = context.graph.getEachEdge().iterator(); i$.hasNext(); e.addAttribute(context.passesAttribute, new Object[] {
    Double.valueOf(0.0D)
}))
            e = (Edge)i$.next();

        Node n;
        for(Iterator i$ = context.graph.iterator(); i$.hasNext(); n.addAttribute(context.passesAttribute, new Object[] {
    Double.valueOf(0.0D)
}))
            n = (Node)i$.next();

    }

    public ArrayList findTheMostUsedEdges()
    {
        ArrayList edges = new ArrayList(context.graph.getEdgeCount());
        for(Iterator i = context.graph.getEdgeIterator(); i.hasNext(); edges.add(i.next()));
        Collections.sort(edges, new Comparator() {

            public int compare(Edge e1, Edge e2)
            {
                int n1 = (int)e1.getNumber(context.passesAttribute);
                int n2 = (int)e2.getNumber(context.passesAttribute);
                return n1 - n2;
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Edge)x0, (Edge)x1);
            }

            final RandomWalk this$0;

            
            {
                this$0 = RandomWalk.this;
                super();
            }
        }
);
        return edges;
    }

    public ArrayList findTheMostUsedNodes()
    {
        ArrayList nodes = new ArrayList(context.graph.getNodeCount());
        for(Iterator i = context.graph.getNodeIterator(); i.hasNext(); nodes.add(i.next()));
        Collections.sort(nodes, new Comparator() {

            public int compare(Node e1, Node e2)
            {
                int n1 = (int)e1.getNumber(context.passesAttribute);
                int n2 = (int)e2.getNumber(context.passesAttribute);
                return n1 - n2;
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Node)x0, (Node)x1);
            }

            final RandomWalk this$0;

            
            {
                this$0 = RandomWalk.this;
                super();
            }
        }
);
        return nodes;
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        Edge edge = context.graph.getEdge(edgeId);
        if(edge != null)
            edge.addAttribute(context.passesAttribute, new Object[] {
                Double.valueOf(0.0D)
            });
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        Node node = context.graph.getNode(nodeId);
        node.addAttribute(context.passesAttribute, new Object[] {
            Double.valueOf(0.0D)
        });
    }

    protected Context context;
    protected String entityClass;
    protected ArrayList entities;
    protected long randomSeed;
    protected int entityCount;
    protected double evaporation;
    protected boolean doNodes;
    protected boolean doEdges;
}
