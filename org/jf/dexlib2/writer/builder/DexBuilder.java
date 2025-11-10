// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBuilder.java

package org.jf.dexlib2.writer.builder;

import com.google.common.base.Function;
import com.google.common.collect.*;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.*;
import org.jf.dexlib2.util.FieldUtil;
import org.jf.dexlib2.writer.*;
import org.jf.dexlib2.writer.util.StaticInitializerUtil;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderField, BuilderFieldPool, BuilderAnnotationSetPool, BuilderMethod, 
//            BuilderMethodPool, BuilderEncodedArrayPool, BuilderClassPool, BuilderClassDef, 
//            BuilderTypePool, BuilderTypeListPool, BuilderStringPool, BuilderCallSitePool, 
//            BuilderMethodHandlePool, BuilderProtoPool, BuilderMethodParameter, BuilderAnnotationElement, 
//            BuilderEncodedValues, BuilderCallSiteReference, BuilderMethodHandleReference, BuilderStringReference, 
//            BuilderTypeReference, BuilderFieldReference, BuilderMethodReference, BuilderMethodProtoReference, 
//            BuilderReference, BuilderAnnotationPool

public class DexBuilder extends DexWriter
{
    protected class DexBuilderSectionProvider extends org.jf.dexlib2.writer.DexWriter.SectionProvider
    {

        public BuilderStringPool getStringSection()
        {
            return new BuilderStringPool();
        }

        public BuilderTypePool getTypeSection()
        {
            return new BuilderTypePool(DexBuilder.this);
        }

        public BuilderProtoPool getProtoSection()
        {
            return new BuilderProtoPool(DexBuilder.this);
        }

        public BuilderFieldPool getFieldSection()
        {
            return new BuilderFieldPool(DexBuilder.this);
        }

        public BuilderMethodPool getMethodSection()
        {
            return new BuilderMethodPool(DexBuilder.this);
        }

        public BuilderClassPool getClassSection()
        {
            return new BuilderClassPool(DexBuilder.this);
        }

        public BuilderCallSitePool getCallSiteSection()
        {
            return new BuilderCallSitePool(DexBuilder.this);
        }

        public BuilderMethodHandlePool getMethodHandleSection()
        {
            return new BuilderMethodHandlePool(DexBuilder.this);
        }

        public BuilderTypeListPool getTypeListSection()
        {
            return new BuilderTypeListPool(DexBuilder.this);
        }

        public BuilderAnnotationPool getAnnotationSection()
        {
            return new BuilderAnnotationPool(DexBuilder.this);
        }

        public BuilderAnnotationSetPool getAnnotationSetSection()
        {
            return new BuilderAnnotationSetPool(DexBuilder.this);
        }

        public BuilderEncodedArrayPool getEncodedArraySection()
        {
            return new BuilderEncodedArrayPool(DexBuilder.this);
        }

        public volatile EncodedArraySection getEncodedArraySection()
        {
            return getEncodedArraySection();
        }

        public volatile AnnotationSetSection getAnnotationSetSection()
        {
            return getAnnotationSetSection();
        }

        public volatile AnnotationSection getAnnotationSection()
        {
            return getAnnotationSection();
        }

        public volatile TypeListSection getTypeListSection()
        {
            return getTypeListSection();
        }

        public volatile MethodHandleSection getMethodHandleSection()
        {
            return getMethodHandleSection();
        }

        public volatile CallSiteSection getCallSiteSection()
        {
            return getCallSiteSection();
        }

        public volatile ClassSection getClassSection()
        {
            return getClassSection();
        }

        public volatile MethodSection getMethodSection()
        {
            return getMethodSection();
        }

        public volatile FieldSection getFieldSection()
        {
            return getFieldSection();
        }

        public volatile ProtoSection getProtoSection()
        {
            return getProtoSection();
        }

        public volatile TypeSection getTypeSection()
        {
            return getTypeSection();
        }

        public volatile StringSection getStringSection()
        {
            return getStringSection();
        }

        final DexBuilder this$0;

        protected DexBuilderSectionProvider()
        {
            this.this$0 = DexBuilder.this;
            super(DexBuilder.this);
        }
    }


