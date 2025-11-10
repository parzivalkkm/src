// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributeHandler.java

package org.jfree.xml.attributehandlers;


public interface AttributeHandler
{

    public abstract String toAttributeValue(Object obj);

    public abstract Object toPropertyValue(String s);
}
