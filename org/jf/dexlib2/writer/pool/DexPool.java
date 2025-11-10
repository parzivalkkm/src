// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexPool.java

package org.jf.dexlib2.writer.pool;

import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.value.*;
import org.jf.dexlib2.writer.*;
import org.jf.dexlib2.writer.io.DexDataStore;
import org.jf.dexlib2.writer.io.FileDataStore;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BasePool, ClassPool, TypePool, StringPool, 
//            FieldPool, MethodPool, MethodHandlePool, ProtoPool, 
//            Markable, TypeListPool, CallSitePool, AnnotationPool, 
//            AnnotationSetPool, EncodedArrayPool

public class DexPool extends DexWriter
{
    protected class DexPoolSectionProvider extends org.jf.dexlib2.writer.DexWriter.SectionProvider
    {

        public StringPool getStringSection()
        {
            return new StringPool(DexPool.this);
        }

        public TypePool getTypeSection()
        {
            return new TypePool(DexPool.this);
        }

        public ProtoPool getProtoSection()
        {
            return new ProtoPool(DexPool.this);
        }

        public FieldPool getFieldSection()
        {
            return new FieldPool(DexPool.this);
        }

        public MethodPool getMethodSection()
        {
            return new MethodPool(DexPool.this);
        }

        public ClassPool getClassSection()
        {
            return new ClassPool(DexPool.this);
        }

        public CallSitePool getCallSiteSection()
        {
            return new CallSitePool(DexPool.this);
        }

        public MethodHandlePool getMethodHandleSection()
        {
            return new MethodHandlePool(DexPool.this);
        }

        public TypeListPool getTypeListSection()
        {
            return new TypeListPool(DexPool.this);
        }

        public AnnotationPool getAnnotationSection()
        {
            return new AnnotationPool(DexPool.this);
        }

        public AnnotationSetPool getAnnotationSetSection()
        {
            return new AnnotationSetPool(DexPool.this);
        }

        public EncodedArrayPool getEncodedArraySection()
        {
            return new EncodedArrayPool(DexPool.this);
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

        final DexPool this$0;

        protected DexPoolSectionProvider()
        {
            this.this$0 = DexPool.this;
            super(DexPool.this);
        }
    }


    public DexPool(Opcodes opcodes)
    {
        super(opcodes);
        sections = (new BasePool[] {
            (BasePool)stringSection, (BasePool)typeSection, (BasePool)protoSection, (BasePool)fieldSection, (BasePool)methodSection, (BasePool)classSection, (BasePool)callSiteSection, (BasePool)methodHandleSection, (BasePool)typeListSection, (BasePool)annotationSection, 
            (BasePool)annotationSetSection, (BasePool)encodedArraySection
        });
    }

    protected org.jf.dexlib2.writer.DexWriter.SectionProvider getSectionProvider()
    {
        return new DexPoolSectionProvider();
    }

    public static void writeTo(DexDataStore dataStore, DexFile input)
        throws IOException
    {
        DexPool dexPool = new DexPool(input.getOpcodes());
        ClassDef classDef;
        for(Iterator iterator = input.getClasses().iterator(); iterator.hasNext(); dexPool.internClass(classDef))
            classDef = (ClassDef)iterator.next();

        dexPool.writeTo(dataStore);
    }

    public static void writeTo(String path, DexFile input)
        throws IOException
    {
        DexPool dexPool = new DexPool(input.getOpcodes());
        ClassDef classDef;
        for(Iterator iterator = input.getClasses().iterator(); iterator.hasNext(); dexPool.internClass(classDef))
            classDef = (ClassDef)iterator.next();

        dexPool.writeTo(((DexDataStore) (new FileDataStore(new File(path)))));
    }

    public void internClass(ClassDef classDef)
    {
        ((ClassPool)classSection).intern(classDef);
    }

    public void mark()
    {
        BasePool abasepool[] = sections;
        int i = abasepool.length;
        for(int j = 0; j < i; j++)
        {
            Markable section = abasepool[j];
            section.mark();
        }

    }

