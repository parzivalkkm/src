// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethod.java

package org.jf.dexlib2.writer.builder;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderMethodReference, BuilderTypeReference, BuilderStringReference, BuilderMethodProtoReference, 
//            BuilderAnnotationSet, BuilderTypeList

public class BuilderMethod extends BaseMethodReference
    implements Method
{

    BuilderMethod(BuilderMethodReference methodReference, List parameters, int accessFlags, BuilderAnnotationSet annotations, Set hiddenApiRestrictions, MethodImplementation methodImplementation)
    {
        annotationSetRefListOffset = 0;
        codeItemOffset = 0;
        this.methodReference = methodReference;
        this.parameters = parameters;
        this.accessFlags = accessFlags;
        this.annotations = annotations;
        this.hiddenApiRestrictions = hiddenApiRestrictions;
        this.methodImplementation = methodImplementation;
    }

    public String getDefiningClass()
    {
        return methodReference.definingClass.getType();
    }

    public String getName()
    {
        return methodReference.name.getString();
    }

    public BuilderTypeList getParameterTypes()
    {
        return methodReference.proto.parameterTypes;
    }

    public String getReturnType()
    {
        return methodReference.proto.returnType.getType();
    }

    public List getParameters()
    {
        return parameters;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public BuilderAnnotationSet getAnnotations()
    {
        return annotations;
    }

    public Set getHiddenApiRestrictions()
    {
        return hiddenApiRestrictions;
    }

    public MethodImplementation getImplementation()
    {
        return methodImplementation;
    }

    public volatile List getParameterTypes()
    {
        return getParameterTypes();
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    final BuilderMethodReference methodReference;
    final List parameters;
    final int accessFlags;
    final BuilderAnnotationSet annotations;
    final Set hiddenApiRestrictions;
    final MethodImplementation methodImplementation;
    int annotationSetRefListOffset;
    int codeItemOffset;
}
