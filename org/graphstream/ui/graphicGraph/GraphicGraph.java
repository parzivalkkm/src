// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphicGraph.java

package org.graphstream.ui.graphicGraph;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.*;
import org.graphstream.stream.file.FileSink;
import org.graphstream.stream.file.FileSource;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheet;
import org.graphstream.ui.graphicGraph.stylesheet.Value;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.ui.view.Viewer;
import org.graphstream.util.GraphListeners;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            StyleGroupSet, GraphicNode, GraphicSprite, GraphicEdge, 
//            GraphicElement, StyleGroupListener, StyleGroup

public class GraphicGraph extends AbstractElement
    implements Graph, StyleGroupListener
{

    public GraphicGraph(String id)
    {
        super(id);
        step = 0.0D;
        boundsChanged = true;
        hi = new Point3();
        lo = new Point3();
        nullAttrError = false;
        feedbackXYZ = true;
        listeners = new GraphListeners(this);
        styleSheet = new StyleSheet();
        styleGroups = new StyleGroupSet(styleSheet);
        styleGroups.addListener(this);
        styleGroups.addElement(this);
        style = styleGroups.getStyleFor(this);
    }

    public boolean graphChangedFlag()
    {
        return graphChanged;
    }

    public void resetGraphChangedFlag()
    {
        graphChanged = false;
    }

    public StyleSheet getStyleSheet()
    {
        return styleSheet;
    }

    public StyleGroup getStyle()
    {
        return style;
    }

    public StyleGroupSet getStyleGroups()
    {
        return styleGroups;
    }

    public String toString()
    {
        return String.format("[%s %d nodes %d edges]", new Object[] {
            getId(), Integer.valueOf(getNodeCount()), Integer.valueOf(getEdgeCount())
        });
    }

    public double getStep()
    {
        return step;
    }

    public Point3 getMaxPos()
    {
        return hi;
    }

    public Point3 getMinPos()
    {
        return lo;
    }

    public boolean feedbackXYZ()
    {
        return feedbackXYZ;
    }

    public void feedbackXYZ(boolean on)
    {
        feedbackXYZ = on;
    }

    public void computeBounds()
    {
        if(boundsChanged)
        {
            boolean effectiveChange = false;
            lo.x = lo.y = lo.z = 1.7976931348623157E+308D;
            hi.x = hi.y = hi.z = -1.7976931348623157E+308D;
            Iterator i$ = getEachNode().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node n = (Node)i$.next();
                GraphicNode node = (GraphicNode)n;
                if(!node.hidden && node.positionned)
                {
                    effectiveChange = true;
                    if(node.x < lo.x)
                        lo.x = node.x;
                    if(node.x > hi.x)
                        hi.x = node.x;
                    if(node.y < lo.y)
                        lo.y = node.y;
                    if(node.y > hi.y)
                        hi.y = node.y;
                    if(node.z < lo.z)
                        lo.z = node.z;
                    if(node.z > hi.z)
                        hi.z = node.z;
                }
            } while(true);
            i$ = spriteSet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                GraphicSprite sprite = (GraphicSprite)i$.next();
                if(!sprite.isAttached() && sprite.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU)
                {
                    double x = sprite.getX();
                    double y = sprite.getY();
                    double z = sprite.getZ();
                    if(!sprite.hidden)
                    {
                        effectiveChange = true;
                        if(x < lo.x)
                            lo.x = x;
                        if(x > hi.x)
                            hi.x = x;
                        if(y < lo.y)
                            lo.y = y;
                        if(y > hi.y)
                            hi.y = y;
                        if(z < lo.z)
                            lo.z = z;
                        if(z > hi.z)
                            hi.z = z;
                    }
                }
            } while(true);
            if(hi.x - lo.x < 9.9999999999999995E-007D)
            {
                hi.x = hi.x + 1.0D;
                lo.x = lo.x - 1.0D;
            }
            if(hi.y - lo.y < 9.9999999999999995E-007D)
            {
                hi.y = hi.y + 1.0D;
                lo.y = lo.y - 1.0D;
            }
            if(hi.z - lo.z < 9.9999999999999995E-007D)
            {
                hi.z = hi.z + 1.0D;
                lo.z = lo.z - 1.0D;
            }
            if(effectiveChange)
            {
                boundsChanged = false;
            } else
            {
                lo.x = lo.y = lo.z = -1D;
                hi.x = hi.y = hi.z = 1.0D;
            }
        }
    }

    protected void moveNode(String id, double x, double y, double z)
    {
        GraphicNode node = (GraphicNode)styleGroups.getNode(id);
        if(node != null)
        {
            node.x = x;
            node.y = y;
            node.z = z;
            node.addAttribute("x", new Object[] {
                Double.valueOf(x)
            });
            node.addAttribute("y", new Object[] {
                Double.valueOf(y)
            });
            node.addAttribute("z", new Object[] {
                Double.valueOf(z)
            });
            graphChanged = true;
        }
    }

    public Node getNode(String id)
    {
        return styleGroups.getNode(id);
    }

    public Edge getEdge(String id)
    {
        return styleGroups.getEdge(id);
    }

    public GraphicSprite getSprite(String id)
    {
        return styleGroups.getSprite(id);
    }

    protected void attributeChanged(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals("ui.repaint"))
            graphChanged = true;
        else
        if(attribute.equals("ui.stylesheet") || attribute.equals("stylesheet"))
        {
            if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD || event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE)
            {
                if(newValue instanceof String)
                    try
                    {
                        styleSheet.load((String)newValue);
                        graphChanged = true;
                    }
                    catch(Exception e)
                    {
                        logger.log(Level.WARNING, String.format("Error while parsing style sheet for graph '%s'.", new Object[] {
                            getId()
                        }), e);
                    }
                else
                    logger.warning(String.format("Error with stylesheet specification what to do with '%s'.", new Object[] {
                        newValue
                    }));
            } else
            {
                styleSheet.clear();
                graphChanged = true;
            }
        } else
        if(attribute.startsWith("ui.sprite."))
        {
            spriteAttribute(event, null, attribute, newValue);
            graphChanged = true;
        }
        listeners.sendAttributeChangedEvent(getId(), org.graphstream.stream.SourceBase.ElementType.GRAPH, attribute, event, oldValue, newValue);
    }

    public void printConnectivity()
    {
        Iterator keys = connectivity.keySet().iterator();
        System.err.printf("Graphic graph connectivity:%n", new Object[0]);
        for(; keys.hasNext(); System.err.printf("%n", new Object[0]))
        {
            GraphicNode node = (GraphicNode)keys.next();
            System.err.printf("    [%s] -> ", new Object[] {
                node.getId()
            });
            Iterable edges = (Iterable)connectivity.get(node);
            GraphicEdge edge;
            for(Iterator i$ = edges.iterator(); i$.hasNext(); System.err.printf(" (%s %d)", new Object[] {
    edge.getId(), Integer.valueOf(edge.getMultiIndex())
}))
                edge = (GraphicEdge)i$.next();

        }

    }

    public void elementStyleChanged(Element element, StyleGroup oldStyle, StyleGroup style)
    {
        if(element instanceof GraphicElement)
        {
            GraphicElement ge = (GraphicElement)element;
            ge.style = style;
            graphChanged = true;
        } else
        if(element instanceof GraphicGraph)
        {
            GraphicGraph gg = (GraphicGraph)element;
            gg.style = style;
            graphChanged = true;
        } else
        {
            throw new RuntimeException("WTF ?");
        }
    }

    public void styleChanged(StyleGroup stylegroup)
    {
    }

    public Iterable getEachEdge()
    {
        return styleGroups.edges();
    }

    public Iterable getEachNode()
    {
        return styleGroups.nodes();
    }

    public Collection getNodeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getNodeIterator();
            }

            public int size()
            {
                return getNodeCount();
            }

            final GraphicGraph this$0;

            
            {
                this$0 = GraphicGraph.this;
                super();
            }
        }
