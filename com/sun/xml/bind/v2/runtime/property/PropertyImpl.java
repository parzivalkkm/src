// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyImpl.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            Property

abstract class PropertyImpl
    implements Property
{

    public PropertyImpl(JAXBContextImpl context, RuntimePropertyInfo prop)
    {
        propertyInfo = null;
        hiddenByOverride = false;
        fieldName = prop.getName();
        if(context.retainPropertyInfo)
            propertyInfo = prop;
    }

    public RuntimePropertyInfo getInfo()
    {
        return propertyInfo;
    }

    public void serializeBody(Object obj, XMLSerializer xmlserializer, Object obj1)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
    }

    public void serializeURIs(Object obj, XMLSerializer xmlserializer)
        throws SAXException, AccessorException
    {
    }

    public boolean hasSerializeURIAction()
    {
        return false;
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        return null;
    }

    public void wrapUp()
    {
    }

    public boolean isHiddenByOverride()
    {
        return hiddenByOverride;
    }

    public void setHiddenByOverride(boolean hidden)
    {
        hiddenByOverride = hidden;
    }

    public String getFieldName()
    {
        return fieldName;
    }

    protected final String fieldName;
    private RuntimePropertyInfo propertyInfo;
    private boolean hiddenByOverride;
}
