// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderClassPool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.*;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.builder.MutableMethodImplementation;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.debug.*;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.util.EncodedValueUtils;
import org.jf.dexlib2.writer.ClassSection;
import org.jf.dexlib2.writer.DebugWriter;
import org.jf.util.AbstractForwardSequentialList;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderClassDef, BuilderStringReference, BuilderTypeReference, 
//            BuilderMethod, BuilderField, BuilderAnnotationSet, BuilderEncodedValues, 
//            DexBuilder, BuilderTypeList, BuilderMapEntryCollection, BuilderMethodParameter

public class BuilderClassPool extends BaseBuilderPool
    implements ClassSection
{

    public BuilderClassPool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
        sortedClasses = null;
    }

    BuilderClassDef internClass(BuilderClassDef classDef)
    {
        BuilderClassDef prev = (BuilderClassDef)internedItems.put(classDef.getType(), classDef);
        if(prev != null)
            throw new ExceptionWithContext("Class %s has already been interned", new Object[] {
                classDef.getType()
            });
        else
            return classDef;
    }

    public Collection getSortedClasses()
    {
        if(sortedClasses == null)
            sortedClasses = Ordering.natural().immutableSortedCopy(internedItems.values());
        return sortedClasses;
    }

    public java.util.Map.Entry getClassEntryByType(BuilderTypeReference type)
    {
        if(type == null)
            return null;
        final BuilderClassDef classDef = (BuilderClassDef)internedItems.get(type.getType());
        if(classDef == null)
            return null;
        else
            return new java.util.Map.Entry() {

                public BuilderClassDef getKey()
                {
                    return classDef;
                }

                public Integer getValue()
                {
                    return Integer.valueOf(classDef.classDefIndex);
                }

                public Integer setValue(Integer value)
                {
                    return Integer.valueOf(classDef.classDefIndex = value.intValue());
                }

                public volatile Object setValue(Object obj)
                {
                    return setValue((Integer)obj);
                }

                public volatile Object getValue()
                {
                    return getValue();
                }

                public volatile Object getKey()
                {
                    return getKey();
                }

                final BuilderClassDef val$classDef;
                final BuilderClassPool this$0;

            
            {
                this.this$0 = BuilderClassPool.this;
                classDef = builderclassdef;
                super();
            }
            }
;
    }

    public BuilderTypeReference getType(BuilderClassDef builderClassDef)
    {
        return builderClassDef.type;
    }

    public int getAccessFlags(BuilderClassDef builderClassDef)
    {
        return builderClassDef.accessFlags;
    }

    public BuilderTypeReference getSuperclass(BuilderClassDef builderClassDef)
    {
        return builderClassDef.superclass;
    }

    public BuilderTypeList getInterfaces(BuilderClassDef builderClassDef)
    {
        return builderClassDef.interfaces;
    }

    public BuilderStringReference getSourceFile(BuilderClassDef builderClassDef)
    {
        return builderClassDef.sourceFile;
    }

    public BuilderEncodedValues.BuilderArrayEncodedValue getStaticInitializers(BuilderClassDef classDef)
    {
        return classDef.staticInitializers;
    }

    public Collection getSortedStaticFields(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getStaticFields();
    }

    public Collection getSortedInstanceFields(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getInstanceFields();
    }

    public Collection getSortedFields(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getFields();
    }

    public Collection getSortedDirectMethods(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getDirectMethods();
    }

    public Collection getSortedVirtualMethods(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getVirtualMethods();
    }

    public Collection getSortedMethods(BuilderClassDef builderClassDef)
    {
        return builderClassDef.getMethods();
    }

    public int getFieldAccessFlags(BuilderField builderField)
    {
        return builderField.accessFlags;
    }

    public int getMethodAccessFlags(BuilderMethod builderMethod)
    {
        return builderMethod.accessFlags;
    }

    public Set getFieldHiddenApiRestrictions(BuilderField builderField)
    {
        return builderField.getHiddenApiRestrictions();
    }

    public Set getMethodHiddenApiRestrictions(BuilderMethod builderMethod)
    {
        return builderMethod.getHiddenApiRestrictions();
    }

    public BuilderAnnotationSet getClassAnnotations(BuilderClassDef builderClassDef)
    {
        if(builderClassDef.annotations.isEmpty())
            return null;
        else
            return builderClassDef.annotations;
    }

    public BuilderAnnotationSet getFieldAnnotations(BuilderField builderField)
    {
        if(builderField.annotations.isEmpty())
            return null;
        else
            return builderField.annotations;
    }

    public BuilderAnnotationSet getMethodAnnotations(BuilderMethod builderMethod)
    {
        if(builderMethod.annotations.isEmpty())
            return null;
        else
            return builderMethod.annotations;
    }

    public List getParameterAnnotations(BuilderMethod method)
    {
        final List parameters = method.getParameters();
        boolean hasParameterAnnotations = Iterables.any(parameters, HAS_PARAMETER_ANNOTATIONS);
        if(hasParameterAnnotations)
            return new AbstractForwardSequentialList() {

                public Iterator iterator()
                {
                    return FluentIterable.from(parameters).transform(BuilderClassPool.PARAMETER_ANNOTATIONS).iterator();
                }

                public int size()
                {
                    return parameters.size();
                }

                final List val$parameters;
                final BuilderClassPool this$0;

            
            {
                this.this$0 = BuilderClassPool.this;
                parameters = list;
                super();
            }
            }
;
        else
            return null;
    }

    public Iterable getDebugItems(BuilderMethod builderMethod)
    {
        MethodImplementation impl = builderMethod.getImplementation();
        if(impl == null)
            return null;
        else
            return impl.getDebugItems();
    }

    public Iterable getParameterNames(BuilderMethod method)
    {
        return Iterables.transform(method.getParameters(), new Function() {

            public BuilderStringReference apply(BuilderMethodParameter input)
            {
                return input.name;
            }

            public volatile Object apply(Object obj)
            {
                return apply((BuilderMethodParameter)obj);
            }

            final BuilderClassPool this$0;

            
            {
                this.this$0 = BuilderClassPool.this;
                super();
            }
        }
);
    }

    public int getRegisterCount(BuilderMethod builderMethod)
    {
        MethodImplementation impl = builderMethod.getImplementation();
        if(impl == null)
            return 0;
        else
            return impl.getRegisterCount();
    }

    public Iterable getInstructions(BuilderMethod builderMethod)
    {
        MethodImplementation impl = builderMethod.getImplementation();
        if(impl == null)
            return null;
        else
            return impl.getInstructions();
    }

    public List getTryBlocks(BuilderMethod builderMethod)
    {
        MethodImplementation impl = builderMethod.getImplementation();
        if(impl == null)
            return ImmutableList.of();
        else
            return impl.getTryBlocks();
    }

    public BuilderTypeReference getExceptionType(ExceptionHandler handler)
    {
        return checkTypeReference(handler.getExceptionTypeReference());
    }

    public MutableMethodImplementation makeMutableMethodImplementation(BuilderMethod builderMethod)
    {
        MethodImplementation impl = builderMethod.getImplementation();
        if(impl instanceof MutableMethodImplementation)
            return (MutableMethodImplementation)impl;
        else
            return new MutableMethodImplementation(impl);
    }

    public void setAnnotationDirectoryOffset(BuilderClassDef builderClassDef, int offset)
    {
        builderClassDef.annotationDirectoryOffset = offset;
    }

    public int getAnnotationDirectoryOffset(BuilderClassDef builderClassDef)
    {
        return builderClassDef.annotationDirectoryOffset;
    }

    public void setAnnotationSetRefListOffset(BuilderMethod builderMethod, int offset)
    {
        builderMethod.annotationSetRefListOffset = offset;
    }

    public int getAnnotationSetRefListOffset(BuilderMethod builderMethod)
    {
        return builderMethod.annotationSetRefListOffset;
    }

    public void setCodeItemOffset(BuilderMethod builderMethod, int offset)
    {
        builderMethod.codeItemOffset = offset;
    }

    public int getCodeItemOffset(BuilderMethod builderMethod)
    {
        return builderMethod.codeItemOffset;
    }

    private BuilderStringReference checkStringReference(StringReference stringReference)
    {
        if(stringReference == null)
            return null;
        try
        {
            return (BuilderStringReference)stringReference;
        }
        catch(ClassCastException ex)
        {
            throw new IllegalStateException("Only StringReference instances returned by DexBuilder.internStringReference or DexBuilder.internNullableStringReference may be used.");
        }
    }

    private BuilderTypeReference checkTypeReference(TypeReference typeReference)
    {
        if(typeReference == null)
            return null;
        try
        {
            return (BuilderTypeReference)typeReference;
        }
        catch(ClassCastException ex)
        {
            throw new IllegalStateException("Only TypeReference instances returned by DexBuilder.internTypeReference or DexBuilder.internNullableTypeReference may be used.");
        }
    }

    public void writeDebugItem(DebugWriter writer, DebugItem debugItem)
        throws IOException
    {
        switch(debugItem.getDebugItemType())
        {
        case 3: // '\003'
            StartLocal startLocal = (StartLocal)debugItem;
            writer.writeStartLocal(startLocal.getCodeAddress(), startLocal.getRegister(), checkStringReference(startLocal.getNameReference()), checkTypeReference(startLocal.getTypeReference()), checkStringReference(startLocal.getSignatureReference()));
            break;

        case 5: // '\005'
            EndLocal endLocal = (EndLocal)debugItem;
            writer.writeEndLocal(endLocal.getCodeAddress(), endLocal.getRegister());
            break;

        case 6: // '\006'
            RestartLocal restartLocal = (RestartLocal)debugItem;
            writer.writeRestartLocal(restartLocal.getCodeAddress(), restartLocal.getRegister());
            break;

        case 7: // '\007'
            writer.writePrologueEnd(debugItem.getCodeAddress());
            break;

        case 8: // '\b'
            writer.writeEpilogueBegin(debugItem.getCodeAddress());
            break;

        case 10: // '\n'
            LineNumber lineNumber = (LineNumber)debugItem;
            writer.writeLineNumber(lineNumber.getCodeAddress(), lineNumber.getLineNumber());
            break;

        case 9: // '\t'
            SetSourceFile setSourceFile = (SetSourceFile)debugItem;
            writer.writeSetSourceFile(setSourceFile.getCodeAddress(), checkStringReference(setSourceFile.getSourceFileReference()));
            break;

        case 4: // '\004'
        default:
            throw new ExceptionWithContext("Unexpected debug item type: %d", new Object[] {
                Integer.valueOf(debugItem.getDebugItemType())
            });
        }
    }

    public int getItemIndex(BuilderClassDef builderClassDef)
    {
        return builderClassDef.classDefIndex;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderClassDef key)
            {
                return key.classDefIndex;
            }

            protected int setValue(BuilderClassDef key, int value)
            {
                int prev = key.classDefIndex;
                key.classDefIndex = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderClassDef)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderClassDef)obj);
            }

            final BuilderClassPool this$0;

            
            {
                this.this$0 = BuilderClassPool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile int getCodeItemOffset(Object obj)
    {
        return getCodeItemOffset((BuilderMethod)obj);
    }

    public volatile void setCodeItemOffset(Object obj, int i)
    {
        setCodeItemOffset((BuilderMethod)obj, i);
    }

    public volatile int getAnnotationSetRefListOffset(Object obj)
    {
        return getAnnotationSetRefListOffset((BuilderMethod)obj);
    }

    public volatile void setAnnotationSetRefListOffset(Object obj, int i)
    {
        setAnnotationSetRefListOffset((BuilderMethod)obj, i);
    }

    public volatile int getAnnotationDirectoryOffset(Object obj)
    {
        return getAnnotationDirectoryOffset((BuilderClassDef)obj);
    }

    public volatile void setAnnotationDirectoryOffset(Object obj, int i)
    {
        setAnnotationDirectoryOffset((BuilderClassDef)obj, i);
    }

    public volatile MutableMethodImplementation makeMutableMethodImplementation(Object obj)
    {
        return makeMutableMethodImplementation((BuilderMethod)obj);
    }

    public volatile CharSequence getExceptionType(ExceptionHandler exceptionhandler)
    {
        return getExceptionType(exceptionhandler);
    }

    public volatile List getTryBlocks(Object obj)
    {
        return getTryBlocks((BuilderMethod)obj);
    }

    public volatile Iterable getInstructions(Object obj)
    {
        return getInstructions((BuilderMethod)obj);
    }

    public volatile int getRegisterCount(Object obj)
    {
        return getRegisterCount((BuilderMethod)obj);
    }

    public volatile Iterable getParameterNames(Object obj)
    {
        return getParameterNames((BuilderMethod)obj);
    }

    public volatile Iterable getDebugItems(Object obj)
    {
        return getDebugItems((BuilderMethod)obj);
    }

    public volatile List getParameterAnnotations(Object obj)
    {
        return getParameterAnnotations((BuilderMethod)obj);
    }

    public volatile Object getMethodAnnotations(Object obj)
    {
        return getMethodAnnotations((BuilderMethod)obj);
    }

    public volatile Object getFieldAnnotations(Object obj)
    {
        return getFieldAnnotations((BuilderField)obj);
    }

    public volatile Object getClassAnnotations(Object obj)
    {
        return getClassAnnotations((BuilderClassDef)obj);
    }

    public volatile Set getMethodHiddenApiRestrictions(Object obj)
    {
        return getMethodHiddenApiRestrictions((BuilderMethod)obj);
    }

    public volatile Set getFieldHiddenApiRestrictions(Object obj)
    {
        return getFieldHiddenApiRestrictions((BuilderField)obj);
    }

    public volatile int getMethodAccessFlags(Object obj)
    {
        return getMethodAccessFlags((BuilderMethod)obj);
    }

    public volatile int getFieldAccessFlags(Object obj)
    {
        return getFieldAccessFlags((BuilderField)obj);
    }

    public volatile Collection getSortedMethods(Object obj)
    {
        return getSortedMethods((BuilderClassDef)obj);
    }

    public volatile Collection getSortedVirtualMethods(Object obj)
    {
        return getSortedVirtualMethods((BuilderClassDef)obj);
    }

    public volatile Collection getSortedDirectMethods(Object obj)
    {
        return getSortedDirectMethods((BuilderClassDef)obj);
    }

    public volatile Collection getSortedFields(Object obj)
    {
        return getSortedFields((BuilderClassDef)obj);
    }

    public volatile Collection getSortedInstanceFields(Object obj)
    {
        return getSortedInstanceFields((BuilderClassDef)obj);
    }

    public volatile Collection getSortedStaticFields(Object obj)
    {
        return getSortedStaticFields((BuilderClassDef)obj);
    }

    public volatile Object getStaticInitializers(Object obj)
    {
        return getStaticInitializers((BuilderClassDef)obj);
    }

    public volatile CharSequence getSourceFile(Object obj)
    {
        return getSourceFile((BuilderClassDef)obj);
    }

    public volatile Object getInterfaces(Object obj)
    {
        return getInterfaces((BuilderClassDef)obj);
    }

    public volatile CharSequence getSuperclass(Object obj)
    {
        return getSuperclass((BuilderClassDef)obj);
    }

    public volatile int getAccessFlags(Object obj)
    {
        return getAccessFlags((BuilderClassDef)obj);
    }

    public volatile CharSequence getType(Object obj)
    {
        return getType((BuilderClassDef)obj);
    }

    public volatile java.util.Map.Entry getClassEntryByType(CharSequence charsequence)
    {
        return getClassEntryByType((BuilderTypeReference)charsequence);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderClassDef)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
    private ImmutableList sortedClasses;
    private static final Predicate HAS_INITIALIZER = new Predicate() {

        public boolean apply(Field input)
        {
            EncodedValue encodedValue = input.getInitialValue();
            return encodedValue != null && !EncodedValueUtils.isDefaultValue(encodedValue);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Field)obj);
        }

    }
;
    private static final Function GET_INITIAL_VALUE = new Function() {

        public BuilderEncodedValues.BuilderEncodedValue apply(BuilderField input)
        {
            BuilderEncodedValues.BuilderEncodedValue initialValue = input.getInitialValue();
            if(initialValue == null)
                return BuilderEncodedValues.defaultValueForType(input.getType());
            else
                return initialValue;
        }

        public volatile Object apply(Object obj)
        {
            return apply((BuilderField)obj);
        }

    }
;
    private static final Predicate HAS_PARAMETER_ANNOTATIONS = new Predicate() {

        public boolean apply(BuilderMethodParameter input)
        {
            return input.getAnnotations().size() > 0;
        }

        public volatile boolean apply(Object obj)
        {
            return apply((BuilderMethodParameter)obj);
        }

    }
;
    private static final Function PARAMETER_ANNOTATIONS = new Function() {

        public BuilderAnnotationSet apply(BuilderMethodParameter input)
        {
            return input.getAnnotations();
        }

        public volatile Object apply(Object obj)
        {
            return apply((BuilderMethodParameter)obj);
        }

    }
;


}
