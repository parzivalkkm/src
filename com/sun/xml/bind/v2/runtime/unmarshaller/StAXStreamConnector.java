// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXStreamConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.WhiteSpaceProcessor;
import java.lang.reflect.Constructor;
import javax.xml.stream.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            StAXConnector, InterningXmlVisitor, XmlVisitor, TagName, 
//            UnmarshallingContext

class StAXStreamConnector extends StAXConnector
{

    public static StAXConnector create(XMLStreamReader reader, XmlVisitor visitor)
    {
        Class readerClass = reader.getClass();
        if(FI_STAX_READER_CLASS != null && FI_STAX_READER_CLASS.isAssignableFrom(readerClass) && FI_CONNECTOR_CTOR != null)
            try
            {
                return (StAXConnector)FI_CONNECTOR_CTOR.newInstance(new Object[] {
                    reader, visitor
                });
            }
            catch(Exception exception) { }
        boolean isZephyr = readerClass.getName().equals("com.sun.xml.stream.XMLReaderImpl");
        if((!getBoolProp(reader, "org.codehaus.stax2.internNames") || !getBoolProp(reader, "org.codehaus.stax2.internNsUris")) && !isZephyr && !checkImplementaionNameOfSjsxp(reader))
            visitor = new InterningXmlVisitor(visitor);
        if(STAX_EX_READER_CLASS != null && STAX_EX_READER_CLASS.isAssignableFrom(readerClass))
            try
            {
                return (StAXConnector)STAX_EX_CONNECTOR_CTOR.newInstance(new Object[] {
                    reader, visitor
                });
            }
            catch(Exception exception1) { }
        return new StAXStreamConnector(reader, visitor);
    }

    private static boolean checkImplementaionNameOfSjsxp(XMLStreamReader reader)
    {
        try
        {
            Object name = reader.getProperty("http://java.sun.com/xml/stream/properties/implementation-name");
            return name != null && name.equals("sjsxp");
        }
        catch(Exception e)
        {
            return false;
        }
    }

    private static boolean getBoolProp(XMLStreamReader r, String n)
    {
        try
        {
            Object o = r.getProperty(n);
            if(o instanceof Boolean)
                return ((Boolean)o).booleanValue();
        }
        catch(Exception e)
        {
            return false;
        }
        return false;
    }

    protected StAXStreamConnector(XMLStreamReader staxStreamReader, XmlVisitor visitor)
    {
        super(visitor);
        textReported = false;
        this.staxStreamReader = staxStreamReader;
    }

    public void bridge()
        throws XMLStreamException
    {
        try
        {
            int depth = 0;
            int event = staxStreamReader.getEventType();
            if(event == 7)
                while(!staxStreamReader.isStartElement()) 
                    event = staxStreamReader.next();
            if(event != 1)
                throw new IllegalStateException((new StringBuilder()).append("The current event is not START_ELEMENT\n but ").append(event).toString());
            handleStartDocument(staxStreamReader.getNamespaceContext());
label0:
            do
            {
                switch(event)
                {
                case 3: // '\003'
                case 5: // '\005'
                case 7: // '\007'
                case 8: // '\b'
                case 9: // '\t'
                case 10: // '\n'
                case 11: // '\013'
                default:
                    break;

                case 1: // '\001'
                    handleStartElement();
                    depth++;
                    break;

                case 2: // '\002'
                    depth--;
                    handleEndElement();
                    if(depth != 0)
                        break;
                    break label0;

                case 4: // '\004'
                case 6: // '\006'
                case 12: // '\f'
                    handleCharacters();
                    break;
                }
                event = staxStreamReader.next();
            } while(true);
            staxStreamReader.next();
            handleEndDocument();
        }
        catch(SAXException e)
        {
            throw new XMLStreamException(e);
        }
    }

    protected Location getCurrentLocation()
    {
        return staxStreamReader.getLocation();
    }

    protected String getCurrentQName()
    {
        return getQName(staxStreamReader.getPrefix(), staxStreamReader.getLocalName());
    }

    private void handleEndElement()
        throws SAXException
    {
        processText(false);
        tagName.uri = fixNull(staxStreamReader.getNamespaceURI());
        tagName.local = staxStreamReader.getLocalName();
        visitor.endElement(tagName);
        int nsCount = staxStreamReader.getNamespaceCount();
        for(int i = nsCount - 1; i >= 0; i--)
            visitor.endPrefixMapping(fixNull(staxStreamReader.getNamespacePrefix(i)));

    }

    private void handleStartElement()
        throws SAXException
    {
        processText(true);
        int nsCount = staxStreamReader.getNamespaceCount();
        for(int i = 0; i < nsCount; i++)
            visitor.startPrefixMapping(fixNull(staxStreamReader.getNamespacePrefix(i)), fixNull(staxStreamReader.getNamespaceURI(i)));

        tagName.uri = fixNull(staxStreamReader.getNamespaceURI());
        tagName.local = staxStreamReader.getLocalName();
        tagName.atts = attributes;
        visitor.startElement(tagName);
    }

