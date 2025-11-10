// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Property.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            StructureLoaderBuilder

public interface Property
    extends StructureLoaderBuilder
{

    public abstract void reset(Object obj)
        throws AccessorException;

    public abstract void serializeBody(Object obj, XMLSerializer xmlserializer, Object obj1)
        throws SAXException, AccessorException, IOException, XMLStreamException;

    public abstract void serializeURIs(Object obj, XMLSerializer xmlserializer)
        throws SAXException, AccessorException;

    public abstract boolean hasSerializeURIAction();

    public abstract String getIdValue(Object obj)
        throws AccessorException, SAXException;

    public abstract PropertyKind getKind();

    public abstract Accessor getElementPropertyAccessor(String s, String s1);

    public abstract void wrapUp();

    public abstract RuntimePropertyInfo getInfo();

    public abstract boolean isHiddenByOverride();

    public abstract void setHiddenByOverride(boolean flag);

    public abstract String getFieldName();
}
