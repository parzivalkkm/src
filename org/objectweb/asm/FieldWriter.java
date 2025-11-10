// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            FieldVisitor, Attribute, SymbolTable, Symbol, 
//            AnnotationWriter, ByteVector, AnnotationVisitor, TypePath

final class FieldWriter extends FieldVisitor
{

    FieldWriter(SymbolTable symbolTable, int access, String name, String descriptor, String signature, Object constantValue)
    {
        super(0x90000);
        this.symbolTable = symbolTable;
        accessFlags = access;
        nameIndex = symbolTable.addConstantUtf8(name);
        descriptorIndex = symbolTable.addConstantUtf8(descriptor);
        if(signature != null)
            signatureIndex = symbolTable.addConstantUtf8(signature);
        if(constantValue != null)
            constantValueIndex = symbolTable.addConstant(constantValue).index;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeVisibleAnnotation);
        else
            return lastRuntimeInvisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeInvisibleAnnotation);
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeVisibleTypeAnnotation);
        else
            return lastRuntimeInvisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeInvisibleTypeAnnotation);
    }

    public void visitAttribute(Attribute attribute)
    {
        attribute.nextAttribute = firstAttribute;
        firstAttribute = attribute;
    }

    public void visitEnd()
    {
    }

    int computeFieldInfoSize()
    {
        int size = 8;
        if(constantValueIndex != 0)
        {
            symbolTable.addConstantUtf8("ConstantValue");
            size += 8;
        }
        size += Attribute.computeAttributesSize(symbolTable, accessFlags, signatureIndex);
        size += AnnotationWriter.computeAnnotationsSize(lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation);
        if(firstAttribute != null)
            size += firstAttribute.computeAttributesSize(symbolTable);
        return size;
    }

    void putFieldInfo(ByteVector output)
    {
        boolean useSyntheticAttribute = symbolTable.getMajorVersion() < 49;
        int mask = useSyntheticAttribute ? 4096 : 0;
        output.putShort(accessFlags & ~mask).putShort(nameIndex).putShort(descriptorIndex);
        int attributesCount = 0;
        if(constantValueIndex != 0)
            attributesCount++;
        if((accessFlags & 0x1000) != 0 && useSyntheticAttribute)
            attributesCount++;
        if(signatureIndex != 0)
            attributesCount++;
        if((accessFlags & 0x20000) != 0)
            attributesCount++;
        if(lastRuntimeVisibleAnnotation != null)
            attributesCount++;
        if(lastRuntimeInvisibleAnnotation != null)
            attributesCount++;
        if(lastRuntimeVisibleTypeAnnotation != null)
            attributesCount++;
        if(lastRuntimeInvisibleTypeAnnotation != null)
            attributesCount++;
        if(firstAttribute != null)
            attributesCount += firstAttribute.getAttributeCount();
        output.putShort(attributesCount);
        if(constantValueIndex != 0)
            output.putShort(symbolTable.addConstantUtf8("ConstantValue")).putInt(2).putShort(constantValueIndex);
        Attribute.putAttributes(symbolTable, accessFlags, signatureIndex, output);
        AnnotationWriter.putAnnotations(symbolTable, lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation, output);
        if(firstAttribute != null)
            firstAttribute.putAttributes(symbolTable, output);
    }

    final void collectAttributePrototypes(Attribute.Set attributePrototypes)
    {
        attributePrototypes.addAttributes(firstAttribute);
    }

    private final SymbolTable symbolTable;
    private final int accessFlags;
    private final int nameIndex;
    private final int descriptorIndex;
    private int signatureIndex;
    private int constantValueIndex;
    private AnnotationWriter lastRuntimeVisibleAnnotation;
    private AnnotationWriter lastRuntimeInvisibleAnnotation;
    private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
    private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
    private Attribute firstAttribute;
}
