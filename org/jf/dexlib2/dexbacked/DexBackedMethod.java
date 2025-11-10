// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethod.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.*;
import org.jf.dexlib2.HiddenApiRestriction;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.dexbacked.raw.MethodIdItem;
import org.jf.dexlib2.dexbacked.raw.ProtoIdItem;
import org.jf.dexlib2.dexbacked.raw.TypeListItem;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodReference;
import org.jf.dexlib2.dexbacked.util.AnnotationsDirectory;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.dexbacked.util.ParameterIterator;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.util.AbstractForwardSequentialList;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedClassDef, DexBackedMethodImplementation, DexReader, DexBackedDexFile, 
//            DexBuffer

public class DexBackedMethod extends BaseMethodReference
    implements Method
{

    public DexBackedMethod(DexBackedDexFile dexFile, DexReader reader, DexBackedClassDef classDef, int previousMethodIndex, int hiddenApiRestrictions)
    {
        parametersOffset = -1;
        this.dexFile = dexFile;
        this.classDef = classDef;
        startOffset = reader.getOffset();
        int methodIndexDiff = reader.readLargeUleb128();
        methodIndex = methodIndexDiff + previousMethodIndex;
        accessFlags = reader.readSmallUleb128();
        codeOffset = reader.readSmallUleb128();
        this.hiddenApiRestrictions = hiddenApiRestrictions;
        methodAnnotationSetOffset = 0;
        parameterAnnotationSetListOffset = 0;
    }

    public DexBackedMethod(DexBackedDexFile dexFile, DexReader reader, DexBackedClassDef classDef, int previousMethodIndex, org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator methodAnnotationIterator, org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator paramaterAnnotationIterator, int hiddenApiRestrictions)
    {
        parametersOffset = -1;
        this.dexFile = dexFile;
        this.classDef = classDef;
        startOffset = reader.getOffset();
        int methodIndexDiff = reader.readLargeUleb128();
        methodIndex = methodIndexDiff + previousMethodIndex;
        accessFlags = reader.readSmallUleb128();
        codeOffset = reader.readSmallUleb128();
        this.hiddenApiRestrictions = hiddenApiRestrictions;
        methodAnnotationSetOffset = methodAnnotationIterator.seekTo(methodIndex);
        parameterAnnotationSetListOffset = paramaterAnnotationIterator.seekTo(methodIndex);
    }

    public int getMethodIndex()
    {
        return methodIndex;
    }

    public String getDefiningClass()
    {
        return classDef.getType();
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public String getName()
    {
        return (String)dexFile.getStringSection().get(dexFile.getBuffer().readSmallUint(getMethodIdItemOffset() + 4));
    }

    public String getReturnType()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readSmallUint(getProtoIdItemOffset() + 4));
    }

    public List getParameters()
    {
        int parametersOffset = getParametersOffset();
        if(parametersOffset > 0)
        {
            final List parameterTypes = getParameterTypes();
            return new AbstractForwardSequentialList() {

                public Iterator iterator()
                {
                    return new ParameterIterator(parameterTypes, getParameterAnnotations(), getParameterNames());
                }

                public int size()
                {
                    return parameterTypes.size();
                }

                final List val$parameterTypes;
                final DexBackedMethod this$0;

            
            {
                this.this$0 = DexBackedMethod.this;
                parameterTypes = list;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    public List getParameterAnnotations()
    {
        return AnnotationsDirectory.getParameterAnnotations(dexFile, parameterAnnotationSetListOffset);
    }

    public Iterator getParameterNames()
    {
        DexBackedMethodImplementation methodImpl = getImplementation();
        if(methodImpl != null)
            return methodImpl.getParameterNames(null);
        else
            return ImmutableSet.of().iterator();
    }

    public List getParameterTypes()
    {
        int parametersOffset = getParametersOffset();
        if(parametersOffset > 0)
        {
            final int parameterCount = dexFile.getDataBuffer().readSmallUint(parametersOffset + 0);
            final int paramListStart = parametersOffset + 4;
            return new FixedSizeList() {

                public String readItem(int index)
                {
                    return (String)dexFile.getTypeSection().get(dexFile.getDataBuffer().readUshort(paramListStart + 2 * index));
                }

                public int size()
                {
                    return parameterCount;
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$paramListStart;
                final int val$parameterCount;
                final DexBackedMethod this$0;

            
            {
                this.this$0 = DexBackedMethod.this;
                paramListStart = i;
                parameterCount = j;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    public Set getAnnotations()
    {
        return AnnotationsDirectory.getAnnotations(dexFile, methodAnnotationSetOffset);
    }

    public Set getHiddenApiRestrictions()
    {
        if(hiddenApiRestrictions == 7)
            return ImmutableSet.of();
        else
            return EnumSet.copyOf(HiddenApiRestriction.getAllFlags(hiddenApiRestrictions));
    }

    public DexBackedMethodImplementation getImplementation()
    {
        if(codeOffset > 0)
            return dexFile.createMethodImplementation(dexFile, this, codeOffset);
        else
            return null;
    }

    private int getMethodIdItemOffset()
    {
        if(methodIdItemOffset == 0)
            methodIdItemOffset = dexFile.getMethodSection().getOffset(methodIndex);
        return methodIdItemOffset;
    }

    private int getProtoIdItemOffset()
    {
        if(protoIdItemOffset == 0)
        {
            int protoIndex = dexFile.getBuffer().readUshort(getMethodIdItemOffset() + 2);
            protoIdItemOffset = dexFile.getProtoSection().getOffset(protoIndex);
        }
        return protoIdItemOffset;
    }

    private int getParametersOffset()
    {
        if(parametersOffset == -1)
            parametersOffset = dexFile.getBuffer().readSmallUint(getProtoIdItemOffset() + 8);
        return parametersOffset;
    }

    public static void skipMethods(DexReader reader, int count)
    {
        for(int i = 0; i < count; i++)
        {
            reader.skipUleb128();
            reader.skipUleb128();
            reader.skipUleb128();
        }

    }

    public int getSize()
    {
        int size = 0;
        DexReader reader = dexFile.getDataBuffer().readerAt(startOffset);
        reader.readLargeUleb128();
        reader.readSmallUleb128();
        reader.readSmallUleb128();
        size += reader.getOffset() - startOffset;
        DexBackedMethodImplementation impl = getImplementation();
        if(impl != null)
            size += impl.getSize();
        DexBackedMethodReference methodRef = new DexBackedMethodReference(dexFile, methodIndex);
        size += methodRef.getSize();
        return size;
    }

    public volatile MethodImplementation getImplementation()
    {
        return getImplementation();
    }

    public final DexBackedDexFile dexFile;
    public final DexBackedClassDef classDef;
    public final int accessFlags;
    private final int codeOffset;
    private final int parameterAnnotationSetListOffset;
    private final int methodAnnotationSetOffset;
    private final int hiddenApiRestrictions;
    public final int methodIndex;
    private final int startOffset;
    private int methodIdItemOffset;
    private int protoIdItemOffset;
    private int parametersOffset;
}
