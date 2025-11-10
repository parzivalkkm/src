// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.WhiteSpaceProcessor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.JAXBException;
import javax.xml.bind.UnmarshallerHandler;
import org.xml.sax.*;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            LocatorExWrapper, XmlVisitor, UnmarshallingContext, LocatorEx, 
//            TagName

public final class SAXConnector
    implements UnmarshallerHandler
{
    private static final class TagNameImpl extends TagName
    {

        public String getQname()
        {
            return qname;
        }

        String qname;

        private TagNameImpl()
        {
        }

    }


    public SAXConnector(XmlVisitor next, LocatorEx externalLocator)
    {
        this.next = next;
        context = next.getContext();
        predictor = next.getPredictor();
        loc = externalLocator;
    }

    public Object getResult()
        throws JAXBException, IllegalStateException
    {
        return context.getResult();
    }

    public UnmarshallingContext getContext()
    {
        return context;
    }

    public void setDocumentLocator(Locator locator)
    {
        if(loc != null)
        {
            return;
        } else
        {
            loc = new LocatorExWrapper(locator);
            return;
        }
    }

    public void startDocument()
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.startDocument");
        next.startDocument(loc, null);
    }

    public void endDocument()
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.endDocument");
        next.endDocument();
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.startPrefixMapping: {0}:{1}", new Object[] {
                prefix, uri
            });
        next.startPrefixMapping(prefix, uri);
    }

    public void endPrefixMapping(String prefix)
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.endPrefixMapping: {0}", new Object[] {
                prefix
            });
        next.endPrefixMapping(prefix);
    }

    public void startElement(String uri, String local, String qname, Attributes atts)
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.startElement: {0}:{1}:{2}, attrs: {3}", new Object[] {
                uri, local, qname, atts
            });
        if(uri == null || uri.length() == 0)
            uri = "";
        if(local == null || local.length() == 0)
            local = qname;
        if(qname == null || qname.length() == 0)
            qname = local;
        processText(!context.getCurrentState().isMixed());
        tagName.uri = uri;
        tagName.local = local;
        tagName.qname = qname;
        tagName.atts = atts;
        next.startElement(tagName);
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        if(logger.isLoggable(Level.FINER))
            logger.log(Level.FINER, "SAXConnector.startElement: {0}:{1}:{2}", new Object[] {
                uri, localName, qName
            });
        processText(false);
        tagName.uri = uri;
        tagName.local = localName;
        tagName.qname = qName;
        next.endElement(tagName);
    }

    public final void characters(char buf[], int start, int len)
    {
        if(logger.isLoggable(Level.FINEST))
            logger.log(Level.FINEST, "SAXConnector.characters: {0}", buf);
        if(predictor.expectText())
            buffer.append(buf, start, len);
    }

    public final void ignorableWhitespace(char buf[], int start, int len)
    {
        if(logger.isLoggable(Level.FINEST))
            logger.log(Level.FINEST, "SAXConnector.characters{0}", buf);
        characters(buf, start, len);
    }

    public void processingInstruction(String s, String s1)
    {
    }

    public void skippedEntity(String s)
    {
    }

    private void processText(boolean ignorable)
        throws SAXException
    {
        if(predictor.expectText() && (!ignorable || !WhiteSpaceProcessor.isWhiteSpace(buffer)))
            next.text(buffer);
        buffer.setLength(0);
    }

    private LocatorEx loc;
    private static final Logger logger = Util.getClassLogger();
    private final StringBuilder buffer = new StringBuilder();
    private final XmlVisitor next;
    private final UnmarshallingContext context;
    private final XmlVisitor.TextPredictor predictor;
    private final TagNameImpl tagName = new TagNameImpl();

}
