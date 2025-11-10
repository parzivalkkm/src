// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTypeReference.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference, BuilderStringReference

public class BuilderTypeReference extends BaseTypeReference
    implements BuilderReference
{

    BuilderTypeReference(BuilderStringReference stringReference)
    {
        index = -1;
        this.stringReference = stringReference;
    }

    public String getType()
    {
        return stringReference.getString();
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    final BuilderStringReference stringReference;
    int index;
}
