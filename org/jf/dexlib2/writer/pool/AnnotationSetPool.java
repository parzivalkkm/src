// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSetPool.java

package org.jf.dexlib2.writer.pool;

import java.util.*;
import org.jf.dexlib2.iface.Annotation;
import org.jf.dexlib2.writer.AnnotationSetSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseNullableOffsetPool, AnnotationPool, DexPool

public class AnnotationSetPool extends BaseNullableOffsetPool
    implements AnnotationSetSection
{

    public AnnotationSetPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(Set annotationSet)
    {
        if(annotationSet.size() > 0)
        {
            Integer prev = (Integer)internedItems.put(annotationSet, Integer.valueOf(0));
            if(prev == null)
            {
                Annotation annotation;
                for(Iterator iterator = annotationSet.iterator(); iterator.hasNext(); ((AnnotationPool)dexPool.annotationSection).intern(annotation))
                    annotation = (Annotation)iterator.next();

            }
        }
    }

    public Collection getAnnotations(Set annotations)
    {
        return annotations;
    }

    public volatile Collection getAnnotations(Object obj)
    {
        return getAnnotations((Set)obj);
    }
}
