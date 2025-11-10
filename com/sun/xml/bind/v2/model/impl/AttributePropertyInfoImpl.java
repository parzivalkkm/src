// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributePropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.api.impl.NameConverter;
import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.core.AttributePropertyInfo;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.nav.Navigator;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            SingleTypePropertyInfoImpl, ClassInfoImpl, PropertySeed, ModelBuilder

class AttributePropertyInfoImpl extends SingleTypePropertyInfoImpl
    implements AttributePropertyInfo
{

    AttributePropertyInfoImpl(ClassInfoImpl parent, PropertySeed seed)
    {
        super(parent, seed);
        XmlAttribute att = (XmlAttribute)seed.readAnnotation(javax/xml/bind/annotation/XmlAttribute);
        if(!$assertionsDisabled && att == null)
            throw new AssertionError();
        if(att.required())
            isRequired = true;
        else
            isRequired = nav().isPrimitive(getIndividualType());
        xmlName = calcXmlName(att);
    }

    private QName calcXmlName(XmlAttribute att)
    {
        String uri = att.namespace();
        String local = att.name();
        if(local.equals("##default"))
            local = NameConverter.standard.toVariableName(getName());
        if(uri.equals("##default"))
        {
            XmlSchema xs = (XmlSchema)reader().getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, parent.getClazz(), this);
            static class _cls1
            {

                static final int $SwitchMap$javax$xml$bind$annotation$XmlNsForm[];

                static 
                {
                    $SwitchMap$javax$xml$bind$annotation$XmlNsForm = new int[XmlNsForm.values().length];
                    try
                    {
                        $SwitchMap$javax$xml$bind$annotation$XmlNsForm[XmlNsForm.QUALIFIED.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$javax$xml$bind$annotation$XmlNsForm[XmlNsForm.UNQUALIFIED.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$javax$xml$bind$annotation$XmlNsForm[XmlNsForm.UNSET.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                }
            }

            if(xs != null)
                switch(_cls1..SwitchMap.javax.xml.bind.annotation.XmlNsForm[xs.attributeFormDefault().ordinal()])
                {
                case 1: // '\001'
                    uri = parent.getTypeName().getNamespaceURI();
                    if(uri.length() == 0)
                        uri = parent.builder.defaultNsUri;
                    break;

                case 2: // '\002'
                case 3: // '\003'
                    uri = "";
                    break;
                }
            else
                uri = "";
        }
        return new QName(uri.intern(), local.intern());
    }

    public boolean isRequired()
    {
        return isRequired;
    }

    public final QName getXmlName()
    {
        return xmlName;
    }

    public final PropertyKind kind()
    {
        return PropertyKind.ATTRIBUTE;
    }

    private final QName xmlName;
    private final boolean isRequired;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/AttributePropertyInfoImpl.desiredAssertionStatus();

}
