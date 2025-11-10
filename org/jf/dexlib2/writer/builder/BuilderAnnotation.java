// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderAnnotation.java

package org.jf.dexlib2.writer.builder;

import java.util.Set;
import org.jf.dexlib2.base.BaseAnnotation;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderTypeReference

class BuilderAnnotation extends BaseAnnotation
{

    public BuilderAnnotation(int visibility, BuilderTypeReference type, Set elements)
    {
        offset = 0;
        this.visibility = visibility;
        this.type = type;
        this.elements = elements;
    }

    public int getVisibility()
    {
        return visibility;
    }

    public String getType()
    {
        return type.getType();
    }

    public Set getElements()
    {
        return elements;
    }

    int visibility;
    final BuilderTypeReference type;
    final Set elements;
    int offset;
}
