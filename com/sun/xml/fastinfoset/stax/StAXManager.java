// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXManager.java

package com.sun.xml.fastinfoset.stax;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.util.HashMap;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;

public class StAXManager
{

    public StAXManager()
    {
        features = new HashMap();
    }

    public StAXManager(int context)
    {
        features = new HashMap();
        switch(context)
        {
        case 1: // '\001'
            initConfigurableReaderProperties();
            break;

        case 2: // '\002'
            initWriterProps();
            break;
        }
    }

    public StAXManager(StAXManager manager)
    {
        features = new HashMap();
        HashMap properties = manager.getProperties();
        features.putAll(properties);
    }

    private HashMap getProperties()
    {
        return features;
    }

    private void initConfigurableReaderProperties()
    {
        features.put("javax.xml.stream.isNamespaceAware", Boolean.TRUE);
        features.put("javax.xml.stream.isValidating", Boolean.FALSE);
        features.put("javax.xml.stream.isReplacingEntityReferences", Boolean.TRUE);
        features.put("javax.xml.stream.isSupportingExternalEntities", Boolean.TRUE);
        features.put("javax.xml.stream.isCoalescing", Boolean.FALSE);
        features.put("javax.xml.stream.supportDTD", Boolean.FALSE);
        features.put("javax.xml.stream.reporter", null);
        features.put("javax.xml.stream.resolver", null);
        features.put("javax.xml.stream.allocator", null);
        features.put("javax.xml.stream.notations", null);
    }

    private void initWriterProps()
    {
        features.put("javax.xml.stream.isRepairingNamespaces", Boolean.FALSE);
    }

    public boolean containsProperty(String property)
    {
        return features.containsKey(property);
    }

    public Object getProperty(String name)
    {
        checkProperty(name);
        return features.get(name);
    }

    public void setProperty(String name, Object value)
    {
        checkProperty(name);
        if(name.equals("javax.xml.stream.isValidating") && Boolean.TRUE.equals(value))
            throw new IllegalArgumentException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.validationNotSupported")).append(CommonResourceBundle.getInstance().getString("support_validation")).toString());
        if(name.equals("javax.xml.stream.isSupportingExternalEntities") && Boolean.TRUE.equals(value))
        {
            throw new IllegalArgumentException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.externalEntities")).append(CommonResourceBundle.getInstance().getString("resolve_external_entities_")).toString());
        } else
        {
            features.put(name, value);
            return;
        }
    }

    public void checkProperty(String name)
    {
        if(!features.containsKey(name))
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.propertyNotSupported", new Object[] {
                name
            }));
        else
            return;
    }

    public String toString()
    {
        return features.toString();
    }

    protected static final String STAX_NOTATIONS = "javax.xml.stream.notations";
    protected static final String STAX_ENTITIES = "javax.xml.stream.entities";
    HashMap features;
    public static final int CONTEXT_READER = 1;
    public static final int CONTEXT_WRITER = 2;
}
