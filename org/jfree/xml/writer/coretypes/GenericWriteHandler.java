// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.io.IOException;
import java.util.ArrayList;
import org.jfree.util.Log;
import org.jfree.xml.attributehandlers.AttributeHandler;
import org.jfree.xml.util.*;
import org.jfree.xml.writer.*;

public class GenericWriteHandler extends AbstractXmlWriteHandler
{

    public GenericWriteHandler(GenericObjectFactory factory)
    {
        this.factory = factory;
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        try
        {
            factory.readProperties(object);
            AttributeList attributes = new AttributeList();
            if(mPlexAttribute != null)
                attributes.setAttribute(mPlexAttribute, mPlexValue);
            AttributeDefinition attribDefs[] = factory.getAttributeDefinitions();
            ArrayList properties = new ArrayList();
            for(int i = 0; i < attribDefs.length; i++)
            {
                AttributeDefinition adef = attribDefs[i];
                String pName = adef.getAttributeName();
                Object propValue = factory.getProperty(adef.getPropertyName());
                if(propValue != null)
                {
                    Log.debug("Here: " + factory.getBaseClass() + " -> " + adef.getPropertyName());
                    String value = adef.getHandler().toAttributeValue(propValue);
                    if(value != null)
                        attributes.setAttribute(pName, value);
                }
                properties.add(adef.getPropertyName());
            }

            writer.writeTag(tagName, attributes, false);
            writer.startBlock();
            PropertyDefinition propertyDefs[] = factory.getPropertyDefinitions();
            RootXmlWriteHandler rootHandler = getRootHandler();
            for(int i = 0; i < propertyDefs.length; i++)
            {
                PropertyDefinition pDef = propertyDefs[i];
                String elementName = pDef.getElementName();
                rootHandler.write(elementName, factory.getProperty(pDef.getPropertyName()), factory.getTypeForTagName(elementName), writer);
            }

            writer.endBlock();
            writer.writeCloseTag(tagName);
        }
        catch(ObjectDescriptionException ode)
        {
            Log.warn("Unable to write element", ode);
            throw new IOException(ode.getMessage());
        }
    }

    private GenericObjectFactory factory;
}
