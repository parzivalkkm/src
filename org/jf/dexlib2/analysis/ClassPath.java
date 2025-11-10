// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPath.java

package org.jf.dexlib2.analysis;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.cache.*;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.Serializable;
import java.util.*;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.analysis.reflection.ReflectionClassDef;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.immutable.ImmutableDexFile;

// Referenced classes of package org.jf.dexlib2.analysis:
//            UnknownClassProto, PrimitiveProto, DexClassProvider, TypeProto, 
//            ClassProvider, UnresolvedClassException, OdexedFieldInstructionMapper, ArrayProto, 
//            ClassProto

public class ClassPath
{

    public transient ClassPath(ClassProvider classProviders[])
        throws IOException
    {
        this(((Iterable) (Arrays.asList(classProviders))), false, -1);
    }

    public ClassPath(Iterable classProviders)
        throws IOException
    {
        this(classProviders, false, -1);
    }

    public ClassPath(Iterable classProviders, boolean checkPackagePrivateAccess, int oatVersion)
    {
        classLoader = new CacheLoader() {

            public TypeProto load(String type)
                throws Exception
            {
                if(type.charAt(0) == '[')
                    return new ArrayProto(ClassPath.this, type);
                else
                    return new ClassProto(ClassPath.this, type);
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((String)obj);
            }

            final ClassPath this$0;

            
            {
                this.this$0 = ClassPath.this;
                super();
            }
        }
;
        loadedClasses = CacheBuilder.newBuilder().build(classLoader);
        fieldInstructionMapperSupplier = Suppliers.memoize(new Supplier() {

            public OdexedFieldInstructionMapper get()
            {
                return new OdexedFieldInstructionMapper(isArt());
            }

            public volatile Object get()
            {
                return get();
            }

            final ClassPath this$0;

            
            {
                this.this$0 = ClassPath.this;
                super();
            }
        }
);
        unknownClass = new UnknownClassProto(this);
        loadedClasses.put(unknownClass.getType(), unknownClass);
        this.checkPackagePrivateAccess = checkPackagePrivateAccess;
        this.oatVersion = oatVersion;
        loadPrimitiveType("Z");
        loadPrimitiveType("B");
        loadPrimitiveType("S");
        loadPrimitiveType("C");
        loadPrimitiveType("I");
        loadPrimitiveType("J");
        loadPrimitiveType("F");
        loadPrimitiveType("D");
        loadPrimitiveType("L");
        this.classProviders = Lists.newArrayList(classProviders);
        this.classProviders.add(getBasicClasses());
    }

    private void loadPrimitiveType(String type)
    {
        loadedClasses.put(type, new PrimitiveProto(this, type));
    }

    private static ClassProvider getBasicClasses()
    {
        return new DexClassProvider(new ImmutableDexFile(Opcodes.getDefault(), ImmutableSet.of(new ReflectionClassDef(java/lang/Class), new ReflectionClassDef(java/lang/Cloneable), new ReflectionClassDef(java/lang/Object), new ReflectionClassDef(java/io/Serializable), new ReflectionClassDef(java/lang/String), new ReflectionClassDef(java/lang/Throwable), new ReflectionClassDef[0])));
    }

    public boolean isArt()
    {
        return oatVersion != -1;
    }

    public TypeProto getClass(CharSequence type)
    {
        return (TypeProto)loadedClasses.getUnchecked(type.toString());
    }

    public ClassDef getClassDef(String type)
    {
        for(Iterator iterator = classProviders.iterator(); iterator.hasNext();)
        {
            ClassProvider provider = (ClassProvider)iterator.next();
            ClassDef classDef = provider.getClassDef(type);
            if(classDef != null)
                return classDef;
        }

        throw new UnresolvedClassException("Could not resolve class %s", new Object[] {
            type
        });
    }

    public TypeProto getUnknownClass()
    {
        return unknownClass;
    }

    public boolean shouldCheckPackagePrivateAccess()
    {
        return checkPackagePrivateAccess;
    }

    public OdexedFieldInstructionMapper getFieldInstructionMapper()
    {
        return (OdexedFieldInstructionMapper)fieldInstructionMapperSupplier.get();
    }

    private final TypeProto unknownClass;
    private List classProviders;
    private final boolean checkPackagePrivateAccess;
    public final int oatVersion;
    public static final int NOT_ART = -1;
    public static final int NOT_SPECIFIED = -2;
    private final CacheLoader classLoader;
    private LoadingCache loadedClasses;
    private final Supplier fieldInstructionMapperSupplier;
}
