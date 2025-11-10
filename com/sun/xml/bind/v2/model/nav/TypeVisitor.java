// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVisitor.java

package com.sun.xml.bind.v2.model.nav;

import java.lang.reflect.*;

abstract class TypeVisitor
{

    TypeVisitor()
    {
    }

    public final Object visit(Type t, Object param)
    {
        if(!$assertionsDisabled && t == null)
            throw new AssertionError();
        if(t instanceof Class)
            return onClass((Class)t, param);
        if(t instanceof ParameterizedType)
            return onParameterizdType((ParameterizedType)t, param);
        if(t instanceof GenericArrayType)
            return onGenericArray((GenericArrayType)t, param);
        if(t instanceof WildcardType)
            return onWildcard((WildcardType)t, param);
        if(t instanceof TypeVariable)
            return onVariable((TypeVariable)t, param);
        if(!$assertionsDisabled)
            throw new AssertionError();
        else
            throw new IllegalArgumentException();
    }

    protected abstract Object onClass(Class class1, Object obj);

    protected abstract Object onParameterizdType(ParameterizedType parameterizedtype, Object obj);

    protected abstract Object onGenericArray(GenericArrayType genericarraytype, Object obj);

    protected abstract Object onVariable(TypeVariable typevariable, Object obj);

    protected abstract Object onWildcard(WildcardType wildcardtype, Object obj);

    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/nav/TypeVisitor.desiredAssertionStatus();

}
