// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamReaderToContentHandler.java

package com.sun.istack;

import javax.xml.namespace.QName;
import javax.xml.stream.*;
import org.xml.sax.*;
import org.xml.sax.helpers.AttributesImpl;

// Referenced classes of package com.sun.istack:
//            XMLStreamException2

public class XMLStreamReaderToContentHandler
{

    public XMLStreamReaderToContentHandler(XMLStreamReader staxCore, ContentHandler saxCore, boolean eagerQuit, boolean fragment)
    {
        this(staxCore, saxCore, eagerQuit, fragment, new String[0]);
    }

    public XMLStreamReaderToContentHandler(XMLStreamReader staxCore, ContentHandler saxCore, boolean eagerQuit, boolean fragment, String inscopeNamespaces[])
    {
        staxStreamReader = staxCore;
        saxHandler = saxCore;
        this.eagerQuit = eagerQuit;
        this.fragment = fragment;
        this.inscopeNamespaces = (String[])inscopeNamespaces.clone();
        if(!$assertionsDisabled && inscopeNamespaces.length % 2 != 0)
            throw new AssertionError();
        else
            return;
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
            handleStartDocument();
            for(int i = 0; i < inscopeNamespaces.length; i += 2)
                saxHandler.startPrefixMapping(inscopeNamespaces[i], inscopeNamespaces[i + 1]);

label0:
            do
            {
                switch(event)
                {
                case 1: // '\001'
                    depth++;
                    handleStartElement();
                    break;

                case 2: // '\002'
                    handleEndElement();
                    if(--depth != 0 || !eagerQuit)
                        break;
                    break label0;

                case 4: // '\004'
                    handleCharacters();
                    break;

                case 9: // '\t'
                    handleEntityReference();
                    break;

                case 3: // '\003'
                    handlePI();
                    break;

                case 5: // '\005'
                    handleComment();
                    break;

                case 11: // '\013'
                    handleDTD();
                    break;

                case 10: // '\n'
                    handleAttribute();
                    break;

                case 13: // '\r'
                    handleNamespace();
                    break;

                case 12: // '\f'
                    handleCDATA();
                    break;

                case 15: // '\017'
                    handleEntityDecl();
                    break;

                case 14: // '\016'
                    handleNotationDecl();
                    break;

                case 6: // '\006'
                    handleSpace();
                    break;

                case 7: // '\007'
                case 8: // '\b'
                default:
                    throw new InternalError((new StringBuilder()).append("processing event: ").append(event).toString());
                }
                event = staxStreamReader.next();
            } while(depth != 0);
            for(int i = 0; i < inscopeNamespaces.length; i += 2)
                saxHandler.endPrefixMapping(inscopeNamespaces[i]);

            handleEndDocument();
        }
        catch(SAXException e)
        {
            throw new XMLStreamException2(e);
        }
    }

    private void handleEndDocument()
        throws SAXException
    {
        if(fragment)
        {
            return;
        } else
        {
            saxHandler.endDocument();
            return;
        }
    }

    private void handleStartDocument()
        throws SAXException
    {
        if(fragment)
        {
            return;
        } else
        {
            saxHandler.setDocumentLocator(new Locator() {

                public int getColumnNumber()
                {
                    return staxStreamReader.getLocation().getColumnNumber();
                }

                public int getLineNumber()
                {
                    return staxStreamReader.getLocation().getLineNumber();
                }

                public String getPublicId()
                {
                    return staxStreamReader.getLocation().getPublicId();
                }

                public String getSystemId()
                {
                    return staxStreamReader.getLocation().getSystemId();
                }

                final XMLStreamReaderToContentHandler this$0;

            
            {
                this.this$0 = XMLStreamReaderToContentHandler.this;
                super();
            }
            }
);
            saxHandler.startDocument();
            return;
        }
    }

    private void handlePI()
        throws XMLStreamException
    {
        try
        {
            saxHandler.processingInstruction(staxStreamReader.getPITarget(), staxStreamReader.getPIData());
        }
        catch(SAXException e)
        {
            throw new XMLStreamException2(e);
        }
    }

    private void handleCharacters()
        throws XMLStreamException
    {
        try
        {
            saxHandler.characters(staxStreamReader.getTextCharacters(), staxStreamReader.getTextStart(), staxStreamReader.getTextLength());
        }
        catch(SAXException e)
        {
            throw new XMLStreamException2(e);
        }
    }

    private void handleEndElement()
        throws XMLStreamException
    {
        QName qName = staxStreamReader.getName();
        try
        {
            String pfix = qName.getPrefix();
            String rawname = pfix != null && pfix.length() != 0 ? (new StringBuilder()).append(pfix).append(':').append(qName.getLocalPart()).toString() : qName.getLocalPart();
            saxHandler.endElement(qName.getNamespaceURI(), qName.getLocalPart(), rawname);
            int nsCount = staxStreamReader.getNamespaceCount();
            for(int i = nsCount - 1; i >= 0; i--)
            {
                String prefix = staxStreamReader.getNamespacePrefix(i);
                if(prefix == null)
                    prefix = "";
                saxHandler.endPrefixMapping(prefix);
            }

        }
        catch(SAXException e)
        {
            throw new XMLStreamException2(e);
        }
    }

    private void handleStartElement()
        throws XMLStreamException
    {
        try
        {
            int nsCount = staxStreamReader.getNamespaceCount();
            for(int i = 0; i < nsCount; i++)
                saxHandler.startPrefixMapping(fixNull(staxStreamReader.getNamespacePrefix(i)), fixNull(staxStreamReader.getNamespaceURI(i)));

            QName qName = staxStreamReader.getName();
            String prefix = qName.getPrefix();
            String rawname;
            if(prefix == null || prefix.length() == 0)
                rawname = qName.getLocalPart();
            else
                rawname = (new StringBuilder()).append(prefix).append(':').append(qName.getLocalPart()).toString();
            Attributes attrs = getAttributes();
            saxHandler.startElement(qName.getNamespaceURI(), qName.getLocalPart(), rawname, attrs);
        }
        catch(SAXException e)
        {
            throw new XMLStreamException2(e);
        }
    }

    private static String fixNull(String s)
    {
        if(s == null)
            return "";
        else
            return s;
    }

    private Attributes getAttributes()
    {
        AttributesImpl attrs = new AttributesImpl();
        int eventType = staxStreamReader.getEventType();
        if(eventType != 10 && eventType != 1)
            throw new InternalError((new StringBuilder()).append("getAttributes() attempting to process: ").append(eventType).toString());
        for(int i = 0; i < staxStreamReader.getAttributeCount(); i++)
        {
            String uri = staxStreamReader.getAttributeNamespace(i);
            if(uri == null)
                uri = "";
            String localName = staxStreamReader.getAttributeLocalName(i);
            String prefix = staxStreamReader.getAttributePrefix(i);
            String qName;
            if(prefix == null || prefix.length() == 0)
                qName = localName;
            else
                qName = (new StringBuilder()).append(prefix).append(':').append(localName).toString();
            String type = staxStreamReader.getAttributeType(i);
            String value = staxStreamReader.getAttributeValue(i);
            attrs.addAttribute(uri, localName, qName, type, value);
        }

        return attrs;
    }

    private void handleNamespace()
    {
    }

    private void handleAttribute()
    {
    }

    private void handleDTD()
    {
    }

    private void handleComment()
    {
    }

    private void handleEntityReference()
    {
    }

    private void handleSpace()
    {
    }

    private void handleNotationDecl()
    {
    }

    private void handleEntityDecl()
    {
    }

    private void handleCDATA()
    {
    }

    private final XMLStreamReader staxStreamReader;
    private final ContentHandler saxHandler;
    private final boolean eagerQuit;
    private final boolean fragment;
    private final String inscopeNamespaces[];
    static final boolean $assertionsDisabled = !com/sun/istack/XMLStreamReaderToContentHandler.desiredAssertionStatus();


}
