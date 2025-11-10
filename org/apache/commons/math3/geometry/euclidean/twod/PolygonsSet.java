// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolygonsSet.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.util.*;
import org.apache.commons.math3.geometry.euclidean.oned.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2D, Line, Segment

public class PolygonsSet extends AbstractRegion
{
    private static class SegmentsBuilder
        implements BSPTreeVisitor
    {

        public org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order visitOrder(BSPTree node)
        {
            return org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order.MINUS_SUB_PLUS;
        }

        public void visitInternalNode(BSPTree node)
        {
            BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
            Iterable splitters = attribute.getSplitters();
            if(attribute.getPlusOutside() != null)
                addContribution(attribute.getPlusOutside(), node, splitters, false);
            if(attribute.getPlusInside() != null)
                addContribution(attribute.getPlusInside(), node, splitters, true);
        }

        public void visitLeafNode(BSPTree bsptree)
        {
        }

        private void addContribution(SubHyperplane sub, BSPTree node, Iterable splitters, boolean reversed)
        {
            AbstractSubHyperplane absSub = (AbstractSubHyperplane)sub;
            Line line = (Line)sub.getHyperplane();
            List intervals = ((IntervalsSet)absSub.getRemainingRegion()).asList();
            for(Iterator i$ = intervals.iterator(); i$.hasNext();)
            {
                Interval i = (Interval)i$.next();
                Vector2D startV = Double.isInfinite(i.getInf()) ? null : line.toSpace(new Vector1D(i.getInf()));
                Vector2D endV = Double.isInfinite(i.getSup()) ? null : line.toSpace(new Vector1D(i.getSup()));
                BSPTree startN = selectClosest(startV, splitters);
                BSPTree endN = selectClosest(endV, splitters);
                if(reversed)
                    segments.add(new ConnectableSegment(endV, startV, line.getReverse(), node, endN, startN));
                else
                    segments.add(new ConnectableSegment(startV, endV, line, node, startN, endN));
            }

        }

        private BSPTree selectClosest(Vector2D point, Iterable candidates)
        {
            BSPTree selected = null;
            double min = (1.0D / 0.0D);
            Iterator i$ = candidates.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                BSPTree node = (BSPTree)i$.next();
                double distance = FastMath.abs(node.getCut().getHyperplane().getOffset(point));
                if(distance < min)
                {
                    selected = node;
                    min = distance;
                }
            } while(true);
            return min > tolerance ? null : selected;
        }

        public List getSegments()
        {
            return segments;
        }

        private final double tolerance;
        private final List segments = new ArrayList();

