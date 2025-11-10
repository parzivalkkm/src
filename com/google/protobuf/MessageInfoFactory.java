// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageInfoFactory.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageInfo

interface MessageInfoFactory
{

    public abstract boolean isSupported(Class class1);

    public abstract MessageInfo messageInfoFor(Class class1);
}
