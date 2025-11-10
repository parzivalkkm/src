// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.util.ArrayList;
import java.util.HashMap;
import org.jfree.util.Log;
import org.jfree.xml.attributehandlers.AttributeHandler;
import org.jfree.xml.parser.*;
import org.jfree.xml.util.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.xml.parser.coretypes:
//            ObjectRefHandler

public class GenericReadHandler extends AbstractXmlReadHandler
{

    public GenericReadHandler(GenericObjectFactory factory)
    {
        createdHandler = new HashMap();
        objectRefHandlers = new ArrayList();
        objectFactory = factory;
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        try
        {
            AttributeDefinition attribs[] = objectFactory.getAttributeDefinitions();
            for(int i = 0; i < attribs.length; i++)
            {
                AttributeDefinition attrDef = attribs[i];
                String value = attrs.getValue(attrDef.getAttributeName());
                if(value != null)
                {
                    Object o = attrDef.getHandler().toPropertyValue(value);
                    objectFactory.setProperty(attrDef.getPropertyName(), o);
                }
            }

        }
        catch(ObjectDescriptionException ode)
        {
            throw new SAXException(ode);
        }
    }

    protected XmlReadHandler getHandlerForChild(String tagName, Attributes atts)
        throws SAXException
    {
        XmlReadHandler handler;
        if(!tagName.equals("objectRef"))
            break MISSING_BLOCK_LABEL_28;
        handler = new ObjectRefHandler();
        objectRefHandlers.add(handler);
        return handler;
        handler = getRootHandler().createHandler(objectFactory.getTypeForTagName(tagName), tagName, atts);
        if(handler != null)
            createdHandler.put(tagName, handler);
        return handler;
        ObjectDescriptionException ode;
        ode;
        Log.debug("Failed to get handler for child: ", ode);
        throw new SAXException(ode);
    }

    public Object getObject()
        throws XmlReaderException
    {
        if(object != null)
            return object;
        RootXmlReadHandler rootHandler = getRootHandler();
        try
        {
            for(int i = 0; i < objectRefHandlers.size(); i++)
            {
                ObjectRefHandler handler = (ObjectRefHandler)objectRefHandlers.get(i);
                objectFactory.setProperty(handler.getPropertyName(), handler.getObject());
            }

            ArrayList lookups = new ArrayList();
            LookupDefinition lookupDefs[] = objectFactory.getLookupDefinitions();
            for(int i = 0; i < lookupDefs.length; i++)
            {
                LookupDefinition ldef = lookupDefs[i];
                lookups.add(ldef.getPropertyName());
                Log.debug("lookup object: " + ldef.getPropertyName());
                Object value = rootHandler.getHelperObject(ldef.getRegistryKey());
                if(value == null)
                    Log.warn("Failed to lookup object: " + value);
                else
                    objectFactory.setProperty(ldef.getPropertyName(), value);
            }

            ConstructorDefinition conDefs[] = objectFactory.getConstructorDefinitions();
            for(int i = 0; i < conDefs.length; i++)
            {
                ConstructorDefinition cDef = conDefs[i];
                if(lookups.contains(cDef.getPropertyName()) || !objectFactory.isPropertyDefinition(cDef.getPropertyName()))
                    continue;
                PropertyDefinition pd = objectFactory.getPropertyDefinitionByPropertyName(cDef.getPropertyName());
                XmlReadHandler handler = (XmlReadHandler)createdHandler.get(pd.getElementName());
                if(handler != null)
                    objectFactory.setProperty(pd.getPropertyName(), handler.getObject());
            }

            object = objectFactory.createObject();
            Object oldValue = null;
            if(objectFactory.getRegisterName() != null)
            {
                oldValue = rootHandler.getHelperObject(objectFactory.getRegisterName());
                rootHandler.setHelperObject(objectFactory.getRegisterName(), object);
            }
            PropertyDefinition propertyDefs[] = objectFactory.getPropertyDefinitions();
            for(int i = 0; i < propertyDefs.length; i++)
            {
                PropertyDefinition pdef = propertyDefs[i];
                XmlReadHandler handler = (XmlReadHandler)createdHandler.get(pdef.getElementName());
                if(handler != null)
                    objectFactory.setProperty(pdef.getPropertyName(), handler.getObject());
            }

            objectFactory.writeObjectProperties(object);
            if(objectFactory.getRegisterName() != null)
                rootHandler.setHelperObject(objectFactory.getRegisterName(), oldValue);
        }
        catch(ObjectDescriptionException ode)
        {
            Log.error("Unable to create object.", ode);
            throw new XmlReaderException("Unable to create object.", ode);
        }
        return object;
    }

    private Object object;
    private GenericObjectFactory objectFactory;
    private ArrayList objectRefHandlers;
    private HashMap createdHandler;
}
