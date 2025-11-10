// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExclusionStrategy.java

package com.google.gson;


// Referenced classes of package com.google.gson:
//            FieldAttributes

public interface ExclusionStrategy
{

    public abstract boolean shouldSkipField(FieldAttributes fieldattributes);

    public abstract boolean shouldSkipClass(Class class1);
}
