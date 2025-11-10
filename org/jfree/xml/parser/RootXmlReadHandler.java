// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootXmlReadHandler.java

package org.jfree.xml.parser;

import java.util.*;
import org.jfree.util.ObjectUtilities;
import org.jfree.xml.*;
import org.jfree.xml.parser.coretypes.GenericReadHandler;
import org.jfree.xml.util.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml.parser:
//            XmlReaderException, XmlReadHandler

public abstract class RootXmlReadHandler extends FrontendDefaultHandler
{

    public RootXmlReadHandler()
    {
        objectRegistry = new HashMap();
        classToHandlerMapping = new SimpleObjectFactory();
    }

    protected void addDefaultMappings()
    {
        MultiplexMappingEntry paintEntries[] = new MultiplexMappingEntry[2];
        paintEntries[0] = new MultiplexMappingEntry("color", (java.awt.Color.class).getName());
        paintEntries[1] = new MultiplexMappingEntry("gradientPaint", (java.awt.GradientPaint.class).getName());
        addMultiplexMapping(java.awt.Paint.class, "type", paintEntries);
        addManualMapping(java.awt.Color.class, org.jfree.xml.parser.coretypes.ColorReadHandler.class);
        addManualMapping(java.awt.GradientPaint.class, org.jfree.xml.parser.coretypes.GradientPaintReadHandler.class);
        MultiplexMappingEntry point2DEntries[] = new MultiplexMappingEntry[2];
        point2DEntries[0] = new MultiplexMappingEntry("float", (java.awt.geom.Point2D$Float.class).getName());
        point2DEntries[1] = new MultiplexMappingEntry("double", (java.awt.geom.Point2D$Double.class).getName());
        addMultiplexMapping(java.awt.geom.Point2D.class, "type", point2DEntries);
        addManualMapping(java.awt.geom.Point2D$Float.class, org.jfree.xml.parser.coretypes.Point2DReadHandler.class);
        addManualMapping(java.awt.geom.Point2D$Double.class, org.jfree.xml.parser.coretypes.Point2DReadHandler.class);
        MultiplexMappingEntry rectangle2DEntries[] = new MultiplexMappingEntry[2];
        rectangle2DEntries[0] = new MultiplexMappingEntry("float", (java.awt.geom.Rectangle2D$Float.class).getName());
        rectangle2DEntries[1] = new MultiplexMappingEntry("double", (java.awt.geom.Rectangle2D$Double.class).getName());
        addMultiplexMapping(java.awt.geom.Rectangle2D.class, "type", rectangle2DEntries);
        addManualMapping(java.awt.geom.Rectangle2D$Float.class, org.jfree.xml.parser.coretypes.Rectangle2DReadHandler.class);
        addManualMapping(java.awt.geom.Rectangle2D$Double.class, org.jfree.xml.parser.coretypes.Rectangle2DReadHandler.class);
        MultiplexMappingEntry listEntries[] = new MultiplexMappingEntry[4];
        listEntries[0] = new MultiplexMappingEntry("array-list", (java.util.ArrayList.class).getName());
        listEntries[1] = new MultiplexMappingEntry("linked-list", (java.util.LinkedList.class).getName());
        listEntries[2] = new MultiplexMappingEntry("vector", (java.util.Vector.class).getName());
        listEntries[3] = new MultiplexMappingEntry("stack", (java.util.Stack.class).getName());
        addMultiplexMapping(java.util.List.class, "type", listEntries);
        addManualMapping(java.util.LinkedList.class, org.jfree.xml.parser.coretypes.ListReadHandler.class);
        addManualMapping(java.util.Vector.class, org.jfree.xml.parser.coretypes.ListReadHandler.class);
        addManualMapping(java.util.ArrayList.class, org.jfree.xml.parser.coretypes.ListReadHandler.class);
        addManualMapping(java.util.Stack.class, org.jfree.xml.parser.coretypes.ListReadHandler.class);
        MultiplexMappingEntry strokeEntries[] = new MultiplexMappingEntry[1];
        strokeEntries[0] = new MultiplexMappingEntry("basic", (java.awt.BasicStroke.class).getName());
        addMultiplexMapping(java.awt.Stroke.class, "type", strokeEntries);
        addManualMapping(java.awt.BasicStroke.class, org.jfree.xml.parser.coretypes.BasicStrokeReadHandler.class);
        addManualMapping(java.awt.Font.class, org.jfree.xml.parser.coretypes.FontReadHandler.class);
        addManualMapping(java.awt.Insets.class, org.jfree.xml.parser.coretypes.InsetsReadHandler.class);
        addManualMapping(java.awt.RenderingHints.class, org.jfree.xml.parser.coretypes.RenderingHintsReadHandler.class);
        addManualMapping(java.lang.String.class, org.jfree.xml.parser.coretypes.StringReadHandler.class);
    }

