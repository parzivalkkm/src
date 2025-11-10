// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFSpells.java

package org.graphstream.stream.file.gexf;

import java.util.LinkedList;
import javax.xml.stream.XMLStreamException;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFSpell, GEXFElement, GEXF, SmartXMLWriter

public class GEXFSpells
    implements GEXFElement
{

    public GEXFSpells(GEXF root)
    {
        this.root = root;
        spells = new LinkedList();
    }

    public void start()
    {
        double date = root.step;
        if(spells.size() == 0 || ((GEXFSpell)spells.getLast()).closed)
        {
            GEXFSpell spell = new GEXFSpell(root);
            spell.start = date;
            spells.add(spell);
        }
    }

    public void end()
    {
        double date = root.step;
        if(spells.size() > 0 && !((GEXFSpell)spells.getLast()).closed)
        {
            GEXFSpell spell = (GEXFSpell)spells.getLast();
            spell.end = date;
            spell.closed = true;
        }
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        if(spells.size() == 0)
            return;
        stream.startElement("spells");
        for(int i = 0; i < spells.size(); i++)
            ((GEXFSpell)spells.get(i)).export(stream);

        stream.endElement();
    }

    GEXF root;
    LinkedList spells;
}
