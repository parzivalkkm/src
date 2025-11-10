// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDescriptor.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, CONSTANT_Utf8_Info, TypeDescriptor, Access

public class FieldDescriptor
{

    public FieldDescriptor(BytecodeParser parser, String name)
    {
        p = parser;
        int descriptor_index = p.u2();
        typeDescriptor = ((CONSTANT_Utf8_Info)p.constantPool[descriptor_index]).string();
    }

    public Access type()
    {
        return (new TypeDescriptor(p, typeDescriptor)).type();
    }

    public boolean isBoolean()
    {
        return (new TypeDescriptor(p, typeDescriptor)).isBoolean();
    }

    private BytecodeParser p;
    String typeDescriptor;
}
