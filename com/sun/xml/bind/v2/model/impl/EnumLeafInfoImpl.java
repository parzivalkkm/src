// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumLeafInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.Location;
import java.util.Collection;
import java.util.Iterator;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            TypeInfoImpl, EnumConstantImpl, ModelBuilder

class EnumLeafInfoImpl extends TypeInfoImpl
    implements EnumLeafInfo, Element, Iterable
{

    public EnumLeafInfoImpl(ModelBuilder builder, Locatable upstream, Object clazz, Object type)
    {
        super(builder, upstream);
        this.clazz = clazz;
        this.type = type;
        elementName = parseElementName(clazz);
        typeName = parseTypeName(clazz);
        XmlEnum xe = (XmlEnum)builder.reader.getClassAnnotation(javax/xml/bind/annotation/XmlEnum, clazz, this);
        if(xe != null)
        {
            Object base = builder.reader.getClassValue(xe, "value");
            baseType = builder.getTypeInfo(base, this);
        } else
        {
            baseType = builder.getTypeInfo(builder.nav.ref(java/lang/String), this);
        }
    }

    protected void calcConstants()
    {
        EnumConstantImpl last = null;
        Collection fields = nav().getDeclaredFields(clazz);
        Iterator iterator1 = fields.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object f = iterator1.next();
            if(!nav().isSameType(nav().getFieldType(f), nav().ref(java/lang/String)))
                continue;
            XmlSchemaType schemaTypeAnnotation = (XmlSchemaType)builder.reader.getFieldAnnotation(javax/xml/bind/annotation/XmlSchemaType, f, this);
            if(schemaTypeAnnotation == null || !"token".equals(schemaTypeAnnotation.name()))
                continue;
            tokenStringType = true;
            break;
        } while(true);
        Object constants[] = nav().getEnumConstants(clazz);
        for(int i = constants.length - 1; i >= 0; i--)
        {
            Object constant = constants[i];
            String name = nav().getFieldName(constant);
            XmlEnumValue xev = (XmlEnumValue)builder.reader.getFieldAnnotation(javax/xml/bind/annotation/XmlEnumValue, constant, this);
            String literal;
            if(xev == null)
                literal = name;
            else
                literal = xev.value();
            last = createEnumConstant(name, literal, constant, last);
        }

        firstConstant = last;
    }

    protected EnumConstantImpl createEnumConstant(String name, String literal, Object constant, EnumConstantImpl last)
    {
        return new EnumConstantImpl(this, name, literal, last);
    }

    public Object getType()
    {
        return type;
    }

    public boolean isToken()
    {
        return tokenStringType;
    }

    /**
     * @deprecated Method canBeReferencedByIDREF is deprecated
     */

    public final boolean canBeReferencedByIDREF()
    {
        return false;
    }

    public QName getTypeName()
    {
        return typeName;
    }

    public Object getClazz()
    {
        return clazz;
    }

    public NonElement getBaseType()
    {
        return baseType;
    }

    public boolean isSimpleType()
    {
        return true;
    }

    public Location getLocation()
    {
        return nav().getClassLocation(clazz);
    }

    public Iterable getConstants()
    {
        if(firstConstant == null)
            calcConstants();
        return this;
    }

    public void link()
    {
        getConstants();
        super.link();
    }

    /**
     * @deprecated Method getSubstitutionHead is deprecated
     */

    public Element getSubstitutionHead()
    {
        return null;
    }

    public QName getElementName()
    {
        return elementName;
    }

    public boolean isElement()
    {
        return elementName != null;
    }

    public Element asElement()
    {
        if(isElement())
            return this;
        else
            return null;
    }

    /**
     * @deprecated Method getScope is deprecated
     */

    public ClassInfo getScope()
    {
        return null;
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return next != null;
            }

            public EnumConstantImpl next()
            {
                EnumConstantImpl r = next;
                next = next.next;
                return r;
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            private EnumConstantImpl next;
            final EnumLeafInfoImpl this$0;

            
            {
                this.this$0 = EnumLeafInfoImpl.this;
                super();
                next = firstConstant;
            }
        }
;
    }

    final Object clazz;
    NonElement baseType;
    private final Object type;
    private final QName typeName;
    private EnumConstantImpl firstConstant;
    private QName elementName;
    protected boolean tokenStringType;

}
