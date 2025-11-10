// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassResolver.java

package com.sun.xml.bind.api;


public abstract class ClassResolver
{

    public ClassResolver()
    {
    }

    public abstract Class resolveElementName(String s, String s1)
        throws Exception;
}
