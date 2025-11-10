// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXF.java

package org.graphstream.stream.file.gexf;

import java.util.HashMap;
import java.util.HashSet;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.graphstream.stream.PipeBase;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFMeta, GEXFGraph, GEXFAttribute, GEXFElement, 
//            SmartXMLWriter, GEXFAttributes

public class GEXF extends PipeBase
    implements GEXFElement
{

    public GEXF()
    {
        meta = new GEXFMeta();
        currentAttributeIndex = 0;
        step = 0.0D;
        graph = new GEXFGraph(this);
        timeFormat = GEXFElement.TimeFormat.DOUBLE;
        extensions = new HashSet();
        extensions.add(GEXFElement.Extension.DATA);
        extensions.add(GEXFElement.Extension.DYNAMICS);
        extensions.add(GEXFElement.Extension.VIZ);
    }

    public GEXFElement.TimeFormat getTimeFormat()
    {
        return timeFormat;
    }

    public boolean isExtensionEnable(GEXFElement.Extension ext)
    {
        return extensions.contains(ext);
    }

    public void disable(GEXFElement.Extension ext)
    {
        extensions.remove(ext);
    }

    public void enable(GEXFElement.Extension ext)
    {
        extensions.add(ext);
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        stream.startElement("gexf");
        stream.stream.writeAttribute("xmlns", "http://www.gexf.net/1.2draft");
        stream.stream.writeAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
        if(isExtensionEnable(GEXFElement.Extension.VIZ))
            stream.stream.writeAttribute("xmlns:viz", "http://www.gexf.net/1.2draft/viz");
        stream.stream.writeAttribute("xsi:schemaLocation", "http://www.gexf.net/1.2draft http://www.gexf.net/1.2draft/gexf.xsd");
        stream.stream.writeAttribute("version", "1.2");
        meta.export(stream);
        graph.export(stream);
        stream.endElement();
    }

    int getNewAttributeIndex()
    {
        return currentAttributeIndex++;
    }

    GEXFAttribute getNodeAttribute(String key)
    {
        return (GEXFAttribute)graph.nodesAttributes.attributes.get(key);
    }

    GEXFAttribute getEdgeAttribute(String key)
    {
        return (GEXFAttribute)graph.edgesAttributes.attributes.get(key);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        this.step = step;
        super.stepBegins(sourceId, timeId, step);
    }

    public static final String XMLNS = "http://www.gexf.net/1.2draft";
    public static final String XMLNS_XSI = "http://www.w3.org/2001/XMLSchema-instance";
    public static final String XMLNS_SL = "http://www.gexf.net/1.2draft http://www.gexf.net/1.2draft/gexf.xsd";
    public static final String XMLNS_VIZ = "http://www.gexf.net/1.2draft/viz";
    public static final String VERSION = "1.2";
    GEXFMeta meta;
    GEXFGraph graph;
    int currentAttributeIndex;
    double step;
    HashSet extensions;
    GEXFElement.TimeFormat timeFormat;
}
