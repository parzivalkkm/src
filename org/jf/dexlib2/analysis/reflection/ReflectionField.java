// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionField.java

package org.jf.dexlib2.analysis.reflection;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import org.jf.dexlib2.analysis.reflection.util.ReflectionUtils;
import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.EncodedValue;

public class ReflectionField extends BaseFieldReference
    implements Field
{

    public ReflectionField(java.lang.reflect.Field field)
    {
        this.field = field;
    }

    public int getAccessFlags()
    {
        return field.getModifiers();
    }

    public EncodedValue getInitialValue()
    {
        return null;
    }

    public Set getAnnotations()
    {
        return ImmutableSet.of();
    }

    public String getDefiningClass()
    {
        return ReflectionUtils.javaToDexName(field.getDeclaringClass().getName());
    }

    public String getName()
    {
        return field.getName();
    }

    public String getType()
    {
        return ReflectionUtils.javaToDexName(field.getType().getName());
    }

    public Set getHiddenApiRestrictions()
    {
        return ImmutableSet.of();
    }

    private final java.lang.reflect.Field field;
}
