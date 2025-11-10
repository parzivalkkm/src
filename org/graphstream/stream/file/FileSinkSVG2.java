// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkSVG2.java

package org.graphstream.stream.file;

import java.awt.Color;
import java.io.*;
import java.util.*;
import javax.xml.stream.*;
import org.graphstream.graph.*;
import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.graphicGraph.StyleGroupSet;
import org.graphstream.ui.graphicGraph.stylesheet.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSink

public class FileSinkSVG2
    implements FileSink
{
    static class XMLWriter
    {

        void start(Writer w)
            throws XMLStreamException, FactoryConfigurationError, IOException
        {
            if(out != null)
                end();
            out = XMLOutputFactory.newInstance().createXMLStreamWriter(w);
            out.writeStartDocument();
        }

        void end()
            throws XMLStreamException
        {
            out.writeEndDocument();
            out.flush();
            out.close();
            out = null;
        }

        void open(String name)
            throws XMLStreamException
        {
            out.writeCharacters("\n");
            for(int i = 0; i < depth; i++)
                out.writeCharacters("  ");

            out.writeStartElement(name);
            depth++;
        }

        void close()
            throws XMLStreamException
        {
            out.writeEndElement();
            depth--;
        }

        void attribute(String key, String value)
            throws XMLStreamException
        {
            out.writeAttribute(key, value);
        }

        void characters(String data)
            throws XMLStreamException
        {
            out.writeCharacters(data);
        }

        XMLStreamWriter out;
        int depth;
        boolean closed;

        XMLWriter()
        {
        }
    }

    static class SVGStyle
    {

        void buildNodeStyle()
        {
            StringBuilder styleSB = new StringBuilder();
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextAlignment[];
                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[];
                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[];
                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[];
                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];
                static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[];

                static 
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Shape[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextAlignment = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextAlignment[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextAlignment[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextAlignment[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode[group.getFillMode().ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "fill:url(#%gradient-id%);"
                });
                gradient = true;
                break;

            case 6: // '\006'
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "fill:", FileSinkSVG2.toHexColor(group.getFillColor(0)), ";"
                });
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "fill-opacity:", FileSinkSVG2.d((double)group.getFillColor(0).getAlpha() / 255D), ";"
                });
                break;

            case 7: // '\007'
                dynfill = true;
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "fill:%fill-color%;"
                });
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "fill-opacity:%fill-opacity%;"
                });
                break;
            }
            FileSinkSVG2.concat(styleSB, new Object[] {
                "fill-rule:nonzero;"
            });
            if(group.getStrokeMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE)
            {
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "stroke:", FileSinkSVG2.toHexColor(group.getStrokeColor(0)), ";"
                });
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "stroke-width:", FileSinkSVG2.getSize(group.getStrokeWidth()), ";"
                });
            }
            style = styleSB.toString();
        }

        void buildGraphStyle()
        {
            buildNodeStyle();
        }

        void buildEdgeStyle()
        {
            StringBuilder styleSB = new StringBuilder();
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode[group.getFillMode().ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "stroke:url(#%gradient-id%);"
                });
                gradient = true;
                break;

            case 6: // '\006'
            case 7: // '\007'
                FileSinkSVG2.concat(styleSB, new Object[] {
                    "stroke:", FileSinkSVG2.toHexColor(group.getFillColor(0)), ";"
                });
                break;
            }
            FileSinkSVG2.concat(styleSB, new Object[] {
                "stroke-width:", FileSinkSVG2.getSize(group.getSize(), 0), ";"
            });
            style = styleSB.toString();
        }

        public void writeDef(XMLWriter out)
            throws XMLStreamException
        {
            if(gradient)
            {
                String gid = String.format("gradient%x", new Object[] {
                    Integer.valueOf(gradientId++)
                });
                String type = "linearGradient";
                String x1 = null;
                String x2 = null;
                String y1 = null;
                String y2 = null;
                switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode[group.getFillMode().ordinal()])
                {
                case 1: // '\001'
                    type = "radialGradient";
                    break;

                case 2: // '\002'
                    x1 = "0%";
                    y1 = "50%";
                    x2 = "100%";
                    y2 = "50%";
                    break;

                case 3: // '\003'
                    x1 = "50%";
                    y1 = "0%";
                    x2 = "50%";
                    y2 = "100%";
                    break;

                case 4: // '\004'
                    x1 = "0%";
                    y1 = "0%";
                    x2 = "100%";
                    y2 = "100%";
                    break;

                case 5: // '\005'
                    x1 = "100%";
                    y1 = "100%";
                    x2 = "0%";
                    y2 = "0%";
                    break;
                }
                out.open(type);
                out.attribute("id", gid);
                out.attribute("gradientUnits", "objectBoundingBox");
                if(type.equals("linearGradient"))
                {
                    out.attribute("x1", x1);
                    out.attribute("y1", y1);
                    out.attribute("x2", x2);
                    out.attribute("y2", y2);
                }
                for(int i = 0; i < group.getFillColorCount(); i++)
                {
                    out.open("stop");
                    out.attribute("stop-color", FileSinkSVG2.toHexColor(group.getFillColor(i)));
                    out.attribute("stop-opacity", FileSinkSVG2.d((double)group.getFillColor(i).getAlpha() / 255D));
                    out.attribute("offset", Double.toString((double)i / (double)(group.getFillColorCount() - 1)));
                    out.close();
                }

                out.close();
                style = style.replace("%gradient-id%", gid);
            }
        }

        public String getElementStyle(Element e)
        {
            String st = style;
            if(dynfill && group.getFillColorCount() > 1)
            {
                double d = e.hasNumber("ui.color") ? e.getNumber("ui.color") : 0.0D;
                Colors colors = group.getFillColors();
                int s = Math.min((int)(d * (double)group.getFillColorCount()), colors.size() - 2);
                double a = (double)s / (double)(colors.size() - 1);
                double b = (double)(s + 1) / (double)(colors.size() - 1);
                d = (d - a) / (b - a);
                Color c1 = (Color)colors.get(s);
                Color c2 = (Color)colors.get(s + 1);
                String color = String.format("#%02x%02x%02x", new Object[] {
                    Integer.valueOf((int)((double)c1.getRed() + d * (double)(c2.getRed() - c1.getRed()))), Integer.valueOf((int)((double)c1.getGreen() + d * (double)(c2.getGreen() - c1.getGreen()))), Integer.valueOf((int)((double)c1.getBlue() + d * (double)(c2.getBlue() - c1.getBlue())))
                });
                String opacity = Double.toString(((double)c1.getAlpha() + d * (double)(c2.getAlpha() - c1.getAlpha())) / 255D);
                st = st.replace("%fill-color%", color);
                st = st.replace("%fill-opacity%", opacity);
            }
            return st;
        }

        static int gradientId = 0;
        String style;
        StyleGroup group;
        boolean gradient;
        boolean dynfill;


        public SVGStyle(StyleGroup group)
            throws XMLStreamException
        {
            this.group = group;
            gradient = false;
            dynfill = false;
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[group.getType().ordinal()])
            {
            case 1: // '\001'
                buildEdgeStyle();
                break;

            case 2: // '\002'
                buildNodeStyle();
                break;

            case 3: // '\003'
                buildGraphStyle();
                break;
            }
        }
    }

    static class ViewBox
    {

        void compute(Graph g, StyleGroup style)
        {
            x3 = y3 = 1.7976931348623157E+308D;
            x4 = y4 = 4.9406564584124654E-324D;
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext();)
            {
                Node n = (Node)i$.next();
                x3 = Math.min(x3, FileSinkSVG2.getX(n));
                y3 = Math.min(y3, FileSinkSVG2.getY(n));
                x4 = Math.max(x4, FileSinkSVG2.getX(n));
                y4 = Math.max(y4, FileSinkSVG2.getY(n));
            }

            Values v = style.getPadding();
            if(v.getValueCount() > 0)
            {
                padding[0] = v.get(0);
                padding[1] = v.getValueCount() <= 1 ? v.get(0) : v.get(1);
            }
        }

        double convertX(double x)
        {
            return ((x2 - x1 - 2D * padding[0]) * (x - x3)) / (x4 - x3) + x1 + padding[0];
        }

        double convertX(Node n)
        {
            return convertX(FileSinkSVG2.getX(n));
        }

        double convertY(double y)
        {
            return ((y2 - y1 - 2D * padding[1]) * (y - y3)) / (y4 - y3) + y1 + padding[1];
        }

        double convertY(Node n)
        {
            return convertY(FileSinkSVG2.getY(n));
        }

        double x1;
        double y1;
        double x2;
        double y2;
        double x3;
        double y3;
        double x4;
        double y4;
        double padding[] = {
            0.0D, 0.0D
        };

        ViewBox(double x1, double y1, double x2, double y2)
        {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        }
    }

    static class SVGContext
    {

        public void init(XMLWriter out, Graph g)
            throws IOException, XMLStreamException
        {
            if(g.hasAttribute("ui.stylesheet"))
                stylesheet.load((String)g.getAttribute("ui.stylesheet"));
            groups.addElement(g);
            viewBox.compute(g, groups.getStyleFor(g));
            out.open("svg");
            out.attribute("xmlns", "http://www.w3.org/2000/svg");
            out.attribute("xmlns:dc", "http://purl.org/dc/elements/1.1/");
            out.attribute("xmlns:cc", "http://creativecommons.org/ns#");
            out.attribute("xmlns:rdf", "http://www.w3.org/1999/02/22-rdf-syntax-ns#");
            out.attribute("xmlns:svg", "http://www.w3.org/2000/svg");
            out.attribute("viewBox", String.format(Locale.ROOT, "%f %f %f %f", new Object[] {
                Double.valueOf(viewBox.x1), Double.valueOf(viewBox.y1), Double.valueOf(viewBox.x2), Double.valueOf(viewBox.y2)
            }));
            out.attribute("id", g.getId());
            out.attribute("version", "1.1");
            Edge e;
            for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext(); groups.checkElementStyleGroup(e))
            {
                e = (Edge)i$.next();
                groups.addElement(e);
                if(e.hasAttribute("ui.style"))
                    stylesheet.parseStyleFromString(new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE, e.getId(), null), (String)e.getAttribute("ui.style"));
            }

            Node n;
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext(); groups.checkElementStyleGroup(n))
            {
                n = (Node)i$.next();
                groups.addElement(n);
                if(n.hasAttribute("ui.style"))
                    stylesheet.parseStyleFromString(new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE, n.getId(), null), (String)n.getAttribute("ui.style"));
            }

            StyleGroup group;
            for(Iterator i$ = groups.groups().iterator(); i$.hasNext(); svgStyles.put(group, new SVGStyle(group)))
                group = (StyleGroup)i$.next();

            out.open("defs");
            SVGStyle svgStyle;
            for(Iterator i$ = svgStyles.values().iterator(); i$.hasNext(); svgStyle.writeDef(out))
                svgStyle = (SVGStyle)i$.next();

            out.close();
        }

        public void end(XMLWriter out)
            throws XMLStreamException
        {
            out.close();
        }

        public void writeElements(XMLWriter out, Graph g)
            throws XMLStreamException
        {
            out.open("g");
            out.attribute("id", "graph-misc");
            writeElement(out, g);
            out.close();
            Iterator it = groups.getZIterator();
            out.open("g");
            out.attribute("id", "elements");
            while(it.hasNext()) 
            {
                HashSet set = (HashSet)it.next();
                Iterator i$ = set.iterator();
                while(i$.hasNext()) 
                {
                    StyleGroup sg = (StyleGroup)i$.next();
                    Iterator i$ = sg.elements().iterator();
                    while(i$.hasNext()) 
                    {
                        Element e = (Element)i$.next();
                        writeElement(out, e);
                    }
                }
            }
            out.close();
        }

        public void writeElement(XMLWriter out, Element e)
            throws XMLStreamException
        {
            String id = "";
            SVGStyle style = null;
            String transform = null;
            if(e instanceof Edge)
            {
                id = String.format("egde-%s", new Object[] {
                    e.getId()
                });
                style = (SVGStyle)svgStyles.get(groups.getStyleFor((Edge)e));
            } else
            if(e instanceof Node)
            {
                id = String.format("node-%s", new Object[] {
                    e.getId()
                });
                style = (SVGStyle)svgStyles.get(groups.getStyleFor((Node)e));
                transform = String.format(Locale.ROOT, "translate(%f,%f)", new Object[] {
                    Double.valueOf(viewBox.convertX((Node)e)), Double.valueOf(viewBox.convertY((Node)e))
                });
            } else
            if(e instanceof Graph)
            {
                id = "graph-background";
                style = (SVGStyle)svgStyles.get(groups.getStyleFor((Graph)e));
            }
            out.open("g");
            out.attribute("id", id);
            out.open("path");
            if(style != null)
                out.attribute("style", style.getElementStyle(e));
            if(transform != null)
                out.attribute("transform", transform);
            out.attribute("d", getPath(e, style));
            out.close();
            if(e.hasLabel("label"))
                writeElementText(out, (String)e.getAttribute("label"), e, style.group);
            out.close();
        }

        public void writeElementText(XMLWriter out, String text, Element e, StyleGroup style)
            throws XMLStreamException
        {
            if(style == null || style.getTextVisibilityMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.HIDDEN)
            {
                double x = 0.0D;
                double y = 0.0D;
                if(e instanceof Node)
                {
                    x = viewBox.convertX((Node)e);
                    y = viewBox.convertY((Node)e);
                } else
                if(e instanceof Edge)
                {
                    Node n0 = ((Edge)e).getNode0();
                    Node n1 = ((Edge)e).getNode0();
                    x = viewBox.convertX((FileSinkSVG2.getX(n0) + FileSinkSVG2.getX(n1)) / 2D);
                    y = viewBox.convertY((FileSinkSVG2.getY(n0) + FileSinkSVG2.getY(n1)) / 2D);
                }
                out.open("g");
                out.open("text");
                out.attribute("x", FileSinkSVG2.d(x));
                out.attribute("y", FileSinkSVG2.d(y));
                if(style != null)
                {
                    if(style.getTextColorCount() > 0)
                        out.attribute("fill", FileSinkSVG2.toHexColor(style.getTextColor(0)));
                    switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment[style.getTextAlignment().ordinal()])
                    {
                    case 1: // '\001'
                        out.attribute("text-anchor", "middle");
                        out.attribute("alignment-baseline", "central");
                        break;

                    case 2: // '\002'
                        out.attribute("text-anchor", "start");
                        break;

                    case 3: // '\003'
                        out.attribute("text-anchor", "end");
                        break;
                    }
                    switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[style.getTextSize().units.ordinal()])
                    {
                    case 1: // '\001'
                    case 2: // '\002'
                        out.attribute("font-size", FileSinkSVG2.d(style.getTextSize().value));
                        break;

                    case 3: // '\003'
                        out.attribute("font-size", (new StringBuilder()).append(FileSinkSVG2.d(style.getTextSize().value)).append("%").toString());
                        break;
                    }
                    if(style.getTextFont() != null)
                        out.attribute("font-family", style.getTextFont());
                    switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle[style.getTextStyle().ordinal()])
                    {
                    case 2: // '\002'
                        out.attribute("font-style", "italic");
                        break;

                    case 3: // '\003'
                        out.attribute("font-weight", "bold");
                        break;

                    case 4: // '\004'
                        out.attribute("font-weight", "bold");
                        out.attribute("font-style", "italic");
                        break;
                    }
                }
                out.characters(text);
                out.close();
                out.close();
            }
        }

        public String getPath(Element e, SVGStyle style)
        {
            StringBuilder buffer = new StringBuilder();
            if(e instanceof Node)
            {
                Values size = style.group.getSize();
                double sx = getValue(size.get(0), size.units, true);
                double sy;
                if(size.getValueCount() > 1)
                    sy = getValue(size.get(1), size.units, false);
                else
                    sy = getValue(size.get(0), size.units, false);
                switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape[style.group.getShape().ordinal()])
                {
                case 1: // '\001'
                    double rx = Math.min(5D, sx / 2D);
                    double ry = Math.min(5D, sy / 2D);
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " m ", FileSinkSVG2.d(-sx / 2D + rx), " ", FileSinkSVG2.d(-sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " h ", FileSinkSVG2.d(sx - 2D * rx)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " a ", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry), " 0 0 1 ", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " v ", FileSinkSVG2.d(sy - 2D * ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " a ", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry), " 0 0 1 -", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " h ", FileSinkSVG2.d(-sx + 2D * rx)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " a ", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry), " 0 0 1 -", FileSinkSVG2.d(rx), ",-", FileSinkSVG2.d(ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " v ", FileSinkSVG2.d(-sy + 2D * ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " a ", FileSinkSVG2.d(rx), ",", FileSinkSVG2.d(ry), " 0 0 1 ", FileSinkSVG2.d(rx), "-", FileSinkSVG2.d(ry)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " z"
                    });
                    break;

                case 2: // '\002'
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " m ", FileSinkSVG2.d(-sx / 2D), " ", FileSinkSVG2.d(-sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " h ", FileSinkSVG2.d(sx)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " v ", FileSinkSVG2.d(sy)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " h ", FileSinkSVG2.d(-sx)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " z"
                    });
                    break;

                case 3: // '\003'
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " m ", FileSinkSVG2.d(-sx / 2D), " 0"
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " l ", FileSinkSVG2.d(sx / 2D), " ", FileSinkSVG2.d(-sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " l ", FileSinkSVG2.d(sx / 2D), " ", FileSinkSVG2.d(sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " l ", FileSinkSVG2.d(-sx / 2D), " ", FileSinkSVG2.d(sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " z"
                    });
                    break;

                case 4: // '\004'
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " m ", FileSinkSVG2.d(0.0D), " ", FileSinkSVG2.d(-sy / 2D)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " l ", FileSinkSVG2.d(sx / 2D), " ", FileSinkSVG2.d(sy)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " h ", FileSinkSVG2.d(-sx)
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " z"
                    });
                    break;

                case 5: // '\005'
                default:
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " m ", FileSinkSVG2.d(-sx / 2D), " 0"
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " a ", FileSinkSVG2.d(sx / 2D), ",", FileSinkSVG2.d(sy / 2D), " 0 1 0 ", FileSinkSVG2.d(sx), ",0"
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " ", FileSinkSVG2.d(sx / 2D), ",", FileSinkSVG2.d(sy / 2D), " 0 1 0 -", FileSinkSVG2.d(sx), ",0"
                    });
                    FileSinkSVG2.concat(buffer, new Object[] {
                        " z"
                    });
                    break;
                }
            } else
            if(e instanceof Graph)
            {
                FileSinkSVG2.concat(buffer, new Object[] {
                    " M ", FileSinkSVG2.d(viewBox.x1), " ", FileSinkSVG2.d(viewBox.y1)
                });
                FileSinkSVG2.concat(buffer, new Object[] {
                    " L ", FileSinkSVG2.d(viewBox.x2), " ", FileSinkSVG2.d(viewBox.y1)
                });
                FileSinkSVG2.concat(buffer, new Object[] {
                    " L ", FileSinkSVG2.d(viewBox.x2), " ", FileSinkSVG2.d(viewBox.y2)
                });
                FileSinkSVG2.concat(buffer, new Object[] {
                    " L ", FileSinkSVG2.d(viewBox.x1), " ", FileSinkSVG2.d(viewBox.y2)
                });
                FileSinkSVG2.concat(buffer, new Object[] {
                    " Z"
                });
            } else
            if(e instanceof Edge)
            {
                Node src = ((Edge)e).getSourceNode();
                Node trg = ((Edge)e).getTargetNode();
                double x1 = viewBox.convertX(src);
                double y1 = viewBox.convertY(src);
                double x2 = viewBox.convertX(trg);
                double y2 = viewBox.convertY(trg);
                FileSinkSVG2.concat(buffer, new Object[] {
                    " M ", FileSinkSVG2.d(x1), " ", FileSinkSVG2.d(y1)
                });
                FileSinkSVG2.concat(buffer, new Object[] {
                    " L ", FileSinkSVG2.d(x2), " ", FileSinkSVG2.d(y2)
                });
            }
            return buffer.toString();
        }

        public double getValue(Value v, boolean horizontal)
        {
            return getValue(v.value, v.units, horizontal);
        }

        public double getValue(double d, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units, boolean horizontal)
        {
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[units.ordinal()])
            {
            case 1: // '\001'
                return d;

            case 2: // '\002'
                return d;

            case 3: // '\003'
                if(horizontal)
                    return ((viewBox.x2 - viewBox.x1) * d) / 100D;
                else
                    return ((viewBox.y2 - viewBox.y1) * d) / 100D;
            }
            return d;
        }

        StyleGroupSet groups;
        StyleSheet stylesheet;
        HashMap svgStyles;
        ViewBox viewBox;

        public SVGContext()
        {
            stylesheet = new StyleSheet();
            groups = new StyleGroupSet(stylesheet);
            svgStyles = new HashMap();
            viewBox = new ViewBox(0.0D, 0.0D, 1000D, 1000D);
        }
    }


    public FileSinkSVG2()
    {
    }

    public void begin(String fileName)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void begin(OutputStream stream)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void begin(Writer writer)
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void end()
        throws IOException
    {
        throw new UnsupportedOperationException();
    }

    public void flush()
        throws IOException
    {
    }

    public void writeAll(Graph graph, String fileName)
        throws IOException
    {
        FileWriter out = new FileWriter(fileName);
        writeAll(graph, ((Writer) (out)));
        out.close();
    }

    public void writeAll(Graph graph, OutputStream stream)
        throws IOException
    {
        OutputStreamWriter out = new OutputStreamWriter(stream);
        writeAll(graph, ((Writer) (out)));
    }

    public void writeAll(Graph g, Writer w)
        throws IOException
    {
        XMLWriter out = new XMLWriter();
        SVGContext ctx = new SVGContext();
        try
        {
            out.start(w);
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        catch(FactoryConfigurationError e)
        {
            throw new RuntimeException(e);
        }
        try
        {
            ctx.init(out, g);
            ctx.writeElements(out, g);
            ctx.end(out);
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        try
        {
            out.end();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
    }

    private static String d(double d)
    {
        return String.format(Locale.ROOT, "%f", new Object[] {
            Double.valueOf(d)
        });
    }

    private static double getX(Node n)
    {
        if(n.hasNumber("x"))
            return n.getNumber("x");
        if(n.hasArray("xy"))
        {
            Object xy[] = n.getArray("xy");
            if(xy != null && xy.length > 0 && (xy[0] instanceof Number))
                return ((Number)xy[0]).doubleValue();
        }
        if(n.hasArray("xyz"))
        {
            Object xyz[] = n.getArray("xyz");
            if(xyz != null && xyz.length > 0 && (xyz[0] instanceof Number))
                return ((Number)xyz[0]).doubleValue();
        }
        System.err.printf("[WARNING] no x attribute for node \"%s\" %s\n", new Object[] {
            n.getId(), Boolean.valueOf(n.hasAttribute("xyz"))
        });
        return Math.random();
    }

    private static double getY(Node n)
    {
        if(n.hasNumber("y"))
            return n.getNumber("y");
        if(n.hasArray("xy"))
        {
            Object xy[] = n.getArray("xy");
            if(xy != null && xy.length > 1 && (xy[1] instanceof Number))
                return ((Number)xy[1]).doubleValue();
        }
        if(n.hasArray("xyz"))
        {
            Object xyz[] = n.getArray("xyz");
            if(xyz != null && xyz.length > 1 && (xyz[1] instanceof Number))
                return ((Number)xyz[1]).doubleValue();
        }
        return Math.random();
    }

    private static String getSize(Value v)
    {
        String u = v.units.name().toLowerCase();
        return String.format(Locale.ROOT, "%f%s", new Object[] {
            Double.valueOf(v.value), u
        });
    }

    private static String getSize(Values v, int index)
    {
        String u = v.units.name().toLowerCase();
        return String.format(Locale.ROOT, "%f%s", new Object[] {
            Double.valueOf(v.get(index)), u
        });
    }

    private static transient void concat(StringBuilder buffer, Object args[])
    {
        if(args != null)
        {
            for(int i = 0; i < args.length; i++)
                buffer.append(args[i].toString());

        }
    }

    private static String toHexColor(Color c)
    {
        return String.format("#%02x%02x%02x", new Object[] {
            Integer.valueOf(c.getRed()), Integer.valueOf(c.getGreen()), Integer.valueOf(c.getBlue())
        });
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

    public void nodeAttributeAdded(String s, long l, String s1, String s2, Object obj)
    {
    }

    public void nodeAttributeChanged(String s, long l, String s1, String s2, Object obj, Object obj1)
    {
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void edgeAdded(String s, long l, String s1, String s2, String s3, boolean flag)
    {
    }

    public void edgeRemoved(String s, long l, String s1)
    {
    }

    public void graphCleared(String s, long l)
    {
    }

    public void nodeAdded(String s, long l, String s1)
    {
    }

    public void nodeRemoved(String s, long l, String s1)
    {
    }

    public void stepBegins(String s, long l, double d1)
    {
    }







}
