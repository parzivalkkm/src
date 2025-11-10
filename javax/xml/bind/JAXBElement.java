// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBElement.java

package javax.xml.bind;

import java.io.Serializable;
import javax.xml.namespace.QName;

public class JAXBElement
    implements Serializable
{
    public static final class GlobalScope
    {

        public GlobalScope()
        {
        }
    }


    public JAXBElement(QName name, Class declaredType, Class scope, Object value)
    {
        nil = false;
        if(declaredType == null || name == null)
            throw new IllegalArgumentException();
        this.declaredType = declaredType;
        if(scope == null)
            scope = javax/xml/bind/JAXBElement$GlobalScope;
        this.scope = scope;
        this.name = name;
        setValue(value);
    }

    public JAXBElement(QName name, Class declaredType, Object value)
    {
        this(name, declaredType, javax/xml/bind/JAXBElement$GlobalScope, value);
    }

    public Class getDeclaredType()
    {
        return declaredType;
    }

    public QName getName()
    {
        return name;
    }

    public void setValue(Object t)
    {
        value = t;
    }

    public Object getValue()
    {
        return value;
    }

    public Class getScope()
    {
        return scope;
    }

    public boolean isNil()
    {
        return value == null || nil;
    }

    public void setNil(boolean value)
    {
        nil = value;
    }

    public boolean isGlobalScope()
    {
        return scope == javax/xml/bind/JAXBElement$GlobalScope;
    }

    public boolean isTypeSubstituted()
    {
        if(value == null)
            return false;
        else
            return value.getClass() != declaredType;
    }

    protected final QName name;
    protected final Class declaredType;
    protected final Class scope;
    protected Object value;
    protected boolean nil;
    private static final long serialVersionUID = 1L;
}
