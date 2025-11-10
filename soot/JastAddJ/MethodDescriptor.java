// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodDescriptor.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, CONSTANT_Utf8_Info, TypeDescriptor, List, 
//            Access

public class MethodDescriptor
{

    public MethodDescriptor(BytecodeParser parser, String name)
    {
        p = parser;
        int descriptor_index = p.u2();
        String descriptor = ((CONSTANT_Utf8_Info)p.constantPool[descriptor_index]).string();
        int pos = descriptor.indexOf(')');
        parameterDescriptors = descriptor.substring(1, pos);
        typeDescriptor = descriptor.substring(pos + 1, descriptor.length());
    }

    public List parameterList()
    {
        TypeDescriptor d = new TypeDescriptor(p, parameterDescriptors);
        return d.parameterList();
    }

    public List parameterListSkipFirst()
    {
        TypeDescriptor d = new TypeDescriptor(p, parameterDescriptors);
        return d.parameterListSkipFirst();
    }

    public Access type()
    {
        TypeDescriptor d = new TypeDescriptor(p, typeDescriptor);
        return d.type();
    }

    private BytecodeParser p;
    private String parameterDescriptors;
    private String typeDescriptor;
}
