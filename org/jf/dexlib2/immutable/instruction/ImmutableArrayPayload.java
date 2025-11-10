// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableArrayPayload.java

package org.jf.dexlib2.immutable.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.ArrayPayload;
import org.jf.dexlib2.util.Preconditions;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableArrayPayload extends ImmutableInstruction
    implements ArrayPayload
{

    public ImmutableArrayPayload(int elementWidth, List arrayElements)
    {
        super(OPCODE);
        this.elementWidth = Preconditions.checkArrayPayloadElementWidth(elementWidth);
        this.arrayElements = (ImmutableList)Preconditions.checkArrayPayloadElements(elementWidth, arrayElements != null ? ((List) (ImmutableList.copyOf(arrayElements))) : ((List) (ImmutableList.of())));
    }

    public ImmutableArrayPayload(int elementWidth, ImmutableList arrayElements)
    {
        super(OPCODE);
        this.elementWidth = Preconditions.checkArrayPayloadElementWidth(elementWidth);
        this.arrayElements = (ImmutableList)Preconditions.checkArrayPayloadElements(elementWidth, ImmutableUtils.nullToEmptyList(arrayElements));
    }

    public static ImmutableArrayPayload of(ArrayPayload instruction)
    {
        if(instruction instanceof ImmutableArrayPayload)
            return (ImmutableArrayPayload)instruction;
        else
            return new ImmutableArrayPayload(instruction.getElementWidth(), instruction.getArrayElements());
    }

    public int getElementWidth()
    {
        return elementWidth;
    }

    public List getArrayElements()
    {
        return arrayElements;
    }

    public int getCodeUnits()
    {
        return 4 + (elementWidth * arrayElements.size() + 1) / 2;
    }

    public Format getFormat()
    {
        return OPCODE.format;
    }

    public static final Opcode OPCODE;
    protected final int elementWidth;
    protected final ImmutableList arrayElements;

    static 
    {
        OPCODE = Opcode.ARRAY_PAYLOAD;
    }
}
