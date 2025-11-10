// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicTypeSupport.java

package org.jfree.xml.util;


public class BasicTypeSupport
{

    private BasicTypeSupport()
    {
    }

    public static String getHandlerClass(Class c)
    {
        if(c.equals(java.lang.Integer.class) || c.equals(Integer.TYPE))
            return (org.jfree.xml.attributehandlers.IntegerAttributeHandler.class).getName();
        if(c.equals(java.lang.Short.class) || c.equals(Short.TYPE))
            return (org.jfree.xml.attributehandlers.ShortAttributeHandler.class).getName();
        if(c.equals(java.lang.Long.class) || c.equals(Long.TYPE))
            return (org.jfree.xml.attributehandlers.LongAttributeHandler.class).getName();
        if(c.equals(java.lang.Boolean.class) || c.equals(Boolean.TYPE))
            return (org.jfree.xml.attributehandlers.BooleanAttributeHandler.class).getName();
        if(c.equals(java.lang.Float.class) || c.equals(Float.TYPE))
            return (org.jfree.xml.attributehandlers.FloatAttributeHandler.class).getName();
        if(c.equals(java.lang.Double.class) || c.equals(Double.TYPE))
            return (org.jfree.xml.attributehandlers.DoubleAttributeHandler.class).getName();
        if(c.equals(java.lang.Byte.class) || c.equals(Byte.TYPE))
            return (org.jfree.xml.attributehandlers.ByteAttributeHandler.class).getName();
        if(c.equals(java.lang.String.class))
            return (org.jfree.xml.attributehandlers.StringAttributeHandler.class).getName();
        else
            throw new IllegalArgumentException("BasicTypeSupport.getHandlerClass(Class): this is no attribute type.");
    }

    public static boolean isBasicDataType(Class c)
    {
        if(c.equals(java.lang.Integer.class) || c.equals(Integer.TYPE))
            return true;
        if(c.equals(java.lang.Short.class) || c.equals(Short.TYPE))
            return true;
        if(c.equals(java.lang.Long.class) || c.equals(Long.TYPE))
            return true;
        if(c.equals(java.lang.Boolean.class) || c.equals(Boolean.TYPE))
            return true;
        if(c.equals(java.lang.Float.class) || c.equals(Float.TYPE))
            return true;
        if(c.equals(java.lang.Double.class) || c.equals(Double.TYPE))
            return true;
        if(c.equals(java.lang.Byte.class) || c.equals(Byte.TYPE))
            return true;
        return c.equals(java.lang.String.class);
    }

    public static Class getClassRepresentation(String className)
    {
        if(className.equals("::double"))
            return Double.TYPE;
        if(className.equals("::boolean"))
            return Boolean.TYPE;
        if(className.equals("::int"))
            return Integer.TYPE;
        if(className.equals("::short"))
            return Short.TYPE;
        if(className.equals("::long"))
            return Long.TYPE;
        if(className.equals("::byte"))
            return Byte.TYPE;
        else
            throw new IllegalArgumentException("This is none of my primitives.");
    }
}
