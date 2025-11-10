// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeModelBuilder.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.annotation.RuntimeAnnotationReader;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import javax.activation.MimeType;
import javax.xml.namespace.QName;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ModelBuilder, RuntimeEnumLeafInfoImpl, RuntimeClassInfoImpl, RuntimeElementInfoImpl, 
//            RuntimeArrayInfoImpl, RuntimeTypeInfoSetImpl, Utils, RuntimeBuiltinLeafInfoImpl, 
//            RegistryInfoImpl, ArrayInfoImpl, ElementInfoImpl, ClassInfoImpl, 
//            EnumLeafInfoImpl, TypeInfoSetImpl

public class RuntimeModelBuilder extends ModelBuilder
{
    private static final class IDTransducerImpl extends FilterTransducer
    {

        public Object parse(CharSequence lexical)
            throws AccessorException, SAXException
        {
            String value = WhiteSpaceProcessor.trim(lexical).toString();
            UnmarshallingContext.getInstance().addToIdTable(value);
            return core.parse(value);
        }

        public IDTransducerImpl(Transducer core)
        {
            super(core);
        }
    }


    public RuntimeModelBuilder(JAXBContextImpl context, RuntimeAnnotationReader annotationReader, Map subclassReplacements, String defaultNamespaceRemap)
    {
        super(annotationReader, Utils.REFLECTION_NAVIGATOR, subclassReplacements, defaultNamespaceRemap);
        this.context = context;
    }

    public RuntimeNonElement getClassInfo(Class clazz, Locatable upstream)
    {
        return (RuntimeNonElement)super.getClassInfo(clazz, upstream);
    }

    public RuntimeNonElement getClassInfo(Class clazz, boolean searchForSuperClass, Locatable upstream)
    {
        return (RuntimeNonElement)super.getClassInfo(clazz, searchForSuperClass, upstream);
    }

    protected RuntimeEnumLeafInfoImpl createEnumLeafInfo(Class clazz, Locatable upstream)
    {
        return new RuntimeEnumLeafInfoImpl(this, upstream, clazz);
    }

    protected RuntimeClassInfoImpl createClassInfo(Class clazz, Locatable upstream)
    {
        return new RuntimeClassInfoImpl(this, upstream, clazz);
    }

    public RuntimeElementInfoImpl createElementInfo(RegistryInfoImpl registryInfo, Method method)
        throws IllegalAnnotationException
    {
        return new RuntimeElementInfoImpl(this, registryInfo, method);
    }

    public RuntimeArrayInfoImpl createArrayInfo(Locatable upstream, Type arrayType)
    {
        return new RuntimeArrayInfoImpl(this, upstream, (Class)arrayType);
    }

    protected RuntimeTypeInfoSetImpl createTypeInfoSet()
    {
        return new RuntimeTypeInfoSetImpl(reader);
    }

    public RuntimeTypeInfoSet link()
    {
        return (RuntimeTypeInfoSet)super.link();
    }

    public static Transducer createTransducer(RuntimeNonElementRef ref)
    {
        Transducer t = ref.getTarget().getTransducer();
        RuntimePropertyInfo src = ref.getSource();
        ID id = src.id();
        if(id == ID.IDREF)
            return RuntimeBuiltinLeafInfoImpl.STRING;
        if(id == ID.ID)
            t = new IDTransducerImpl(t);
        MimeType emt = src.getExpectedMimeType();
        if(emt != null)
            t = new MimeTypedTransducer(t, emt);
        if(src.inlineBinaryData())
            t = new InlineBinaryTransducer(t);
        if(src.getSchemaType() != null)
        {
            if(src.getSchemaType().equals(createXSSimpleType()))
                return RuntimeBuiltinLeafInfoImpl.STRING;
            t = new SchemaTypeTransducer(t, src.getSchemaType());
        }
        return t;
    }

    private static QName createXSSimpleType()
    {
        return new QName("http://www.w3.org/2001/XMLSchema", "anySimpleType");
    }

    public volatile TypeInfoSet link()
    {
        return link();
    }

    public volatile ArrayInfoImpl createArrayInfo(Locatable locatable, Object obj)
    {
        return createArrayInfo(locatable, (Type)obj);
    }

    public volatile ElementInfoImpl createElementInfo(RegistryInfoImpl registryinfoimpl, Object obj)
        throws IllegalAnnotationException
    {
        return createElementInfo(registryinfoimpl, (Method)obj);
    }

    protected volatile ClassInfoImpl createClassInfo(Object obj, Locatable locatable)
    {
        return createClassInfo((Class)obj, locatable);
    }

    protected volatile EnumLeafInfoImpl createEnumLeafInfo(Object obj, Locatable locatable)
    {
        return createEnumLeafInfo((Class)obj, locatable);
    }

    public volatile NonElement getClassInfo(Object obj, boolean flag, Locatable locatable)
    {
        return getClassInfo((Class)obj, flag, locatable);
    }

    public volatile NonElement getClassInfo(Object obj, Locatable locatable)
    {
        return getClassInfo((Class)obj, locatable);
    }

    protected volatile TypeInfoSetImpl createTypeInfoSet()
    {
        return createTypeInfoSet();
    }

    public final JAXBContextImpl context;
}
