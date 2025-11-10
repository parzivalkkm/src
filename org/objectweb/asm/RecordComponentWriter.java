// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecordComponentWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            RecordComponentVisitor, Attribute, SymbolTable, AnnotationWriter, 
//            ByteVector, AnnotationVisitor, TypePath

final class RecordComponentWriter extends RecordComponentVisitor
{

    RecordComponentWriter(SymbolTable symbolTable, String name, String descriptor, String signature)
    {
        super(0x90000);
        this.symbolTable = symbolTable;
        nameIndex = symbolTable.addConstantUtf8(name);
        descriptorIndex = symbolTable.addConstantUtf8(descriptor);
        if(signature != null)
            signatureIndex = symbolTable.addConstantUtf8(signature);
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

    int computeRecordComponentInfoSize()
    {
        int size = 6;
        size += Attribute.computeAttributesSize(symbolTable, 0, signatureIndex);
        size += AnnotationWriter.computeAnnotationsSize(lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation);
        if(firstAttribute != null)
            size += firstAttribute.computeAttributesSize(symbolTable);
        return size;
    }

    void putRecordComponentInfo(ByteVector output)
    {
        output.putShort(nameIndex).putShort(descriptorIndex);
        int attributesCount = 0;
        if(signatureIndex != 0)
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
        Attribute.putAttributes(symbolTable, 0, signatureIndex, output);
        AnnotationWriter.putAnnotations(symbolTable, lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation, output);
        if(firstAttribute != null)
            firstAttribute.putAttributes(symbolTable, output);
    }

    final void collectAttributePrototypes(Attribute.Set attributePrototypes)
    {
        attributePrototypes.addAttributes(firstAttribute);
    }

    private final SymbolTable symbolTable;
    private final int nameIndex;
    private final int descriptorIndex;
    private int signatureIndex;
    private AnnotationWriter lastRuntimeVisibleAnnotation;
    private AnnotationWriter lastRuntimeInvisibleAnnotation;
    private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
    private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
    private Attribute firstAttribute;
}
