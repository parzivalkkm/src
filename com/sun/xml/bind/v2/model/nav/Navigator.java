// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Navigator.java

package com.sun.xml.bind.v2.model.nav;

import com.sun.xml.bind.v2.runtime.Location;
import java.util.Collection;

public interface Navigator
{

    public abstract Object getSuperClass(Object obj);

    public abstract Object getBaseClass(Object obj, Object obj1);

    public abstract String getClassName(Object obj);

    public abstract String getTypeName(Object obj);

    public abstract String getClassShortName(Object obj);

    public abstract Collection getDeclaredFields(Object obj);

    public abstract Object getDeclaredField(Object obj, String s);

    public abstract Collection getDeclaredMethods(Object obj);

    public abstract Object getDeclaringClassForField(Object obj);

    public abstract Object getDeclaringClassForMethod(Object obj);

    public abstract Object getFieldType(Object obj);

    public abstract String getFieldName(Object obj);

    public abstract String getMethodName(Object obj);

    public abstract Object getReturnType(Object obj);

    public abstract Object[] getMethodParameters(Object obj);

    public abstract boolean isStaticMethod(Object obj);

    public abstract boolean isSubClassOf(Object obj, Object obj1);

    public abstract Object ref(Class class1);

    public abstract Object use(Object obj);

    public abstract Object asDecl(Object obj);

    public abstract Object asDecl(Class class1);

    public abstract boolean isArray(Object obj);

    public abstract boolean isArrayButNotByteArray(Object obj);

    public abstract Object getComponentType(Object obj);

    public abstract Object getTypeArgument(Object obj, int i);

    public abstract boolean isParameterizedType(Object obj);

    public abstract boolean isPrimitive(Object obj);

    public abstract Object getPrimitive(Class class1);

    public abstract Location getClassLocation(Object obj);

    public abstract Location getFieldLocation(Object obj);

    public abstract Location getMethodLocation(Object obj);

    public abstract boolean hasDefaultConstructor(Object obj);

    public abstract boolean isStaticField(Object obj);

    public abstract boolean isPublicMethod(Object obj);

    public abstract boolean isFinalMethod(Object obj);

    public abstract boolean isPublicField(Object obj);

    public abstract boolean isEnum(Object obj);

    public abstract Object erasure(Object obj);

    public abstract boolean isAbstract(Object obj);

    public abstract boolean isFinal(Object obj);

    public abstract Object[] getEnumConstants(Object obj);

    public abstract Object getVoidType();

    public abstract String getPackageName(Object obj);

    public abstract Object loadObjectFactory(Object obj, String s);

    public abstract boolean isBridgeMethod(Object obj);

    public abstract boolean isOverriding(Object obj, Object obj1);

    public abstract boolean isInterface(Object obj);

    public abstract boolean isTransient(Object obj);

    public abstract boolean isInnerClass(Object obj);

    public abstract boolean isSameType(Object obj, Object obj1);
}