    public DexBuilder(Opcodes opcodes)
    {
        super(opcodes);
    }

    protected org.jf.dexlib2.writer.DexWriter.SectionProvider getSectionProvider()
    {
        return new DexBuilderSectionProvider();
    }

    public BuilderField internField(String definingClass, String name, String type, int accessFlags, EncodedValue initialValue, Set annotations, Set hiddenApiRestrictions)
    {
        return new BuilderField(((BuilderFieldPool)fieldSection).internField(definingClass, name, type), accessFlags, internNullableEncodedValue(initialValue), ((BuilderAnnotationSetPool)annotationSetSection).internAnnotationSet(annotations), hiddenApiRestrictions);
    }

    public BuilderMethod internMethod(String definingClass, String name, List parameters, String returnType, int accessFlags, Set annotations, Set hiddenApiRestrictions, 
            MethodImplementation methodImplementation)
    {
        if(parameters == null)
            parameters = ImmutableList.of();
        return new BuilderMethod(((BuilderMethodPool)methodSection).internMethod(definingClass, name, parameters, returnType), internMethodParameters(parameters), accessFlags, ((BuilderAnnotationSetPool)annotationSetSection).internAnnotationSet(annotations), hiddenApiRestrictions, methodImplementation);
    }

    public BuilderClassDef internClassDef(String type, int accessFlags, String superclass, List interfaces, String sourceFile, Set annotations, Iterable fields, 
            Iterable methods)
    {
        if(interfaces == null)
        {
            interfaces = ImmutableList.of();
        } else
        {
            Set interfaces_copy = Sets.newHashSet(interfaces);
            for(Iterator interfaceIterator = interfaces.iterator(); interfaceIterator.hasNext();)
            {
                String iface = (String)interfaceIterator.next();
                if(!interfaces_copy.contains(iface))
                    interfaceIterator.remove();
                else
                    interfaces_copy.remove(iface);
            }

        }
        ImmutableSortedSet staticFields = null;
        ImmutableSortedSet instanceFields = null;
        BuilderEncodedValues.BuilderArrayEncodedValue internedStaticInitializers = null;
        if(fields != null)
        {
            staticFields = ImmutableSortedSet.copyOf(Iterables.filter(fields, FieldUtil.FIELD_IS_STATIC));
            instanceFields = ImmutableSortedSet.copyOf(Iterables.filter(fields, FieldUtil.FIELD_IS_INSTANCE));
            ArrayEncodedValue staticInitializers = StaticInitializerUtil.getStaticInitializers(staticFields);
            if(staticInitializers != null)
                internedStaticInitializers = ((BuilderEncodedArrayPool)encodedArraySection).internArrayEncodedValue(staticInitializers);
        }
        return ((BuilderClassPool)classSection).internClass(new BuilderClassDef(((BuilderTypePool)typeSection).internType(type), accessFlags, ((BuilderTypePool)typeSection).internNullableType(superclass), ((BuilderTypeListPool)typeListSection).internTypeList(interfaces), ((BuilderStringPool)stringSection).internNullableString(sourceFile), ((BuilderAnnotationSetPool)annotationSetSection).internAnnotationSet(annotations), staticFields, instanceFields, methods, internedStaticInitializers));
    }

    public BuilderCallSiteReference internCallSite(CallSiteReference callSiteReference)
    {
        return ((BuilderCallSitePool)callSiteSection).internCallSite(callSiteReference);
    }

    public BuilderMethodHandleReference internMethodHandle(MethodHandleReference methodHandleReference)
    {
        return ((BuilderMethodHandlePool)methodHandleSection).internMethodHandle(methodHandleReference);
    }

    public BuilderStringReference internStringReference(String string)
    {
        return ((BuilderStringPool)stringSection).internString(string);
    }

    public BuilderStringReference internNullableStringReference(String string)
    {
        if(string != null)
            return internStringReference(string);
        else
            return null;
    }

    public BuilderTypeReference internTypeReference(String type)
    {
        return ((BuilderTypePool)typeSection).internType(type);
    }

    public BuilderTypeReference internNullableTypeReference(String type)
    {
        if(type != null)
            return internTypeReference(type);
        else
            return null;
    }