    protected void handleCharacters()
        throws XMLStreamException, SAXException
    {
        if(predictor.expectText())
            buffer.append(staxStreamReader.getTextCharacters(), staxStreamReader.getTextStart(), staxStreamReader.getTextLength());
    }

    private void processText(boolean ignorable)
        throws SAXException
    {
        if(predictor.expectText() && (!ignorable || !WhiteSpaceProcessor.isWhiteSpace(buffer) || context.getCurrentState().isMixed()))
            if(textReported)
                textReported = false;
            else
                visitor.text(buffer);
        buffer.setLength(0);
    }

    private static Class initFIStAXReaderClass()
    {
        try
        {
            Class fisr = Class.forName("org.jvnet.fastinfoset.stax.FastInfosetStreamReader");
            Class sdp = Class.forName("com.sun.xml.fastinfoset.stax.StAXDocumentParser");
            if(fisr.isAssignableFrom(sdp))
                return sdp;
        }
        catch(Throwable e)
        {
            return null;
        }
        return null;
    }

    private static Constructor initFastInfosetConnectorClass()
    {
        Class c;
        try
        {
            if(FI_STAX_READER_CLASS == null)
                return null;
        }
        catch(Throwable e)
        {
            return null;
        }
        c = Class.forName("com.sun.xml.bind.v2.runtime.unmarshaller.FastInfosetConnector");
        return c.getConstructor(new Class[] {
            FI_STAX_READER_CLASS, com/sun/xml/bind/v2/runtime/unmarshaller/XmlVisitor
        });
    }

    private static Class initStAXExReader()
    {
        try
        {
            return Class.forName("org.jvnet.staxex.XMLStreamReaderEx");
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private static Constructor initStAXExConnector()
    {
        try
        {
            Class c = Class.forName("com.sun.xml.bind.v2.runtime.unmarshaller.StAXExConnector");
            return c.getConstructor(new Class[] {
                STAX_EX_READER_CLASS, com/sun/xml/bind/v2/runtime/unmarshaller/XmlVisitor
            });
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private final XMLStreamReader staxStreamReader;
    protected final StringBuilder buffer = new StringBuilder();
    protected boolean textReported;
    private final Attributes attributes = new Attributes() {

        public int getLength()
        {
            return staxStreamReader.getAttributeCount();
        }

        public String getURI(int index)
        {
            String uri = staxStreamReader.getAttributeNamespace(index);
            if(uri == null)
                return "";
            else
                return uri;
        }

        public String getLocalName(int index)
        {
            return staxStreamReader.getAttributeLocalName(index);
        }

        public String getQName(int index)
        {
            String prefix = staxStreamReader.getAttributePrefix(index);
            if(prefix == null || prefix.length() == 0)
                return getLocalName(index);
            else
                return (new StringBuilder()).append(prefix).append(':').append(getLocalName(index)).toString();
        }

        public String getType(int index)
        {
            return staxStreamReader.getAttributeType(index);
        }

        public String getValue(int index)
        {
            return staxStreamReader.getAttributeValue(index);
        }

        public int getIndex(String uri, String localName)
        {
            for(int i = getLength() - 1; i >= 0; i--)
                if(localName.equals(getLocalName(i)) && uri.equals(getURI(i)))
                    return i;

            return -1;
        }

        public int getIndex(String qName)
        {
            for(int i = getLength() - 1; i >= 0; i--)
                if(qName.equals(getQName(i)))
                    return i;

            return -1;
        }

        public String getType(String uri, String localName)
        {
            int index = getIndex(uri, localName);
            if(index < 0)
                return null;
            else
                return getType(index);
        }

        public String getType(String qName)
        {
            int index = getIndex(qName);
            if(index < 0)
                return null;
            else
                return getType(index);
        }

        public String getValue(String uri, String localName)
        {
            int index = getIndex(uri, localName);
            if(index < 0)
                return null;
            else
                return getValue(index);
        }

        public String getValue(String qName)
        {
            int index = getIndex(qName);
            if(index < 0)
                return null;
            else
                return getValue(index);
        }

        final StAXStreamConnector this$0;

            
            {
                this.this$0 = StAXStreamConnector.this;
                super();
            }
    }
;
    private static final Class FI_STAX_READER_CLASS = initFIStAXReaderClass();
    private static final Constructor FI_CONNECTOR_CTOR = initFastInfosetConnectorClass();
    private static final Class STAX_EX_READER_CLASS = initStAXExReader();
    private static final Constructor STAX_EX_CONNECTOR_CTOR = initStAXExConnector();


}
