// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeEnumLeafInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.annotation.FieldLocatable;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.runtime.RuntimeEnumLeafInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeNonElement;
import com.sun.xml.bind.v2.runtime.*;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            EnumLeafInfoImpl, RuntimeEnumConstantImpl, EnumConstantImpl, Messages, 
//            ModelBuilder, RuntimeModelBuilder

final class RuntimeEnumLeafInfoImpl extends EnumLeafInfoImpl
    implements RuntimeEnumLeafInfo, Transducer
{

    public Transducer getTransducer()
    {
        return this;
    }

    RuntimeEnumLeafInfoImpl(RuntimeModelBuilder builder, Locatable upstream, Class enumType)
    {
        super(builder, upstream, enumType, enumType);
        printMap = new EnumMap(enumType);
        baseXducer = ((RuntimeNonElement)baseType).getTransducer();
    }

    public RuntimeEnumConstantImpl createEnumConstant(String name, String literal, Field constant, EnumConstantImpl last)
    {
        Enum t;
        try
        {
            try
            {
                constant.setAccessible(true);
            }
            catch(SecurityException securityexception) { }
            t = (Enum)constant.get(null);
        }
        catch(IllegalAccessException e)
        {
            throw new IllegalAccessError(e.getMessage());
        }
        Object b = null;
        try
        {
            b = baseXducer.parse(literal);
        }
        catch(Exception e)
        {
            builder.reportError(new IllegalAnnotationException(Messages.INVALID_XML_ENUM_VALUE.format(new Object[] {
                literal, ((Type)baseType.getType()).toString()
            }), e, new FieldLocatable(this, constant, nav())));
        }
        parseMap.put(b, t);
        printMap.put(t, b);
        return new RuntimeEnumConstantImpl(this, name, literal, last);
    }

    public QName[] getTypeNames()
    {
        return (new QName[] {
            getTypeName()
        });
    }

    public Class getClazz()
    {
        return (Class)clazz;
    }

    public boolean useNamespace()
    {
        return baseXducer.useNamespace();
    }

    public void declareNamespace(Enum t, XMLSerializer w)
        throws AccessorException
    {
        baseXducer.declareNamespace(printMap.get(t), w);
    }

    public CharSequence print(Enum t)
        throws AccessorException
    {
        return baseXducer.print(printMap.get(t));
    }

    public Enum parse(CharSequence lexical)
        throws AccessorException, SAXException
    {
        Object b = baseXducer.parse(lexical);
        if(tokenStringType)
            b = ((String)b).trim();
        return (Enum)parseMap.get(b);
    }

    public void writeText(XMLSerializer w, Enum t, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        baseXducer.writeText(w, printMap.get(t), fieldName);
    }

    public void writeLeafElement(XMLSerializer w, Name tagName, Enum o, String fieldName)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        baseXducer.writeLeafElement(w, tagName, printMap.get(o), fieldName);
    }

    public QName getTypeName(Enum instance)
    {
        return null;
    }

    public volatile Object getClazz()
    {
        return getClazz();
    }

    public volatile EnumConstantImpl createEnumConstant(String s, String s1, Object obj, EnumConstantImpl enumconstantimpl)
    {
        return createEnumConstant(s, s1, (Field)obj, enumconstantimpl);
    }

    public volatile QName getTypeName(Object obj)
    {
        return getTypeName((Enum)obj);
    }

    public volatile void writeLeafElement(XMLSerializer xmlserializer, Name name, Object obj, String s)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        writeLeafElement(xmlserializer, name, (Enum)obj, s);
    }

    public volatile void writeText(XMLSerializer xmlserializer, Object obj, String s)
        throws IOException, SAXException, XMLStreamException, AccessorException
    {
        writeText(xmlserializer, (Enum)obj, s);
    }

    public volatile Object parse(CharSequence charsequence)
        throws AccessorException, SAXException
    {
        return parse(charsequence);
    }

    public volatile CharSequence print(Object obj)
        throws AccessorException
    {
        return print((Enum)obj);
    }

    public volatile void declareNamespace(Object obj, XMLSerializer xmlserializer)
        throws AccessorException
    {
        declareNamespace((Enum)obj, xmlserializer);
    }

    private final Transducer baseXducer;
    private final Map parseMap = new HashMap();
    private final Map printMap;
}
