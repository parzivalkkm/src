// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldInfo.java

package soot.JastAddJ;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, CONSTANT_Utf8_Info, FieldDescriptor, Flags, 
//            EnumConstant, List, FieldDeclaration, Opt, 
//            Modifier, Access, Attributes, CONSTANT_Info, 
//            Modifiers, Signatures, BodyDecl

public class FieldInfo
{

    public FieldInfo(BytecodeParser parser)
    {
        p = parser;
        flags = p.u2();
        int name_index = p.u2();
        name = ((CONSTANT_Utf8_Info)p.constantPool[name_index]).string();
        fieldDescriptor = new FieldDescriptor(p, name);
        attributes = new Attributes.FieldAttributes(p);
    }

    public BodyDecl bodyDecl()
    {
        FieldDeclaration f;
        if((flags & 0x4000) != 0)
        {
            f = new EnumConstant(BytecodeParser.modifiers(flags), name, new List(), new List());
        } else
        {
            Signatures.FieldSignature s = attributes.fieldSignature;
            Access type = s == null ? fieldDescriptor.type() : s.fieldTypeAccess();
            f = new FieldDeclaration(BytecodeParser.modifiers(flags), type, name, new Opt());
        }
        if(attributes.constantValue() != null)
            if(fieldDescriptor.isBoolean())
                f.setInit(attributes.constantValue().exprAsBoolean());
            else
                f.setInit(attributes.constantValue().expr());
        if(attributes.annotations != null)
        {
            for(Iterator iter = attributes.annotations.iterator(); iter.hasNext(); f.getModifiersNoTransform().addModifier((Modifier)iter.next()));
        }
        return f;
    }

    public boolean isSynthetic()
    {
        return attributes.isSynthetic();
    }

    private BytecodeParser p;
    String name;
    int flags;
    private FieldDescriptor fieldDescriptor;
    private Attributes.FieldAttributes attributes;
}
