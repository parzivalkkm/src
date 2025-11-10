// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootXmlWriteHandler.java

package org.jfree.xml.writer;

import java.io.IOException;
import org.jfree.util.ObjectUtilities;
import org.jfree.xml.util.*;
import org.jfree.xml.writer.coretypes.GenericWriteHandler;

// Referenced classes of package org.jfree.xml.writer:
//            XMLWriterException, XmlWriteHandler, XMLWriter

public abstract class RootXmlWriteHandler
{

    public RootXmlWriteHandler()
    {
        classToHandlerMapping = new SimpleObjectFactory();
        MultiplexMappingEntry paintEntries[] = new MultiplexMappingEntry[2];
        paintEntries[0] = new MultiplexMappingEntry("color", (java.awt.Color.class).getName());
        paintEntries[1] = new MultiplexMappingEntry("gradientPaint", (java.awt.GradientPaint.class).getName());
        addMultiplexMapping(java.awt.Paint.class, "type", paintEntries);
        addManualMapping(java.awt.GradientPaint.class, org.jfree.xml.writer.coretypes.GradientPaintWriteHandler.class);
        addManualMapping(java.awt.Color.class, org.jfree.xml.writer.coretypes.ColorWriteHandler.class);
        MultiplexMappingEntry point2DEntries[] = new MultiplexMappingEntry[2];
        point2DEntries[0] = new MultiplexMappingEntry("float", (java.awt.geom.Point2D$Float.class).getName());
        point2DEntries[1] = new MultiplexMappingEntry("double", (java.awt.geom.Point2D$Double.class).getName());
        addMultiplexMapping(java.awt.geom.Point2D.class, "type", point2DEntries);
        addManualMapping(java.awt.geom.Point2D$Float.class, org.jfree.xml.writer.coretypes.Point2DWriteHandler.class);
        addManualMapping(java.awt.geom.Point2D$Double.class, org.jfree.xml.writer.coretypes.Point2DWriteHandler.class);
        MultiplexMappingEntry strokeEntries[] = new MultiplexMappingEntry[1];
        strokeEntries[0] = new MultiplexMappingEntry("basic", (java.awt.BasicStroke.class).getName());
        addMultiplexMapping(java.awt.Stroke.class, "type", strokeEntries);
        addManualMapping(java.awt.BasicStroke.class, org.jfree.xml.writer.coretypes.BasicStrokeWriteHandler.class);
        MultiplexMappingEntry rectangle2DEntries[] = new MultiplexMappingEntry[2];
        rectangle2DEntries[0] = new MultiplexMappingEntry("float", (java.awt.geom.Rectangle2D$Float.class).getName());
        rectangle2DEntries[1] = new MultiplexMappingEntry("double", (java.awt.geom.Rectangle2D$Double.class).getName());
        addMultiplexMapping(java.awt.geom.Rectangle2D.class, "type", rectangle2DEntries);
        addManualMapping(java.awt.geom.Rectangle2D$Float.class, org.jfree.xml.writer.coretypes.Rectangle2DWriteHandler.class);
        addManualMapping(java.awt.geom.Rectangle2D$Double.class, org.jfree.xml.writer.coretypes.Rectangle2DWriteHandler.class);
        MultiplexMappingEntry listEntries[] = new MultiplexMappingEntry[4];
        listEntries[0] = new MultiplexMappingEntry("array-list", (java.util.ArrayList.class).getName());
        listEntries[1] = new MultiplexMappingEntry("linked-list", (java.util.LinkedList.class).getName());
        listEntries[2] = new MultiplexMappingEntry("vector", (java.util.Vector.class).getName());
        listEntries[3] = new MultiplexMappingEntry("stack", (java.util.Stack.class).getName());
        addMultiplexMapping(java.util.List.class, "type", listEntries);
        addManualMapping(java.util.LinkedList.class, org.jfree.xml.writer.coretypes.ListWriteHandler.class);
        addManualMapping(java.util.Vector.class, org.jfree.xml.writer.coretypes.ListWriteHandler.class);
        addManualMapping(java.util.ArrayList.class, org.jfree.xml.writer.coretypes.ListWriteHandler.class);
        addManualMapping(java.util.Stack.class, org.jfree.xml.writer.coretypes.ListWriteHandler.class);
        addManualMapping(java.awt.RenderingHints.class, org.jfree.xml.writer.coretypes.RenderingHintsWriteHandler.class);
        addManualMapping(java.awt.Insets.class, org.jfree.xml.writer.coretypes.InsetsWriteHandler.class);
        addManualMapping(java.awt.Font.class, org.jfree.xml.writer.coretypes.FontWriteHandler.class);
    }

