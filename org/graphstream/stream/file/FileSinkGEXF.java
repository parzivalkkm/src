// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkGEXF.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.text.*;
import java.util.*;
import javax.xml.stream.*;
import org.graphstream.graph.*;
import org.graphstream.util.cumulative.*;

// Referenced classes of package org.graphstream.stream.file:
//            FileSinkBase

public class FileSinkGEXF extends FileSinkBase
{
    class GEXFAttributeMap extends HashMap
    {

        void check(String key, Object value)
        {
            String id = getID(key, value);
            String attType = "string";
            if(containsKey(id))
                return;
            if((value instanceof Integer) || (value instanceof Short))
                attType = "integer";
            else
            if(value instanceof Long)
                attType = "long";
            else
            if(value instanceof Float)
                attType = "float";
            else
            if(value instanceof Double)
                attType = "double";
            else
            if(value instanceof Boolean)
                attType = "boolean";
            else
            if((value instanceof URL) || (value instanceof URI))
                attType = "anyURI";
            else
            if(value.getClass().isArray() || (value instanceof Collection))
                attType = "liststring";
            put(id, new GEXFAttribute(key, attType));
        }

        String getID(String key, Object value)
        {
            return String.format("%s@%s", new Object[] {
                key, value.getClass().getName()
            });
        }

        void export(XMLStreamWriter stream)
            throws XMLStreamException
        {
            if(size() == 0)
                return;
            startElement(stream, "attributes");
            stream.writeAttribute("class", type);
            for(Iterator i$ = values().iterator(); i$.hasNext(); endElement(stream, true))
            {
                GEXFAttribute a = (GEXFAttribute)i$.next();
                startElement(stream, "attribute");
                stream.writeAttribute("id", Integer.toString(a.index));
                stream.writeAttribute("title", a.key);
                stream.writeAttribute("type", a.type);
            }

            endElement(stream, size() == 0);
        }

        void push(XMLStreamWriter stream, Element e, String key)
            throws XMLStreamException
        {
            String id = getID(key, e.getAttribute(key));
            GEXFAttribute a = (GEXFAttribute)get(id);
            if(a == null)
            {
                return;
            } else
            {
                startElement(stream, "attvalue");
                stream.writeAttribute("for", Integer.toString(a.index));
                stream.writeAttribute("value", e.getAttribute(key).toString());
                endElement(stream, true);
                return;
            }
        }

        void push(XMLStreamWriter stream, String elementId, GraphSpells spells)
            throws XMLStreamException
        {
            CumulativeAttributes attr;
            if(type.equals("node"))
                attr = spells.getNodeAttributes(elementId);
            else
                attr = spells.getEdgeAttributes(elementId);
            for(Iterator i$ = attr.getAttributes().iterator(); i$.hasNext();)
            {
                String key = (String)i$.next();
                Iterator i$ = attr.getAttributeSpells(key).iterator();
                while(i$.hasNext()) 
                {
                    org.graphstream.util.cumulative.CumulativeSpells.Spell s = (org.graphstream.util.cumulative.CumulativeSpells.Spell)i$.next();
                    Object value = s.getAttachedData();
                    String id = getID(key, value);
                    GEXFAttribute a = (GEXFAttribute)get(id);
                    if(a == null)
                        return;
                    startElement(stream, "attvalue");
                    stream.writeAttribute("for", Integer.toString(a.index));
                    stream.writeAttribute("value", value.toString());
                    putSpellAttributes(s);
                    endElement(stream, true);
                }
            }

        }

        private static final long serialVersionUID = 0x55b75d6723a2dc30L;
        protected String type;
        final FileSinkGEXF this$0;

        GEXFAttributeMap(String type, Graph g)
        {
            this$0 = FileSinkGEXF.this;
            super();
            this.type = type;
            Iterable iterable;
            if(type.equals("node"))
                iterable = g.getNodeSet();
            else
                iterable = g.getEdgeSet();
            for(Iterator i$ = iterable.iterator(); i$.hasNext();)
            {
                Element e = (Element)i$.next();
                Iterator i$ = e.getAttributeKeySet().iterator();
                while(i$.hasNext()) 
                {
                    String key = (String)i$.next();
                    Object value = e.getAttribute(key);
                    check(key, value);
                }
            }

        }

