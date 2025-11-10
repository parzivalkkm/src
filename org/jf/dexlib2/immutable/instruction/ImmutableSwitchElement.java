// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSwitchElement.java

package org.jf.dexlib2.immutable.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.util.ImmutableConverter;

public class ImmutableSwitchElement
    implements SwitchElement
{

    public ImmutableSwitchElement(int key, int offset)
    {
        this.key = key;
        this.offset = offset;
    }

    public static ImmutableSwitchElement of(SwitchElement switchElement)
    {
        if(switchElement instanceof ImmutableSwitchElement)
            return (ImmutableSwitchElement)switchElement;
        else
            return new ImmutableSwitchElement(switchElement.getKey(), switchElement.getOffset());
    }

    public int getKey()
    {
        return key;
    }

    public int getOffset()
    {
        return offset;
    }

    public static ImmutableList immutableListOf(List list)
    {
        return CONVERTER.toList(list);
    }

    protected final int key;
    protected final int offset;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(SwitchElement item)
        {
            return item instanceof ImmutableSwitchElement;
        }

        protected ImmutableSwitchElement makeImmutable(SwitchElement item)
        {
            return ImmutableSwitchElement.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((SwitchElement)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((SwitchElement)obj);
        }

    }
;

}
