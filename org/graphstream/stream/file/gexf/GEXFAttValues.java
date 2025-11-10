// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFAttValues.java

package org.graphstream.stream.file.gexf;

import java.lang.reflect.Array;
import java.util.*;
import javax.xml.stream.XMLStreamException;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFAttValue, GEXFElement, GEXFAttribute, GEXF, 
//            SmartXMLWriter

public class GEXFAttValues
    implements GEXFElement
{

    public GEXFAttValues(GEXF root)
    {
        this.root = root;
        values = new HashMap();
    }

    public void attributeUpdated(GEXFAttribute decl, Object value)
    {
        if(!values.containsKey(Integer.valueOf(decl.id)))
            values.put(Integer.valueOf(decl.id), new LinkedList());
        LinkedList attr = (LinkedList)values.get(Integer.valueOf(decl.id));
        if(value != null)
        {
            if(attr.size() > 0)
                if(((GEXFAttValue)attr.getLast()).start == root.step)
                    attr.removeLast();
                else
                    ((GEXFAttValue)attr.getLast()).end = root.step;
            GEXFAttValue av = new GEXFAttValue(root, Integer.toString(decl.id), formatValue(value));
            attr.add(av);
        } else
        if(attr.size() > 0)
            ((GEXFAttValue)attr.getLast()).end = root.step;
    }

    String formatValue(Object o)
    {
        if(o == null)
            return "<null>";
        if(o.getClass().isArray())
        {
            StringBuilder buffer = new StringBuilder();
            for(int i = 0; i < Array.getLength(o); i++)
            {
                Object ochild = Array.get(o, i);
                if(i > 0)
                    buffer.append("|");
                if(ochild != null)
                    buffer.append(ochild.toString());
            }

            o = buffer;
        }
        return o.toString();
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        if(values.size() == 0)
            return;
        stream.startElement("attvalues");
        for(Iterator i$ = values.values().iterator(); i$.hasNext();)
        {
            LinkedList attrValues = (LinkedList)i$.next();
            int i = 0;
            while(i < attrValues.size()) 
            {
                ((GEXFAttValue)attrValues.get(i)).export(stream);
                i++;
            }
        }

        stream.endElement();
    }

    GEXF root;
    HashMap values;
}