        GEXFAttributeMap(String type, GraphSpells spells)
        {
            this$0 = FileSinkGEXF.this;
            super();
            this.type = type;
            if(type.equals("node"))
            {
                for(Iterator i$ = spells.getNodes().iterator(); i$.hasNext();)
                {
                    String nodeId = (String)i$.next();
                    CumulativeAttributes attr = spells.getNodeAttributes(nodeId);
                    Iterator i$ = attr.getAttributes().iterator();
                    while(i$.hasNext()) 
                    {
                        String key = (String)i$.next();
                        Iterator i$ = attr.getAttributeSpells(key).iterator();
                        while(i$.hasNext()) 
                        {
                            org.graphstream.util.cumulative.CumulativeSpells.Spell s = (org.graphstream.util.cumulative.CumulativeSpells.Spell)i$.next();
                            Object value = s.getAttachedData();
                            check(key, value);
                        }
                    }
                }

            } else
            {
                for(Iterator i$ = spells.getEdges().iterator(); i$.hasNext();)
                {
                    String edgeId = (String)i$.next();
                    CumulativeAttributes attr = spells.getEdgeAttributes(edgeId);
                    Iterator i$ = attr.getAttributes().iterator();
                    while(i$.hasNext()) 
                    {
                        String key = (String)i$.next();
                        Iterator i$ = attr.getAttributeSpells(key).iterator();
                        while(i$.hasNext()) 
                        {
                            org.graphstream.util.cumulative.CumulativeSpells.Spell s = (org.graphstream.util.cumulative.CumulativeSpells.Spell)i$.next();
                            Object value = s.getAttachedData();
                            check(key, value);
                        }
                    }
                }

            }
        }
    }

    class GEXFAttribute
    {

        int index;
        String key;
        String type;
        final FileSinkGEXF this$0;

        GEXFAttribute(String key, String type)
        {
            this$0 = FileSinkGEXF.this;
            super();
            index = currentAttributeIndex++;
            this.key = key;
            this.type = type;
        }
    }

    public static final class TimeFormat extends Enum
    {

        public static TimeFormat[] values()
        {
            return (TimeFormat[])$VALUES.clone();
        }

        public static TimeFormat valueOf(String name)
        {
            return (TimeFormat)Enum.valueOf(org/graphstream/stream/file/FileSinkGEXF$TimeFormat, name);
        }

        public static final TimeFormat INTEGER;
        public static final TimeFormat DOUBLE;
        public static final TimeFormat DATE;
        public static final TimeFormat DATETIME;
        Format format;
        private static final TimeFormat $VALUES[];

        static 
        {
            INTEGER = new TimeFormat("INTEGER", 0, new DecimalFormat("#", new DecimalFormatSymbols(Locale.ROOT)));
            DOUBLE = new TimeFormat("DOUBLE", 1, new DecimalFormat("#.0###################", new DecimalFormatSymbols(Locale.ROOT)));
            DATE = new TimeFormat("DATE", 2, new SimpleDateFormat("yyyy-MM-dd"));
            DATETIME = new TimeFormat("DATETIME", 3, new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss.SSSZ"));
            $VALUES = (new TimeFormat[] {
                INTEGER, DOUBLE, DATE, DATETIME
            });
        }

        private TimeFormat(String s, int i, Format f)
        {
            super(s, i);
            format = f;
        }
    }


    public FileSinkGEXF()
    {
        currentAttributeIndex = 0;
        smart = true;
        depth = 0;
        graphSpells = null;
        timeFormat = TimeFormat.DOUBLE;
    }

    public void setTimeFormat(TimeFormat format)
    {
        timeFormat = format;
    }

    protected void putSpellAttributes(org.graphstream.util.cumulative.CumulativeSpells.Spell s)
        throws XMLStreamException
    {
        if(s.isStarted())
        {
            String start = s.isStartOpen() ? "startopen" : "start";
            String date = timeFormat.format.format(Double.valueOf(s.getStartDate()));
            stream.writeAttribute(start, date);
        }
        if(s.isEnded())
        {
            String end = s.isEndOpen() ? "endopen" : "end";
            String date = timeFormat.format.format(Double.valueOf(s.getEndDate()));
            stream.writeAttribute(end, date);
        }
    }

