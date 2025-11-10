// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTypeList.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.ImmutableList;
import java.util.AbstractList;
import java.util.List;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderTypeReference

public class BuilderTypeList extends AbstractList
{

    public BuilderTypeList(List types)
    {
        offset = 0;
        this.types = types;
    }

    public BuilderTypeReference get(int index)
    {
        return (BuilderTypeReference)types.get(index);
    }

    public int size()
    {
        return types.size();
    }

    public int getOffset()
    {
        return offset;
    }

    public void setOffset(int offset)
    {
        this.offset = offset;
    }

    public volatile Object get(int i)
    {
        return get(i);
    }

    static final BuilderTypeList EMPTY = new BuilderTypeList(ImmutableList.of());
    final List types;
    int offset;

}