    public abstract ObjectFactory getFactoryLoader();

    protected void addManualMapping(Class classToRead, Class handler)
    {
        if(handler == null)
            throw new NullPointerException("handler must not be null.");
        if(classToRead == null)
            throw new NullPointerException("classToRead must not be null.");
        if(!(org.jfree.xml.parser.XmlReadHandler.class).isAssignableFrom(handler))
        {
            throw new IllegalArgumentException("The given handler is no XmlReadHandler.");
        } else
        {
            classToHandlerMapping.addManualMapping(new ManualMappingDefinition(classToRead, handler.getName(), null));
            return;
        }
    }

    protected void addMultiplexMapping(Class baseClass, String typeAttr, MultiplexMappingEntry mdef[])
    {
        classToHandlerMapping.addMultiplexMapping(new MultiplexMappingDefinition(baseClass, typeAttr, mdef));
    }

    public void setHelperObject(String key, Object value)
    {
        if(value == null)
            objectRegistry.remove(key);
        else
            objectRegistry.put(key, value);
    }

    public Object getHelperObject(String key)
    {
        return objectRegistry.get(key);
    }

    public XmlReadHandler createHandler(Class classToRead, String tagName, Attributes atts)
        throws XmlReaderException
    {
        XmlReadHandler retval = findHandlerForClass(classToRead, atts, new ArrayList());
        if(retval == null)
        {
            throw new NullPointerException("Unable to find handler for class: " + classToRead);
        } else
        {
            retval.init(this, tagName);
            return retval;
        }
    }

    private XmlReadHandler findHandlerForClass(Class classToRead, Attributes atts, ArrayList history)
        throws XmlReaderException
    {
        ObjectFactory genericFactory = getFactoryLoader();
        if(history.contains(classToRead))
            throw new IllegalStateException("Circular reference detected: " + history);
        history.add(classToRead);
        ManualMappingDefinition manualDefinition = classToHandlerMapping.getManualMappingDefinition(classToRead);
        if(manualDefinition == null)
            manualDefinition = genericFactory.getManualMappingDefinition(classToRead);
        if(manualDefinition != null)
            return loadHandlerClass(manualDefinition.getReadHandler());
        MultiplexMappingDefinition mplex = getFactoryLoader().getMultiplexDefinition(classToRead);
        if(mplex == null)
            mplex = classToHandlerMapping.getMultiplexDefinition(classToRead);
        if(mplex != null)
        {
            String attributeValue = atts.getValue(mplex.getAttributeName());
            if(attributeValue == null)
                throw new XmlReaderException("Multiplexer type attribute is not defined: " + mplex.getAttributeName() + " for " + classToRead);
            MultiplexMappingEntry entry = mplex.getEntryForType(attributeValue);
            if(entry == null)
                throw new XmlReaderException("Invalid type attribute value: " + mplex.getAttributeName() + " = " + attributeValue);
            Class c = loadClass(entry.getTargetClass());
            if(!c.equals(mplex.getBaseClass()))
                return findHandlerForClass(c, atts, history);
        }
        if(classToHandlerMapping.isGenericHandler(classToRead))
            return new GenericReadHandler(classToHandlerMapping.getFactoryForClass(classToRead));
        if(getFactoryLoader().isGenericHandler(classToRead))
            return new GenericReadHandler(getFactoryLoader().getFactoryForClass(classToRead));
        else
            return null;
    }

