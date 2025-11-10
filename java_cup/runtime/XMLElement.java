// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLElement.java

package java_cup.runtime;

import java.util.*;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package java_cup.runtime:
//            ScannerBuffer, Symbol, ComplexSymbolFactory

public abstract class XMLElement
{
    public static class Error extends XMLElement
    {

        public boolean hasChildren()
        {
            return false;
        }

        public List selectById(String s)
        {
            return new LinkedList();
        }

        public ComplexSymbolFactory.Location left()
        {
            return l;
        }

        public ComplexSymbolFactory.Location right()
        {
            return r;
        }

        public String toString()
        {
            return (new StringBuilder("<error left=\"")).append(l).append("\" right=\"").append(r).append("\"/>").toString();
        }

        protected void dump(XMLStreamWriter writer)
            throws XMLStreamException
        {
            writer.writeStartElement("error");
            writer.writeAttribute("left", (new StringBuilder()).append(left()).toString());
            writer.writeAttribute("right", (new StringBuilder()).append(right()).toString());
            writer.writeEndElement();
        }

        ComplexSymbolFactory.Location l;
        ComplexSymbolFactory.Location r;

        public Error(ComplexSymbolFactory.Location l, ComplexSymbolFactory.Location r)
        {
            this.l = l;
            this.r = r;
        }
    }

    public static class NonTerminal extends XMLElement
    {

        public boolean hasChildren()
        {
            return !list.isEmpty();
        }

        public List getChildren()
        {
            return list;
        }

        public List selectById(String s)
        {
            LinkedList response = new LinkedList();
            if(tagname.equals(s))
                response.add(this);
            List selection;
            for(Iterator iterator = list.iterator(); iterator.hasNext(); response.addAll(selection))
            {
                XMLElement e = (XMLElement)iterator.next();
                selection = e.selectById(s);
            }

            return response;
        }

        public int getVariant()
        {
            return variant;
        }

        public ComplexSymbolFactory.Location left()
        {
            for(Iterator iterator = list.iterator(); iterator.hasNext();)
            {
                XMLElement e = (XMLElement)iterator.next();
                ComplexSymbolFactory.Location loc = e.left();
                if(loc != null)
                    return loc;
            }

            return null;
        }

        public ComplexSymbolFactory.Location right()
        {
            for(Iterator it = list.descendingIterator(); it.hasNext();)
            {
                ComplexSymbolFactory.Location loc = ((XMLElement)it.next()).right();
                if(loc != null)
                    return loc;
            }

            return null;
        }

        public String toString()
        {
            if(list.isEmpty())
                return (new StringBuilder("<nonterminal id=\"")).append(tagname).append("\" variant=\"").append(variant).append("\" />").toString();
            String ret = (new StringBuilder("<nonterminal id=\"")).append(tagname).append("\" left=\"").append(left()).append("\" right=\"").append(right()).append("\" variant=\"").append(variant).append("\">").toString();
            for(Iterator iterator = list.iterator(); iterator.hasNext();)
            {
                XMLElement e = (XMLElement)iterator.next();
                ret = (new StringBuilder(String.valueOf(ret))).append(e.toString()).toString();
            }

            return (new StringBuilder(String.valueOf(ret))).append("</nonterminal>").toString();
        }

        protected void dump(XMLStreamWriter writer)
            throws XMLStreamException
        {
            writer.writeStartElement("nonterminal");
            writer.writeAttribute("id", tagname);
            writer.writeAttribute("variant", (new StringBuilder(String.valueOf(variant))).toString());
            ComplexSymbolFactory.Location loc = left();
            if(loc != null)
                loc.toXML(writer, "left");
            XMLElement e;
            for(Iterator iterator = list.iterator(); iterator.hasNext(); e.dump(writer))
                e = (XMLElement)iterator.next();

            loc = right();
            if(loc != null)
                loc.toXML(writer, "right");
            writer.writeEndElement();
        }

        private int variant;
        LinkedList list;

        public transient NonTerminal(String tagname, int variant, XMLElement l[])
        {
            this.tagname = tagname;
            this.variant = variant;
            list = new LinkedList(Arrays.asList(l));
        }
    }

    public static class Terminal extends XMLElement
    {

        public boolean hasChildren()
        {
            return false;
        }

        public List selectById(String s)
        {
            List ret = new LinkedList();
            if(tagname.equals(s))
                ret.add(this);
            return ret;
        }

        public Object value()
        {
            return value;
        }

