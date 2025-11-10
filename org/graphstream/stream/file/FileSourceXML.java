// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceXML.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;
import org.graphstream.stream.SourceBase;

// Referenced classes of package org.graphstream.stream.file:
//            FileSource

public abstract class FileSourceXML extends SourceBase
    implements FileSource, XMLStreamConstants
{
    protected class Parser
    {

        protected String __characters()
            throws IOException, XMLStreamException
        {
            StringBuilder buffer = new StringBuilder();
            XMLEvent e;
            for(e = getNextEvent(); e.getEventType() == 4; e = getNextEvent())
                buffer.append(e.asCharacters());

            pushback(e);
            return buffer.toString();
        }

        protected EnumMap getAttributes(Class cls, StartElement e)
        {
            EnumMap values = new EnumMap(cls);
            Iterator attributes = e.asStartElement().getAttributes();
label0:
            do
            {
                if(attributes.hasNext())
                {
                    Attribute a = (Attribute)attributes.next();
                    int i = 0;
                    do
                    {
                        if(i >= ((Enum[])cls.getEnumConstants()).length)
                            continue label0;
                        if(((Enum[])cls.getEnumConstants())[i].name().equals(toConstantName(a)))
                        {
                            values.put(((Enum[])cls.getEnumConstants())[i], a.getValue());
                            continue label0;
                        }
                        i++;
                    } while(true);
                }
                return values;
            } while(true);
        }

        protected transient void checkRequiredAttributes(XMLEvent e, EnumMap attributes, Enum required[])
            throws XMLStreamException
        {
            if(required != null)
            {
                for(int i = 0; i < required.length; i++)
                    if(!attributes.containsKey(required[i]))
                        throw newParseError(e, "'%s' attribute is required for <%s> element", new Object[] {
                            required[i].name().toLowerCase(), e.asStartElement().getName().getLocalPart()
                        });

            }
        }

        final FileSourceXML this$0;

        protected Parser()
        {
            this$0 = FileSourceXML.this;
            super();
        }
    }


    protected FileSourceXML()
    {
        events = new Stack();
    }

    public void readAll(String fileName)
        throws IOException
    {
        readAll(((Reader) (new FileReader(fileName))));
    }

    public void readAll(URL url)
        throws IOException
    {
        readAll(url.openStream());
    }

    public void readAll(InputStream stream)
        throws IOException
    {
        readAll(((Reader) (new InputStreamReader(stream))));
    }

    public void readAll(Reader reader)
        throws IOException
    {
        begin(reader);
        while(nextEvents()) ;
        end();
    }

    public void begin(String fileName)
        throws IOException
    {
        begin(((Reader) (new FileReader(fileName))));
    }

    public void begin(URL url)
        throws IOException
    {
        begin(url.openStream());
    }

    public void begin(InputStream stream)
        throws IOException
    {
        begin(((Reader) (new InputStreamReader(stream))));
    }

    public void begin(Reader reader)
        throws IOException
    {
        openStream(reader);
    }

    protected abstract void afterStartDocument()
        throws IOException, XMLStreamException;

    protected abstract void beforeEndDocument()
        throws IOException, XMLStreamException;

    public abstract boolean nextEvents()
        throws IOException;

    public boolean nextStep()
        throws IOException
    {
        return nextEvents();
    }

    public void end()
        throws IOException
    {
        closeStream();
    }

    protected XMLEvent getNextEvent()
        throws IOException, XMLStreamException
    {
        skipWhiteSpaces();
        if(events.size() > 0)
            return (XMLEvent)events.pop();
        else
            return reader.nextEvent();
    }

    protected void pushback(XMLEvent e)
    {
        events.push(e);
    }

    protected transient XMLStreamException newParseError(XMLEvent e, String msg, Object args[])
    {
        return new XMLStreamException(String.format(msg, args), e.getLocation());
    }

    protected boolean isEvent(XMLEvent e, int type, String name)
    {
        boolean valid = e.getEventType() == type;
        if(valid)
            switch(type)
            {
            case 1: // '\001'
                valid = e.asStartElement().getName().getLocalPart().equals(name);
                break;

            case 2: // '\002'
                valid = e.asEndElement().getName().getLocalPart().equals(name);
                break;

            case 10: // '\n'
                valid = ((Attribute)e).getName().getLocalPart().equals(name);
                break;
            }
        return valid;
    }

    protected void checkValid(XMLEvent e, int type, String name)
        throws XMLStreamException
    {
        boolean valid = isEvent(e, type, name);
        if(!valid)
            throw newParseError(e, "expecting %s, got %s", new Object[] {
                gotWhat(type, name), gotWhat(e)
            });
        else
            return;
    }

    private String gotWhat(XMLEvent e)
    {
        String v = null;
        switch(e.getEventType())
        {
        case 1: // '\001'
            v = e.asStartElement().getName().getLocalPart();
            break;

        case 2: // '\002'
            v = e.asEndElement().getName().getLocalPart();
            break;

        case 10: // '\n'
            v = ((Attribute)e).getName().getLocalPart();
            break;
        }
        return gotWhat(e.getEventType(), v);
    }

    private String gotWhat(int type, String v)
    {
        switch(type)
        {
        case 1: // '\001'
            return String.format("'<%s>'", new Object[] {
                v
            });

        case 2: // '\002'
            return String.format("'</%s>'", new Object[] {
                v
            });

        case 10: // '\n'
            return String.format("attribute '%s'", new Object[] {
                v
            });

        case 13: // '\r'
            return "namespace";

        case 3: // '\003'
            return "processing instruction";

        case 5: // '\005'
            return "comment";

        case 7: // '\007'
            return "document start";

        case 8: // '\b'
            return "document end";

        case 11: // '\013'
            return "dtd";

        case 4: // '\004'
            return "characters";

        case 6: // '\006'
        case 9: // '\t'
        case 12: // '\f'
        default:
            return "UNKNOWN";
        }
    }

    private void skipWhiteSpaces()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        do
            if(events.size() > 0)
                e = (XMLEvent)events.pop();
            else
                e = reader.nextEvent();
        while(isEvent(e, 4, null) && e.asCharacters().getData().matches("^\\s*$"));
        pushback(e);
    }

    protected void openStream(Reader stream)
        throws IOException
    {
        if(reader != null)
            closeStream();
        try
        {
            reader = XMLInputFactory.newInstance().createXMLEventReader(stream);
            XMLEvent e = getNextEvent();
            checkValid(e, 7, null);
            afterStartDocument();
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

    protected void closeStream()
        throws IOException
    {
        try
        {
            beforeEndDocument();
            reader.close();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        reader = null;
        break MISSING_BLOCK_LABEL_39;
        Exception exception;
        exception;
        reader = null;
        throw exception;
    }

    protected String toConstantName(Attribute a)
    {
        return toConstantName(a.getName().getLocalPart());
    }

    protected String toConstantName(String value)
    {
        return value.toUpperCase().replaceAll("\\W", "_");
    }

    protected XMLEventReader reader;
    private Stack events;
}
