// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassTooLargeException.java

package org.objectweb.asm;


public final class ClassTooLargeException extends IndexOutOfBoundsException
{

    public ClassTooLargeException(String className, int constantPoolCount)
    {
        super((new StringBuilder()).append("Class too large: ").append(className).toString());
        this.className = className;
        this.constantPoolCount = constantPoolCount;
    }

    public String getClassName()
    {
        return className;
    }

    public int getConstantPoolCount()
    {
        return constantPoolCount;
    }

    private static final long serialVersionUID = 0x23af9fecf3bf67dL;
    private final String className;
    private final int constantPoolCount;
}
