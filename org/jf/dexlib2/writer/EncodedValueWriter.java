// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedValueWriter.java

package org.jf.dexlib2.writer;

import com.google.common.collect.Ordering;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.reference.*;

// Referenced classes of package org.jf.dexlib2.writer:
//            DexDataWriter, TypeSection, AnnotationSection, StringSection, 
//            FieldSection, MethodSection, ProtoSection, MethodHandleSection

public abstract class EncodedValueWriter
{

    public EncodedValueWriter(DexDataWriter writer, StringSection stringSection, TypeSection typeSection, FieldSection fieldSection, MethodSection methodSection, ProtoSection protoSection, MethodHandleSection methodHandleSection, 
            AnnotationSection annotationSection)
    {
        this.writer = writer;
        this.stringSection = stringSection;
        this.typeSection = typeSection;
        this.fieldSection = fieldSection;
        this.methodSection = methodSection;
        this.protoSection = protoSection;
        this.methodHandleSection = methodHandleSection;
        this.annotationSection = annotationSection;
    }

    protected abstract void writeEncodedValue(Object obj)
        throws IOException;

    public void writeAnnotation(Object annotationType, Collection elements)
        throws IOException
    {
        writer.writeEncodedValueHeader(29, 0);
        writer.writeUleb128(typeSection.getItemIndex(annotationType));
        writer.writeUleb128(elements.size());
        Collection sortedElements = Ordering.from(BaseAnnotationElement.BY_NAME).immutableSortedCopy(elements);
        AnnotationElement element;
        for(Iterator iterator = sortedElements.iterator(); iterator.hasNext(); writeEncodedValue(annotationSection.getElementValue(element)))
        {
            element = (AnnotationElement)iterator.next();
            writer.writeUleb128(stringSection.getItemIndex(annotationSection.getElementName(element)));
        }

    }

    public void writeArray(Collection elements)
        throws IOException
    {
        writer.writeEncodedValueHeader(28, 0);
        writer.writeUleb128(elements.size());
        Object element;
        for(Iterator iterator = elements.iterator(); iterator.hasNext(); writeEncodedValue(element))
            element = iterator.next();

    }

    public void writeBoolean(boolean value)
        throws IOException
    {
        writer.writeEncodedValueHeader(31, value ? 1 : 0);
    }

    public void writeByte(byte value)
        throws IOException
    {
        writer.writeEncodedInt(0, value);
    }

    public void writeChar(char value)
        throws IOException
    {
        writer.writeEncodedUint(3, value);
    }

    public void writeDouble(double value)
        throws IOException
    {
        writer.writeEncodedDouble(17, value);
    }

    public void writeEnum(FieldReference value)
        throws IOException
    {
        writer.writeEncodedUint(27, fieldSection.getItemIndex(value));
    }

    public void writeField(FieldReference value)
        throws IOException
    {
        writer.writeEncodedUint(25, fieldSection.getItemIndex(value));
    }

    public void writeFloat(float value)
        throws IOException
    {
        writer.writeEncodedFloat(16, value);
    }

    public void writeInt(int value)
        throws IOException
    {
        writer.writeEncodedInt(4, value);
    }

    public void writeLong(long value)
        throws IOException
    {
        writer.writeEncodedLong(6, value);
    }

    public void writeMethod(MethodReference value)
        throws IOException
    {
        writer.writeEncodedUint(26, methodSection.getItemIndex(value));
    }

    public void writeNull()
        throws IOException
    {
        writer.write(30);
    }

    public void writeShort(int value)
        throws IOException
    {
        writer.writeEncodedInt(2, value);
    }

    public void writeString(Object value)
        throws IOException
    {
        writer.writeEncodedUint(23, stringSection.getItemIndex(value));
    }

    public void writeType(Object value)
        throws IOException
    {
        writer.writeEncodedUint(24, typeSection.getItemIndex(value));
    }

    public void writeMethodType(Object value)
        throws IOException
    {
        writer.writeEncodedUint(21, protoSection.getItemIndex(value));
    }

    public void writeMethodHandle(MethodHandleReference value)
        throws IOException
    {
        writer.writeEncodedUint(22, methodHandleSection.getItemIndex(value));
    }

    private final DexDataWriter writer;
    private final StringSection stringSection;
    private final TypeSection typeSection;
    private final FieldSection fieldSection;
    private final MethodSection methodSection;
    private final ProtoSection protoSection;
    private final MethodHandleSection methodHandleSection;
    private final AnnotationSection annotationSection;
}
