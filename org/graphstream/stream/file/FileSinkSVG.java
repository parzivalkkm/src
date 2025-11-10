// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkSVG.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.stylesheet.Rule;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheet;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkSVG extends FileSinkBase
{
    protected static final class What extends Enum
    {

        public static What[] values()
        {
            return (What[])$VALUES.clone();
        }

        public static What valueOf(String name)
        {
            return (What)Enum.valueOf(org/graphstream/stream/file/FileSinkSVG$What, name);
        }

        public static final What NODE;
        public static final What EDGE;
        public static final What OTHER;
        private static final What $VALUES[];

        static 
        {
            NODE = new What("NODE", 0);
            EDGE = new What("EDGE", 1);
            OTHER = new What("OTHER", 2);
            $VALUES = (new What[] {
                NODE, EDGE, OTHER
            });
        }

        private What(String s, int i)
        {
            super(s, i);
        }
    }


    public FileSinkSVG()
    {
        nodePos = new HashMap();
    }

    public void end()
        throws IOException
    {
        if(out != null)
        {
            out.flush();
            out.close();
            out = null;
        }
    }

    protected void outputHeader()
        throws IOException
    {
        out = (PrintWriter)output;
        out.printf("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>%n", new Object[0]);
        out.printf("<svg xmlns:svg=\"http://www.w3.org/2000/svg\" width=\"100%%\" height=\"100%%\">%n", new Object[0]);
    }

    protected void outputEndOfFile()
        throws IOException
    {
        outputNodes();
        out.printf("</svg>%n", new Object[0]);
    }

    public void edgeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void edgeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void graphAttributeAdded(String s, long l, String s1, Object obj)
    {
    }

    public void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
    {
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        setNodePos(nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        setNodePos(nodeId, attribute, newValue);
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        Point3 p0 = (Point3)nodePos.get(fromNodeId);
        Point3 p1 = (Point3)nodePos.get(toNodeId);
        if(p0 != null && p1 != null)
        {
            out.printf("  <g id=\"%s\">%n", new Object[] {
                edgeId
            });
            out.printf("    <line x1=\"%f\" y1=\"%f\" x2=\"%f\" y2=\"%f\"/>%n", new Object[] {
                Double.valueOf(p0.x), Double.valueOf(p0.y), Double.valueOf(p1.x), Double.valueOf(p1.y)
            });
            out.printf("  </g>%n", new Object[0]);
        }
    }

    public void edgeRemoved(String s, long l, String s1)
    {
    }

    public void graphCleared(String s, long l)
    {
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        nodePos.put(nodeId, new Point3());
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        nodePos.remove(nodeId);
    }

    public void stepBegins(String s, long l, double d)
    {
    }

    protected void setNodePos(String nodeId, String attribute, Object value)
    {
        Point3 p = (Point3)nodePos.get(nodeId);
        if(p == null)
        {
            p = new Point3((float)Math.random(), (float)Math.random(), 0.0D);
            nodePos.put(nodeId, p);
        }
        if(attribute.equals("x"))
        {
            if(value instanceof Number)
                p.x = ((Number)value).floatValue();
        } else
        if(attribute.equals("y"))
        {
            if(value instanceof Number)
                p.y = ((Number)value).floatValue();
        } else
        if(attribute.equals("z"))
        {
            if(value instanceof Number)
                p.z = ((Number)value).floatValue();
        } else
        if(attribute.equals("xy"))
        {
            if(value instanceof Object[])
            {
                Object xy[] = (Object[])(Object[])value;
                if(xy.length > 1)
                {
                    p.x = ((Number)xy[0]).floatValue();
                    p.y = ((Number)xy[1]).floatValue();
                }
            }
        } else
        if(attribute.equals("xyz") && (value instanceof Object[]))
        {
            Object xyz[] = (Object[])(Object[])value;
            if(xyz.length > 1)
            {
                p.x = ((Number)xyz[0]).floatValue();
                p.y = ((Number)xyz[1]).floatValue();
            }
            if(xyz.length > 2)
                p.z = ((Number)xyz[2]).floatValue();
        }
    }

    protected void outputStyle(String styleSheet)
    {
        String style = null;
        if(styleSheet != null)
        {
            StyleSheet ssheet = new StyleSheet();
            try
            {
                if(styleSheet.startsWith("url("))
                {
                    styleSheet = styleSheet.substring(5);
                    int pos = styleSheet.lastIndexOf(')');
                    styleSheet = styleSheet.substring(0, pos);
                    ssheet.parseFromFile(styleSheet);
                } else
                {
                    ssheet.parseFromString(styleSheet);
                }
                style = styleSheetToSVG(ssheet);
            }
            catch(IOException e)
            {
                e.printStackTrace();
                Object obj = null;
            }
        }
        if(style == null)
            style = "circle { fill: grey; stroke: none; } line { stroke-width: 1; stroke: black; }";
        out.printf("<defs><style type=\"text/css\"><![CDATA[%n", new Object[0]);
        out.printf("    %s%n", new Object[] {
            style
        });
        out.printf("]]></style></defs>%n", new Object[0]);
    }

    protected void outputNodes()
    {
        for(Iterator keys = nodePos.keySet().iterator(); keys.hasNext(); out.printf("  </g>%n", new Object[0]))
        {
            String key = (String)keys.next();
            Point3 pos = (Point3)nodePos.get(key);
            out.printf("  <g id=\"%s\">%n", new Object[] {
                key
            });
            out.printf("    <circle cx=\"%f\" cy=\"%f\" r=\"4\"/>%n", new Object[] {
                Double.valueOf(pos.x), Double.valueOf(pos.y)
            });
        }

    }

    protected String styleSheetToSVG(StyleSheet sheet)
    {
        StringBuilder out = new StringBuilder();
        addRule(out, sheet.getDefaultGraphRule());
        return out.toString();
    }

    protected void addRule(StringBuilder stringbuilder, Rule rule1)
    {
    }

    protected PrintWriter out;
    protected HashMap nodePos;
}
