// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            AnnotationVisitor, ByteVector, SymbolTable, TypeReference, 
//            TypePath, Symbol, Type

final class AnnotationWriter extends AnnotationVisitor
{

    AnnotationWriter(SymbolTable symbolTable, boolean useNamedValues, ByteVector annotation, AnnotationWriter previousAnnotation)
    {
        super(0x90000);
        this.symbolTable = symbolTable;
        this.useNamedValues = useNamedValues;
        this.annotation = annotation;
        numElementValuePairsOffset = annotation.length != 0 ? annotation.length - 2 : -1;
        this.previousAnnotation = previousAnnotation;
        if(previousAnnotation != null)
            previousAnnotation.nextAnnotation = this;
    }

    static AnnotationWriter create(SymbolTable symbolTable, String descriptor, AnnotationWriter previousAnnotation)
    {
        ByteVector annotation = new ByteVector();
        annotation.putShort(symbolTable.addConstantUtf8(descriptor)).putShort(0);
        return new AnnotationWriter(symbolTable, true, annotation, previousAnnotation);
    }

    static AnnotationWriter create(SymbolTable symbolTable, int typeRef, TypePath typePath, String descriptor, AnnotationWriter previousAnnotation)
    {
        ByteVector typeAnnotation = new ByteVector();
        TypeReference.putTarget(typeRef, typeAnnotation);
        TypePath.put(typePath, typeAnnotation);
        typeAnnotation.putShort(symbolTable.addConstantUtf8(descriptor)).putShort(0);
        return new AnnotationWriter(symbolTable, true, typeAnnotation, previousAnnotation);
    }

    public void visit(String name, Object value)
    {
        numElementValuePairs++;
        if(useNamedValues)
            annotation.putShort(symbolTable.addConstantUtf8(name));
        if(value instanceof String)
            annotation.put12(115, symbolTable.addConstantUtf8((String)value));
        else
        if(value instanceof Byte)
            annotation.put12(66, symbolTable.addConstantInteger(((Byte)value).byteValue()).index);
        else
        if(value instanceof Boolean)
        {
            int booleanValue = ((Boolean)value).booleanValue() ? 1 : 0;
            annotation.put12(90, symbolTable.addConstantInteger(booleanValue).index);
        } else
        if(value instanceof Character)
            annotation.put12(67, symbolTable.addConstantInteger(((Character)value).charValue()).index);
        else
        if(value instanceof Short)
            annotation.put12(83, symbolTable.addConstantInteger(((Short)value).shortValue()).index);
        else
        if(value instanceof Type)
            annotation.put12(99, symbolTable.addConstantUtf8(((Type)value).getDescriptor()));
        else
        if(value instanceof byte[])
        {
            byte byteArray[] = (byte[])value;
            annotation.put12(91, byteArray.length);
            byte abyte0[] = byteArray;
            int i = abyte0.length;
            for(int i2 = 0; i2 < i; i2++)
            {
                byte byteValue = abyte0[i2];
                annotation.put12(66, symbolTable.addConstantInteger(byteValue).index);
            }

        } else
        if(value instanceof boolean[])
        {
            boolean booleanArray[] = (boolean[])value;
            annotation.put12(91, booleanArray.length);
            boolean aflag[] = booleanArray;
            int j = aflag.length;
            for(int j2 = 0; j2 < j; j2++)
            {
                boolean booleanValue = aflag[j2];
                annotation.put12(90, symbolTable.addConstantInteger(booleanValue ? 1 : 0).index);
            }

        } else
        if(value instanceof short[])
        {
            short shortArray[] = (short[])value;
            annotation.put12(91, shortArray.length);
            short aword0[] = shortArray;
            int k = aword0.length;
            for(int k2 = 0; k2 < k; k2++)
            {
                short shortValue = aword0[k2];
                annotation.put12(83, symbolTable.addConstantInteger(shortValue).index);
            }

        } else
        if(value instanceof char[])
        {
            char charArray[] = (char[])value;
            annotation.put12(91, charArray.length);
            char ac[] = charArray;
            int l = ac.length;
            for(int l2 = 0; l2 < l; l2++)
            {
                char charValue = ac[l2];
                annotation.put12(67, symbolTable.addConstantInteger(charValue).index);
            }

        } else
        if(value instanceof int[])
        {
            int intArray[] = (int[])value;
            annotation.put12(91, intArray.length);
            int ai[] = intArray;
            int i1 = ai.length;
            for(int i3 = 0; i3 < i1; i3++)
            {
                int intValue = ai[i3];
                annotation.put12(73, symbolTable.addConstantInteger(intValue).index);
            }

        } else
        if(value instanceof long[])
        {
            long longArray[] = (long[])value;
            annotation.put12(91, longArray.length);
            long al[] = longArray;
            int j1 = al.length;
            for(int j3 = 0; j3 < j1; j3++)
            {
                long longValue = al[j3];
                annotation.put12(74, symbolTable.addConstantLong(longValue).index);
            }

        } else
        if(value instanceof float[])
        {
            float floatArray[] = (float[])value;
            annotation.put12(91, floatArray.length);
            float af[] = floatArray;
            int k1 = af.length;
            for(int k3 = 0; k3 < k1; k3++)
            {
                float floatValue = af[k3];
                annotation.put12(70, symbolTable.addConstantFloat(floatValue).index);
            }

        } else
        if(value instanceof double[])
        {
            double doubleArray[] = (double[])value;
            annotation.put12(91, doubleArray.length);
            double ad[] = doubleArray;
            int l1 = ad.length;
            for(int l3 = 0; l3 < l1; l3++)
            {
                double doubleValue = ad[l3];
                annotation.put12(68, symbolTable.addConstantDouble(doubleValue).index);
            }

        } else
        {
            Symbol symbol = symbolTable.addConstant(value);
            annotation.put12(".s.IFJDCS".charAt(symbol.tag), symbol.index);
        }
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        numElementValuePairs++;
        if(useNamedValues)
            annotation.putShort(symbolTable.addConstantUtf8(name));
        annotation.put12(101, symbolTable.addConstantUtf8(descriptor)).putShort(symbolTable.addConstantUtf8(value));
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        numElementValuePairs++;
        if(useNamedValues)
            annotation.putShort(symbolTable.addConstantUtf8(name));
        annotation.put12(64, symbolTable.addConstantUtf8(descriptor)).putShort(0);
        return new AnnotationWriter(symbolTable, true, annotation, null);
    }

