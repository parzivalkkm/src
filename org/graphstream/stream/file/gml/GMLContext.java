// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLContext.java

package org.graphstream.stream.file.gml;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.Set;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.file.FileSourceGML;

// Referenced classes of package org.graphstream.stream.file.gml:
//            KeyValues, Graphics

public class GMLContext
{

    GMLContext(FileSourceGML gml)
    {
        nextStep = null;
        inGraph = false;
        edgeid = 0L;
        this.gml = gml;
        sourceId = String.format("<GML stream %d>", new Object[] {
            Long.valueOf(System.currentTimeMillis())
        });
    }

    void handleKeyValues(KeyValues kv)
        throws IOException
    {
        if(nextStep != null)
        {
            insertKeyValues(nextStep);
            nextStep = null;
        }
        try
        {
            if(kv != null)
                insertKeyValues(kv);
        }
        catch(IOException e)
        {
            throw new IOException(e);
        }
    }

    void setNextStep(KeyValues kv)
    {
        nextStep = kv;
    }

    public void setDirected(boolean on)
    {
        directed = on;
    }

    void setIsInGraph(boolean on)
    {
        inGraph = on;
    }

    public void addNodeOrEdge(String element, KeyValues kv)
    {
        System.err.printf("adding %s %n", new Object[] {
            element
        });
    }

