// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodParameter.java

package org.jf.dexlib2.writer.builder;

import java.util.Set;
import org.jf.dexlib2.base.BaseMethodParameter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderTypeReference, BuilderStringReference, BuilderAnnotationSet

public class BuilderMethodParameter extends BaseMethodParameter
{

    public BuilderMethodParameter(BuilderTypeReference type, BuilderStringReference name, BuilderAnnotationSet annotations)
    {
        this.type = type;
        this.name = name;
        this.annotations = annotations;
    }

    public String getType()
    {
        return type.getType();
    }

    public String getName()
    {
        return name != null ? name.getString() : null;
    }

    public BuilderAnnotationSet getAnnotations()
    {
        return annotations;
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    final BuilderTypeReference type;
    final BuilderStringReference name;
    final BuilderAnnotationSet annotations;
}
