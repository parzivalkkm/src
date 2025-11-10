// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HierarchicalLayout.java

package org.graphstream.ui.layout;

import java.io.IOException;
import java.util.*;
import org.graphstream.algorithm.Prim;
import org.graphstream.algorithm.SpanningTree;
import org.graphstream.algorithm.generator.BarabasiAlbertGenerator;
import org.graphstream.algorithm.util.FibonacciHeap;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.stream.PipeBase;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.view.Viewer;

// Referenced classes of package org.graphstream.ui.layout:
//            Layout

public class HierarchicalLayout extends PipeBase
    implements Layout
{
    static class LevelBox extends LinkedList
    {

        void sort()
        {
            if(level > 0)
                Collections.sort(this, new Comparator() {

                    public int compare(Box b0, Box b1)
                    {
                        Box pb0 = HierarchicalLayout.getBox(b0.parent);
                        Box pb1 = HierarchicalLayout.getBox(b1.parent);
                        if(pb0.order < pb1.order)
                            return -1;
                        return pb0.order <= pb1.order ? 0 : 1;
                    }

                    public volatile int compare(Object x0, Object x1)
                    {
                        return compare((Box)x0, (Box)x1);
                    }

                    final LevelBox this$0;

                
                {
                    this$0 = LevelBox.this;
                    super();
                }
                }
);
            for(int i = 0; i < size(); i++)
                ((Box)get(i)).order = i;

        }

        private static final long serialVersionUID = 0xaf3f0b901875174eL;
        int level;

        LevelBox(int level)
        {
            this.level = level;
        }
    }

    static class Box extends LinkedList
    {

        void scale(double sx, double sy)
        {
            width *= sx;
            height *= sy;
            for(int i = 0; i < size(); i++)
            {
                ((Node)get(i)).setAttribute("x", new Object[] {
                    Double.valueOf(sx * ((Node)get(i)).getNumber("x"))
                });
                ((Node)get(i)).setAttribute("y", new Object[] {
                    Double.valueOf(sy * ((Node)get(i)).getNumber("y"))
                });
            }

        }

        void translate(double dx, double dy)
        {
            for(int i = 0; i < size(); i++)
            {
                ((Node)get(i)).setAttribute("x", new Object[] {
                    Double.valueOf(dx + ((Node)get(i)).getNumber("x"))
                });
                ((Node)get(i)).setAttribute("y", new Object[] {
                    Double.valueOf(dy + ((Node)get(i)).getNumber("y"))
                });
            }

        }

        private static final long serialVersionUID = 0xe538e86f1a84969aL;
        Node parent;
        int level;
        double x;
        double y;
        double width;
        double height;
        int order;

        Box()
        {
            this(null, 0);
        }

        Box(Node parent, int level)
        {
            this.parent = parent;
            this.level = level;
            width = 5D;
            height = 1.0D;
            order = 0;
            x = 0.0D;
            y = 0.0D;
        }
    }

    static class Position
    {

        int level;
        int order;
        String parent;
        boolean changed;
        double x;
        double y;

        Position(int level, int order)
        {
            this.level = level;
            this.order = order;
            changed = true;
        }
    }

    public static final class Rendering extends Enum
    {

        public static Rendering[] values()
        {
            return (Rendering[])$VALUES.clone();
        }

        public static Rendering valueOf(String name)
        {
            return (Rendering)Enum.valueOf(org/graphstream/ui/layout/HierarchicalLayout$Rendering, name);
        }

        public static final Rendering VERTICAL;
        public static final Rendering HORIZONTAL;
        public static final Rendering DISK;
        private static final Rendering $VALUES[];

        static 
        {
            VERTICAL = new Rendering("VERTICAL", 0);
            HORIZONTAL = new Rendering("HORIZONTAL", 1);
            DISK = new Rendering("DISK", 2);
            $VALUES = (new Rendering[] {
                VERTICAL, HORIZONTAL, DISK
            });
        }

        private Rendering(String s, int i)
        {
            super(s, i);
        }
    }


    public HierarchicalLayout()
    {
        distanceBetweenLevels = 1.0D;
        levelWidth = 1.0D;
        levelHeight = 1.0D;
        hi = new Point3();
        lo = new Point3();
        renderingType = Rendering.VERTICAL;
    }

    public transient void setRoots(String rootsId[])
    {
        roots.clear();
        if(rootsId != null)
        {
            String arr$[] = rootsId;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                String id = arr$[i$];
                roots.add(id);
            }

        }
    }

    public void clear()
    {
    }

    public void compute()
    {
        nodeMoved = 0;
        if(structureChanged)
        {
            structureChanged = false;
            computePositions();
        }
        publishPositions();
        lastStep = System.currentTimeMillis();
    }

    protected void computePositions()
    {
        int levels[] = new int[internalGraph.getNodeCount()];
        Arrays.fill(levels, -1);
        int columns[] = new int[internalGraph.getNodeCount()];
        LinkedList roots = new LinkedList();
        LinkedList roots2 = new LinkedList();
        if(this.roots.size() > 0)
        {
            for(int i = 0; i < this.roots.size(); i++)
                roots.add(internalGraph.getNode((String)this.roots.get(i)));

        }
        SpanningTree tree = new Prim("weight", "inTree");
        tree.init(internalGraph);
        tree.compute();
        if(roots.size() == 0)
        {
            int max = internalGraph.getNode(0).getDegree();
            int maxIndex = 0;
            for(int i = 1; i < internalGraph.getNodeCount(); i++)
                if(internalGraph.getNode(i).getDegree() > max)
                {
                    max = internalGraph.getNode(i).getDegree();
                    maxIndex = i;
                }

            roots.add(internalGraph.getNode(maxIndex));
        }
        Box rootBox = new Box();
        LevelBox rootLevelBox = new LevelBox(0);
        LinkedList levelBoxes = new LinkedList();
        rootLevelBox.add(rootBox);
        levelBoxes.add(rootLevelBox);
        for(int i = 0; i < roots.size(); i++)
        {
            Node n = (Node)roots.get(i);
            levels[n.getIndex()] = 0;
            columns[n.getIndex()] = i;
            setBox(rootBox, n);
        }

        do
        {
            while(roots.size() > 0) 
            {
                Node root = (Node)roots.poll();
                int level = levels[root.getIndex()] + 1;
                Box box = getChildrenBox(root);
                Iterator i$ = root.getEdgeSet().iterator();
                while(i$.hasNext()) 
                {
                    Edge e = (Edge)i$.next();
                    if(e.getAttribute(tree.getFlagAttribute()).equals(tree.getFlagOn()))
                    {
                        Node op = e.getOpposite(root);
                        if(levels[op.getIndex()] < 0 || level < levels[op.getIndex()])
                        {
                            levels[op.getIndex()] = level;
                            roots2.add(op);
                            op.setAttribute("parent", new Object[] {
                                root
                            });
                            setBox(box, op);
                        }
                    }
                }
            }
            roots.addAll(roots2);
            roots2.clear();
        } while(roots.size() > 0);
        FibonacciHeap boxes = new FibonacciHeap();
        boxes.add(Integer.valueOf(0), rootBox);
        for(int i = 0; i < internalGraph.getNodeCount(); i++)
        {
            Box box = getChildrenBox(internalGraph.getNode(i));
            if(box == null)
                continue;
            boxes.add(Integer.valueOf(box.level), box);
            for(; levelBoxes.size() <= box.level; levelBoxes.add(new LevelBox(levelBoxes.size())));
            ((LevelBox)levelBoxes.get(box.level)).add(box);
        }

        for(int i = 0; i < levelBoxes.size(); i++)
            ((LevelBox)levelBoxes.get(i)).sort();

        for(; boxes.size() > 0; renderBox((Box)boxes.extractMin()));
        hi.x = hi.y = 4.9406564584124654E-324D;
        lo.x = lo.y = 1.7976931348623157E+308D;
        for(int idx = 0; idx < internalGraph.getNodeCount(); idx++)
        {
            Node n = internalGraph.getNode(idx);
            double y = n.getNumber("y");
            double x = n.getNumber("x");
            if(!n.hasNumber("oldX") || n.getNumber("oldX") != x || !n.hasNumber("oldY") || n.getNumber("oldY") != y)
            {
                n.setAttribute("oldX", new Object[] {
                    Double.valueOf(x)
                });
                n.setAttribute("oldY", new Object[] {
                    Double.valueOf(y)
                });
                n.addAttribute("changed", new Object[0]);
                nodeMoved++;
            }
            hi.x = Math.max(hi.x, x);
            hi.y = Math.max(hi.y, y);
            lo.x = Math.min(lo.x, x);
            lo.y = Math.min(lo.y, y);
        }

    }

    protected void setBox(Box box, Node node)
    {
        if(node.hasAttribute("box"))
            getBox(node).remove(node);
        box.add(node);
        node.setAttribute("box", new Object[] {
            box
        });
        if(!node.hasAttribute("children"))
            node.addAttribute("children", new Object[] {
                new Box(node, 1)
            });
        getChildrenBox(node).level = box.level + 1;
    }

    protected static Box getBox(Node node)
    {
        Box box = (Box)node.getAttribute("box");
        return box;
    }

    protected static Box getChildrenBox(Node node)
    {
        Box box = (Box)node.getAttribute("children");
        return box;
    }

    protected void renderBox(Box box)
    {
        if(box.size() == 0)
            return;
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$layout$HierarchicalLayout$Rendering[];

            static 
            {
                $SwitchMap$org$graphstream$ui$layout$HierarchicalLayout$Rendering = new int[Rendering.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$layout$HierarchicalLayout$Rendering[Rendering.VERTICAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$layout$HierarchicalLayout$Rendering[Rendering.DISK.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$layout$HierarchicalLayout$Rendering[Rendering.HORIZONTAL.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        for(int i = 0; i < box.size(); i++)
        {
            Node n = (Node)box.get(i);
            switch(_cls1..SwitchMap.org.graphstream.ui.layout.HierarchicalLayout.Rendering[renderingType.ordinal()])
            {
            case 1: // '\001'
                n.setAttribute("x", new Object[] {
                    Double.valueOf((box.width * (double)i) / (double)box.size())
                });
                n.setAttribute("y", new Object[] {
                    Double.valueOf(box.height / 2D)
                });
                break;

            case 2: // '\002'
            case 3: // '\003'
                n.setAttribute("x", new Object[] {
                    Double.valueOf(box.width / 2D)
                });
                n.setAttribute("y", new Object[] {
                    Double.valueOf((box.height * (double)i) / (double)box.size())
                });
                break;
            }
        }

        double sx = 1.0D;
        double sy = 1.0D;
        double dx = 0.0D;
        double dy = 0.0D;
        if(box.parent != null)
        {
            Box parentBox = getBox(box.parent);
            switch(_cls1..SwitchMap.org.graphstream.ui.layout.HierarchicalLayout.Rendering[renderingType.ordinal()])
            {
            case 1: // '\001'
                sx = 1.0D / (double)parentBox.size();
                sy = 1.0D / Math.pow(2D, box.level);
                break;

            case 2: // '\002'
            case 3: // '\003'
                sx = 1.0D / Math.pow(2D, box.level);
                sy = 1.0D / (double)parentBox.size();
                break;
            }
        }
        box.scale(sx, sy);
        if(box.parent != null)
        {
            Box parentBox = getBox(box.parent);
            dx = box.parent.getNumber("x");
            dy = box.parent.getNumber("y");
            switch(_cls1..SwitchMap.org.graphstream.ui.layout.HierarchicalLayout.Rendering[renderingType.ordinal()])
            {
            case 1: // '\001'
                dx -= box.width / 2D;
                dy += parentBox.height / 2D;
                break;

            case 2: // '\002'
            case 3: // '\003'
                dx += parentBox.width / 2D;
                dy -= box.height / 2D;
                break;
            }
        }
        box.translate(dx, dy);
    }

    protected void explore(Node node, Node node1, SpanningTree spanningtree, int ai[])
    {
    }

    protected void publishPositions()
    {
        Iterator i$ = internalGraph.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node n = (Node)i$.next();
            if(n.hasAttribute("changed"))
            {
                n.removeAttribute("changed");
                sendNodeAttributeChanged(sourceId, n.getId(), "xyz", null, new double[] {
                    n.getNumber("x"), n.getNumber("y"), 0.0D
                });
            }
        } while(true);
    }

    public void freezeNode(String s, boolean flag)
    {
    }

    public double getForce()
    {
        return 0.0D;
    }

    public Point3 getHiPoint()
    {
        return hi;
    }

    public long getLastStepTime()
    {
        return lastStep;
    }

    public String getLayoutAlgorithmName()
    {
        return "Hierarchical";
    }

    public Point3 getLowPoint()
    {
        return lo;
    }

    public int getNodeMovedCount()
    {
        return nodeMoved;
    }

    public double getQuality()
    {
        return 0.0D;
    }

    public double getStabilization()
    {
        return 1.0D - (double)nodeMoved / (double)internalGraph.getNodeCount();
    }

    public double getStabilizationLimit()
    {
        return 1.0D;
    }

    public int getSteps()
    {
        return 0;
    }

    public void inputPos(String filename)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void moveNode(String s, double d, double d1, double d2)
    {
    }

    public void outputPos(String filename)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void setForce(double d)
    {
    }

    public void setQuality(double d)
    {
    }

    public void setSendNodeInfos(boolean flag)
    {
    }

    public void setStabilizationLimit(double d)
    {
    }

    public void shake()
    {
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        internalGraph.addNode(nodeId);
        structureChanged = true;
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        internalGraph.removeNode(nodeId);
        structureChanged = true;
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromId, String toId, boolean directed)
    {
        internalGraph.addEdge(edgeId, fromId, toId, directed);
        structureChanged = true;
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        internalGraph.removeEdge(edgeId);
        structureChanged = true;
    }

    public void graphCleared(String sourceId, long timeId)
    {
        internalGraph.clear();
        structureChanged = true;
    }

    public static transient void main(String args[])
    {
        Graph g = new AdjacencyListGraph("g");
        BarabasiAlbertGenerator gen = new BarabasiAlbertGenerator();
        HierarchicalLayout hl = new HierarchicalLayout();
        gen.addSink(g);
        gen.begin();
        for(int i = 0; i < 200; i++)
            gen.nextEvents();

        gen.end();
        Viewer v = g.display(false);
        v.enableAutoLayout(hl);
    }

    final HashMap nodesPosition = new HashMap();
    final LinkedList roots = new LinkedList();
    final Graph internalGraph = new AdjacencyListGraph("hierarchical_layout-intern");
    boolean structureChanged;
    Rendering renderingType;
    Point3 hi;
    Point3 lo;
    long lastStep;
    int nodeMoved;
    double distanceBetweenLevels;
    double levelWidth;
    double levelHeight;
}
