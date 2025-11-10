// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementPropertyInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import java.util.*;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ERPropertyInfoImpl, TypeRefImpl, PropertySeed, ClassInfoImpl, 
//            Messages, ModelBuilder

class ElementPropertyInfoImpl extends ERPropertyInfoImpl
    implements ElementPropertyInfo
{

    ElementPropertyInfoImpl(ClassInfoImpl parent, PropertySeed propertySeed)
    {
        super(parent, propertySeed);
        isValueList = seed.hasAnnotation(javax/xml/bind/annotation/XmlList);
    }

    public List getTypes()
    {
        if(types == null)
        {
            types = new FinalArrayList();
            XmlElement ann[] = null;
            XmlElement xe = (XmlElement)seed.readAnnotation(javax/xml/bind/annotation/XmlElement);
            XmlElements xes = (XmlElements)seed.readAnnotation(javax/xml/bind/annotation/XmlElements);
            if(xe != null && xes != null)
                parent.builder.reportError(new IllegalAnnotationException(Messages.MUTUALLY_EXCLUSIVE_ANNOTATIONS.format(new Object[] {
                    (new StringBuilder()).append(nav().getClassName(parent.getClazz())).append('#').append(seed.getName()).toString(), xe.annotationType().getName(), xes.annotationType().getName()
                }), xe, xes));
            isRequired = Boolean.valueOf(true);
            if(xe != null)
                ann = (new XmlElement[] {
                    xe
                });
            else
            if(xes != null)
                ann = xes.value();
            if(ann == null)
            {
                Object t = getIndividualType();
                if(!nav().isPrimitive(t) || isCollection())
                    isRequired = Boolean.valueOf(false);
                types.add(createTypeRef(calcXmlName((XmlElement)null), t, isCollection(), null));
            } else
            {
                XmlElement axmlelement[] = ann;
                int i = axmlelement.length;
                for(int j = 0; j < i; j++)
                {
                    XmlElement item = axmlelement[j];
                    QName name = calcXmlName(item);
                    Object type = reader().getClassValue(item, "type");
                    if(nav().isSameType(type, nav().ref(javax/xml/bind/annotation/XmlElement$DEFAULT)))
                        type = getIndividualType();
                    if((!nav().isPrimitive(type) || isCollection()) && !item.required())
                        isRequired = Boolean.valueOf(false);
                    types.add(createTypeRef(name, type, item.nillable(), getDefaultValue(item.defaultValue())));
                }

            }
            types = Collections.unmodifiableList(types);
            if(!$assertionsDisabled && types.contains(null))
                throw new AssertionError();
        }
        return types;
    }

    private String getDefaultValue(String value)
    {
        if(value.equals("\0"))
            return null;
        else
            return value;
    }

    protected TypeRefImpl createTypeRef(QName name, Object type, boolean isNillable, String defaultValue)
    {
        return new TypeRefImpl(this, name, type, isNillable, defaultValue);
    }

    public boolean isValueList()
    {
        return isValueList;
    }

    public boolean isRequired()
    {
        if(isRequired == null)
            getTypes();
        return isRequired.booleanValue();
    }

    public List ref()
    {
        return ref;
    }

    public final PropertyKind kind()
    {
        return PropertyKind.ELEMENT;
    }

    protected void link()
    {
label0:
        {
label1:
            {
                super.link();
                TypeRefImpl ref;
                for(Iterator iterator = getTypes().iterator(); iterator.hasNext(); ref.link())
                    ref = (TypeRefImpl)iterator.next();

                if(!isValueList())
                    break label0;
                if(id() == ID.IDREF)
                    break label1;
                Iterator iterator1 = types.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break label1;
                    ref = (TypeRefImpl)iterator1.next();
                } while(ref.getTarget().isSimpleType());
                parent.builder.reportError(new IllegalAnnotationException(Messages.XMLLIST_NEEDS_SIMPLETYPE.format(new Object[] {
                    nav().getTypeName(ref.getTarget().getType())
                }), this));
            }
            if(!isCollection())
                parent.builder.reportError(new IllegalAnnotationException(Messages.XMLLIST_ON_SINGLE_PROPERTY.format(new Object[0]), this));
        }
    }

    public volatile Collection ref()
    {
        return ref();
    }

    private List types;
    private final List ref = new AbstractList() {

        public TypeInfo get(int index)
        {
            return ((TypeRefImpl)getTypes().get(index)).getTarget();
        }

        public int size()
        {
            return getTypes().size();
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final ElementPropertyInfoImpl this$0;

            
            {
                this.this$0 = ElementPropertyInfoImpl.this;
                super();
            }
    }
;
    private Boolean isRequired;
    private final boolean isValueList;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/ElementPropertyInfoImpl.desiredAssertionStatus();

}
