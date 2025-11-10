// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StructOrBuilder.java

package com.google.protobuf;

import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, Value

public interface StructOrBuilder
    extends MessageOrBuilder
{

    public abstract int getFieldsCount();

    public abstract boolean containsFields(String s);

    /**
     * @deprecated Method getFields is deprecated
     */

    public abstract Map getFields();

    public abstract Map getFieldsMap();

    public abstract Value getFieldsOrDefault(String s, Value value);

    public abstract Value getFieldsOrThrow(String s);
}