    public BuilderFieldReference internFieldReference(FieldReference field)
    {
        return ((BuilderFieldPool)fieldSection).internField(field);
    }

    public BuilderMethodReference internMethodReference(MethodReference method)
    {
        return ((BuilderMethodPool)methodSection).internMethod(method);
    }

    public BuilderMethodProtoReference internMethodProtoReference(MethodProtoReference methodProto)
    {
        return ((BuilderProtoPool)protoSection).internMethodProto(methodProto);
    }

    public BuilderReference internReference(Reference reference)
    {
        if(reference instanceof StringReference)
            return internStringReference(((StringReference)reference).getString());
        if(reference instanceof TypeReference)
            return internTypeReference(((TypeReference)reference).getType());
        if(reference instanceof MethodReference)
            return internMethodReference((MethodReference)reference);
        if(reference instanceof FieldReference)
            return internFieldReference((FieldReference)reference);
        if(reference instanceof MethodProtoReference)
            return internMethodProtoReference((MethodProtoReference)reference);
        if(reference instanceof CallSiteReference)
            return internCallSite((CallSiteReference)reference);
        if(reference instanceof MethodHandleReference)
            return internMethodHandle((MethodHandleReference)reference);
        else
            throw new IllegalArgumentException("Could not determine type of reference");
    }

    private List internMethodParameters(List methodParameters)
    {
        if(methodParameters == null)
            return ImmutableList.of();
        else
            return ImmutableList.copyOf(Iterators.transform(methodParameters.iterator(), new Function() {

                public BuilderMethodParameter apply(MethodParameter input)
                {
                    return internMethodParameter(input);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((MethodParameter)obj);
                }

                final DexBuilder this$0;

            
            {
                this.this$0 = DexBuilder.this;
                super();
            }
            }
));
    }

    private BuilderMethodParameter internMethodParameter(MethodParameter methodParameter)
    {
        return new BuilderMethodParameter(((BuilderTypePool)typeSection).internType(methodParameter.getType()), ((BuilderStringPool)stringSection).internNullableString(methodParameter.getName()), ((BuilderAnnotationSetPool)annotationSetSection).internAnnotationSet(methodParameter.getAnnotations()));
    }

    protected void writeEncodedValue(org.jf.dexlib2.writer.DexWriter.InternalEncodedValueWriter writer, BuilderEncodedValues.BuilderEncodedValue encodedValue)
        throws IOException
    {
        switch(encodedValue.getValueType())
        {
        case 29: // '\035'
            BuilderEncodedValues.BuilderAnnotationEncodedValue annotationEncodedValue = (BuilderEncodedValues.BuilderAnnotationEncodedValue)encodedValue;
            writer.writeAnnotation(annotationEncodedValue.typeReference, annotationEncodedValue.elements);
            break;

        case 28: // '\034'
            BuilderEncodedValues.BuilderArrayEncodedValue arrayEncodedValue = (BuilderEncodedValues.BuilderArrayEncodedValue)encodedValue;
            writer.writeArray(arrayEncodedValue.elements);
            break;

        case 31: // '\037'
            writer.writeBoolean(((BooleanEncodedValue)encodedValue).getValue());
            break;

        case 0: // '\0'
            writer.writeByte(((ByteEncodedValue)encodedValue).getValue());
            break;

        case 3: // '\003'
            writer.writeChar(((CharEncodedValue)encodedValue).getValue());
            break;

        case 17: // '\021'
            writer.writeDouble(((DoubleEncodedValue)encodedValue).getValue());
            break;

        case 27: // '\033'
            writer.writeEnum(((BuilderEncodedValues.BuilderEnumEncodedValue)encodedValue).getValue());
            break;

        case 25: // '\031'
            writer.writeField(((BuilderEncodedValues.BuilderFieldEncodedValue)encodedValue).fieldReference);
            break;

        case 16: // '\020'
            writer.writeFloat(((FloatEncodedValue)encodedValue).getValue());
            break;

        case 4: // '\004'
            writer.writeInt(((IntEncodedValue)encodedValue).getValue());
            break;

        case 6: // '\006'
            writer.writeLong(((LongEncodedValue)encodedValue).getValue());
            break;

        case 26: // '\032'
            writer.writeMethod(((BuilderEncodedValues.BuilderMethodEncodedValue)encodedValue).methodReference);
            break;

        case 30: // '\036'
            writer.writeNull();
            break;

        case 2: // '\002'
            writer.writeShort(((ShortEncodedValue)encodedValue).getValue());
            break;

        case 23: // '\027'
            writer.writeString(((BuilderEncodedValues.BuilderStringEncodedValue)encodedValue).stringReference);
            break;

        case 24: // '\030'
            writer.writeType(((BuilderEncodedValues.BuilderTypeEncodedValue)encodedValue).typeReference);
            break;

        case 21: // '\025'
            writer.writeMethodType(((BuilderEncodedValues.BuilderMethodTypeEncodedValue)encodedValue).methodProtoReference);
            break;

        case 22: // '\026'
            writer.writeMethodHandle(((BuilderEncodedValues.BuilderMethodHandleEncodedValue)encodedValue).methodHandleReference);
            break;

        case 1: // '\001'
        case 5: // '\005'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        default:
            throw new ExceptionWithContext("Unrecognized value type: %d", new Object[] {
                Integer.valueOf(encodedValue.getValueType())
            });
        }
    }

