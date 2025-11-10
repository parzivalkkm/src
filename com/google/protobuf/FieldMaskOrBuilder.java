// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMaskOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString

public interface FieldMaskOrBuilder
    extends MessageOrBuilder
{

    public abstract List getPathsList();

    public abstract int getPathsCount();

    public abstract String getPaths(int i);

    public abstract ByteString getPathsBytes(int i);
}
