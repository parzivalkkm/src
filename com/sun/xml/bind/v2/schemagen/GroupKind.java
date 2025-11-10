// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GroupKind.java

package com.sun.xml.bind.v2.schemagen;

import com.sun.xml.bind.v2.schemagen.xmlschema.ContentModelContainer;
import com.sun.xml.bind.v2.schemagen.xmlschema.Particle;

final class GroupKind extends Enum
{

    public static GroupKind[] values()
    {
        return (GroupKind[])$VALUES.clone();
    }

    public static GroupKind valueOf(String name)
    {
        return (GroupKind)Enum.valueOf(com/sun/xml/bind/v2/schemagen/GroupKind, name);
    }

    private GroupKind(String s, int i, String name)
    {
        super(s, i);
        this.name = name;
    }

    Particle write(ContentModelContainer parent)
    {
        return (Particle)parent._element(name, com/sun/xml/bind/v2/schemagen/xmlschema/Particle);
    }

    public static final GroupKind ALL;
    public static final GroupKind SEQUENCE;
    public static final GroupKind CHOICE;
    private final String name;
    private static final GroupKind $VALUES[];

    static 
    {
        ALL = new GroupKind("ALL", 0, "all");
        SEQUENCE = new GroupKind("SEQUENCE", 1, "sequence");
        CHOICE = new GroupKind("CHOICE", 2, "choice");
        $VALUES = (new GroupKind[] {
            ALL, SEQUENCE, CHOICE
        });
    }
}
