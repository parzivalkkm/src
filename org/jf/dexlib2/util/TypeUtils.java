// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeUtils.java

package org.jf.dexlib2.util;

import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.reference.TypeReference;

public final class TypeUtils
{

    public static boolean isWideType(String type)
    {
        char c = type.charAt(0);
        return c == 'J' || c == 'D';
    }

    public static boolean isWideType(TypeReference type)
    {
        return isWideType(type.getType());
    }

    public static boolean isPrimitiveType(String type)
    {
        return type.length() == 1;
    }

    public static String getPackage(String type)
    {
        int lastSlash = type.lastIndexOf('/');
        if(lastSlash < 0)
            return "";
        else
            return type.substring(1, lastSlash);
    }

    public static boolean canAccessClass(String accessorType, ClassDef accesseeClassDef)
    {
        if(AccessFlags.PUBLIC.isSet(accesseeClassDef.getAccessFlags()))
            return true;
        else
            return getPackage(accesseeClassDef.getType()).equals(getPackage(accessorType));
    }

    private TypeUtils()
    {
    }
}