    protected abstract ObjectFactory getFactoryLoader();

    protected void addManualMapping(Class classToWrite, Class handler)
    {
        if(handler == null)
            throw new NullPointerException("handler must not be null.");
        if(classToWrite == null)
            throw new NullPointerException("classToWrite must not be null.");
        if(!(org.jfree.xml.writer.XmlWriteHandler.class).isAssignableFrom(handler))
        {
            throw new IllegalArgumentException("The given handler is no XmlWriteHandler.");
        } else
        {
            classToHandlerMapping.addManualMapping(new ManualMappingDefinition(classToWrite, null, handler.getName()));
            return;
        }
    }

    protected void addMultiplexMapping(Class baseClass, String typeAttr, MultiplexMappingEntry mdef[])
    {
        classToHandlerMapping.addMultiplexMapping(new MultiplexMappingDefinition(baseClass, typeAttr, mdef));
    }

    protected XmlWriteHandler getMapping(Class classToWrite)
        throws XMLWriterException
    {
        if(classToWrite == null)
            throw new NullPointerException("ClassToWrite is null.");
        ManualMappingDefinition manualMapping = classToHandlerMapping.getManualMappingDefinition(classToWrite);
        if(manualMapping == null)
            manualMapping = getFactoryLoader().getManualMappingDefinition(classToWrite);
        if(manualMapping != null)
            return loadHandlerClass(manualMapping.getWriteHandler());
        if(classToHandlerMapping.isGenericHandler(classToWrite))
            return new GenericWriteHandler(classToHandlerMapping.getFactoryForClass(classToWrite));
        if(getFactoryLoader().isGenericHandler(classToWrite))
            return new GenericWriteHandler(getFactoryLoader().getFactoryForClass(classToWrite));
        else
            throw new XMLWriterException("Unable to handle " + classToWrite);
    }

    public void write(String tagName, Object object, Class baseClass, XMLWriter writer)
        throws IOException, XMLWriterException
    {
        if(object == null)
            return;
        if(tagName == null)
            throw new NullPointerException("RootXmlWriteHandler.write(..) : tagName is null");
        if(writer == null)
            throw new NullPointerException("RootXmlWriteHandler.write(..) : writer is null");
        if(!baseClass.isInstance(object))
            throw new ClassCastException("Object is no instance of " + baseClass);
        Class classToWrite = object.getClass();
        XmlWriteHandler handler = getMapping(classToWrite);
        handler.setRootHandler(this);
        String attributeName = null;
        String attributeValue = null;
        MultiplexMappingDefinition mplex = getFactoryLoader().getMultiplexDefinition(baseClass);
        if(mplex == null)
            mplex = classToHandlerMapping.getMultiplexDefinition(baseClass);
        if(mplex != null)
        {
            MultiplexMappingEntry entry = mplex.getEntryForClass(classToWrite.getName());
            if(entry != null)
            {
                attributeName = mplex.getAttributeName();
                attributeValue = entry.getAttributeValue();
            } else
            {
                throw new XMLWriterException("Unable to find child mapping for multiplexer " + baseClass + " to child " + classToWrite);
            }
        }
        handler.write(tagName, object, writer, attributeName, attributeValue);
        writer.allowLineBreak();
    }

    protected XmlWriteHandler loadHandlerClass(String className)
        throws XMLWriterException
    {
        if(className == null)
            throw new XMLWriterException("LoadHanderClass: Class name not defined");
        Class c = ObjectUtilities.getClassLoader(getClass()).loadClass(className);
        return (XmlWriteHandler)c.newInstance();
        Exception e;
        e;
        throw new XMLWriterException("LoadHanderClass: Unable to instantiate " + className, e);
    }

    private SimpleObjectFactory classToHandlerMapping;
}
