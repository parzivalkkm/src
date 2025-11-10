// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoSyntax.java

package com.google.protobuf;


public final class ProtoSyntax extends Enum
{

    public static ProtoSyntax[] values()
    {
        return (ProtoSyntax[])$VALUES.clone();
    }

    public static ProtoSyntax valueOf(String name)
    {
        return (ProtoSyntax)Enum.valueOf(com/google/protobuf/ProtoSyntax, name);
    }

    private ProtoSyntax(String s, int i)
    {
        super(s, i);
    }

    public static final ProtoSyntax PROTO2;
    public static final ProtoSyntax PROTO3;
    private static final ProtoSyntax $VALUES[];

    static 
    {
        PROTO2 = new ProtoSyntax("PROTO2", 0);
        PROTO3 = new ProtoSyntax("PROTO3", 1);
        $VALUES = (new ProtoSyntax[] {
            PROTO2, PROTO3
        });
    }
}
