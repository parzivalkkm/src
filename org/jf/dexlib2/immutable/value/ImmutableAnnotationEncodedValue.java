// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableAnnotationEncodedValue.java

package org.jf.dexlib2.immutable.value;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Set;
import org.jf.dexlib2.base.value.BaseAnnotationEncodedValue;
import org.jf.dexlib2.iface.value.AnnotationEncodedValue;
import org.jf.dexlib2.immutable.ImmutableAnnotationElement;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableEncodedValue

public class ImmutableAnnotationEncodedValue extends BaseAnnotationEncodedValue
    implements ImmutableEncodedValue
{

    public ImmutableAnnotationEncodedValue(String type, Collection elements)
    {
        this.type = type;
        this.elements = ImmutableAnnotationElement.immutableSetOf(elements);
    }

    public ImmutableAnnotationEncodedValue(String type, ImmutableSet elements)
    {
        this.type = type;
        this.elements = ImmutableUtils.nullToEmptySet(elements);
    }

    public static ImmutableAnnotationEncodedValue of(AnnotationEncodedValue annotationEncodedValue)
    {
        if(annotationEncodedValue instanceof ImmutableAnnotationEncodedValue)
            return (ImmutableAnnotationEncodedValue)annotationEncodedValue;
        else
            return new ImmutableAnnotationEncodedValue(annotationEncodedValue.getType(), annotationEncodedValue.getElements());
    }

    public String getType()
    {
        return type;
    }

    public ImmutableSet getElements()
    {
        return elements;
    }

    public volatile Set getElements()
    {
        return getElements();
    }

    protected final String type;
    protected final ImmutableSet elements;
}
