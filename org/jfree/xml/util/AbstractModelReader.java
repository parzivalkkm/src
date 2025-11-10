// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractModelReader.java

package org.jfree.xml.util;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Stack;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.jfree.util.Log;
import org.jfree.util.ObjectUtilities;
import org.jfree.xml.CommentHandler;
import org.jfree.xml.ElementDefinitionException;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.xml.util:
//            ObjectDescriptionException, BasicTypeSupport

public abstract class AbstractModelReader
{
    private class SAXModelHandler extends DefaultHandler
    {

        public void startElement(String uri, String localName, String qName, Attributes attributes)
            throws SAXException
        {
            setOpenComment(getCommentHandler().getComments());
            openComments.push(getOpenComment());
            setCloseComment(null);
            if(isInclude || !qName.equals("objects"))
                break MISSING_BLOCK_LABEL_74;
            startRootDocument();
            getCommentHandler().clearComments();
            return;
            if(getState() == 0)
            {
                startRootElement(qName, attributes);
                break MISSING_BLOCK_LABEL_251;
            }
            if(getState() == 2)
            {
                getCommentHandler().clearComments();
                return;
            }
            try
            {
                if(getState() == 1)
                    startObjectElement(qName, attributes);
                else
                if(getState() == 3)
                {
                    if(!qName.equals("type"))
                        throw new SAXException("Expected 'type' tag");
                    String name = attributes.getValue("name");
                    String target = attributes.getValue("class");
                    handleMultiplexMapping(name, target);
                } else
                if(getState() == 4)
                {
                    if(!qName.equals("parameter"))
                        throw new SAXException("Expected 'parameter' tag");
                    String parameterClass = attributes.getValue("class");
                    String tagName = attributes.getValue("property");
                    handleConstructorDefinition(tagName, parameterClass);
                }
            }
            catch(ObjectDescriptionException e)
            {
                throw new SAXException(e);
            }
            getCommentHandler().clearComments();
            break MISSING_BLOCK_LABEL_291;
            Exception exception;
            exception;
            getCommentHandler().clearComments();
            throw exception;
        }

        public void endElement(String uri, String localName, String qName)
            throws SAXException
        {
            setOpenComment((String[])(String[])openComments.pop());
            setCloseComment(getCommentHandler().getComments());
            if(isInclude || !qName.equals("objects"))
                break MISSING_BLOCK_LABEL_71;
            endRootDocument();
            getCommentHandler().clearComments();
            return;
            try
            {
                if(qName.equals("object"))
                {
                    if(getState() != 2)
                        endObjectDefinition();
                    setState(0);
                } else
                if(qName.equals("mapping"))
                {
                    setState(0);
                    endMultiplexMapping();
                } else
                if(qName.equals("constructor") && getState() != 2)
                    setState(1);
            }
            catch(ObjectDescriptionException e)
            {
                throw new SAXException(e);
            }
            getCommentHandler().clearComments();
            break MISSING_BLOCK_LABEL_189;
            Exception exception;
            exception;
            getCommentHandler().clearComments();
            throw exception;
        }

        private void startObjectElement(String qName, Attributes attributes)
            throws ObjectDescriptionException
        {
            if(qName.equals("constructor"))
                setState(4);
            else
            if(qName.equals("lookup"))
            {
                String name = attributes.getValue("name");
                String lookupKey = attributes.getValue("lookup");
                handleLookupDefinition(name, lookupKey);
            } else
            if(qName.equals("ignore"))
            {
                String name = attributes.getValue("name");
                handleIgnoredProperty(name);
            } else
            if(qName.equals("element-property"))
            {
                String elementAtt = attributes.getValue("element");
                String name = attributes.getValue("name");
                handleElementDefinition(name, elementAtt);
            } else
            if(qName.equals("attribute-property"))
            {
                String name = attributes.getValue("name");
                String attribName = attributes.getValue("attribute");
                String handler = attributes.getValue("handler");
                handleAttributeDefinition(name, attribName, handler);
            }
        }

