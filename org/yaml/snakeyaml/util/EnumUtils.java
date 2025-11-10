// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumUtils.java

package org.yaml.snakeyaml.util;


public class EnumUtils
{

    public EnumUtils()
    {
    }

    public static Enum findEnumInsensitiveCase(Class enumType, String name)
    {
        Enum aenum[] = (Enum[])enumType.getEnumConstants();
        int i = aenum.length;
        for(int j = 0; j < i; j++)
        {
            Enum constant = aenum[j];
            if(constant.name().compareToIgnoreCase(name) == 0)
                return constant;
        }

        throw new IllegalArgumentException((new StringBuilder()).append("No enum constant ").append(enumType.getCanonicalName()).append(".").append(name).toString());
    }
}
