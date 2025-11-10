// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableClassDef.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.util.FieldUtil;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableAnnotation, ImmutableField, ImmutableMethod

public class ImmutableClassDef extends BaseTypeReference
    implements ClassDef
{

    public ImmutableClassDef(String type, int accessFlags, String superclass, Collection interfaces, String sourceFile, Collection annotations, Iterable fields, 
            Iterable methods)
    {
        if(fields == null)
            fields = ImmutableList.of();
        if(methods == null)
            methods = ImmutableList.of();
        this.type = type;
        this.accessFlags = accessFlags;
        this.superclass = superclass;
        this.interfaces = interfaces != null ? ImmutableList.copyOf(interfaces) : ImmutableList.of();
        this.sourceFile = sourceFile;
        this.annotations = ImmutableAnnotation.immutableSetOf(annotations);
        staticFields = ImmutableField.immutableSetOf(Iterables.filter(fields, FieldUtil.FIELD_IS_STATIC));
        instanceFields = ImmutableField.immutableSetOf(Iterables.filter(fields, FieldUtil.FIELD_IS_INSTANCE));
        directMethods = ImmutableMethod.immutableSetOf(Iterables.filter(methods, MethodUtil.METHOD_IS_DIRECT));
        virtualMethods = ImmutableMethod.immutableSetOf(Iterables.filter(methods, MethodUtil.METHOD_IS_VIRTUAL));
    }

    public ImmutableClassDef(String type, int accessFlags, String superclass, Collection interfaces, String sourceFile, Collection annotations, Iterable staticFields, 
            Iterable instanceFields, Iterable directMethods, Iterable virtualMethods)
    {
        this.type = type;
        this.accessFlags = accessFlags;
        this.superclass = superclass;
        this.interfaces = interfaces != null ? ImmutableList.copyOf(interfaces) : ImmutableList.of();
        this.sourceFile = sourceFile;
        this.annotations = ImmutableAnnotation.immutableSetOf(annotations);
        this.staticFields = ImmutableField.immutableSetOf(staticFields);
        this.instanceFields = ImmutableField.immutableSetOf(instanceFields);
        this.directMethods = ImmutableMethod.immutableSetOf(directMethods);
        this.virtualMethods = ImmutableMethod.immutableSetOf(virtualMethods);
    }

    public ImmutableClassDef(String type, int accessFlags, String superclass, ImmutableList interfaces, String sourceFile, ImmutableSet annotations, ImmutableSortedSet staticFields, 
            ImmutableSortedSet instanceFields, ImmutableSortedSet directMethods, ImmutableSortedSet virtualMethods)
    {
        this.type = type;
        this.accessFlags = accessFlags;
        this.superclass = superclass;
        this.interfaces = ImmutableUtils.nullToEmptyList(interfaces);
        this.sourceFile = sourceFile;
        this.annotations = ImmutableUtils.nullToEmptySet(annotations);
        this.staticFields = ImmutableUtils.nullToEmptySortedSet(staticFields);
        this.instanceFields = ImmutableUtils.nullToEmptySortedSet(instanceFields);
        this.directMethods = ImmutableUtils.nullToEmptySortedSet(directMethods);
        this.virtualMethods = ImmutableUtils.nullToEmptySortedSet(virtualMethods);
    }

    public static ImmutableClassDef of(ClassDef classDef)
    {
        if(classDef instanceof ImmutableClassDef)
            return (ImmutableClassDef)classDef;
        else
            return new ImmutableClassDef(classDef.getType(), classDef.getAccessFlags(), classDef.getSuperclass(), classDef.getInterfaces(), classDef.getSourceFile(), classDef.getAnnotations(), classDef.getStaticFields(), classDef.getInstanceFields(), classDef.getDirectMethods(), classDef.getVirtualMethods());
    }

    public String getType()
    {
        return type;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public String getSuperclass()
    {
        return superclass;
    }

    public ImmutableList getInterfaces()
    {
        return interfaces;
    }

    public String getSourceFile()
    {
        return sourceFile;
    }

    public ImmutableSet getAnnotations()
    {
        return annotations;
    }

    public ImmutableSet getStaticFields()
    {
        return staticFields;
    }

    public ImmutableSet getInstanceFields()
    {
        return instanceFields;
    }

    public ImmutableSet getDirectMethods()
    {
        return directMethods;
    }

    public ImmutableSet getVirtualMethods()
    {
        return virtualMethods;
    }

    public Collection getFields()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return Iterators.concat(staticFields.iterator(), instanceFields.iterator());
            }

            public int size()
            {
                return staticFields.size() + instanceFields.size();
            }

            final ImmutableClassDef this$0;

            
            {
                this.this$0 = ImmutableClassDef.this;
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
                return Iterators.concat(directMethods.iterator(), virtualMethods.iterator());
            }

            public int size()
            {
                return directMethods.size() + virtualMethods.size();
            }

            final ImmutableClassDef this$0;

            
            {
                this.this$0 = ImmutableClassDef.this;
                super();
            }
        }
;
    }

    public static ImmutableSet immutableSetOf(Iterable iterable)
    {
        return CONVERTER.toSet(iterable);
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

    public volatile List getInterfaces()
    {
        return getInterfaces();
    }

    protected final String type;
    protected final int accessFlags;
    protected final String superclass;
    protected final ImmutableList interfaces;
    protected final String sourceFile;
    protected final ImmutableSet annotations;
    protected final ImmutableSortedSet staticFields;
    protected final ImmutableSortedSet instanceFields;
    protected final ImmutableSortedSet directMethods;
    protected final ImmutableSortedSet virtualMethods;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(ClassDef item)
        {
            return item instanceof ImmutableClassDef;
        }

        protected ImmutableClassDef makeImmutable(ClassDef item)
        {
            return ImmutableClassDef.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((ClassDef)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((ClassDef)obj);
        }

    }
;

}
