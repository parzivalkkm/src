// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Modifier.java

package soot;


public class Modifier
{

    private Modifier()
    {
    }

    public static boolean isAbstract(int m)
    {
        return (m & 0x400) != 0;
    }

    public static boolean isFinal(int m)
    {
        return (m & 0x10) != 0;
    }

    public static boolean isInterface(int m)
    {
        return (m & 0x200) != 0;
    }

    public static boolean isNative(int m)
    {
        return (m & 0x100) != 0;
    }

    public static boolean isPrivate(int m)
    {
        return (m & 2) != 0;
    }

    public static boolean isProtected(int m)
    {
        return (m & 4) != 0;
    }

    public static boolean isPublic(int m)
    {
        return (m & 1) != 0;
    }

    public static boolean isStatic(int m)
    {
        return (m & 8) != 0;
    }

    public static boolean isSynchronized(int m)
    {
        return (m & 0x20) != 0;
    }

    public static boolean isTransient(int m)
    {
        return (m & 0x80) != 0;
    }

    public static boolean isVolatile(int m)
    {
        return (m & 0x40) != 0;
    }

    public static boolean isStrictFP(int m)
    {
        return (m & 0x800) != 0;
    }

    public static boolean isAnnotation(int m)
    {
        return (m & 0x2000) != 0;
    }

    public static boolean isEnum(int m)
    {
        return (m & 0x4000) != 0;
    }

    public static boolean isSynthetic(int m)
    {
        return (m & 0x1000) != 0;
    }

    public static boolean isConstructor(int m)
    {
        return (m & 0x10000) != 0;
    }

    public static boolean isDeclaredSynchronized(int m)
    {
        return (m & 0x20000) != 0;
    }

    public static String toString(int m)
    {
        StringBuilder buffer = new StringBuilder();
        if(isPublic(m))
            buffer.append("public ");
        else
        if(isPrivate(m))
            buffer.append("private ");
        else
        if(isProtected(m))
            buffer.append("protected ");
        if(isAbstract(m))
            buffer.append("abstract ");
        if(isStatic(m))
            buffer.append("static ");
        if(isFinal(m))
            buffer.append("final ");
        if(isSynchronized(m))
            buffer.append("synchronized ");
        if(isNative(m))
            buffer.append("native ");
        if(isTransient(m))
            buffer.append("transient ");
        if(isVolatile(m))
            buffer.append("volatile ");
        if(isStrictFP(m))
            buffer.append("strictfp ");
        if(isAnnotation(m))
            buffer.append("annotation ");
        if(isEnum(m))
            buffer.append("enum ");
        if(isInterface(m))
            buffer.append("interface ");
        return buffer.toString().trim();
    }

    public static final int ABSTRACT = 1024;
    public static final int FINAL = 16;
    public static final int INTERFACE = 512;
    public static final int NATIVE = 256;
    public static final int PRIVATE = 2;
    public static final int PROTECTED = 4;
    public static final int PUBLIC = 1;
    public static final int STATIC = 8;
    public static final int SYNCHRONIZED = 32;
    public static final int TRANSIENT = 128;
    public static final int VOLATILE = 64;
    public static final int STRICTFP = 2048;
    public static final int ANNOTATION = 8192;
    public static final int ENUM = 16384;
    public static final int SYNTHETIC = 4096;
    public static final int CONSTRUCTOR = 0x10000;
    public static final int DECLARED_SYNCHRONIZED = 0x20000;
    public static final int REQUIRES_TRANSITIVE = 32;
    public static final int REQUIRES_STATIC = 64;
    public static final int REQUIRES_SYNTHETIC = 4096;
    public static final int REQUIRES_MANDATED = 32768;
}
