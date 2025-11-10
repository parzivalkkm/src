// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceSchemaLite.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, NewInstanceSchema

final class NewInstanceSchemaLite
    implements NewInstanceSchema
{

    NewInstanceSchemaLite()
    {
    }

    public Object newInstance(Object defaultInstance)
    {
        return ((GeneratedMessageLite)defaultInstance).newMutableInstance();
    }
}
