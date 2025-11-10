// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodHandleReference.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.reference.BaseMethodHandleReference;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference

public class BuilderMethodHandleReference extends BaseMethodHandleReference
    implements BuilderReference
{

    public BuilderMethodHandleReference(int methodHandleType, BuilderReference memberReference)
    {
        index = -1;
        this.methodHandleType = methodHandleType;
        this.memberReference = memberReference;
    }

    public int getMethodHandleType()
    {
        return methodHandleType;
    }

    public BuilderReference getMemberReference()
    {
        return memberReference;
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    public volatile Reference getMemberReference()
    {
        return getMemberReference();
    }

    final int methodHandleType;
    final BuilderReference memberReference;
    int index;
}
