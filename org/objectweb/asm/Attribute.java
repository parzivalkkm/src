// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Label, ClassReader, ByteVector, SymbolTable, 
//            ClassWriter

public class Attribute
{
    static final class Set
    {

        void addAttributes(Attribute attributeList)
        {
            for(Attribute attribute = attributeList; attribute != null; attribute = attribute.nextAttribute)
                if(!contains(attribute))
                    add(attribute);

        }

        Attribute[] toArray()
        {
            Attribute result[] = new Attribute[size];
            System.arraycopy(data, 0, result, 0, size);
            return result;
        }

        private boolean contains(Attribute attribute)
        {
            for(int i = 0; i < size; i++)
                if(data[i].type.equals(attribute.type))
                    return true;

            return false;
        }

        private void add(Attribute attribute)
        {
            if(size >= data.length)
            {
                Attribute newData[] = new Attribute[data.length + 6];
                System.arraycopy(data, 0, newData, 0, size);
                data = newData;
            }
            data[size++] = attribute;
        }

        private static final int SIZE_INCREMENT = 6;
        private int size;
        private Attribute data[];

        Set()
        {
            data = new Attribute[6];
        }
    }


    protected Attribute(String type)
    {
        this.type = type;
    }

    public boolean isUnknown()
    {
        return true;
    }

    public boolean isCodeAttribute()
    {
        return false;
    }

    protected Label[] getLabels()
    {
        return new Label[0];
    }

    protected Attribute read(ClassReader classReader, int offset, int length, char charBuffer[], int codeAttributeOffset, Label labels[])
    {
        Attribute attribute = new Attribute(type);
        attribute.content = new byte[length];
        System.arraycopy(classReader.classFileBuffer, offset, attribute.content, 0, length);
        return attribute;
    }

    protected ByteVector write(ClassWriter classWriter, byte code[], int codeLength, int maxStack, int maxLocals)
    {
        return new ByteVector(content);
    }

    final int getAttributeCount()
    {
        int count = 0;
        for(Attribute attribute = this; attribute != null; attribute = attribute.nextAttribute)
            count++;

        return count;
    }

    final int computeAttributesSize(SymbolTable symbolTable)
    {
        byte code[] = null;
        int codeLength = 0;
        int maxStack = -1;
        int maxLocals = -1;
        return computeAttributesSize(symbolTable, code, 0, -1, -1);
    }

    final int computeAttributesSize(SymbolTable symbolTable, byte code[], int codeLength, int maxStack, int maxLocals)
    {
        ClassWriter classWriter = symbolTable.classWriter;
        int size = 0;
        for(Attribute attribute = this; attribute != null; attribute = attribute.nextAttribute)
        {
            symbolTable.addConstantUtf8(attribute.type);
            size += 6 + attribute.write(classWriter, code, codeLength, maxStack, maxLocals).length;
        }

        return size;
    }

    static int computeAttributesSize(SymbolTable symbolTable, int accessFlags, int signatureIndex)
    {
        int size = 0;
        if((accessFlags & 0x1000) != 0 && symbolTable.getMajorVersion() < 49)
        {
            symbolTable.addConstantUtf8("Synthetic");
            size += 6;
        }
        if(signatureIndex != 0)
        {
            symbolTable.addConstantUtf8("Signature");
            size += 8;
        }
        if((accessFlags & 0x20000) != 0)
        {
            symbolTable.addConstantUtf8("Deprecated");
            size += 6;
        }
        return size;
    }

    final void putAttributes(SymbolTable symbolTable, ByteVector output)
    {
        byte code[] = null;
        int codeLength = 0;
        int maxStack = -1;
        int maxLocals = -1;
        putAttributes(symbolTable, code, 0, -1, -1, output);
    }

    final void putAttributes(SymbolTable symbolTable, byte code[], int codeLength, int maxStack, int maxLocals, ByteVector output)
    {
        ClassWriter classWriter = symbolTable.classWriter;
        for(Attribute attribute = this; attribute != null; attribute = attribute.nextAttribute)
        {
            ByteVector attributeContent = attribute.write(classWriter, code, codeLength, maxStack, maxLocals);
            output.putShort(symbolTable.addConstantUtf8(attribute.type)).putInt(attributeContent.length);
            output.putByteArray(attributeContent.data, 0, attributeContent.length);
        }

    }

    static void putAttributes(SymbolTable symbolTable, int accessFlags, int signatureIndex, ByteVector output)
    {
        if((accessFlags & 0x1000) != 0 && symbolTable.getMajorVersion() < 49)
            output.putShort(symbolTable.addConstantUtf8("Synthetic")).putInt(0);
        if(signatureIndex != 0)
            output.putShort(symbolTable.addConstantUtf8("Signature")).putInt(2).putShort(signatureIndex);
        if((accessFlags & 0x20000) != 0)
            output.putShort(symbolTable.addConstantUtf8("Deprecated")).putInt(0);
    }

    public final String type;
    private byte content[];
    Attribute nextAttribute;
}