    protected void insertKeyValues(KeyValues kv)
        throws IOException
    {
        if(kv.key != null)
            if(inGraph)
            {
                if(kv.key.equals("node") || kv.key.equals("add-node"))
                    handleAddNode(kv);
                else
                if(kv.key.equals("edge") || kv.key.equals("add-edge"))
                    handleAddEdge(kv);
                else
                if(kv.key.equals("del-node") || kv.key.equals("-node"))
                    handleDelNode(kv);
                else
                if(kv.key.equals("del-edge") || kv.key.equals("-edge"))
                    handleDelEdge(kv);
                else
                if(kv.key.equals("change-node") || kv.key.equals("+node"))
                    handleChangeNode(kv);
                else
                if(kv.key.equals("change-edge") || kv.key.equals("+edge"))
                    handleChangeEdge(kv);
                else
                if(kv.key.equals("step"))
                    handleStep(kv);
                else
                if(kv.key.equals("directed"))
                    setDirected(getBoolean(kv.get("directed")));
                else
                if(kv.key.startsWith("-"))
                    gml.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, kv.key.substring(1), org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
                else
                    gml.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, kv.key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, compositeAttribute(kv));
            } else
            if(kv.key.startsWith("-"))
                gml.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, kv.key.substring(1), org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
            else
                gml.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, kv.key, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, compositeAttribute(kv));
    }

    protected Object compositeAttribute(KeyValues kv)
    {
        if(kv.size() < 2)
            return kv.get(kv.key);
        else
            return kv;
    }

    protected void handleAddNode(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("node");
        if(thing == null)
            thing = kv.get("add-node");
        if(thing == null)
            kv.error("expecting a node or add-node token here");
        if(thing instanceof String)
        {
            String id = (String)thing;
            gml.sendNodeAdded(sourceId, id);
        } else
        if(thing instanceof KeyValues)
        {
            KeyValues node = (KeyValues)thing;
            String id = node.reqStringOrNumber("id");
            gml.sendNodeAdded(sourceId, id);
            handleNodeAttributes(id, node);
        } else
        {
            kv.error("unknown token type");
        }
    }

    protected void handleAddEdge(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("edge");
        if(thing == null)
            thing = kv.get("add-edge");
        if(thing == null)
            kv.error("expecting a edge or add-edge token here");
        if(!(thing instanceof KeyValues))
            kv.error("expecting a set of values for the new edge");
        KeyValues edge = (KeyValues)thing;
        String id = edge.optString("id");
        String src = edge.reqStringOrNumber("source");
        String trg = edge.reqStringOrNumber("target");
        if(id == null)
            id = String.format("%s_%s_%d", new Object[] {
                src, trg, Long.valueOf(edgeid++)
            });
        String dir = edge.optString("directed");
        boolean directed = this.directed;
        if(dir != null)
            directed = getBoolean(dir);
        gml.sendEdgeAdded(sourceId, id, src, trg, directed);
        handleEdgeAttributes(id, edge);
    }

    protected void handleDelNode(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("del-node");
        if(thing == null)
            thing = kv.get("-node");
        if(thing == null)
            kv.error("expecting a del-node or -node token here");
        if(thing instanceof String)
        {
            String id = (String)thing;
            gml.sendNodeRemoved(sourceId, id);
        } else
        if(thing instanceof KeyValues)
        {
            KeyValues node = (KeyValues)thing;
            String id = node.reqString("id");
            gml.sendNodeRemoved(sourceId, id);
        } else
        {
            kv.error("unknown token type");
        }
    }

    protected void handleDelEdge(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("del-edge");
        if(thing == null)
            thing = kv.get("-edge");
        if(thing == null)
            kv.error("expecting a del-edge or -edge token here");
        if(thing instanceof String)
        {
            String id = (String)thing;
            gml.sendEdgeRemoved(sourceId, id);
        } else
        if(thing instanceof KeyValues)
        {
            KeyValues edge = (KeyValues)thing;
            String id = edge.reqString("id");
            gml.sendEdgeRemoved(sourceId, id);
        } else
        {
            kv.error("unknown token type");
        }
    }

    protected void handleChangeNode(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("change-node");
        if(thing == null)
            thing = kv.get("+node");
        if(thing == null)
            kv.error("expecting a change-node or +node token here");
        if(!(thing instanceof KeyValues))
            kv.error("expecting a set of values");
        KeyValues node = (KeyValues)thing;
        String id = node.reqString("id");
        handleNodeAttributes(id, node);
    }

    protected void handleChangeEdge(KeyValues kv)
        throws IOException
    {
        Object thing = kv.get("change-edge");
        if(thing == null)
            thing = kv.get("+edge");
        if(thing == null)
            kv.error("expecting a change-edge or +edge token here");
        if(!(thing instanceof KeyValues))
            kv.error("expecting a set of values");
        KeyValues edge = (KeyValues)thing;
        String id = edge.reqString("id");
        handleEdgeAttributes(id, edge);
    }

    protected void handleNodeAttributes(String id, KeyValues node)
    {
        Iterator i$ = node.keySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String key = (String)i$.next();
            if(key.startsWith("-"))
            {
                if(key.equals("-label"))
                    key = "-ui.label";
                gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, key.substring(1), org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
            } else
            if(key.equals("graphics") && (node.get("graphics") instanceof KeyValues))
            {
                Graphics graphics = optNodeStyle((KeyValues)node.get("graphics"));
                if(graphics != null)
                {
                    if(graphics.position != null)
                        gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, "xyz", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, ((Object) (graphics.getPosition())));
                    if(graphics.style != null)
                        gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, "ui.style", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, graphics.style);
                }
            } else
            {
                String k = key;
                if(key.equals("label"))
                    k = "ui.label";
                gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, k, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, node.get(key));
            }
        } while(true);
    }

    protected void handleEdgeAttributes(String id, KeyValues edge)
    {
        Iterator i$ = edge.keySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String key = (String)i$.next();
            if(key.startsWith("-"))
            {
                if(key.equals("-label"))
                    key = "-ui.label";
                gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, key.substring(1), org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
            } else
            if(key.equals("graphics") && (edge.get("graphics") instanceof KeyValues))
            {
                Graphics graphics = optEdgeStyle((KeyValues)edge.get("graphics"));
                if(graphics != null && graphics.style != null)
                    gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, "ui.style", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, graphics.style);
            } else
            {
                String k = key;
                if(key.equals("label"))
                    k = "ui.label";
                gml.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, k, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, edge.get(key));
            }
        } while(true);
    }

    protected void handleStep(KeyValues kv)
        throws IOException
    {
        gml.sendStepBegins(sourceId, kv.reqNumber("step"));
    }

    protected Graphics optNodeStyle(KeyValues kv)
    {
        Graphics graphics = null;
        if(kv != null)
        {
            StringBuffer style = new StringBuffer();
            String w = null;
            String h = null;
            String d = null;
            graphics = new Graphics();
            if(kv.get("x") != null)
                graphics.setX(asDouble((String)kv.get("x")));
            if(kv.get("y") != null)
                graphics.setY(asDouble((String)kv.get("y")));
            if(kv.get("z") != null)
                graphics.setZ(asDouble((String)kv.get("z")));
            if(kv.get("w") != null)
                w = (String)kv.get("w");
            if(kv.get("h") != null)
                h = (String)kv.get("h");
            if(kv.get("d") != null)
                d = (String)kv.get("d");
            if(w != null || h != null || d != null)
            {
                int ww = w == null ? 0 : (int)asDouble(w);
                int hh = h == null ? 0 : (int)asDouble(h);
                int dd = d == null ? 0 : (int)asDouble(d);
                style.append(String.format("size: %dpx, %dpx, %dpx; ", new Object[] {
                    Integer.valueOf(ww), Integer.valueOf(hh), Integer.valueOf(dd)
                }));
            }
            if(kv.get("type") != null)
                style.append(String.format("shape: %s; ", new Object[] {
                    asNodeShape((String)kv.get("type"))
                }));
            commonGraphicsAttributes(kv, style);
            graphics.style = style.toString();
        }
        return graphics;
    }

    protected Graphics optEdgeStyle(KeyValues kv)
    {
        Graphics graphics = null;
        if(kv != null)
        {
            StringBuffer style = new StringBuffer();
            String w = null;
            graphics = new Graphics();
            if(kv.get("width") != null)
                w = (String)kv.get("width");
            else
            if(kv.get("w") != null)
                w = (String)kv.get("w");
            if(w != null)
            {
                double ww = w == null ? 0.0D : asDouble(w);
                style.append(String.format("size: %fpx;", new Object[] {
                    Double.valueOf(ww)
                }));
            }
            if(kv.get("type") != null)
                style.append(String.format("shape: %s; ", new Object[] {
                    asEdgeShape((String)kv.get("type"))
                }));
            commonGraphicsAttributes(kv, style);
            graphics.style = style.toString();
        }
        return graphics;
    }

    protected void commonGraphicsAttributes(KeyValues kv, StringBuffer style)
    {
        if(kv.get("fill") != null)
            style.append(String.format("fill-color: %s; ", new Object[] {
                kv.get("fill")
            }));
        if(kv.get("outline") != null)
            style.append(String.format("stroke-color: %s; ", new Object[] {
                kv.get("outline")
            }));
        if(kv.get("outline_width") != null)
            style.append(String.format("stroke-width: %spx; ", new Object[] {
                kv.get("outline_width")
            }));
        if(kv.get("outline") != null || kv.get("outline_width") != null)
            style.append("stroke-mode: plain; ");
        if(kv.get("anchor") != null)
            style.append(String.format("text-alginment: %s; ", new Object[] {
                asTextAlignment((String)kv.get("anchor"))
            }));
        if(kv.get("image") != null)
            style.append(String.format("icon-mode: at-left; icon: %s; ", new Object[] {
                (String)kv.get("image")
            }));
        if(kv.get("arrow") != null)
            style.append(String.format("arrow-shape: %s; ", new Object[] {
                asArrowShape((String)kv.get("arrow"))
            }));
        if(kv.get("font") != null)
            style.append(String.format("font: %s; ", new Object[] {
                (String)kv.get("font")
            }));
    }

    protected double asDouble(String value)
    {
        try
        {
            return Double.parseDouble(value);
        }
        catch(NumberFormatException e)
        {
            return 0.0D;
        }
    }

    protected String asNodeShape(String type)
    {
        if(type.equals("ellipse") || type.equals("oval"))
            return "circle";
        if(type.equals("rectangle") || type.equals("box"))
            return "box";
        if(type.equals("rounded-box"))
            return "rounded-box";
        if(type.equals("cross"))
            return "cross";
        if(type.equals("freeplane"))
            return "freeplane";
        if(type.equals("losange") || type.equals("diamond"))
            return "diamond";
        else
            return "circle";
    }

    protected String asEdgeShape(String type)
    {
        if(type.equals("line"))
            return "line";
        if(type.equals("cubic-curve"))
            return "cubic-curve";
        if(type.equals("angle"))
            return "angle";
        if(type.equals("blob"))
            return "blob";
        if(type.equals("freeplane"))
            return "freeplane";
        else
            return "line";
    }

    protected String asTextAlignment(String anchor)
    {
        if(anchor.equals("c"))
            return "center";
        if(anchor.equals("n"))
            return "above";
        if(anchor.equals("ne"))
            return "at-right";
        if(anchor.equals("e"))
            return "at-right";
        if(anchor.equals("se"))
            return "at-right";
        if(anchor.equals("s"))
            return "under";
        if(anchor.equals("sw"))
            return "at-left";
        if(anchor.equals("w"))
            return "at-left";
        if(anchor.equals("nw"))
            return "at-left";
        else
            return "center";
    }

    protected String asArrowShape(String arrow)
    {
        if(arrow.equals("none"))
            return "none";
        if(arrow.equals("last"))
            return "arrow";
        else
            return "none";
    }

    protected boolean getBoolean(Object bool)
    {
        if(bool instanceof String)
            return bool.equals("1") || bool.equals("true") || bool.equals("yes") || bool.equals("y");
        if(bool instanceof Number)
            return ((Number)bool).doubleValue() != 0.0D;
        else
            return false;
    }

    FileSourceGML gml;
    String sourceId;
    boolean directed;
    protected KeyValues nextStep;
    boolean inGraph;
    protected long edgeid;
}
