// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleTargetAttribute.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

public final class ModuleTargetAttribute extends Attribute
{

    public ModuleTargetAttribute(String platform)
    {
        super("ModuleTarget");
        this.platform = platform;
    }

    public ModuleTargetAttribute()
    {
        this(null);
    }

    protected Attribute read(ClassReader classReader, int offset, int length, char charBuffer[], int codeOffset, Label labels[])
    {
        return new ModuleTargetAttribute(classReader.readUTF8(offset, charBuffer));
    }

    protected ByteVector write(ClassWriter classWriter, byte code[], int codeLength, int maxStack, int maxLocals)
    {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(platform != null ? classWriter.newUTF8(platform) : 0);
        return byteVector;
    }

    public String platform;
}