        public SegmentsBuilder(double tolerance)
        {
            this.tolerance = tolerance;
        }
    }

    private static class ConnectableSegment extends Segment
    {

        public BSPTree getNode()
        {
            return node;
        }

        public BSPTree getStartNode()
        {
            return startNode;
        }

        public BSPTree getEndNode()
        {
            return endNode;
        }

        public ConnectableSegment getPrevious()
        {
            return previous;
        }

        public void setPrevious(ConnectableSegment previous)
        {
            this.previous = previous;
        }

        public ConnectableSegment getNext()
        {
            return next;
        }

        public void setNext(ConnectableSegment next)
        {
            this.next = next;
        }

        public void setProcessed(boolean processed)
        {
            this.processed = processed;
        }

        public boolean isProcessed()
        {
            return processed;
        }

        private final BSPTree node;
        private final BSPTree startNode;
        private final BSPTree endNode;
        private ConnectableSegment previous;
        private ConnectableSegment next;
        private boolean processed;

        public ConnectableSegment(Vector2D start, Vector2D end, Line line, BSPTree node, BSPTree startNode, BSPTree endNode)
        {
            super(start, end, line);
            this.node = node;
            this.startNode = startNode;
            this.endNode = endNode;
            previous = null;
            next = null;
            processed = false;
        }
    }

    private static class Edge
    {

        public Vertex getStart()
        {
            return start;
        }

        public Vertex getEnd()
        {
            return end;
        }

        public Line getLine()
        {
            return line;
        }

        public void setNode(BSPTree node)
        {
            this.node = node;
        }

        public BSPTree getNode()
        {
            return node;
        }

        public Vertex split(Line splitLine)
        {
            Vertex splitVertex = new Vertex(line.intersection(splitLine));
            splitVertex.bindWith(splitLine);
            Edge startHalf = new Edge(start, splitVertex, line);
            Edge endHalf = new Edge(splitVertex, end, line);
            startHalf.node = node;
            endHalf.node = node;
            return splitVertex;
        }

        private final Vertex start;
        private final Vertex end;
        private final Line line;
        private BSPTree node;

        public Edge(Vertex start, Vertex end, Line line)
        {
            this.start = start;
            this.end = end;
            this.line = line;
            node = null;
            start.setOutgoing(this);
            end.setIncoming(this);
        }
    }

    private static class Vertex
    {

        public Vector2D getLocation()
        {
            return location;
        }

        public void bindWith(Line line)
        {
            lines.add(line);
        }

        public Line sharedLineWith(Vertex vertex)
        {
            Iterator i$ = lines.iterator();
            Line line1;
label0:
            do
                if(i$.hasNext())
                {
                    line1 = (Line)i$.next();
                    Iterator i$ = vertex.lines.iterator();
                    Line line2;
                    do
                    {
                        if(!i$.hasNext())
                            continue label0;
                        line2 = (Line)i$.next();
                    } while(line1 != line2);
                    break;
                } else
                {
                    return null;
                }
            while(true);
            return line1;
        }

        public void setIncoming(Edge incoming)
        {
            this.incoming = incoming;
            bindWith(incoming.getLine());
        }

        public Edge getIncoming()
        {
            return incoming;
        }

        public void setOutgoing(Edge outgoing)
        {
            this.outgoing = outgoing;
            bindWith(outgoing.getLine());
        }

        public Edge getOutgoing()
        {
            return outgoing;
        }

        private final Vector2D location;
        private Edge incoming;
        private Edge outgoing;
        private final List lines = new ArrayList();

        public Vertex(Vector2D location)
        {
            this.location = location;
            incoming = null;
            outgoing = null;
        }
    }


    public PolygonsSet(double tolerance)
    {
        super(tolerance);
    }

    public PolygonsSet(BSPTree tree, double tolerance)
    {
        super(tree, tolerance);
    }

    public PolygonsSet(Collection boundary, double tolerance)
    {
        super(boundary, tolerance);
    }

    public PolygonsSet(double xMin, double xMax, double yMin, double yMax, double tolerance)
    {
        super(boxBoundary(xMin, xMax, yMin, yMax, tolerance), tolerance);
    }

    public transient PolygonsSet(double hyperplaneThickness, Vector2D vertices[])
    {
        super(verticesToTree(hyperplaneThickness, vertices), hyperplaneThickness);
    }

    /**
     * @deprecated Method PolygonsSet is deprecated
     */

    public PolygonsSet()
    {
        this(1E-010D);
    }

    /**
     * @deprecated Method PolygonsSet is deprecated
     */

    public PolygonsSet(BSPTree tree)
    {
        this(tree, 1E-010D);
    }

    /**
     * @deprecated Method PolygonsSet is deprecated
     */

    public PolygonsSet(Collection boundary)
    {
        this(boundary, 1E-010D);
    }

    /**
     * @deprecated Method PolygonsSet is deprecated
     */

    public PolygonsSet(double xMin, double xMax, double yMin, double yMax)
    {
        this(xMin, xMax, yMin, yMax, 1E-010D);
    }

    private static Line[] boxBoundary(double xMin, double xMax, double yMin, double yMax, 
            double tolerance)
    {
        if(xMin >= xMax - tolerance || yMin >= yMax - tolerance)
        {
            return null;
        } else
        {
            Vector2D minMin = new Vector2D(xMin, yMin);
            Vector2D minMax = new Vector2D(xMin, yMax);
            Vector2D maxMin = new Vector2D(xMax, yMin);
            Vector2D maxMax = new Vector2D(xMax, yMax);
            return (new Line[] {
                new Line(minMin, maxMin, tolerance), new Line(maxMin, maxMax, tolerance), new Line(maxMax, minMax, tolerance), new Line(minMax, minMin, tolerance)
            });
        }
    }

    private static transient BSPTree verticesToTree(double hyperplaneThickness, Vector2D vertices[])
    {
        int n = vertices.length;
        if(n == 0)
            return new BSPTree(Boolean.TRUE);
        Vertex vArray[] = new Vertex[n];
        for(int i = 0; i < n; i++)
            vArray[i] = new Vertex(vertices[i]);

        List edges = new ArrayList(n);
        for(int i = 0; i < n; i++)
        {
            Vertex start = vArray[i];
            Vertex end = vArray[(i + 1) % n];
            Line line = start.sharedLineWith(end);
            if(line == null)
                line = new Line(start.getLocation(), end.getLocation(), hyperplaneThickness);
            edges.add(new Edge(start, end, line));
            Vertex arr$[] = vArray;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Vertex vertex = arr$[i$];
                if(vertex != start && vertex != end && FastMath.abs(line.getOffset(vertex.getLocation())) <= hyperplaneThickness)
                    vertex.bindWith(line);
            }

        }

        BSPTree tree = new BSPTree();
        insertEdges(hyperplaneThickness, tree, edges);
        return tree;
    }

    private static void insertEdges(double hyperplaneThickness, BSPTree node, List edges)
    {
        int index = 0;
        Edge inserted;
        for(inserted = null; inserted == null && index < edges.size();)
        {
            inserted = (Edge)edges.get(index++);
            if(inserted.getNode() == null)
            {
                if(node.insertCut(inserted.getLine()))
                    inserted.setNode(node);
                else
                    inserted = null;
            } else
            {
                inserted = null;
            }
        }

        if(inserted == null)
        {
            BSPTree parent = node.getParent();
            if(parent == null || node == parent.getMinus())
                node.setAttribute(Boolean.TRUE);
            else
                node.setAttribute(Boolean.FALSE);
            return;
        }
        List plusList = new ArrayList();
        List minusList = new ArrayList();
        Iterator i$ = edges.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            if(edge != inserted)
            {
                double startOffset = inserted.getLine().getOffset(edge.getStart().getLocation());
                double endOffset = inserted.getLine().getOffset(edge.getEnd().getLocation());
                Side startSide = FastMath.abs(startOffset) > hyperplaneThickness ? startOffset >= 0.0D ? Side.PLUS : Side.MINUS : Side.HYPER;
                Side endSide = FastMath.abs(endOffset) > hyperplaneThickness ? endOffset >= 0.0D ? Side.PLUS : Side.MINUS : Side.HYPER;
                static class _cls1
                {

                    static final int $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side = new int[Side.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.PLUS.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.MINUS.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.Side[startSide.ordinal()])
                {
                case 1: // '\001'
                    if(endSide == Side.MINUS)
                    {
                        Vertex splitPoint = edge.split(inserted.getLine());
                        minusList.add(splitPoint.getOutgoing());
                        plusList.add(splitPoint.getIncoming());
                    } else
                    {
                        plusList.add(edge);
                    }
                    break;

                case 2: // '\002'
                    if(endSide == Side.PLUS)
                    {
                        Vertex splitPoint = edge.split(inserted.getLine());
                        minusList.add(splitPoint.getIncoming());
                        plusList.add(splitPoint.getOutgoing());
                    } else
                    {
                        minusList.add(edge);
                    }
                    break;

                default:
                    if(endSide == Side.PLUS)
                    {
                        plusList.add(edge);
                        break;
                    }
                    if(endSide == Side.MINUS)
                        minusList.add(edge);
                    break;
                }
            }
        } while(true);
        if(!plusList.isEmpty())
            insertEdges(hyperplaneThickness, node.getPlus(), plusList);
        else
            node.getPlus().setAttribute(Boolean.FALSE);
        if(!minusList.isEmpty())
            insertEdges(hyperplaneThickness, node.getMinus(), minusList);
        else
            node.getMinus().setAttribute(Boolean.TRUE);
    }

    public PolygonsSet buildNew(BSPTree tree)
    {
        return new PolygonsSet(tree, getTolerance());
    }

    protected void computeGeometricalProperties()
    {
        Vector2D v[][] = getVertices();
        if(v.length == 0)
        {
            BSPTree tree = getTree(false);
            if(tree.getCut() == null && ((Boolean)tree.getAttribute()).booleanValue())
            {
                setSize((1.0D / 0.0D));
                setBarycenter(Vector2D.NaN);
            } else
            {
                setSize(0.0D);
                setBarycenter(new Vector2D(0.0D, 0.0D));
            }
        } else
        if(v[0][0] == null)
        {
            setSize((1.0D / 0.0D));
            setBarycenter(Vector2D.NaN);
        } else
        {
            double sum = 0.0D;
            double sumX = 0.0D;
            double sumY = 0.0D;
            Vector2D arr$[][] = v;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Vector2D loop[] = arr$[i$];
                double x1 = loop[loop.length - 1].getX();
                double y1 = loop[loop.length - 1].getY();
                Vector2D arr$[] = loop;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Vector2D point = arr$[i$];
                    double x0 = x1;
                    double y0 = y1;
                    x1 = point.getX();
                    y1 = point.getY();
                    double factor = x0 * y1 - y0 * x1;
                    sum += factor;
                    sumX += factor * (x0 + x1);
                    sumY += factor * (y0 + y1);
                }

            }

            if(sum < 0.0D)
            {
                setSize((1.0D / 0.0D));
                setBarycenter(Vector2D.NaN);
            } else
            {
                setSize(sum / 2D);
                setBarycenter(new Vector2D(sumX / (3D * sum), sumY / (3D * sum)));
            }
        }
    }

    public Vector2D[][] getVertices()
    {
        if(vertices == null)
            if(getTree(false).getCut() == null)
            {
                vertices = new Vector2D[0][];
            } else
            {
                SegmentsBuilder visitor = new SegmentsBuilder(getTolerance());
                getTree(true).visit(visitor);
                List segments = visitor.getSegments();
                int pending = segments.size();
                pending -= naturalFollowerConnections(segments);
                if(pending > 0)
                    pending -= splitEdgeConnections(segments);
                if(pending > 0)
                    pending -= closeVerticesConnections(segments);
                ArrayList loops = new ArrayList();
                for(ConnectableSegment s = getUnprocessed(segments); s != null; s = getUnprocessed(segments))
                {
                    List loop = followLoop(s);
                    if(loop == null)
                        continue;
                    if(((Segment)loop.get(0)).getStart() == null)
                        loops.add(0, loop);
                    else
                        loops.add(loop);
                }

                vertices = new Vector2D[loops.size()][];
                int i = 0;
                for(Iterator i$ = loops.iterator(); i$.hasNext();)
                {
                    List loop = (List)i$.next();
                    if(loop.size() < 2 || loop.size() == 2 && ((Segment)loop.get(0)).getStart() == null && ((Segment)loop.get(1)).getEnd() == null)
                    {
                        Line line = ((Segment)loop.get(0)).getLine();
                        vertices[i++] = (new Vector2D[] {
                            null, line.toSpace(new Vector1D(-3.4028234663852886E+038D)), line.toSpace(new Vector1D(3.4028234663852886E+038D))
                        });
                    } else
                    if(((Segment)loop.get(0)).getStart() == null)
                    {
                        Vector2D array[] = new Vector2D[loop.size() + 2];
                        int j = 0;
                        Iterator i$ = loop.iterator();
                        do
                        {
                            if(!i$.hasNext())
                                break;
                            Segment segment = (Segment)i$.next();
                            if(j == 0)
                            {
                                double x = segment.getLine().toSubSpace(segment.getEnd()).getX();
                                x -= FastMath.max(1.0D, FastMath.abs(x / 2D));
                                array[j++] = null;
                                array[j++] = segment.getLine().toSpace(new Vector1D(x));
                            }
                            if(j < array.length - 1)
                                array[j++] = segment.getEnd();
                            if(j == array.length - 1)
                            {
                                double x = segment.getLine().toSubSpace(segment.getStart()).getX();
                                x += FastMath.max(1.0D, FastMath.abs(x / 2D));
                                array[j++] = segment.getLine().toSpace(new Vector1D(x));
                            }
                        } while(true);
                        vertices[i++] = array;
                    } else
                    {
                        Vector2D array[] = new Vector2D[loop.size()];
                        int j = 0;
                        for(Iterator i$ = loop.iterator(); i$.hasNext();)
                        {
                            Segment segment = (Segment)i$.next();
                            array[j++] = segment.getStart();
                        }

                        vertices[i++] = array;
                    }
                }

            }
        return (Vector2D[][])vertices.clone();
    }

    private int naturalFollowerConnections(List segments)
    {
        int connected = 0;
        Iterator i$ = segments.iterator();
label0:
        do
        {
            if(!i$.hasNext())
                break;
            ConnectableSegment segment = (ConnectableSegment)i$.next();
            if(segment.getNext() != null)
                continue;
            BSPTree node = segment.getNode();
            BSPTree end = segment.getEndNode();
            Iterator i$ = segments.iterator();
            ConnectableSegment candidateNext;
            do
            {
                if(!i$.hasNext())
                    continue label0;
                candidateNext = (ConnectableSegment)i$.next();
            } while(candidateNext.getPrevious() != null || candidateNext.getNode() != end || candidateNext.getStartNode() != node);
            segment.setNext(candidateNext);
            candidateNext.setPrevious(segment);
            connected++;
        } while(true);
        return connected;
    }

    private int splitEdgeConnections(List segments)
    {
        int connected = 0;
        Iterator i$ = segments.iterator();
label0:
        do
        {
            if(!i$.hasNext())
                break;
            ConnectableSegment segment = (ConnectableSegment)i$.next();
            if(segment.getNext() != null)
                continue;
            Hyperplane hyperplane = segment.getNode().getCut().getHyperplane();
            BSPTree end = segment.getEndNode();
            Iterator i$ = segments.iterator();
            ConnectableSegment candidateNext;
            do
            {
                if(!i$.hasNext())
                    continue label0;
                candidateNext = (ConnectableSegment)i$.next();
            } while(candidateNext.getPrevious() != null || candidateNext.getNode().getCut().getHyperplane() != hyperplane || candidateNext.getStartNode() != end);
            segment.setNext(candidateNext);
            candidateNext.setPrevious(segment);
            connected++;
        } while(true);
        return connected;
    }

    private int closeVerticesConnections(List segments)
    {
        int connected = 0;
        Iterator i$ = segments.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            ConnectableSegment segment = (ConnectableSegment)i$.next();
            if(segment.getNext() == null && segment.getEnd() != null)
            {
                Vector2D end = segment.getEnd();
                ConnectableSegment selectedNext = null;
                double min = (1.0D / 0.0D);
                Iterator i$ = segments.iterator();
                do
                {
                    if(!i$.hasNext())
                        break;
                    ConnectableSegment candidateNext = (ConnectableSegment)i$.next();
                    if(candidateNext.getPrevious() == null && candidateNext.getStart() != null)
                    {
                        double distance = Vector2D.distance(end, candidateNext.getStart());
                        if(distance < min)
                        {
                            selectedNext = candidateNext;
                            min = distance;
                        }
                    }
                } while(true);
                if(min <= getTolerance())
                {
                    segment.setNext(selectedNext);
                    selectedNext.setPrevious(segment);
                    connected++;
                }
            }
        } while(true);
        return connected;
    }

    private ConnectableSegment getUnprocessed(List segments)
    {
        for(Iterator i$ = segments.iterator(); i$.hasNext();)
        {
            ConnectableSegment segment = (ConnectableSegment)i$.next();
            if(!segment.isProcessed())
                return segment;
        }

        return null;
    }

    private List followLoop(ConnectableSegment defining)
    {
        List loop = new ArrayList();
        loop.add(defining);
        defining.setProcessed(true);
        ConnectableSegment next;
        for(next = defining.getNext(); next != defining && next != null; next = next.getNext())
        {
            loop.add(next);
            next.setProcessed(true);
        }

        if(next == null)
        {
            for(ConnectableSegment previous = defining.getPrevious(); previous != null; previous = previous.getPrevious())
            {
                loop.add(0, previous);
                previous.setProcessed(true);
            }

        }
        filterSpuriousVertices(loop);
        if(loop.size() == 2 && ((Segment)loop.get(0)).getStart() != null)
            return null;
        else
            return loop;
    }

    private void filterSpuriousVertices(List loop)
    {
        for(int i = 0; i < loop.size(); i++)
        {
            Segment previous = (Segment)loop.get(i);
            int j = (i + 1) % loop.size();
            Segment next = (Segment)loop.get(j);
            if(next != null && Precision.equals(previous.getLine().getAngle(), next.getLine().getAngle(), Precision.EPSILON))
            {
                loop.set(j, new Segment(previous.getStart(), next.getEnd(), previous.getLine()));
                loop.remove(i--);
            }
        }

    }

    public volatile AbstractRegion buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    public volatile Region buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private Vector2D vertices[][];
}
