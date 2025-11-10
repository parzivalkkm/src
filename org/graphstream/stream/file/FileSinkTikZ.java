// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkTikZ.java

package org.graphstream.stream.file;

import java.awt.Color;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.util.*;
import java.util.logging.Logger;
import org.graphstream.graph.*;
import org.graphstream.stream.GraphReplay;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.layout.springbox.implementations.SpringBox;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkTikZ extends FileSinkBase
{
    protected class PointsWrapper
    {

        public void setElement(Element e)
        {
            if(e.hasArray("ui.points"))
                points = e.getArray("ui.points");
            else
                points = null;
        }

        public boolean check()
        {
            if(points == null)
                return false;
            for(int i = 0; i < points.length; i++)
                if(!(points[i] instanceof Point3) && !points[i].getClass().isArray())
                    return false;

            return true;
        }

        public int getPointsCount()
        {
            return points != null ? points.length : 0;
        }

        public double getX(int i)
        {
            if(points == null || i >= points.length)
                return (0.0D / 0.0D);
            Object p = points[i];
            if(p instanceof Point3)
                return ((Point3)p).x;
            Object x = Array.get(p, 0);
            if(x instanceof Number)
                return ((Number)x).doubleValue();
            else
                return Array.getDouble(p, 0);
        }

        public double getY(int i)
        {
            if(i >= points.length)
                return (0.0D / 0.0D);
            Object p = points[i];
            if(p instanceof Point3)
                return ((Point3)p).y;
            Object y = Array.get(p, 0);
            if(y instanceof Number)
                return ((Number)y).doubleValue();
            else
                return Array.getDouble(p, 1);
        }

        Object points[];
        final FileSinkTikZ this$0;

        PointsWrapper()
        {
            this$0 = FileSinkTikZ.this;
            super();
        }
    }


    protected static String formatId(String id)
    {
        return (new StringBuilder()).append("node").append(id.replaceAll("\\W", "_")).toString();
    }

    public FileSinkTikZ()
    {
        colors = new HashMap();
        classes = new HashMap();
        classNames = new HashMap();
        classIndex = 0;
        colorIndex = 0;
        width = (0.0D / 0.0D);
        height = (0.0D / 0.0D);
        layout = false;
        css = null;
        minSize = 0.0D;
        maxSize = 0.0D;
        displayMinSize = 2D;
        displayMaxSize = 10D;
        l = Locale.ROOT;
        buffer = new GraphicGraph("tikz-buffer");
    }

    public double getWidth()
    {
        return width;
    }

    public void setWidth(double width)
    {
        this.width = width;
    }

    public double getHeight()
    {
        return height;
    }

    public void setHeight(double height)
    {
        this.height = height;
    }

    public void setDisplaySize(double min, double max)
    {
        displayMinSize = min;
        displayMaxSize = max;
    }

    public void setCSS(String css)
    {
        this.css = css;
    }

    public void setLayout(boolean layout)
    {
        this.layout = layout;
    }

    protected double getNodeX(Node n)
    {
        if(n.hasAttribute("xyz"))
            return ((Number)(Number)n.getArray("xyz")[0]).doubleValue();
        if(n.hasAttribute("x"))
            return n.getNumber("x");
        else
            return (0.0D / 0.0D);
    }

    protected double getNodeY(Node n)
    {
        if(n.hasAttribute("xyz"))
            return ((Number)(Number)n.getArray("xyz")[1]).doubleValue();
        if(n.hasAttribute("y"))
            return n.getNumber("y");
        else
            return (0.0D / 0.0D);
    }

    protected String getNodeStyle(Node n)
    {
        String style = "tikzgsnode";
        if(n instanceof GraphicNode)
        {
            GraphicNode gn = (GraphicNode)n;
            style = (String)classNames.get(gn.style.getId());
            if(gn.style.getFillMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN)
            {
                double uicolor = gn.getNumber("ui.color");
                if(Double.isNaN(uicolor))
                    uicolor = 0.0D;
                int c = gn.style.getFillColorCount();
                int s = 1;
                double d;
                for(d = 1.0D / (double)(c - 1); (double)s * d < uicolor && s < c; s++);
                uicolor -= (double)(s - 1) * d;
                uicolor *= c;
                style = (new StringBuilder()).append(style).append(String.format(Locale.ROOT, ", fill=%s!%d!%s", new Object[] {
                    checkColor(gn.style.getFillColor(0)), Integer.valueOf((int)(uicolor * 100D)), checkColor(gn.style.getFillColor(1))
                })).toString();
            }
            if(gn.style.getSizeMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.DYN_SIZE)
            {
                double uisize = gn.getNumber("ui.size");
                if(Double.isNaN(uisize))
                    uisize = minSize;
                uisize = (uisize - minSize) / (maxSize - minSize);
                uisize = uisize * (displayMaxSize - displayMinSize) + displayMinSize;
                style = (new StringBuilder()).append(style).append(String.format(Locale.ROOT, ", minimum size=%fmm", new Object[] {
                    Double.valueOf(uisize)
                })).toString();
            }
        }
        return style;
    }

    protected String getEdgeStyle(Edge e)
    {
        String style = "tikzgsnode";
        if(e instanceof GraphicEdge)
        {
            GraphicEdge ge = (GraphicEdge)e;
            style = (String)classNames.get(ge.style.getId());
            if(ge.style.getFillMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN)
            {
                double uicolor = ge.getNumber("ui.color");
                if(Double.isNaN(uicolor))
                    uicolor = 0.0D;
                int c = ge.style.getFillColorCount();
                int s = 1;
                double d;
                for(d = 1.0D / (double)(c - 1); (double)s * d < uicolor && s < c; s++);
                uicolor -= (double)(s - 1) * d;
                uicolor *= c;
                style = (new StringBuilder()).append(style).append(String.format(Locale.ROOT, ", draw=%s!%d!%s", new Object[] {
                    checkColor(ge.style.getFillColor(s - 1)), Integer.valueOf((int)(uicolor * 100D)), checkColor(ge.style.getFillColor(s))
                })).toString();
            }
            if(ge.style.getSizeMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.DYN_SIZE)
            {
                double uisize = ge.getNumber("ui.size");
                if(Double.isNaN(uisize) || uisize < 0.01D)
                    uisize = 1.0D;
                style = (new StringBuilder()).append(style).append(String.format(Locale.ROOT, ", line width=%fpt", new Object[] {
                    Double.valueOf(uisize)
                })).toString();
            }
        }
        return style;
    }

    protected String checkColor(Color c)
    {
        String rgb = String.format(Locale.ROOT, "%.3f,%.3f,%.3f", new Object[] {
            Float.valueOf((float)c.getRed() / 255F), Float.valueOf((float)c.getGreen() / 255F), Float.valueOf((float)c.getBlue() / 255F)
        });
        if(colors.containsKey(rgb))
        {
            return (String)colors.get(rgb);
        } else
        {
            String key = String.format("tikzC%02d", new Object[] {
                Integer.valueOf(colorIndex++)
            });
            colors.put(rgb, key);
            return key;
        }
    }

    protected String getTikzStyle(StyleGroup group)
    {
        StringBuilder buffer = new StringBuilder();
        LinkedList style = new LinkedList();
        for(int i = 0; i < group.getFillColorCount(); i++)
            checkColor(group.getFillColor(i));

        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[];
            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[];
            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[];
            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$StrokeMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[group.getType().ordinal()])
        {
        case 1: // '\001'
            if(group.getFillMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN)
            {
                String fill = checkColor(group.getFillColor(0));
                style.add((new StringBuilder()).append("fill=").append(fill).toString());
            }
            if(group.getFillColor(0).getAlpha() < 255)
                style.add(String.format(Locale.ROOT, "fill opacity=%.2f", new Object[] {
                    Float.valueOf((float)group.getFillColor(0).getAlpha() / 255F)
                }));
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode[group.getStrokeMode().ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                String stroke = checkColor(group.getStrokeColor(0));
                style.add((new StringBuilder()).append("draw=").append(stroke).toString());
                style.add((new StringBuilder()).append("line width=").append(String.format(Locale.ROOT, "%.1fpt", new Object[] {
                    Double.valueOf(group.getStrokeWidth().value)
                })).toString());
                if(group.getStrokeColor(0).getAlpha() < 255)
                    style.add(String.format(Locale.ROOT, "draw opacity=%.2f", new Object[] {
                        Float.valueOf((float)group.getStrokeColor(0).getAlpha() / 255F)
                    }));
                break;

            default:
                LOGGER.warning(String.format("unhandled stroke mode : %s%n", new Object[] {
                    group.getStrokeMode()
                }));
                break;
            }
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape[group.getShape().ordinal()])
            {
            case 1: // '\001'
                style.add("circle");
                break;

            case 2: // '\002'
                style.add("rounded corners=2pt");
                // fall through

            case 3: // '\003'
                style.add("rectangle");
                break;

            case 4: // '\004'
                style.add("isosceles triangle");
                break;

            case 5: // '\005'
                style.add("diamond");
                break;

            default:
                LOGGER.warning(String.format("unhandled shape : %s%n", new Object[] {
                    group.getShape()
                }));
                break;
            }
            String text = checkColor(group.getTextColor(0));
            style.add((new StringBuilder()).append("text=").append(text).toString());
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[group.getSize().units.ordinal()])
            {
            case 1: // '\001'
                style.add((new StringBuilder()).append("minimum size=").append(String.format(Locale.ROOT, "%.1fcm", new Object[] {
                    group.getSize().values.get(0)
                })).toString());
                break;

            case 2: // '\002'
                style.add((new StringBuilder()).append("minimum size=").append(String.format(Locale.ROOT, "%.1fpt", new Object[] {
                    group.getSize().values.get(0)
                })).toString());
                break;

            default:
                LOGGER.warning(String.format("%% [warning] units %s are not compatible with TikZ.%n", new Object[] {
                    group.getSize().units
                }));
                break;
            }
            style.add("inner sep=0pt");
            break;

        case 2: // '\002'
            if(group.getFillMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN)
            {
                String fill = checkColor(group.getFillColor(0));
                style.add((new StringBuilder()).append("draw=").append(fill).toString());
            }
            if(group.getFillColor(0).getAlpha() < 255)
                style.add(String.format(Locale.ROOT, "draw opacity=%.2f", new Object[] {
                    Float.valueOf((float)group.getFillColor(0).getAlpha() / 255F)
                }));
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[group.getSize().units.ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
                style.add((new StringBuilder()).append("line width=").append(String.format(Locale.ROOT, "%.1fpt", new Object[] {
                    group.getSize().values.get(0)
                })).toString());
                break;

            default:
                LOGGER.warning(String.format("%% [warning] units %s are not compatible with TikZ.%n", new Object[] {
                    group.getSize().units
                }));
                break;
            }
            break;

        default:
            LOGGER.warning(String.format("unhandled group type : %s%n", new Object[] {
                group.getType()
            }));
            break;
        }
        for(int i = 0; i < style.size(); i++)
        {
            if(i > 0)
                buffer.append(",");
            buffer.append((String)style.get(i));
        }

        return buffer.toString();
    }

    protected void outputHeader()
        throws IOException
    {
        out = (PrintWriter)output;
        colors.clear();
        classes.clear();
        classNames.clear();
        buffer.clear();
    }

    protected void outputEndOfFile()
        throws IOException
    {
        Iterator i$;
        if(Double.isNaN(width))
            if(buffer.hasNumber("ui.tikz.width"))
                width = buffer.getNumber("ui.tikz.width");
            else
                width = 10D;
        if(Double.isNaN(height))
            if(buffer.hasNumber("ui.tikz.height"))
                height = buffer.getNumber("ui.tikz.height");
            else
                height = 10D;
        checkLayout();
        if(css != null)
            buffer.addAttribute("ui.stylesheet", new Object[] {
                css
            });
        points = new PointsWrapper();
        out.printf("%%%n%% Do not forget \\usepackage{tikz} in header.%n%%%n", new Object[0]);
        out.printf("\\begin{tikzpicture}", new Object[0]);
        checkAndOutputStyle();
        checkXYandSize();
        Node n;
        double x;
        double y;
        for(Iterator i$ = buffer.getEachNode().iterator(); i$.hasNext(); out.printf(l, "\t\\node[inner sep=0pt] (%s) at (%f,%f) {};%n", new Object[] {
    formatId(n.getId()), Double.valueOf(x), Double.valueOf(y)
}))
        {
            n = (Node)i$.next();
            x = getNodeX(n);
            y = getNodeY(n);
            if(Double.isNaN(x) || Double.isNaN(y))
            {
                x = Math.random() * width;
                y = Math.random() * height;
            } else
            {
                x = (width * (x - xmin)) / (xmax - xmin);
                y = (height * (y - ymin)) / (ymax - ymin);
            }
        }

        StyleGroupSet sgs = buffer.getStyleGroups();
        i$ = sgs.zIndex().iterator();
_L2:
        Iterator i$;
        if(!i$.hasNext())
            break; /* Loop/switch isn't completed */
        HashSet groups = (HashSet)i$.next();
        i$ = groups.iterator();
_L4:
        if(i$.hasNext())
        {
            StyleGroup group = (StyleGroup)i$.next();
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[group.getType().ordinal()])
            {
            case 1: // '\001'
            {
                Iterator i$ = group.elements().iterator();
                while(i$.hasNext()) 
                {
                    Element e = (Element)i$.next();
                    outputNode((Node)e);
                }
                break;
            }

            case 2: // '\002'
            {
                Iterator i$ = group.elements().iterator();
                while(i$.hasNext()) 
                {
                    Element e = (Element)i$.next();
                    outputEdge((Edge)e);
                }
                break;
            }
            }
            continue; /* Loop/switch isn't completed */
        }
        if(true) goto _L2; else goto _L1
