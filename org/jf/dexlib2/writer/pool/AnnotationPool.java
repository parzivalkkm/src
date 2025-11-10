// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationPool.java

package org.jf.dexlib2.writer.pool;

import java.util.*;
import org.jf.dexlib2.iface.Annotation;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.writer.AnnotationSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseOffsetPool, TypePool, StringPool, DexPool

public class AnnotationPool extends BaseOffsetPool
    implements AnnotationSection
{

    public AnnotationPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(Annotation annotation)
    {
        Integer prev = (Integer)internedItems.put(annotation, Integer.valueOf(0));
        if(prev == null)
        {
            ((TypePool)dexPool.typeSection).intern(annotation.getType());
            AnnotationElement element;
            for(Iterator iterator = annotation.getElements().iterator(); iterator.hasNext(); dexPool.internEncodedValue(element.getValue()))
            {
                element = (AnnotationElement)iterator.next();
                ((StringPool)dexPool.stringSection).intern(element.getName());
            }

        }
    }

    public int getVisibility(Annotation annotation)
    {
        return annotation.getVisibility();
    }

    public CharSequence getType(Annotation annotation)
    {
        return annotation.getType();
    }

    public Collection getElements(Annotation annotation)
    {
        return annotation.getElements();
    }

    public CharSequence getElementName(AnnotationElement annotationElement)
    {
        return annotationElement.getName();
    }

    public EncodedValue getElementValue(AnnotationElement annotationElement)
    {
        return annotationElement.getValue();
    }

    public volatile Object getElementValue(Object obj)
    {
        return getElementValue((AnnotationElement)obj);
    }

    public volatile Object getElementName(Object obj)
    {
        return getElementName((AnnotationElement)obj);
    }

    public volatile Collection getElements(Object obj)
    {
        return getElements((Annotation)obj);
    }

    public volatile Object getType(Object obj)
    {
        return getType((Annotation)obj);
    }

    public volatile int getVisibility(Object obj)
    {
        return getVisibility((Annotation)obj);
    }
}
