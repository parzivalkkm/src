// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableAnnotationElement.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableSet;
import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValueFactory;
import org.jf.util.ImmutableConverter;

public class ImmutableAnnotationElement extends BaseAnnotationElement
{

    public ImmutableAnnotationElement(String name, EncodedValue value)
    {
        this.name = name;
        this.value = ImmutableEncodedValueFactory.of(value);
    }

    public ImmutableAnnotationElement(String name, ImmutableEncodedValue value)
    {
        this.name = name;
        this.value = value;
    }

    public static ImmutableAnnotationElement of(AnnotationElement annotationElement)
    {
        if(annotationElement instanceof ImmutableAnnotationElement)
            return (ImmutableAnnotationElement)annotationElement;
        else
            return new ImmutableAnnotationElement(annotationElement.getName(), annotationElement.getValue());
    }

    public String getName()
    {
        return name;
    }

    public EncodedValue getValue()
    {
        return value;
    }

    public static ImmutableSet immutableSetOf(Iterable list)
    {
        return CONVERTER.toSet(list);
    }

    protected final String name;
    protected final ImmutableEncodedValue value;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(AnnotationElement item)
        {
            return item instanceof ImmutableAnnotationElement;
        }

        protected ImmutableAnnotationElement makeImmutable(AnnotationElement item)
        {
            return ImmutableAnnotationElement.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((AnnotationElement)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((AnnotationElement)obj);
        }

    }
;

}