_L1:
        out.printf("\\end{tikzpicture}%n", new Object[0]);
        return;
        if(true) goto _L4; else goto _L3
_L3:
    }

    private void checkLayout()
    {
        if(!layout)
            return;
        SpringBox sbox = new SpringBox();
        GraphReplay replay = new GraphReplay("replay");
        replay.addSink(sbox);
        sbox.addAttributeSink(buffer);
        replay.replay(buffer);
        do
            sbox.compute();
        while(sbox.getStabilization() < 0.90000000000000002D);
        buffer.removeSink(sbox);
        sbox.removeAttributeSink(buffer);
    }

    private void checkXYandSize()
    {
        xmin = ymin = 1.7976931348623157E+308D;
        xmax = ymax = 4.9406564584124654E-324D;
        Iterator i$ = buffer.getEachNode().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node n = (Node)i$.next();
            double x = getNodeX(n);
            double y = getNodeY(n);
            if(!Double.isNaN(x) && !Double.isNaN(y))
            {
                xmin = Math.min(xmin, x);
                xmax = Math.max(xmax, x);
                ymin = Math.min(ymin, y);
                ymax = Math.max(ymax, y);
            } else
            {
                LOGGER.warning(String.format("%% [warning] missing node (x,y).%n", new Object[0]));
            }
            if(n.hasNumber("ui.size"))
            {
                minSize = Math.min(minSize, n.getNumber("ui.size"));
                maxSize = Math.max(maxSize, n.getNumber("ui.size"));
            }
        } while(true);
        if(minSize == maxSize)
            maxSize++;
        i$ = buffer.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge e = (Edge)i$.next();
            points.setElement(e);
            if(points.check())
            {
                int i = 0;
                while(i < points.getPointsCount()) 
                {
                    double x = points.getX(i);
                    double y = points.getY(i);
                    xmin = Math.min(xmin, x);
                    xmax = Math.max(xmax, x);
                    ymin = Math.min(ymin, y);
                    ymax = Math.max(ymax, y);
                    i++;
                }
            }
        } while(true);
    }

    private void checkAndOutputStyle()
    {
        String nodeStyle = "circle,draw=black,fill=black";
        String edgeStyle = "draw=black";
        StyleGroupSet sgs = buffer.getStyleGroups();
        StyleGroup sg;
        String key;
        for(Iterator i$ = sgs.groups().iterator(); i$.hasNext(); classes.put(key, getTikzStyle(sg)))
        {
            sg = (StyleGroup)i$.next();
            key = String.format("class%02d", new Object[] {
                Integer.valueOf(classIndex++)
            });
            classNames.put(sg.getId(), key);
        }

        out.printf("[%n", new Object[0]);
        String key;
        for(Iterator i$ = classes.keySet().iterator(); i$.hasNext(); out.printf(l, "\t%s/.style={%s},%n", new Object[] {
    key, classes.get(key)
}))
            key = (String)i$.next();

        out.printf(l, "\ttikzgsnode/.style={%s},%n", new Object[] {
            nodeStyle
        });
        out.printf(l, "\ttikzgsedge/.style={%s}%n", new Object[] {
            edgeStyle
        });
        out.printf("]%n", new Object[0]);
        String rgb;
        for(Iterator i$ = colors.keySet().iterator(); i$.hasNext(); out.printf(l, "\t\\definecolor{%s}{rgb}{%s}%n", new Object[] {
    colors.get(rgb), rgb
}))
            rgb = (String)i$.next();

    }

    private void outputNode(Node n)
    {
        String style = getNodeStyle(n);
        String label = n.hasAttribute("label") ? (String)n.getLabel("label") : n.hasAttribute("ui.label") ? (String)n.getLabel("ui.label") : "";
        out.printf(l, "\t\\node[%s] at (%s) {%s};%n", new Object[] {
            style, formatId(n.getId()), label
        });
    }

    private void outputEdge(Edge e)
    {
        String style = getEdgeStyle(e);
        String uiPoints = "";
        points.setElement(e);
        if(points.check())
        {
            for(int i = 0; i < points.getPointsCount(); i++)
            {
                double x = points.getX(i);
                double y = points.getY(i);
                x = (width * (x - xmin)) / (xmax - xmin);
                y = (height * (y - ymin)) / (ymax - ymin);
                uiPoints = String.format(l, "%s-- (%.3f,%.3f) ", new Object[] {
                    uiPoints, Double.valueOf(x), Double.valueOf(y)
                });
            }

        }
        out.printf(l, "\t\\draw[%s] (%s) %s%s (%s);%n", new Object[] {
            style, formatId(e.getSourceNode().getId()), uiPoints, e.isDirected() ? "->" : "--", formatId(e.getTargetNode().getId())
        });
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        buffer.graphAttributeAdded(sourceId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        buffer.graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        buffer.graphAttributeRemoved(sourceId, timeId, attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        buffer.nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        buffer.nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        buffer.nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        buffer.edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        buffer.edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        buffer.edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        buffer.nodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        buffer.nodeRemoved(sourceId, timeId, nodeId);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        buffer.edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        buffer.edgeRemoved(sourceId, timeId, edgeId);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        buffer.graphCleared(sourceId, timeId);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        buffer.stepBegins(sourceId, timeId, step);
    }

    private static final Logger LOGGER = Logger.getLogger(org/graphstream/stream/file/FileSinkTikZ.getName());
    public static final String XYZ_ATTR = "xyz";
    public static final String WIDTH_ATTR = "ui.tikz.width";
    public static final String HEIGHT_ATTR = "ui.tikz.height";
    public static final double DEFAULT_WIDTH = 10D;
    public static final double DEFAULT_HEIGHT = 10D;
    public static final double DISPLAY_MIN_SIZE_IN_MM = 2D;
    public static final double DISPLAY_MAX_SIZE_IN_MM = 10D;
    protected PrintWriter out;
    protected HashMap colors;
    protected HashMap classes;
    protected HashMap classNames;
    protected int classIndex;
    protected int colorIndex;
    protected double width;
    protected double height;
    protected boolean layout;
    protected GraphicGraph buffer;
    protected String css;
    protected double minSize;
    protected double maxSize;
    protected double displayMinSize;
    protected double displayMaxSize;
    private double xmin;
    private double ymin;
    private double xmax;
    private double ymax;
    private PointsWrapper points;
    private Locale l;

}
