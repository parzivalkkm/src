// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderAnnotationSetPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.base.Function;
import com.google.common.collect.*;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.Annotation;
import org.jf.dexlib2.writer.AnnotationSetSection;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderAnnotationSet, DexBuilder, BuilderMapEntryCollection, 
//            BuilderAnnotationPool, BuilderAnnotation

class BuilderAnnotationSetPool extends BaseBuilderPool
    implements AnnotationSetSection
{

    public BuilderAnnotationSetPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderAnnotationSet internAnnotationSet(Set annotations)
    {
        if(annotations == null)
            return BuilderAnnotationSet.EMPTY;
        BuilderAnnotationSet ret = (BuilderAnnotationSet)internedItems.get(annotations);
        if(ret != null)
        {
            return ret;
        } else
        {
            BuilderAnnotationSet annotationSet = new BuilderAnnotationSet(ImmutableSet.copyOf(Iterators.transform(annotations.iterator(), new Function() {

                public BuilderAnnotation apply(Annotation input)
                {
                    return ((BuilderAnnotationPool)dexBuilder.annotationSection).internAnnotation(input);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((Annotation)obj);
                }

                final BuilderAnnotationSetPool this$0;

            
            {
                this.this$0 = BuilderAnnotationSetPool.this;
                super();
            }
            }
)));
            ret = (BuilderAnnotationSet)internedItems.putIfAbsent(annotationSet, annotationSet);
            return ret != null ? ret : annotationSet;
        }
    }

    public Collection getAnnotations(BuilderAnnotationSet key)
    {
        return key.annotations;
    }

    public int getNullableItemOffset(BuilderAnnotationSet key)
    {
        return key != null ? key.offset : 0;
    }

    public int getItemOffset(BuilderAnnotationSet key)
    {
        return key.offset;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderAnnotationSet key)
            {
                return key.offset;
            }

            protected int setValue(BuilderAnnotationSet key, int value)
            {
                int prev = key.offset;
                key.offset = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderAnnotationSet)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderAnnotationSet)obj);
            }

            final BuilderAnnotationSetPool this$0;

            
            {
                this.this$0 = BuilderAnnotationSetPool.this;
                super(keys);
            }
        }
;
    }

    public volatile Collection getAnnotations(Object obj)
    {
        return getAnnotations((BuilderAnnotationSet)obj);
    }

    public volatile int getNullableItemOffset(Object obj)
    {
        return getNullableItemOffset((BuilderAnnotationSet)obj);
    }

    public volatile int getItemOffset(Object obj)
    {
        return getItemOffset((BuilderAnnotationSet)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
