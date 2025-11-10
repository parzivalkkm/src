// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassInfo.java

package soot.javaToJimple;

import soot.SootClass;

public class InnerClassInfo
{

    public SootClass getOuterClass()
    {
        return outerClass;
    }

    public String getSimpleName()
    {
        return simpleName;
    }

    public int getInnerType()
    {
        return innerType;
    }

    public InnerClassInfo(SootClass outerClass, String simpleName, int innerType)
    {
        this.outerClass = outerClass;
        this.simpleName = simpleName;
        this.innerType = innerType;
    }

    public static final int NESTED = 0;
    public static final int STATIC = 1;
    public static final int LOCAL = 2;
    public static final int ANON = 3;
    private SootClass outerClass;
    private String simpleName;
    private int innerType;
}
