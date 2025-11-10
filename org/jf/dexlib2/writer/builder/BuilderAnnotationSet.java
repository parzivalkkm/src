// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderAnnotationSet.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.ImmutableSet;
import java.util.*;
import org.jf.dexlib2.writer.DexWriter;

public class BuilderAnnotationSet extends AbstractSet
{

    public BuilderAnnotationSet(Set annotations)
    {
        offset = 0;
        this.annotations = annotations;
    }

    public Iterator iterator()
    {
        return annotations.iterator();
    }

    public int size()
    {
        return annotations.size();
    }

    public static final BuilderAnnotationSet EMPTY = new BuilderAnnotationSet(ImmutableSet.of());
    final Set annotations;
    int offset;

}