    Set internAnnotationElements(Set elements)
    {
        return ImmutableSet.copyOf(Iterators.transform(elements.iterator(), new Function() {

            public BuilderAnnotationElement apply(AnnotationElement input)
            {
                return internAnnotationElement(input);
            }

            public volatile Object apply(Object obj)
            {
                return apply((AnnotationElement)obj);
            }

            final DexBuilder this$0;

            
            {
                this.this$0 = DexBuilder.this;
                super();
            }
        }
));
    }

    private BuilderAnnotationElement internAnnotationElement(AnnotationElement annotationElement)
    {
        return new BuilderAnnotationElement(((BuilderStringPool)stringSection).internString(annotationElement.getName()), internEncodedValue(annotationElement.getValue()));
    }

    BuilderEncodedValues.BuilderEncodedValue internNullableEncodedValue(EncodedValue encodedValue)
    {
        if(encodedValue == null)
            return null;
        else
            return internEncodedValue(encodedValue);
    }

    BuilderEncodedValues.BuilderEncodedValue internEncodedValue(EncodedValue encodedValue)
    {
        switch(encodedValue.getValueType())
        {
        case 29: // '\035'
            return internAnnotationEncodedValue((AnnotationEncodedValue)encodedValue);

        case 28: // '\034'
            return internArrayEncodedValue((ArrayEncodedValue)encodedValue);

        case 31: // '\037'
            boolean value = ((BooleanEncodedValue)encodedValue).getValue();
            return value ? BuilderEncodedValues.BuilderBooleanEncodedValue.TRUE_VALUE : BuilderEncodedValues.BuilderBooleanEncodedValue.FALSE_VALUE;

        case 0: // '\0'
            return new BuilderEncodedValues.BuilderByteEncodedValue(((ByteEncodedValue)encodedValue).getValue());

        case 3: // '\003'
            return new BuilderEncodedValues.BuilderCharEncodedValue(((CharEncodedValue)encodedValue).getValue());

        case 17: // '\021'
            return new BuilderEncodedValues.BuilderDoubleEncodedValue(((DoubleEncodedValue)encodedValue).getValue());

        case 27: // '\033'
            return internEnumEncodedValue((EnumEncodedValue)encodedValue);

        case 25: // '\031'
            return internFieldEncodedValue((FieldEncodedValue)encodedValue);

        case 16: // '\020'
            return new BuilderEncodedValues.BuilderFloatEncodedValue(((FloatEncodedValue)encodedValue).getValue());

        case 4: // '\004'
            return new BuilderEncodedValues.BuilderIntEncodedValue(((IntEncodedValue)encodedValue).getValue());

        case 6: // '\006'
            return new BuilderEncodedValues.BuilderLongEncodedValue(((LongEncodedValue)encodedValue).getValue());

        case 26: // '\032'
            return internMethodEncodedValue((MethodEncodedValue)encodedValue);

        case 30: // '\036'
            return BuilderEncodedValues.BuilderNullEncodedValue.INSTANCE;

        case 2: // '\002'
            return new BuilderEncodedValues.BuilderShortEncodedValue(((ShortEncodedValue)encodedValue).getValue());

        case 23: // '\027'
            return internStringEncodedValue((StringEncodedValue)encodedValue);

        case 24: // '\030'
            return internTypeEncodedValue((TypeEncodedValue)encodedValue);

        case 21: // '\025'
            return internMethodTypeEncodedValue((MethodTypeEncodedValue)encodedValue);

        case 22: // '\026'
            return internMethodHandleEncodedValue((MethodHandleEncodedValue)encodedValue);

        case 1: // '\001'
        case 5: // '\005'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        default:
            throw new ExceptionWithContext("Unexpected encoded value type: %d", new Object[] {
                Integer.valueOf(encodedValue.getValueType())
            });
        }
    }