    protected void setRootHandler(XmlReadHandler handler)
    {
        rootHandler = handler;
        rootHandlerInitialized = false;
    }

    protected XmlReadHandler getRootHandler()
    {
        return rootHandler;
    }

    public void recurse(XmlReadHandler handler, String tagName, Attributes attrs)
        throws XmlReaderException, SAXException
    {
        outerScopes.push(currentHandlers);
        currentHandlers = new Stack();
        currentHandlers.push(handler);
        handler.startElement(tagName, attrs);
    }

    public void _mthdelegate(XmlReadHandler handler, String tagName, Attributes attrs)
        throws XmlReaderException, SAXException
    {
        currentHandlers.push(handler);
        handler.init(this, tagName);
        handler.startElement(tagName, attrs);
    }

    public void unwind(String tagName)
        throws SAXException, XmlReaderException
    {
        currentHandlers.pop();
        if(currentHandlers.isEmpty() && !outerScopes.isEmpty())
            currentHandlers = (Stack)outerScopes.pop();
        else
        if(!currentHandlers.isEmpty())
            getCurrentHandler().endElement(tagName);
    }

    protected XmlReadHandler getCurrentHandler()
    {
        return (XmlReadHandler)currentHandlers.peek();
    }

    public void startDocument()
        throws SAXException
    {
        outerScopes = new Stack();
        currentHandlers = new Stack();
        currentHandlers.push(rootHandler);
    }

    public void startElement(String uri, String localName, String qName, Attributes attributes)
        throws SAXException
    {
        if(!rootHandlerInitialized)
        {
            rootHandler.init(this, qName);
            rootHandlerInitialized = true;
        }
        try
        {
            getCurrentHandler().startElement(qName, attributes);
        }
        catch(XmlReaderException xre)
        {
            throw new ParseException(xre, getLocator());
        }
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            getCurrentHandler().characters(ch, start, length);
        }
        catch(SAXException se)
        {
            throw se;
        }
        catch(Exception e)
        {
            throw new ParseException(e, getLocator());
        }
    }

    public void endElement(String uri, String localName, String qName)
        throws SAXException
    {
        try
        {
            getCurrentHandler().endElement(qName);
        }
        catch(XmlReaderException xre)
        {
            throw new ParseException(xre, getLocator());
        }
    }

    protected XmlReadHandler loadHandlerClass(String className)
        throws XmlReaderException
    {
        Class c = loadClass(className);
        return (XmlReadHandler)c.newInstance();
        Exception e;
        e;
        throw new XmlReaderException("LoadHanderClass: Unable to instantiate " + className, e);
    }

    protected Class loadClass(String className)
        throws XmlReaderException
    {
        if(className == null)
            throw new XmlReaderException("LoadHanderClass: Class name not defined");
        Class c = ObjectUtilities.getClassLoader(getClass()).loadClass(className);
        return c;
        Exception e;
        e;
        throw new XmlReaderException("LoadHanderClass: Unable to load " + className, e);
    }

    public Object getResult()
        throws SAXException
    {
        if(rootHandler == null)
            break MISSING_BLOCK_LABEL_27;
        return rootHandler.getObject();
        XmlReaderException e;
        e;
        throw new ElementDefinitionException(e);
        return null;
    }

    private Stack currentHandlers;
    private Stack outerScopes;
    private XmlReadHandler rootHandler;
    private HashMap objectRegistry;
    private SimpleObjectFactory classToHandlerMapping;
    private boolean rootHandlerInitialized;
}