        private void startRootElement(String qName, Attributes attributes)
            throws SAXException, ObjectDescriptionException
        {
            if(qName.equals("include"))
            {
                if(isInclude)
                {
                    Log.warn("Ignored nested include tag.");
                    return;
                }
                String src = attributes.getValue("src");
                try
                {
                    URL url = new URL(resource, src);
                    startIncludeHandling(url);
                    parseXmlDocument(url, true);
                    endIncludeHandling();
                }
                catch(Exception ioe)
                {
                    throw new ElementDefinitionException(ioe, "Unable to include file from " + src);
                }
            } else
            if(qName.equals("object"))
            {
                setState(1);
                String className = attributes.getValue("class");
                String register = attributes.getValue("register-name");
                if(register != null && register.length() == 0)
                    register = null;
                boolean ignored = "true".equals(attributes.getValue("ignore"));
                if(!startObjectDefinition(className, register, ignored))
                    setState(2);
            } else
            if(qName.equals("manual"))
            {
                String className = attributes.getValue("class");
                String readHandler = attributes.getValue("read-handler");
                String writeHandler = attributes.getValue("write-handler");
                handleManualMapping(className, readHandler, writeHandler);
            } else
            if(qName.equals("mapping"))
            {
                setState(3);
                String typeAttr = attributes.getValue("type-attribute");
                String baseClass = attributes.getValue("base-class");
                startMultiplexMapping(baseClass, typeAttr);
            }
        }

        private int getState()
        {
            return state;
        }

        private void setState(int state)
        {
            this.state = state;
        }

        private URL resource;
        private int state;
        private Stack openComments;
        private boolean isInclude;

        public SAXModelHandler(URL resource, boolean isInclude)
        {
            if(resource == null)
            {
                throw new NullPointerException();
            } else
            {
                this.resource = resource;
                openComments = new Stack();
                this.isInclude = isInclude;
                return;
            }
        }
    }


    public AbstractModelReader()
    {
        commentHandler = new CommentHandler();
    }

    protected CommentHandler getCommentHandler()
    {
        return commentHandler;
    }

    protected String[] getCloseComment()
    {
        return closeComment;
    }

    protected String[] getOpenComment()
    {
        return openComment;
    }

    protected void setCloseComment(String closeComment[])
    {
        this.closeComment = closeComment;
    }

    protected void setOpenComment(String openComment[])
    {
        this.openComment = openComment;
    }

    protected void parseXml(URL resource)
        throws ObjectDescriptionException
    {
        parseXmlDocument(resource, false);
    }

    protected void parseXmlDocument(URL resource, boolean isInclude)
        throws ObjectDescriptionException
    {
        try
        {
            InputStream in = new BufferedInputStream(resource.openStream());
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            XMLReader reader = saxParser.getXMLReader();
            SAXModelHandler handler = new SAXModelHandler(resource, isInclude);
            try
            {
                reader.setProperty("http://xml.org/sax/properties/lexical-handler", getCommentHandler());
            }
            catch(SAXException se)
            {
                Log.debug("Comments are not supported by this SAX implementation.");
            }
            reader.setContentHandler(handler);
            reader.setDTDHandler(handler);
            reader.setErrorHandler(handler);
            reader.parse(new InputSource(in));
            in.close();
        }
        catch(Exception e)
        {
            Log.warn("Unable to load factory specifications", e);
            throw new ObjectDescriptionException("Unable to load object factory specs.", e);
        }
    }

    protected void startRootDocument()
    {
    }

    protected void endRootDocument()
    {
    }

    protected void startIncludeHandling(URL url)
    {
    }

    protected void endIncludeHandling()
    {
    }

    protected void handleIgnoredProperty(String s)
    {
    }

    protected abstract boolean handleManualMapping(String s, String s1, String s2)
        throws ObjectDescriptionException;

    protected abstract boolean startObjectDefinition(String s, String s1, boolean flag)
        throws ObjectDescriptionException;

    protected abstract void handleAttributeDefinition(String s, String s1, String s2)
        throws ObjectDescriptionException;

    protected abstract void handleElementDefinition(String s, String s1)
        throws ObjectDescriptionException;

    protected abstract void handleLookupDefinition(String s, String s1)
        throws ObjectDescriptionException;

    protected abstract void endObjectDefinition()
        throws ObjectDescriptionException;

    protected abstract void startMultiplexMapping(String s, String s1);

    protected abstract void handleMultiplexMapping(String s, String s1)
        throws ObjectDescriptionException;

    protected abstract void endMultiplexMapping()
        throws ObjectDescriptionException;

    protected abstract void handleConstructorDefinition(String s, String s1)
        throws ObjectDescriptionException;

    protected Class loadClass(String className)
    {
        if(className == null)
            return null;
        if(className.startsWith("::"))
            return BasicTypeSupport.getClassRepresentation(className);
        return ObjectUtilities.getClassLoader(getClass()).loadClass(className);
        Exception e;
        e;
        Log.warn("Unable to load class", e);
        return null;
    }

    private static final int STATE_START = 0;
    private static final int IN_OBJECT = 1;
    private static final int IGNORE_OBJECT = 2;
    private static final int MAPPING_STATE = 3;
    private static final int CONSTRUCTOR_STATE = 4;
    private CommentHandler commentHandler;
    private String closeComment[];
    private String openComment[];
}
