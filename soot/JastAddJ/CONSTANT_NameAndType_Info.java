// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_NameAndType_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, BytecodeParser

public class CONSTANT_NameAndType_Info extends CONSTANT_Info
{

    public CONSTANT_NameAndType_Info(BytecodeParser parser)
    {
        super(parser);
        name_index = p.u2();
        descriptor_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("NameAndTypeInfo: ").append(name_index).append(" ").append(descriptor_index).toString();
    }

    public int name_index;
    public int descriptor_index;
}
