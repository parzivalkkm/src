// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PajekContext.java

package org.graphstream.stream.file.pajek;

import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.file.FileSourcePajek;
import org.graphstream.util.parser.ParseException;
import org.graphstream.util.parser.Token;

// Referenced classes of package org.graphstream.stream.file.pajek:
//            NodeGraphics, EdgeMatrix, EdgeGraphics

public class PajekContext
{

    public PajekContext(FileSourcePajek pajek)
    {
        directed = false;
        weightAttributeName = "weight";
        this.pajek = pajek;
        sourceId = String.format("<Pajek stream %d>", new Object[] {
            Long.valueOf(System.currentTimeMillis())
        });
    }

    protected void setDirected(boolean on)
    {
        directed = on;
    }

    protected int addNodes(Token nb)
        throws ParseException
    {
        int n = getInt(nb);
        for(int i = 1; i <= n; i++)
            pajek.sendNodeAdded(sourceId, String.format("%d", new Object[] {
                Integer.valueOf(i)
            }));

        return n;
    }

    protected void addGraphAttribute(String attr, String value)
    {
        pajek.sendAttributeChangedEvent(sourceId, sourceId, org.graphstream.stream.SourceBase.ElementType.GRAPH, attr, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    protected void addNodeLabel(String nb, String label)
    {
        pajek.sendAttributeChangedEvent(sourceId, nb, org.graphstream.stream.SourceBase.ElementType.NODE, "ui.label", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, label);
    }

    protected void addNodeGraphics(String id, NodeGraphics graphics)
    {
        pajek.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, "ui.style", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, graphics.getStyle());
    }

    protected void addNodePosition(String id, Token x, Token y, Token z)
        throws ParseException
    {
        Object pos[] = new Object[3];
        pos[0] = Double.valueOf(getReal(x));
        pos[1] = Double.valueOf(getReal(y));
        pos[2] = Double.valueOf(z == null ? 0.0D : Double.valueOf(getReal(z)).doubleValue());
        pajek.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.NODE, "xyz", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, ((Object) (pos)));
    }

    protected String addEdge(String src, String trg)
    {
        String id = String.format("%s_%s_%d", new Object[] {
            src, trg, Long.valueOf((long)(Math.random() * 100000D) + System.currentTimeMillis())
        });
        pajek.sendEdgeAdded(sourceId, id, src, trg, directed);
        return id;
    }

    protected void addEdges(EdgeMatrix mat)
    {
        int size = mat.size();
        int edgeid = 0;
        for(int line = 0; line < size; line++)
        {
            for(int col = 0; col < size; col++)
            {
                if(!mat.hasEdge(line, col))
                    continue;
                String id = String.format("%d_%d_%d", new Object[] {
                    Integer.valueOf(line + 1), Integer.valueOf(col + 1), Integer.valueOf(edgeid++)
                });
                if(mat.hasEdge(col, line))
                {
                    pajek.sendEdgeAdded(sourceId, id, String.format("%d", new Object[] {
                        Integer.valueOf(line + 1)
                    }), String.format("%d", new Object[] {
                        Integer.valueOf(col + 1)
                    }), false);
                    mat.set(col, line, false);
                } else
                {
                    pajek.sendEdgeAdded(sourceId, id, String.format("%d", new Object[] {
                        Integer.valueOf(line + 1)
                    }), String.format("%d", new Object[] {
                        Integer.valueOf(col + 1)
                    }), true);
                }
            }

        }

    }

    protected void addEdgeWeight(String id, Token nb)
        throws ParseException
    {
        pajek.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, weightAttributeName, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, Double.valueOf(getReal(nb)));
    }

    protected void addEdgeGraphics(String id, EdgeGraphics graphics)
    {
        pajek.sendAttributeChangedEvent(sourceId, id, org.graphstream.stream.SourceBase.ElementType.EDGE, "ui.style", org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, graphics.getStyle());
    }

    protected static int getInt(Token nb)
        throws ParseException
    {
        try
        {
            return Integer.parseInt(nb.image);
        }
        catch(Exception e)
        {
            throw new ParseException(String.format("%d:%d: %s not an integer", new Object[] {
                Integer.valueOf(nb.beginLine), Integer.valueOf(nb.beginColumn), nb.image
            }));
        }
    }

    protected static double getReal(Token nb)
        throws ParseException
    {
        try
        {
            return Double.parseDouble(nb.image);
        }
        catch(Exception e)
        {
            throw new ParseException(String.format("%d:%d: %s not a real", new Object[] {
                Integer.valueOf(nb.beginLine), Integer.valueOf(nb.beginColumn), nb.image
            }));
        }
    }

    public static String toColorValue(Token R, Token G, Token B)
        throws ParseException
    {
        double r = getReal(R);
        double g = getReal(G);
        double b = getReal(B);
        return String.format("rgb(%d, %d, %d)", new Object[] {
            Integer.valueOf((int)(r * 255D)), Integer.valueOf((int)(g * 255D)), Integer.valueOf((int)(b * 255D))
        });
    }

    FileSourcePajek pajek;
    String sourceId;
    protected boolean directed;
    protected String weightAttributeName;
}
