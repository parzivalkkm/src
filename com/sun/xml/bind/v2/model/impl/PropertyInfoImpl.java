// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.*;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import javax.activation.MimeType;
import javax.xml.bind.annotation.*;
import javax.xml.bind.annotation.adapters.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ClassInfoImpl, PropertySeed, Util, Messages, 
//            ModelBuilder

abstract class PropertyInfoImpl
    implements PropertyInfo, Locatable, Comparable
{

    protected PropertyInfoImpl(ClassInfoImpl parent, PropertySeed spi)
    {
        seed = spi;
        this.parent = parent;
        if(parent == null)
            throw new AssertionError();
        MimeType mt = Util.calcExpectedMediaType(seed, parent.builder);
        if(mt != null && !kind().canHaveXmlMimeType)
        {
            parent.builder.reportError(new IllegalAnnotationException(Messages.ILLEGAL_ANNOTATION.format(new Object[] {
                javax/xml/bind/annotation/XmlMimeType.getName()
            }), seed.readAnnotation(javax/xml/bind/annotation/XmlMimeType)));
            mt = null;
        }
        expectedMimeType = mt;
        inlineBinary = seed.hasAnnotation(javax/xml/bind/annotation/XmlInlineBinaryData);
        Object t = seed.getRawType();
        XmlJavaTypeAdapter xjta = getApplicableAdapter(t);
        if(xjta != null)
        {
            isCollection = false;
            adapter = new Adapter(xjta, reader(), nav());
        } else
        {
            isCollection = nav().isSubClassOf(t, nav().ref(java/util/Collection)) || nav().isArrayButNotByteArray(t);
            xjta = getApplicableAdapter(getIndividualType());
            if(xjta == null)
            {
                XmlAttachmentRef xsa = (XmlAttachmentRef)seed.readAnnotation(javax/xml/bind/annotation/XmlAttachmentRef);
                if(xsa != null)
                {
                    parent.builder.hasSwaRef = true;
                    adapter = new Adapter(nav().asDecl(com/sun/xml/bind/v2/runtime/SwaRefAdapter), nav());
                } else
                {
                    adapter = null;
                    xjta = (XmlJavaTypeAdapter)seed.readAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter);
                    if(xjta != null)
                    {
                        Object ad = reader().getClassValue(xjta, "value");
                        parent.builder.reportError(new IllegalAnnotationException(Messages.UNMATCHABLE_ADAPTER.format(new Object[] {
                            nav().getTypeName(ad), nav().getTypeName(t)
                        }), xjta));
                    }
                }
            } else
            {
                adapter = new Adapter(xjta, reader(), nav());
            }
        }
        schemaType = Util.calcSchemaType(reader(), seed, parent.clazz, getIndividualType(), this);
    }

    public ClassInfoImpl parent()
    {
        return parent;
    }

    protected final Navigator nav()
    {
        return parent.nav();
    }

    protected final AnnotationReader reader()
    {
        return parent.reader();
    }

    public Object getRawType()
    {
        return seed.getRawType();
    }

    public Object getIndividualType()
    {
        if(adapter != null)
            return adapter.defaultType;
        Object raw = getRawType();
        if(!isCollection())
            return raw;
        if(nav().isArrayButNotByteArray(raw))
            return nav().getComponentType(raw);
        Object bt = nav().getBaseClass(raw, nav().asDecl(java/util/Collection));
        if(nav().isParameterizedType(bt))
            return nav().getTypeArgument(bt, 0);
        else
            return nav().ref(java/lang/Object);
    }

    public final String getName()
    {
        return seed.getName();
    }

    private boolean isApplicable(XmlJavaTypeAdapter jta, Object declaredType)
    {
        if(jta == null)
            return false;
        Object type = reader().getClassValue(jta, "type");
        if(nav().isSameType(declaredType, type))
            return true;
        Object ad = reader().getClassValue(jta, "value");
        Object ba = nav().getBaseClass(ad, nav().asDecl(javax/xml/bind/annotation/adapters/XmlAdapter));
        if(!nav().isParameterizedType(ba))
        {
            return true;
        } else
        {
            Object inMemType = nav().getTypeArgument(ba, 1);
            return nav().isSubClassOf(declaredType, inMemType);
        }
    }

    private XmlJavaTypeAdapter getApplicableAdapter(Object type)
    {
        XmlJavaTypeAdapter jta = (XmlJavaTypeAdapter)seed.readAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter);
        if(jta != null && isApplicable(jta, type))
            return jta;
        XmlJavaTypeAdapters jtas = (XmlJavaTypeAdapters)reader().getPackageAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapters, parent.clazz, seed);
        if(jtas != null)
        {
            XmlJavaTypeAdapter axmljavatypeadapter[] = jtas.value();
            int i = axmljavatypeadapter.length;
            for(int j = 0; j < i; j++)
            {
                XmlJavaTypeAdapter xjta = axmljavatypeadapter[j];
                if(isApplicable(xjta, type))
                    return xjta;
            }

        }
        jta = (XmlJavaTypeAdapter)reader().getPackageAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter, parent.clazz, seed);
        if(isApplicable(jta, type))
            return jta;
        Object refType = nav().asDecl(type);
        if(refType != null)
        {
            jta = (XmlJavaTypeAdapter)reader().getClassAnnotation(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter, refType, seed);
            if(jta != null && isApplicable(jta, type))
                return jta;
        }
        return null;
    }

    public Adapter getAdapter()
    {
        return adapter;
    }

    public final String displayName()
    {
        return (new StringBuilder()).append(nav().getClassName(parent.getClazz())).append('#').append(getName()).toString();
    }

    public final ID id()
    {
        return id;
    }

    private ID calcId()
    {
        if(seed.hasAnnotation(javax/xml/bind/annotation/XmlID))
        {
            if(!nav().isSameType(getIndividualType(), nav().ref(java/lang/String)))
                parent.builder.reportError(new IllegalAnnotationException(Messages.ID_MUST_BE_STRING.format(new Object[] {
                    getName()
                }), seed));
            return ID.ID;
        }
        if(seed.hasAnnotation(javax/xml/bind/annotation/XmlIDREF))
            return ID.IDREF;
        else
            return ID.NONE;
    }

    public final MimeType getExpectedMimeType()
    {
        return expectedMimeType;
    }

    public final boolean inlineBinaryData()
    {
        return inlineBinary;
    }

    public final QName getSchemaType()
    {
        return schemaType;
    }

    public final boolean isCollection()
    {
        return isCollection;
    }

    protected void link()
    {
        if(id == ID.IDREF)
        {
            Iterator iterator = ref().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TypeInfo ti = (TypeInfo)iterator.next();
                if(!ti.canBeReferencedByIDREF())
                    parent.builder.reportError(new IllegalAnnotationException(Messages.INVALID_IDREF.format(new Object[] {
                        parent.builder.nav.getTypeName(ti.getType())
                    }), this));
            } while(true);
        }
    }

    public Locatable getUpstream()
    {
        return parent;
    }

    public Location getLocation()
    {
        return seed.getLocation();
    }

    protected final QName calcXmlName(XmlElement e)
    {
        if(e != null)
            return calcXmlName(e.namespace(), e.name());
        else
            return calcXmlName("##default", "##default");
    }

    protected final QName calcXmlName(XmlElementWrapper e)
    {
        if(e != null)
            return calcXmlName(e.namespace(), e.name());
        else
            return calcXmlName("##default", "##default");
    }

    private QName calcXmlName(String uri, String local)
    {
        TODO.checkSpec();
        if(local.length() == 0 || local.equals("##default"))
            local = seed.getName();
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
                switch(_cls1..SwitchMap.javax.xml.bind.annotation.XmlNsForm[xs.elementFormDefault().ordinal()])
                {
                case 1: // '\001'
                    QName typeName = parent.getTypeName();
                    if(typeName != null)
                        uri = typeName.getNamespaceURI();
                    else
                        uri = xs.namespace();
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

    public int compareTo(PropertyInfoImpl that)
    {
        return getName().compareTo(that.getName());
    }

    public final Annotation readAnnotation(Class annotationType)
    {
        return seed.readAnnotation(annotationType);
    }

    public final boolean hasAnnotation(Class annotationType)
    {
        return seed.hasAnnotation(annotationType);
    }

    public volatile TypeInfo parent()
    {
        return parent();
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((PropertyInfoImpl)obj);
    }

    protected final PropertySeed seed;
    private final boolean isCollection;
    private final ID id = calcId();
    private final MimeType expectedMimeType;
    private final boolean inlineBinary;
    private final QName schemaType;
    protected final ClassInfoImpl parent;
    private final Adapter adapter;
}
