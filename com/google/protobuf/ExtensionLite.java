// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionLite.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            WireFormat, MessageLite

public abstract class ExtensionLite
{

    public ExtensionLite()
    {
    }

    public abstract int getNumber();

    public abstract WireFormat.FieldType getLiteType();

    public abstract boolean isRepeated();

    public abstract Object getDefaultValue();

    public abstract MessageLite getMessageDefaultInstance();

    boolean isLite()
    {
        return true;
    }
}
