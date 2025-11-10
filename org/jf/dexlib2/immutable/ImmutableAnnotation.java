// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableAnnotation.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Set;
import org.jf.dexlib2.base.BaseAnnotation;
import org.jf.dexlib2.iface.Annotation;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableAnnotationElement

public class ImmutableAnnotation extends BaseAnnotation
{

    public ImmutableAnnotation(int visibility, String type, Collection elements)
    {
        this.visibility = visibility;
        this.type = type;
        this.elements = ImmutableAnnotationElement.immutableSetOf(elements);
    }

    public ImmutableAnnotation(int visibility, String type, ImmutableSet elements)
    {
        this.visibility = visibility;
        this.type = type;
        this.elements = ImmutableUtils.nullToEmptySet(elements);
    }

    public static ImmutableAnnotation of(Annotation annotation)
    {
        if(annotation instanceof ImmutableAnnotation)
            return (ImmutableAnnotation)annotation;
        else
            return new ImmutableAnnotation(annotation.getVisibility(), annotation.getType(), annotation.getElements());
    }

    public int getVisibility()
    {
        return visibility;
    }

    public String getType()
    {
        return type;
    }

    public ImmutableSet getElements()
    {
        return elements;
    }

    public static ImmutableSet immutableSetOf(Iterable list)
    {
        return CONVERTER.toSet(list);
    }

    public volatile Set getElements()
    {
        return getElements();
    }

    protected final int visibility;
    protected final String type;
    protected final ImmutableSet elements;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(Annotation item)
        {
            return item instanceof ImmutableAnnotation;
        }

        protected ImmutableAnnotation makeImmutable(Annotation item)
        {
            return ImmutableAnnotation.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((Annotation)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((Annotation)obj);
        }

    }
;

}
