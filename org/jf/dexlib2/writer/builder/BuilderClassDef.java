// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderClassDef.java

package org.jf.dexlib2.writer.builder;

import com.google.common.base.Functions;
import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderTypeReference, BuilderTypeList, BuilderStringReference, BuilderAnnotationSet, 
//            BuilderEncodedValues

public class BuilderClassDef extends BaseTypeReference
    implements ClassDef
{

    BuilderClassDef(BuilderTypeReference type, int accessFlags, BuilderTypeReference superclass, BuilderTypeList interfaces, BuilderStringReference sourceFile, BuilderAnnotationSet annotations, SortedSet staticFields, 
            SortedSet instanceFields, Iterable methods, BuilderEncodedValues.BuilderArrayEncodedValue staticInitializers)
    {
        classDefIndex = -1;
        annotationDirectoryOffset = 0;
        if(methods == null)
            methods = ImmutableList.of();
        if(staticFields == null)
            staticFields = ImmutableSortedSet.of();
        if(instanceFields == null)
            instanceFields = ImmutableSortedSet.of();
        this.type = type;
        this.accessFlags = accessFlags;
        this.superclass = superclass;
        this.interfaces = interfaces;
        this.sourceFile = sourceFile;
        this.annotations = annotations;
        this.staticFields = staticFields;
        this.instanceFields = instanceFields;
        directMethods = ImmutableSortedSet.copyOf(Iterables.filter(methods, MethodUtil.METHOD_IS_DIRECT));
        virtualMethods = ImmutableSortedSet.copyOf(Iterables.filter(methods, MethodUtil.METHOD_IS_VIRTUAL));
        this.staticInitializers = staticInitializers;
    }

    public String getType()
    {
        return type.getType();
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public String getSuperclass()
    {
        return superclass != null ? superclass.getType() : null;
    }

    public String getSourceFile()
    {
        return sourceFile != null ? sourceFile.getString() : null;
    }

    public BuilderAnnotationSet getAnnotations()
    {
        return annotations;
    }

    public SortedSet getStaticFields()
    {
        return staticFields;
    }

    public SortedSet getInstanceFields()
    {
        return instanceFields;
    }

    public SortedSet getDirectMethods()
    {
        return directMethods;
    }

    public SortedSet getVirtualMethods()
    {
        return virtualMethods;
    }

    public List getInterfaces()
    {
        return Lists.transform(interfaces, Functions.toStringFunction());
    }

    public Collection getFields()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return Iterators.mergeSorted(ImmutableList.of(staticFields.iterator(), instanceFields.iterator()), Ordering.natural());
            }

            public int size()
            {
                return staticFields.size() + instanceFields.size();
            }

            final BuilderClassDef this$0;

            
            {
                this.this$0 = BuilderClassDef.this;
                super();
            }
        }
;
    }

    public Collection getMethods()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return Iterators.mergeSorted(ImmutableList.of(directMethods.iterator(), virtualMethods.iterator()), Ordering.natural());
            }

            public int size()
            {
                return directMethods.size() + virtualMethods.size();
            }

            final BuilderClassDef this$0;

            
            {
                this.this$0 = BuilderClassDef.this;
                super();
            }
        }
;
    }

    public volatile Iterable getMethods()
    {
        return getMethods();
    }

    public volatile Iterable getVirtualMethods()
    {
        return getVirtualMethods();
    }

    public volatile Iterable getDirectMethods()
    {
        return getDirectMethods();
    }

    public volatile Iterable getFields()
    {
        return getFields();
    }

    public volatile Iterable getInstanceFields()
    {
        return getInstanceFields();
    }

    public volatile Iterable getStaticFields()
    {
        return getStaticFields();
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    final BuilderTypeReference type;
    final int accessFlags;
    final BuilderTypeReference superclass;
    final BuilderTypeList interfaces;
    final BuilderStringReference sourceFile;
    final BuilderAnnotationSet annotations;
    final SortedSet staticFields;
    final SortedSet instanceFields;
    final SortedSet directMethods;
    final SortedSet virtualMethods;
    final BuilderEncodedValues.BuilderArrayEncodedValue staticInitializers;
    int classDefIndex;
    int annotationDirectoryOffset;
}