    public AnnotationVisitor visitArray(String name)
    {
        numElementValuePairs++;
        if(useNamedValues)
            annotation.putShort(symbolTable.addConstantUtf8(name));
        annotation.put12(91, 0);
        return new AnnotationWriter(symbolTable, false, annotation, null);
    }

    public void visitEnd()
    {
        if(numElementValuePairsOffset != -1)
        {
            byte data[] = annotation.data;
            data[numElementValuePairsOffset] = (byte)(numElementValuePairs >>> 8);
            data[numElementValuePairsOffset + 1] = (byte)numElementValuePairs;
        }
    }

    int computeAnnotationsSize(String attributeName)
    {
        if(attributeName != null)
            symbolTable.addConstantUtf8(attributeName);
        int attributeSize = 8;
        for(AnnotationWriter annotationWriter = this; annotationWriter != null; annotationWriter = annotationWriter.previousAnnotation)
            attributeSize += annotationWriter.annotation.length;

        return attributeSize;
    }

    static int computeAnnotationsSize(AnnotationWriter lastRuntimeVisibleAnnotation, AnnotationWriter lastRuntimeInvisibleAnnotation, AnnotationWriter lastRuntimeVisibleTypeAnnotation, AnnotationWriter lastRuntimeInvisibleTypeAnnotation)
    {
        int size = 0;
        if(lastRuntimeVisibleAnnotation != null)
            size += lastRuntimeVisibleAnnotation.computeAnnotationsSize("RuntimeVisibleAnnotations");
        if(lastRuntimeInvisibleAnnotation != null)
            size += lastRuntimeInvisibleAnnotation.computeAnnotationsSize("RuntimeInvisibleAnnotations");
        if(lastRuntimeVisibleTypeAnnotation != null)
            size += lastRuntimeVisibleTypeAnnotation.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
        if(lastRuntimeInvisibleTypeAnnotation != null)
            size += lastRuntimeInvisibleTypeAnnotation.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
        return size;
    }

