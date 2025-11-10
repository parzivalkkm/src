// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoolClassDef.java

package org.jf.dexlib2.writer.pool;

import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ClassDef;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            DexPool, TypeListPool, PoolMethod

class PoolClassDef extends BaseTypeReference
    implements ClassDef
{

    PoolClassDef(ClassDef classDef)
    {
        classDefIndex = -1;
        annotationDirectoryOffset = 0;
        this.classDef = classDef;
        interfaces = new TypeListPool.Key(ImmutableList.copyOf(classDef.getInterfaces()));
        staticFields = ImmutableSortedSet.copyOf(classDef.getStaticFields());
        instanceFields = ImmutableSortedSet.copyOf(classDef.getInstanceFields());
        directMethods = ImmutableSortedSet.copyOf(Iterables.transform(classDef.getDirectMethods(), PoolMethod.TRANSFORM));
        virtualMethods = ImmutableSortedSet.copyOf(Iterables.transform(classDef.getVirtualMethods(), PoolMethod.TRANSFORM));
    }

    public String getType()
    {
        return classDef.getType();
    }

    public int getAccessFlags()
    {
        return classDef.getAccessFlags();
    }

    public String getSuperclass()
    {
        return classDef.getSuperclass();
    }

    public List getInterfaces()
    {
        return (List)interfaces.types;
    }

    public String getSourceFile()
    {
        return classDef.getSourceFile();
    }

    public Set getAnnotations()
    {
        return classDef.getAnnotations();
    }

    public SortedSet getStaticFields()
    {
        return staticFields;
    }

    public SortedSet getInstanceFields()
    {
        return instanceFields;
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

            final PoolClassDef this$0;

            
            {
                this.this$0 = PoolClassDef.this;
                super();
            }
        }
;
    }

    public SortedSet getDirectMethods()
    {
        return directMethods;
    }

    public SortedSet getVirtualMethods()
    {
        return virtualMethods;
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

            final PoolClassDef this$0;

            
            {
                this.this$0 = PoolClassDef.this;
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

    final ClassDef classDef;
    final TypeListPool.Key interfaces;
    final ImmutableSortedSet staticFields;
    final ImmutableSortedSet instanceFields;
    final ImmutableSortedSet directMethods;
    final ImmutableSortedSet virtualMethods;
    int classDefIndex;
    int annotationDirectoryOffset;
}
