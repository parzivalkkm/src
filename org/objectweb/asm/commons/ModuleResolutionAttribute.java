// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleResolutionAttribute.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

public final class ModuleResolutionAttribute extends Attribute
{

    public ModuleResolutionAttribute(int resolution)
    {
        super("ModuleResolution");
        this.resolution = resolution;
    }

    public ModuleResolutionAttribute()
    {
        this(0);
    }

    protected Attribute read(ClassReader classReader, int offset, int length, char charBuffer[], int codeOffset, Label labels[])
    {
        return new ModuleResolutionAttribute(classReader.readUnsignedShort(offset));
    }

    protected ByteVector write(ClassWriter classWriter, byte code[], int codeLength, int maxStack, int maxLocals)
    {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(resolution);
        return byteVector;
    }

    public static final int RESOLUTION_DO_NOT_RESOLVE_BY_DEFAULT = 1;
    public static final int RESOLUTION_WARN_DEPRECATED = 2;
    public static final int RESOLUTION_WARN_DEPRECATED_FOR_REMOVAL = 4;
    public static final int RESOLUTION_WARN_INCUBATING = 8;
    public int resolution;
}
