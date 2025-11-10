// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderAnnotationPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.Annotation;
import org.jf.dexlib2.writer.AnnotationSection;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderAnnotation, BuilderTypePool, BuilderAnnotationElement, 
//            DexBuilder, BuilderEncodedValues, BuilderTypeReference, BuilderStringReference, 
//            BuilderMapEntryCollection

class BuilderAnnotationPool extends BaseBuilderPool
    implements AnnotationSection
{

    public BuilderAnnotationPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderAnnotation internAnnotation(Annotation annotation)
    {
        BuilderAnnotation ret = (BuilderAnnotation)internedItems.get(annotation);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderAnnotation dexBuilderAnnotation = new BuilderAnnotation(annotation.getVisibility(), ((BuilderTypePool)dexBuilder.typeSection).internType(annotation.getType()), dexBuilder.internAnnotationElements(annotation.getElements()));
            ret = (BuilderAnnotation)internedItems.putIfAbsent(dexBuilderAnnotation, dexBuilderAnnotation);
            return ret != null ? ret : dexBuilderAnnotation;
        }
    }

    public int getVisibility(BuilderAnnotation key)
    {
        return key.visibility;
    }

    public BuilderTypeReference getType(BuilderAnnotation key)
    {
        return key.type;
    }

    public Collection getElements(BuilderAnnotation key)
    {
        return key.elements;
    }

    public BuilderStringReference getElementName(BuilderAnnotationElement element)
    {
        return element.name;
    }

    public BuilderEncodedValues.BuilderEncodedValue getElementValue(BuilderAnnotationElement element)
    {
        return element.value;
    }

    public int getItemOffset(BuilderAnnotation key)
    {
        return key.offset;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderAnnotation key)
            {
                return key.offset;
            }

            protected int setValue(BuilderAnnotation key, int value)
            {
                int prev = key.offset;
                key.offset = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderAnnotation)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderAnnotation)obj);
            }

            final BuilderAnnotationPool this$0;

            
            {
                this.this$0 = BuilderAnnotationPool.this;
                super(keys);
            }
        }
;
    }

    public volatile Object getElementValue(Object obj)
    {
        return getElementValue((BuilderAnnotationElement)obj);
    }

    public volatile Object getElementName(Object obj)
    {
        return getElementName((BuilderAnnotationElement)obj);
    }

    public volatile Collection getElements(Object obj)
    {
        return getElements((BuilderAnnotation)obj);
    }

    public volatile Object getType(Object obj)
    {
        return getType((BuilderAnnotation)obj);
    }

    public volatile int getVisibility(Object obj)
    {
        return getVisibility((BuilderAnnotation)obj);
    }

    public volatile int getItemOffset(Object obj)
    {
        return getItemOffset((BuilderAnnotation)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
