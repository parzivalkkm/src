// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodTooLargeException.java

package org.objectweb.asm;


public final class MethodTooLargeException extends IndexOutOfBoundsException
{

    public MethodTooLargeException(String className, String methodName, String descriptor, int codeSize)
    {
        super((new StringBuilder()).append("Method too large: ").append(className).append(".").append(methodName).append(" ").append(descriptor).toString());
        this.className = className;
        this.methodName = methodName;
        this.descriptor = descriptor;
        this.codeSize = codeSize;
    }

    public String getClassName()
    {
        return className;
    }

    public String getMethodName()
    {
        return methodName;
    }

    public String getDescriptor()
    {
        return descriptor;
    }

    public int getCodeSize()
    {
        return codeSize;
    }

    private static final long serialVersionUID = 0x5e78ac6c04ef3f4aL;
    private final String className;
    private final String methodName;
    private final String descriptor;
    private final int codeSize;
}
