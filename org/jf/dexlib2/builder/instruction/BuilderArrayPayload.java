// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderArrayPayload.java

package org.jf.dexlib2.builder.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.ArrayPayload;

public class BuilderArrayPayload extends BuilderInstruction
    implements ArrayPayload
{

    public BuilderArrayPayload(int elementWidth, List arrayElements)
    {
        super(OPCODE);
        this.elementWidth = elementWidth;
        this.arrayElements = ((List) (arrayElements != null ? arrayElements : ((List) (ImmutableList.of()))));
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
    protected final List arrayElements;

    static 
    {
        OPCODE = Opcode.ARRAY_PAYLOAD;
    }
}
