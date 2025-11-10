// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFMeta.java

package org.graphstream.stream.file.gexf;

import java.text.DateFormat;
import java.util.Calendar;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFElement, SmartXMLWriter

public class GEXFMeta
    implements GEXFElement
{

    public GEXFMeta()
    {
        creator = (new StringBuilder()).append("GraphStream using ").append(getClass().getName()).toString();
        keywords = "";
        description = "";
    }

    public GEXFMeta(String creator, String keywords, String description)
    {
        this.creator = creator;
        this.keywords = keywords;
        this.description = description;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        Calendar cal = Calendar.getInstance();
        java.util.Date date = cal.getTime();
        DateFormat df = DateFormat.getDateTimeInstance(3, 3);
        stream.startElement("meta");
        stream.stream.writeAttribute("lastmodifieddate", df.format(date));
        stream.leafWithText("creator", creator);
        stream.leafWithText("keywords", keywords);
        stream.leafWithText("description", description);
        stream.endElement();
    }

    String creator;
    String keywords;
    String description;
}
