// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceSchemaFull.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, NewInstanceSchema

final class NewInstanceSchemaFull
    implements NewInstanceSchema
{

    NewInstanceSchemaFull()
    {
    }

    public Object newInstance(Object defaultInstance)
    {
        return ((GeneratedMessageV3)defaultInstance).newInstance(GeneratedMessageV3.UnusedPrivateParameter.INSTANCE);
    }
}