;
    }

    public Collection getEdgeSet()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return getEdgeIterator();
            }

            public int size()
            {
                return getEdgeCount();
            }

            final GraphicGraph this$0;

            
            {
                this$0 = GraphicGraph.this;
                super();
            }
        }
;
    }

    public Iterator iterator()
    {
        return styleGroups.getNodeIterator();
    }

    public void addSink(Sink listener)
    {
        listeners.addSink(listener);
    }

    public void removeSink(Sink listener)
    {
        listeners.removeSink(listener);
    }

    public void addAttributeSink(AttributeSink listener)
    {
        listeners.addAttributeSink(listener);
    }

    public void removeAttributeSink(AttributeSink listener)
    {
        listeners.removeAttributeSink(listener);
    }

    public void addElementSink(ElementSink listener)
    {
        listeners.addElementSink(listener);
    }

    public void removeElementSink(ElementSink listener)
    {
        listeners.removeElementSink(listener);
    }

    public Iterable attributeSinks()
    {
        return listeners.attributeSinks();
    }

    public Iterable elementSinks()
    {
        return listeners.elementSinks();
    }

    public Edge addEdge(String id, String from, String to)
        throws IdAlreadyInUseException, ElementNotFoundException
    {
        return addEdge(id, from, to, false);
    }

    public Edge addEdge(String id, String from, String to, boolean directed)
        throws IdAlreadyInUseException, ElementNotFoundException
    {
        GraphicEdge edge = (GraphicEdge)styleGroups.getEdge(id);
        if(edge == null)
        {
            GraphicNode n1 = (GraphicNode)styleGroups.getNode(from);
            GraphicNode n2 = (GraphicNode)styleGroups.getNode(to);
            if(n1 == null)
                throw new ElementNotFoundException("node \"%s\"", new Object[] {
                    from
                });
            if(n2 == null)
                throw new ElementNotFoundException("node \"%s\"", new Object[] {
                    to
                });
            edge = new GraphicEdge(id, n1, n2, directed, null);
            styleGroups.addElement(edge);
            List l1 = (List)connectivity.get(n1);
            List l2 = (List)connectivity.get(n2);
            if(l1 == null)
            {
                l1 = new ArrayList();
                connectivity.put(n1, l1);
            }
            if(l2 == null)
            {
                l2 = new ArrayList();
                connectivity.put(n2, l2);
            }
            l1.add(edge);
            l2.add(edge);
            edge.countSameEdges(l1);
            graphChanged = true;
            listeners.sendEdgeAdded(id, from, to, directed);
        }
        return edge;
    }

    public Node addNode(String id)
        throws IdAlreadyInUseException
    {
        GraphicNode node = (GraphicNode)styleGroups.getNode(id);
        if(node == null)
        {
            node = new GraphicNode(this, id, null);
            styleGroups.addElement(node);
            graphChanged = true;
            listeners.sendNodeAdded(id);
        }
        return node;
    }

    public void clear()
    {
        listeners.sendGraphCleared();
        clearAttributesWithNoEvent();
        connectivity.clear();
        styleGroups.clear();
        styleSheet.clear();
        step = 0.0D;
        graphChanged = true;
        styleGroups.addElement(this);
        style = styleGroups.getStyleFor(this);
    }

    public Edge removeEdge(String id)
        throws ElementNotFoundException
    {
        GraphicEdge edge = (GraphicEdge)styleGroups.getEdge(id);
        if(edge != null)
        {
            listeners.sendEdgeRemoved(id);
            if(connectivity.get(edge.from) != null)
                ((List)connectivity.get(edge.from)).remove(edge);
            if(connectivity.get(edge.to) != null)
                ((List)connectivity.get(edge.to)).remove(edge);
            styleGroups.removeElement(edge);
            edge.removed();
            graphChanged = true;
        }
        return edge;
    }

    public Edge removeEdge(String from, String to)
        throws ElementNotFoundException
    {
label0:
        {
            GraphicNode node0 = (GraphicNode)styleGroups.getNode(from);
            GraphicNode node1 = (GraphicNode)styleGroups.getNode(to);
            if(node0 == null || node1 == null)
                break label0;
            Collection edges0 = (Collection)connectivity.get(node0);
            Collection edges1 = (Collection)connectivity.get(node1);
            Iterator i$ = edges0.iterator();
            GraphicEdge edge0;
label1:
            do
            {
                if(i$.hasNext())
                {
                    edge0 = (GraphicEdge)i$.next();
                    Iterator i$ = edges1.iterator();
                    GraphicEdge edge1;
                    do
                    {
                        if(!i$.hasNext())
                            continue label1;
                        edge1 = (GraphicEdge)i$.next();
                    } while(edge0 != edge1);
                    break;
                }
                break label0;
            } while(true);
            removeEdge(edge0.getId());
            return edge0;
        }
        return null;
    }

    public Node removeNode(String id)
        throws ElementNotFoundException
    {
        GraphicNode node = (GraphicNode)styleGroups.getNode(id);
        if(node != null)
        {
            listeners.sendNodeRemoved(id);
            if(connectivity.get(node) != null)
            {
                List l = new ArrayList((Collection)connectivity.get(node));
                GraphicEdge edge;
                for(Iterator i$ = l.iterator(); i$.hasNext(); removeEdge(edge.getId()))
                    edge = (GraphicEdge)i$.next();

                connectivity.remove(node);
            }
            styleGroups.removeElement(node);
            node.removed();
            graphChanged = true;
        }
        return node;
    }

    public Viewer display()
    {
        throw new RuntimeException("GraphicGraph is used by display() and cannot recursively define display()");
    }

    public Viewer display(boolean autoLayout)
    {
        throw new RuntimeException("GraphicGraph is used by display() and cannot recursively define display()");
    }

    public void stepBegins(double step)
    {
        listeners.sendStepBegins(step);
        this.step = step;
    }

    public EdgeFactory edgeFactory()
    {
        throw new RuntimeException("GraphicGraph does not support EdgeFactory");
    }

    public int getEdgeCount()
    {
        return styleGroups.getEdgeCount();
    }

    public Iterator getEdgeIterator()
    {
        return styleGroups.getEdgeIterator();
    }

    public int getNodeCount()
    {
        return styleGroups.getNodeCount();
    }

    public int getSpriteCount()
    {
        return styleGroups.getSpriteCount();
    }

    public Iterator getNodeIterator()
    {
        return styleGroups.getNodeIterator();
    }

    public Iterator getSpriteIterator()
    {
        return styleGroups.getSpriteIterator();
    }

    public Iterable spriteSet()
    {
        return styleGroups.sprites();
    }

    public boolean isAutoCreationEnabled()
    {
        return false;
    }

    public NodeFactory nodeFactory()
    {
        throw new RuntimeException("GraphicGraph does not support NodeFactory");
    }

    public void setAutoCreate(boolean on)
    {
        throw new RuntimeException("GraphicGraph does not support auto-creation");
    }

    public boolean isStrict()
    {
        return false;
    }

    public void setStrict(boolean on)
    {
        throw new RuntimeException("GraphicGraph does not support strict checking");
    }

    public boolean nullAttributesAreErrors()
    {
        return nullAttrError;
    }

    public void setNullAttributesAreErrors(boolean on)
    {
        nullAttrError = on;
    }

    public void setEdgeFactory(EdgeFactory ef)
    {
        throw new RuntimeException("you cannot change the edge factory for graphic graphs !");
    }

    public void setNodeFactory(NodeFactory nf)
    {
        throw new RuntimeException("you cannot change the node factory for graphic graphs !");
    }

    public void read(String filename)
        throws IOException
    {
        throw new RuntimeException("GraphicGraph does not support I/O");
    }

    public void read(FileSource input, String filename)
        throws IOException
    {
        throw new RuntimeException("GraphicGraph does not support I/O");
    }

    public void write(FileSink output, String filename)
        throws IOException
    {
        throw new RuntimeException("GraphicGraph does not support I/O");
    }

    public void write(String filename)
        throws IOException
    {
        throw new RuntimeException("GraphicGraph does not support I/O");
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        listeners.edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        listeners.edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        listeners.graphAttributeAdded(sourceId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        listeners.graphAttributeRemoved(sourceId, timeId, attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        listeners.nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        listeners.nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        listeners.nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        listeners.edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        listeners.edgeRemoved(sourceId, timeId, edgeId);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        listeners.graphCleared(sourceId, timeId);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        listeners.nodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        listeners.nodeRemoved(sourceId, timeId, nodeId);
    }

    public void stepBegins(String sourceId, long timeId, double time)
    {
        listeners.sendStepBegins(sourceId, timeId, time);
        stepBegins(time);
    }

    protected void spriteAttribute(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, Element element, String attribute, Object value)
    {
        String spriteId = attribute.substring(10);
        int pos = spriteId.indexOf('.');
        String attr = null;
        if(pos > 0)
        {
            attr = spriteId.substring(pos + 1);
            spriteId = spriteId.substring(0, pos);
        }
        if(attr == null)
            addOrChangeSprite(event, element, spriteId, value);
        else
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD)
        {
            GraphicSprite sprite = styleGroups.getSprite(spriteId);
            if(sprite == null)
            {
                addOrChangeSprite(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, element, spriteId, null);
                sprite = styleGroups.getSprite(spriteId);
            }
            sprite.addAttribute(attr, new Object[] {
                value
            });
        } else
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE)
        {
            GraphicSprite sprite = styleGroups.getSprite(spriteId);
            if(sprite == null)
            {
                addOrChangeSprite(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, element, spriteId, null);
                sprite = styleGroups.getSprite(spriteId);
            }
            sprite.changeAttribute(attr, new Object[] {
                value
            });
        } else
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE)
        {
            GraphicSprite sprite = styleGroups.getSprite(spriteId);
            if(sprite != null)
                sprite.removeAttribute(attr);
        }
    }

    protected void addOrChangeSprite(org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, Element element, String spriteId, Object value)
    {
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD || event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE)
        {
            GraphicSprite sprite = styleGroups.getSprite(spriteId);
            if(sprite == null)
                sprite = addSprite_(spriteId);
            if(element != null)
                if(element instanceof GraphicNode)
                    sprite.attachToNode((GraphicNode)element);
                else
                if(element instanceof GraphicEdge)
                    sprite.attachToEdge((GraphicEdge)element);
            if(value != null && !(value instanceof Boolean))
                positionSprite(sprite, value);
        } else
        if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE)
            if(element == null)
            {
                if(styleGroups.getSprite(spriteId) != null)
                    removeSprite_(spriteId);
            } else
            {
                GraphicSprite sprite = styleGroups.getSprite(spriteId);
                if(sprite != null)
                    sprite.detach();
            }
    }

    public GraphicSprite addSprite(String id)
    {
        String prefix = String.format("ui.sprite.%s", new Object[] {
            id
        });
        logger.info(String.format("Added sprite %s.", new Object[] {
            id
        }));
        addAttribute(prefix, new Object[] {
            Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(0)
        });
        GraphicSprite s = styleGroups.getSprite(id);
        if(!$assertionsDisabled && s == null)
            throw new AssertionError();
        else
            return s;
    }

    protected GraphicSprite addSprite_(String id)
    {
        GraphicSprite s = new GraphicSprite(id, this);
        styleGroups.addElement(s);
        graphChanged = true;
        return s;
    }

    public void removeSprite(String id)
    {
        String prefix = String.format("ui.sprite.%s", new Object[] {
            id
        });
        removeAttribute(prefix);
    }

    protected GraphicSprite removeSprite_(String id)
    {
        GraphicSprite sprite = styleGroups.getSprite(id);
        if(sprite != null)
        {
            sprite.detach();
            styleGroups.removeElement(sprite);
            sprite.removed();
            graphChanged = true;
        }
        return sprite;
    }

    protected void positionSprite(GraphicSprite sprite, Object value)
    {
        if(value instanceof Object[])
        {
            Object values[] = (Object[])(Object[])value;
            if(values.length == 4)
            {
                if((values[0] instanceof Number) && (values[1] instanceof Number) && (values[2] instanceof Number) && (values[3] instanceof org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units))
                    sprite.setPosition(((Number)values[0]).doubleValue(), ((Number)values[1]).doubleValue(), ((Number)values[2]).doubleValue(), (org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units)values[3]);
                else
                    logger.warning("Cannot parse values[4] for sprite position.");
            } else
            if(values.length == 3)
            {
                if((values[0] instanceof Number) && (values[1] instanceof Number) && (values[2] instanceof Number))
                    sprite.setPosition(((Number)values[0]).doubleValue(), ((Number)values[1]).doubleValue(), ((Number)values[2]).doubleValue(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU);
                else
                    logger.warning("Cannot parse values[3] for sprite position.");
            } else
            if(values.length == 1)
            {
                if(values[0] instanceof Number)
                    sprite.setPosition(((Number)values[0]).doubleValue());
                else
                    logger.warning("Sprite position percent is not a number.");
            } else
            {
                logger.warning(String.format("Cannot transform value '%s' (length=%d) into a position%n", new Object[] {
                    Arrays.toString(values), Integer.valueOf(values.length)
                }));
            }
        } else
        if(value instanceof Number)
            sprite.setPosition(((Number)value).doubleValue());
        else
        if(value instanceof Value)
            sprite.setPosition(((Value)value).value);
        else
        if(value instanceof Values)
        {
            sprite.setPosition((Values)value);
        } else
        {
            if(value == null)
                throw new RuntimeException("What do you expect with a null value ?");
            logger.warning(String.format("Cannot place sprite with posiiton '%s' (instance of %s)%n", new Object[] {
                value, value.getClass().getName()
            }));
        }
    }

    public void clearAttributeSinks()
    {
        listeners.clearAttributeSinks();
    }

    public void clearElementSinks()
    {
        listeners.clearElementSinks();
    }

    public void clearSinks()
    {
        listeners.clearSinks();
    }

    public Edge addEdge(String id, int index1, int index2)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge addEdge(String id, int fromIndex, int toIndex, boolean directed)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge addEdge(String id, Node node1, Node node2)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge addEdge(String id, Node from, Node to, boolean directed)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge getEdge(int index)
        throws IndexOutOfBoundsException
    {
        throw new RuntimeException("not implemented !");
    }

    public Node getNode(int index)
        throws IndexOutOfBoundsException
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge removeEdge(int index)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge removeEdge(int fromIndex, int toIndex)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge removeEdge(Node node1, Node node2)
    {
        throw new RuntimeException("not implemented !");
    }

    public Edge removeEdge(Edge edge)
    {
        throw new RuntimeException("not implemented !");
    }

    public Node removeNode(int index)
    {
        throw new RuntimeException("not implemented !");
    }

    public Node removeNode(Node node)
    {
        throw new RuntimeException("not implemented !");
    }

    public void replay()
    {
        Iterator i$;
        if(getAttributeKeySet() != null)
        {
            String key;
            for(i$ = getAttributeKeySet().iterator(); i$.hasNext(); listeners.sendGraphAttributeAdded(id, key, getAttribute(key)))
                key = (String)i$.next();

        }
        i$ = iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node node = (Node)i$.next();
            listeners.sendNodeAdded(id, node.getId());
            if(node.getAttributeKeySet() != null)
            {
                Iterator i$ = node.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    listeners.sendNodeAttributeAdded(id, node.getId(), key, node.getAttribute(key));
                }
            }
        } while(true);
        i$ = getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            listeners.sendEdgeAdded(id, edge.getId(), edge.getSourceNode().getId(), edge.getTargetNode().getId(), edge.isDirected());
            if(edge.getAttributeKeySet() != null)
            {
                Iterator i$ = edge.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    listeners.sendEdgeAttributeAdded(id, edge.getId(), key, edge.getAttribute(key));
                }
            }
        } while(true);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/graphicGraph/GraphicGraph.getSimpleName());
    protected StyleSheet styleSheet;
    protected StyleGroupSet styleGroups;
    protected final Map connectivity = new HashMap();
    public StyleGroup style;
    public double step;
    public boolean graphChanged;
    protected boolean boundsChanged;
    protected Point3 hi;
    protected Point3 lo;
    protected GraphListeners listeners;
    protected boolean nullAttrError;
    protected boolean feedbackXYZ;
    static final boolean $assertionsDisabled = !org/graphstream/ui/graphicGraph/GraphicGraph.desiredAssertionStatus();

}