    private BuilderEncodedValues.BuilderAnnotationEncodedValue internAnnotationEncodedValue(AnnotationEncodedValue value)
    {
        return new BuilderEncodedValues.BuilderAnnotationEncodedValue(((BuilderTypePool)typeSection).internType(value.getType()), internAnnotationElements(value.getElements()));
    }

    private BuilderEncodedValues.BuilderArrayEncodedValue internArrayEncodedValue(ArrayEncodedValue value)
    {
        return new BuilderEncodedValues.BuilderArrayEncodedValue(ImmutableList.copyOf(Iterators.transform(value.getValue().iterator(), new Function() {

            public BuilderEncodedValues.BuilderEncodedValue apply(EncodedValue input)
            {
                return internEncodedValue(input);
            }

            public volatile Object apply(Object obj)
            {
                return apply((EncodedValue)obj);
            }

            final DexBuilder this$0;

            
            {
                this.this$0 = DexBuilder.this;
                super();
            }
        }
)));
    }

    private BuilderEncodedValues.BuilderEnumEncodedValue internEnumEncodedValue(EnumEncodedValue value)
    {
        return new BuilderEncodedValues.BuilderEnumEncodedValue(((BuilderFieldPool)fieldSection).internField(value.getValue()));
    }

    private BuilderEncodedValues.BuilderFieldEncodedValue internFieldEncodedValue(FieldEncodedValue value)
    {
        return new BuilderEncodedValues.BuilderFieldEncodedValue(((BuilderFieldPool)fieldSection).internField(value.getValue()));
    }

    private BuilderEncodedValues.BuilderMethodEncodedValue internMethodEncodedValue(MethodEncodedValue value)
    {
        return new BuilderEncodedValues.BuilderMethodEncodedValue(((BuilderMethodPool)methodSection).internMethod(value.getValue()));
    }

    private BuilderEncodedValues.BuilderStringEncodedValue internStringEncodedValue(StringEncodedValue string)
    {
        return new BuilderEncodedValues.BuilderStringEncodedValue(((BuilderStringPool)stringSection).internString(string.getValue()));
    }

    private BuilderEncodedValues.BuilderTypeEncodedValue internTypeEncodedValue(TypeEncodedValue type)
    {
        return new BuilderEncodedValues.BuilderTypeEncodedValue(((BuilderTypePool)typeSection).internType(type.getValue()));
    }

    private BuilderEncodedValues.BuilderMethodTypeEncodedValue internMethodTypeEncodedValue(MethodTypeEncodedValue methodType)
    {
        return new BuilderEncodedValues.BuilderMethodTypeEncodedValue(((BuilderProtoPool)protoSection).internMethodProto(methodType.getValue()));
    }

    private BuilderEncodedValues.BuilderMethodHandleEncodedValue internMethodHandleEncodedValue(MethodHandleEncodedValue methodHandle)
    {
        return new BuilderEncodedValues.BuilderMethodHandleEncodedValue(((BuilderMethodHandlePool)methodHandleSection).internMethodHandle(methodHandle.getValue()));
    }

    protected volatile void writeEncodedValue(org.jf.dexlib2.writer.DexWriter.InternalEncodedValueWriter internalencodedvaluewriter, Object obj)
        throws IOException
    {
        writeEncodedValue(internalencodedvaluewriter, (BuilderEncodedValues.BuilderEncodedValue)obj);
    }


}