        public ComplexSymbolFactory.Location left()
        {
            return l;
        }

        public ComplexSymbolFactory.Location right()
        {
            return r;
        }

        public String toString()
        {
            return value != null ? (new StringBuilder("<terminal id=\"")).append(tagname).append("\" left=\"").append(l).append("\" right=\"").append(r).append("\">").append(value).append("</terminal>").toString() : (new StringBuilder("<terminal id=\"")).append(tagname).append("\"/>").toString();
        }

        protected void dump(XMLStreamWriter writer)
            throws XMLStreamException
        {
            writer.writeStartElement("terminal");
            writer.writeAttribute("id", tagname);
            writer.writeAttribute("left", (new StringBuilder()).append(left()).toString());
            writer.writeAttribute("right", (new StringBuilder()).append(right()).toString());
            if(value != null)
                writer.writeCharacters((new StringBuilder()).append(value).toString());
            writer.writeEndElement();
        }

        ComplexSymbolFactory.Location l;
        ComplexSymbolFactory.Location r;
        Object value;

        public Terminal(ComplexSymbolFactory.Location l, String symbolname, ComplexSymbolFactory.Location r)
        {
            this(l, symbolname, null, r);
        }

        public Terminal(ComplexSymbolFactory.Location l, String symbolname, Object i, ComplexSymbolFactory.Location r)
        {
            this.l = l;
            this.r = r;
            value = i;
            tagname = symbolname;
        }
    }


    public XMLElement()
    {
    }

    public abstract List selectById(String s);

    public static transient void dump(XMLStreamWriter writer, XMLElement elem, String blacklist[])
        throws XMLStreamException
    {
        dump(null, writer, elem, blacklist);
    }

    public static transient void dump(ScannerBuffer buffer, XMLStreamWriter writer, XMLElement elem, String blacklist[])
        throws XMLStreamException
    {
        writer.writeStartDocument("utf-8", "1.0");
        writer.writeProcessingInstruction("xml-stylesheet", "href=\"tree.xsl\" type=\"text/xsl\"");
        writer.writeStartElement("document");
        if(blacklist.length > 0)
        {
            writer.writeStartElement("blacklist");
            String as[];
            int j = (as = blacklist).length;
            for(int i = 0; i < j; i++)
            {
                String s = as[i];
                writer.writeStartElement("symbol");
                writer.writeCharacters(s);
                writer.writeEndElement();
            }

            writer.writeEndElement();
        }
        writer.writeStartElement("parsetree");
        elem.dump(writer);
        writer.writeEndElement();
        if(buffer != null)
        {
            writer.writeStartElement("tokensequence");
            for(Iterator iterator = buffer.getBuffered().iterator(); iterator.hasNext();)
            {
                Symbol s = (Symbol)iterator.next();
                if(s instanceof ComplexSymbolFactory.ComplexSymbol)
                {
                    ComplexSymbolFactory.ComplexSymbol cs = (ComplexSymbolFactory.ComplexSymbol)s;
                    if(cs.value != null)
                    {
                        writer.writeStartElement("token");
                        writer.writeAttribute("name", cs.getName());
                        cs.getLeft().toXML(writer, "left");
                        writer.writeCharacters((new StringBuilder()).append(cs.value).toString());
                        cs.getRight().toXML(writer, "right");
                        writer.writeEndElement();
                    } else
                    {
                        writer.writeStartElement("keyword");
                        writer.writeAttribute("left", (new StringBuilder()).append(cs.getLeft()).toString());
                        writer.writeAttribute("right", (new StringBuilder()).append(cs.getRight()).toString());
                        writer.writeCharacters((new StringBuilder(String.valueOf(cs.getName()))).toString());
                        writer.writeEndElement();
                    }
                } else
                if(s instanceof Symbol)
                {
                    writer.writeStartElement("token");
                    writer.writeCharacters(s.toString());
                    writer.writeEndElement();
                }
            }

            writer.writeEndElement();
        }
        writer.writeEndElement();
        writer.writeEndDocument();
        writer.flush();
        writer.close();
    }

    public String getTagname()
    {
        return tagname;
    }

    public abstract ComplexSymbolFactory.Location right();

    public abstract ComplexSymbolFactory.Location left();

    protected abstract void dump(XMLStreamWriter xmlstreamwriter)
        throws XMLStreamException;

    public List getChildren()
    {
        return new LinkedList();
    }

    public boolean hasChildren()
    {
        return false;
    }

    protected String tagname;
}
