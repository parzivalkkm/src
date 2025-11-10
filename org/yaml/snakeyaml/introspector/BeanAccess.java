// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanAccess.java

package org.yaml.snakeyaml.introspector;


public final class BeanAccess extends Enum
{

    public static BeanAccess[] values()
    {
        return (BeanAccess[])$VALUES.clone();
    }

    public static BeanAccess valueOf(String name)
    {
        return (BeanAccess)Enum.valueOf(org/yaml/snakeyaml/introspector/BeanAccess, name);
    }

    private BeanAccess(String s, int i)
    {
        super(s, i);
    }

    public static final BeanAccess DEFAULT;
    public static final BeanAccess FIELD;
    public static final BeanAccess PROPERTY;
    private static final BeanAccess $VALUES[];

    static 
    {
        DEFAULT = new BeanAccess("DEFAULT", 0);
        FIELD = new BeanAccess("FIELD", 1);
        PROPERTY = new BeanAccess("PROPERTY", 2);
        $VALUES = (new BeanAccess[] {
            DEFAULT, FIELD, PROPERTY
        });
    }
}