    public void reset()
    {
        BasePool abasepool[] = sections;
        int i = abasepool.length;
        for(int j = 0; j < i; j++)
        {
            Markable section = abasepool[j];
            section.reset();
        }

    }

    protected void writeEncodedValue(org.jf.dexlib2.writer.DexWriter.InternalEncodedValueWriter writer, EncodedValue encodedValue)
        throws IOException
    {
        switch(encodedValue.getValueType())
        {
        case 29: // '\035'
            AnnotationEncodedValue annotationEncodedValue = (AnnotationEncodedValue)encodedValue;
            writer.writeAnnotation(annotationEncodedValue.getType(), annotationEncodedValue.getElements());
            break;

        case 28: // '\034'
            ArrayEncodedValue arrayEncodedValue = (ArrayEncodedValue)encodedValue;
            writer.writeArray(arrayEncodedValue.getValue());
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
            writer.writeEnum(((EnumEncodedValue)encodedValue).getValue());
            break;

        case 25: // '\031'
            writer.writeField(((FieldEncodedValue)encodedValue).getValue());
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
            writer.writeMethod(((MethodEncodedValue)encodedValue).getValue());
            break;

        case 30: // '\036'
            writer.writeNull();
            break;

        case 2: // '\002'
            writer.writeShort(((ShortEncodedValue)encodedValue).getValue());
            break;

        case 23: // '\027'
            writer.writeString(((StringEncodedValue)encodedValue).getValue());
            break;

        case 24: // '\030'
            writer.writeType(((TypeEncodedValue)encodedValue).getValue());
            break;

        case 21: // '\025'
            writer.writeMethodType(((MethodTypeEncodedValue)encodedValue).getValue());
            break;

        case 22: // '\026'
            writer.writeMethodHandle(((MethodHandleEncodedValue)encodedValue).getValue());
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

    void internEncodedValue(EncodedValue encodedValue)
    {
        switch(encodedValue.getValueType())
        {
        default:
            break;

        case 29: // '\035'
            AnnotationEncodedValue annotationEncodedValue = (AnnotationEncodedValue)encodedValue;
            ((TypePool)typeSection).intern(annotationEncodedValue.getType());
            AnnotationElement element;
            for(Iterator iterator = annotationEncodedValue.getElements().iterator(); iterator.hasNext(); internEncodedValue(element.getValue()))
            {
                element = (AnnotationElement)iterator.next();
                ((StringPool)stringSection).intern(element.getName());
            }

            break;

        case 28: // '\034'
            EncodedValue element;
            for(Iterator iterator1 = ((ArrayEncodedValue)encodedValue).getValue().iterator(); iterator1.hasNext(); internEncodedValue(element))
                element = (EncodedValue)iterator1.next();

            break;

        case 23: // '\027'
            ((StringPool)stringSection).intern(((StringEncodedValue)encodedValue).getValue());
            break;

        case 24: // '\030'
            ((TypePool)typeSection).intern(((TypeEncodedValue)encodedValue).getValue());
            break;

        case 27: // '\033'
            ((FieldPool)fieldSection).intern(((EnumEncodedValue)encodedValue).getValue());
            break;

        case 25: // '\031'
            ((FieldPool)fieldSection).intern(((FieldEncodedValue)encodedValue).getValue());
            break;

        case 26: // '\032'
            ((MethodPool)methodSection).intern(((MethodEncodedValue)encodedValue).getValue());
            break;

        case 22: // '\026'
            ((MethodHandlePool)methodHandleSection).intern(((MethodHandleEncodedValue)encodedValue).getValue());
            break;

        case 21: // '\025'
            ((ProtoPool)protoSection).intern(((MethodTypeEncodedValue)encodedValue).getValue());
            break;
        }
    }

    protected volatile void writeEncodedValue(org.jf.dexlib2.writer.DexWriter.InternalEncodedValueWriter internalencodedvaluewriter, Object obj)
        throws IOException
    {
        writeEncodedValue(internalencodedvaluewriter, (EncodedValue)obj);
    }

    private final BasePool sections[];
}