    protected void outputEndOfFile()
        throws IOException
    {
        try
        {
            if(graphSpells != null)
            {
                exportGraphSpells();
                graphSpells = null;
            }
            endElement(stream, false);
            stream.writeEndDocument();
            stream.flush();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
    }

    protected void outputHeader()
        throws IOException
    {
        Calendar cal = Calendar.getInstance();
        Date date = cal.getTime();
        DateFormat df = DateFormat.getDateTimeInstance(3, 3);
        try
        {
            stream = XMLOutputFactory.newFactory().createXMLStreamWriter(output);
            stream.writeStartDocument("UTF-8", "1.0");
            startElement(stream, "gexf");
            stream.writeAttribute("xmlns", "http://www.gexf.net/1.2draft");
            stream.writeAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
            stream.writeAttribute("xsi:schemaLocation", "http://www.gexf.net/1.2draft http://www.gexf.net/1.2draft/gexf.xsd");
            stream.writeAttribute("version", "1.2");
            startElement(stream, "meta");
            stream.writeAttribute("lastmodifieddate", df.format(date));
            startElement(stream, "creator");
            stream.writeCharacters((new StringBuilder()).append("GraphStream - ").append(getClass().getName()).toString());
            endElement(stream, true);
            endElement(stream, false);
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        catch(FactoryConfigurationError e)
        {
            throw new IOException(e);
        }
    }

    protected void startElement(XMLStreamWriter stream, String name)
        throws XMLStreamException
    {
        if(smart)
        {
            stream.writeCharacters("\n");
            for(int i = 0; i < depth; i++)
                stream.writeCharacters(" ");

        }
        stream.writeStartElement(name);
        depth++;
    }

    protected void endElement(XMLStreamWriter stream, boolean leaf)
        throws XMLStreamException
    {
        depth--;
        if(smart && !leaf)
        {
            stream.writeCharacters("\n");
            for(int i = 0; i < depth; i++)
                stream.writeCharacters(" ");

        }
        stream.writeEndElement();
    }

    protected void exportGraph(Graph g)
    {
        GEXFAttributeMap nodeAttributes = new GEXFAttributeMap("node", g);
        GEXFAttributeMap edgeAttributes = new GEXFAttributeMap("edge", g);
        try
        {
            startElement(stream, "graph");
            stream.writeAttribute("defaultedgetype", "undirected");
            nodeAttributes.export(stream);
            edgeAttributes.export(stream);
            startElement(stream, "nodes");
            Node n;
            for(Iterator i$ = g.getEachNode().iterator(); i$.hasNext(); endElement(stream, n.getAttributeCount() == 0))
            {
                n = (Node)i$.next();
                startElement(stream, "node");
                stream.writeAttribute("id", n.getId());
                if(n.hasAttribute("label"))
                    stream.writeAttribute("label", n.getAttribute("label").toString());
                if(n.getAttributeCount() <= 0)
                    continue;
                startElement(stream, "attvalues");
                String key;
                for(Iterator i$ = n.getAttributeKeySet().iterator(); i$.hasNext(); nodeAttributes.push(stream, n, key))
                    key = (String)i$.next();

                endElement(stream, false);
            }

            endElement(stream, false);
            startElement(stream, "edges");
            Edge e;
            for(Iterator i$ = g.getEachEdge().iterator(); i$.hasNext(); endElement(stream, e.getAttributeCount() == 0))
            {
                e = (Edge)i$.next();
                startElement(stream, "edge");
                stream.writeAttribute("id", e.getId());
                stream.writeAttribute("source", e.getSourceNode().getId());
                stream.writeAttribute("target", e.getTargetNode().getId());
                if(e.getAttributeCount() <= 0)
                    continue;
                startElement(stream, "attvalues");
                String key;
                for(Iterator i$ = e.getAttributeKeySet().iterator(); i$.hasNext(); edgeAttributes.push(stream, e, key))
                    key = (String)i$.next();

                endElement(stream, false);
            }

            endElement(stream, false);
            endElement(stream, false);
        }
        catch(XMLStreamException e1)
        {
            e1.printStackTrace();
        }
    }

    protected void exportGraphSpells()
    {
        GEXFAttributeMap nodeAttributes = new GEXFAttributeMap("node", graphSpells);
        GEXFAttributeMap edgeAttributes = new GEXFAttributeMap("edge", graphSpells);
        try
        {
            startElement(stream, "graph");
            stream.writeAttribute("mode", "dynamic");
            stream.writeAttribute("defaultedgetype", "undirected");
            stream.writeAttribute("timeformat", timeFormat.name().toLowerCase());
            nodeAttributes.export(stream);
            edgeAttributes.export(stream);
            startElement(stream, "nodes");
            CumulativeAttributes attr;
            CumulativeSpells spells;
            for(Iterator i$ = graphSpells.getNodes().iterator(); i$.hasNext(); endElement(stream, spells.isEternal() && attr.getAttributesCount() == 0))
            {
                String nodeId = (String)i$.next();
                startElement(stream, "node");
                stream.writeAttribute("id", nodeId);
                attr = graphSpells.getNodeAttributes(nodeId);
                Object label = attr.getAny("label");
                if(label != null)
                    stream.writeAttribute("label", label.toString());
                spells = graphSpells.getNodeSpells(nodeId);
                if(!spells.isEternal())
                {
                    startElement(stream, "spells");
                    for(int i = 0; i < spells.getSpellCount(); i++)
                    {
                        org.graphstream.util.cumulative.CumulativeSpells.Spell s = spells.getSpell(i);
                        startElement(stream, "spell");
                        putSpellAttributes(s);
                        endElement(stream, true);
                    }

                    endElement(stream, false);
                }
                if(attr.getAttributesCount() > 0)
                {
                    startElement(stream, "attvalues");
                    nodeAttributes.push(stream, nodeId, graphSpells);
                    endElement(stream, false);
                }
            }

            endElement(stream, false);
            startElement(stream, "edges");
            CumulativeAttributes attr;
            CumulativeSpells spells;
            for(Iterator i$ = graphSpells.getEdges().iterator(); i$.hasNext(); endElement(stream, spells.isEternal() && attr.getAttributesCount() == 0))
            {
                String edgeId = (String)i$.next();
                startElement(stream, "edge");
                org.graphstream.util.cumulative.GraphSpells.EdgeData data = graphSpells.getEdgeData(edgeId);
                stream.writeAttribute("id", edgeId);
                stream.writeAttribute("source", data.getSource());
                stream.writeAttribute("target", data.getTarget());
                attr = graphSpells.getEdgeAttributes(edgeId);
                spells = graphSpells.getEdgeSpells(edgeId);
                if(!spells.isEternal())
                {
                    startElement(stream, "spells");
                    for(int i = 0; i < spells.getSpellCount(); i++)
                    {
                        org.graphstream.util.cumulative.CumulativeSpells.Spell s = spells.getSpell(i);
                        startElement(stream, "spell");
                        putSpellAttributes(s);
                        endElement(stream, true);
                    }

                    endElement(stream, false);
                }
                if(attr.getAttributesCount() > 0)
                {
                    startElement(stream, "attvalues");
                    edgeAttributes.push(stream, edgeId, graphSpells);
                    endElement(stream, false);
                }
            }

            endElement(stream, false);
            endElement(stream, false);
        }
        catch(XMLStreamException e1)
        {
            e1.printStackTrace();
        }
    }

    protected void checkGraphSpells()
    {
        if(graphSpells == null)
            graphSpells = new GraphSpells();
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        checkGraphSpells();
        graphSpells.edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        checkGraphSpells();
        graphSpells.edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        checkGraphSpells();
        graphSpells.edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        checkGraphSpells();
        graphSpells.graphAttributeAdded(sourceId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        checkGraphSpells();
        graphSpells.graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        checkGraphSpells();
        graphSpells.graphAttributeRemoved(sourceId, timeId, attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        checkGraphSpells();
        graphSpells.nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        checkGraphSpells();
        graphSpells.nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        checkGraphSpells();
        graphSpells.nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        checkGraphSpells();
        graphSpells.edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        checkGraphSpells();
        graphSpells.edgeRemoved(sourceId, timeId, edgeId);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        checkGraphSpells();
        graphSpells.graphCleared(sourceId, timeId);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        checkGraphSpells();
        graphSpells.nodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        checkGraphSpells();
        graphSpells.nodeRemoved(sourceId, timeId, nodeId);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        checkGraphSpells();
        graphSpells.stepBegins(sourceId, timeId, step);
    }

    XMLStreamWriter stream;
    boolean smart;
    int depth;
    int currentAttributeIndex;
    GraphSpells graphSpells;
    TimeFormat timeFormat;
}
