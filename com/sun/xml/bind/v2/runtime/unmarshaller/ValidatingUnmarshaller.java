// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidatingUnmarshaller.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.util.FatalAdapter;
import javax.xml.namespace.NamespaceContext;
import javax.xml.validation.Schema;
import javax.xml.validation.ValidatorHandler;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            XmlVisitor, TagName, LocatorEx, UnmarshallingContext

final class ValidatingUnmarshaller
    implements XmlVisitor, XmlVisitor.TextPredictor
{

    public ValidatingUnmarshaller(Schema schema, XmlVisitor next)
    {
        nsContext = null;
        buf = new char[256];
        validator = schema.newValidatorHandler();
        this.next = next;
        predictor = next.getPredictor();
        validator.setErrorHandler(new FatalAdapter(getContext()));
    }

    public void startDocument(LocatorEx locator, NamespaceContext nsContext)
        throws SAXException
    {
        this.nsContext = nsContext;
        validator.setDocumentLocator(locator);
        validator.startDocument();
        next.startDocument(locator, nsContext);
    }

    public void endDocument()
        throws SAXException
    {
        nsContext = null;
        validator.endDocument();
        next.endDocument();
    }

    public void startElement(TagName tagName)
        throws SAXException
    {
        if(nsContext != null)
        {
            String tagNamePrefix = tagName.getPrefix().intern();
            if(tagNamePrefix != "")
                validator.startPrefixMapping(tagNamePrefix, nsContext.getNamespaceURI(tagNamePrefix));
        }
        validator.startElement(tagName.uri, tagName.local, tagName.getQname(), tagName.atts);
        next.startElement(tagName);
    }

    public void endElement(TagName tagName)
        throws SAXException
    {
        validator.endElement(tagName.uri, tagName.local, tagName.getQname());
        next.endElement(tagName);
    }

    public void startPrefixMapping(String prefix, String nsUri)
        throws SAXException
    {
        validator.startPrefixMapping(prefix, nsUri);
        next.startPrefixMapping(prefix, nsUri);
    }

    public void endPrefixMapping(String prefix)
        throws SAXException
    {
        validator.endPrefixMapping(prefix);
        next.endPrefixMapping(prefix);
    }

    public void text(CharSequence pcdata)
        throws SAXException
    {
        int len = pcdata.length();
        if(buf.length < len)
            buf = new char[len];
        for(int i = 0; i < len; i++)
            buf[i] = pcdata.charAt(i);

        validator.characters(buf, 0, len);
        if(predictor.expectText())
            next.text(pcdata);
    }

    public UnmarshallingContext getContext()
    {
        return next.getContext();
    }

    public XmlVisitor.TextPredictor getPredictor()
    {
        return this;
    }

    /**
     * @deprecated Method expectText is deprecated
     */

    public boolean expectText()
    {
        return true;
    }

    private final XmlVisitor next;
    private final ValidatorHandler validator;
    private NamespaceContext nsContext;
    private final XmlVisitor.TextPredictor predictor;
    private char buf[];
}