    void putAnnotations(int attributeNameIndex, ByteVector output)
    {
        int attributeLength = 2;
        int numAnnotations = 0;
        AnnotationWriter annotationWriter = this;
        AnnotationWriter firstAnnotation = null;
        for(; annotationWriter != null; annotationWriter = annotationWriter.previousAnnotation)
        {
            annotationWriter.visitEnd();
            attributeLength += annotationWriter.annotation.length;
            numAnnotations++;
            firstAnnotation = annotationWriter;
        }

        output.putShort(attributeNameIndex);
        output.putInt(attributeLength);
        output.putShort(numAnnotations);
        for(annotationWriter = firstAnnotation; annotationWriter != null; annotationWriter = annotationWriter.nextAnnotation)
            output.putByteArray(annotationWriter.annotation.data, 0, annotationWriter.annotation.length);

    }

    static void putAnnotations(SymbolTable symbolTable, AnnotationWriter lastRuntimeVisibleAnnotation, AnnotationWriter lastRuntimeInvisibleAnnotation, AnnotationWriter lastRuntimeVisibleTypeAnnotation, AnnotationWriter lastRuntimeInvisibleTypeAnnotation, ByteVector output)
    {
        if(lastRuntimeVisibleAnnotation != null)
            lastRuntimeVisibleAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleAnnotations"), output);
        if(lastRuntimeInvisibleAnnotation != null)
            lastRuntimeInvisibleAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleAnnotations"), output);
        if(lastRuntimeVisibleTypeAnnotation != null)
            lastRuntimeVisibleTypeAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleTypeAnnotations"), output);
        if(lastRuntimeInvisibleTypeAnnotation != null)
            lastRuntimeInvisibleTypeAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleTypeAnnotations"), output);
    }

    static int computeParameterAnnotationsSize(String attributeName, AnnotationWriter annotationWriters[], int annotableParameterCount)
    {
        int attributeSize = 7 + 2 * annotableParameterCount;
        for(int i = 0; i < annotableParameterCount; i++)
        {
            AnnotationWriter annotationWriter = annotationWriters[i];
            attributeSize += annotationWriter != null ? annotationWriter.computeAnnotationsSize(attributeName) - 8 : 0;
        }

        return attributeSize;
    }

    static void putParameterAnnotations(int attributeNameIndex, AnnotationWriter annotationWriters[], int annotableParameterCount, ByteVector output)
    {
        int attributeLength = 1 + 2 * annotableParameterCount;
        for(int i = 0; i < annotableParameterCount; i++)
        {
            AnnotationWriter annotationWriter = annotationWriters[i];
            attributeLength += annotationWriter != null ? annotationWriter.computeAnnotationsSize(null) - 8 : 0;
        }

        output.putShort(attributeNameIndex);
        output.putInt(attributeLength);
        output.putByte(annotableParameterCount);
        for(int i = 0; i < annotableParameterCount; i++)
        {
            AnnotationWriter annotationWriter = annotationWriters[i];
            AnnotationWriter firstAnnotation = null;
            int numAnnotations = 0;
            for(; annotationWriter != null; annotationWriter = annotationWriter.previousAnnotation)
            {
                annotationWriter.visitEnd();
                numAnnotations++;
                firstAnnotation = annotationWriter;
            }

            output.putShort(numAnnotations);
            for(annotationWriter = firstAnnotation; annotationWriter != null; annotationWriter = annotationWriter.nextAnnotation)
                output.putByteArray(annotationWriter.annotation.data, 0, annotationWriter.annotation.length);

        }

    }

    private final SymbolTable symbolTable;
    private final boolean useNamedValues;
    private final ByteVector annotation;
    private final int numElementValuePairsOffset;
    private int numElementValuePairs;
    private final AnnotationWriter previousAnnotation;
    private AnnotationWriter nextAnnotation;
}
