// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInfo.java

package soot.JastAddJ;

import java.io.PrintStream;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, CONSTANT_Utf8_Info, MethodDescriptor, Access, 
//            ParameterDeclaration, Flags, VariableArityParameterDeclaration, ArrayTypeAccess, 
//            Modifier, ConstructorDecl, Opt, Block, 
//            AnnotationMethodDecl, GenericMethodDecl, MethodDecl, CONSTANT_Info, 
//            List, BodyDecl, Attributes, Modifiers, 
//            Signatures

public class MethodInfo
{

    public MethodInfo(BytecodeParser parser)
    {
        p = parser;
        flags = p.u2();
        int name_index = p.u2();
        CONSTANT_Info info = p.constantPool[name_index];
        if(info == null || !(info instanceof CONSTANT_Utf8_Info))
            System.err.println((new StringBuilder()).append("Expected CONSTANT_Utf8_Info but found: ").append(info.getClass().getName()).toString());
        name = ((CONSTANT_Utf8_Info)info).string();
        methodDescriptor = new MethodDescriptor(p, name);
        attributes = new Attributes.MethodAttributes(p);
    }

    public BodyDecl bodyDecl()
    {
        Signatures.MethodSignature s = attributes.methodSignature;
        Access returnType = s == null || !s.hasReturnType() ? methodDescriptor.type() : s.returnType();
        List parameterList;
        if(isConstructor() && this.p.isInnerClass)
        {
            parameterList = methodDescriptor.parameterListSkipFirst();
            if(s != null)
            {
                Iterator iter = s.parameterTypes().iterator();
                if(iter.hasNext())
                    iter.next();
                for(int i = 0; iter.hasNext(); i++)
                {
                    Access a = (Access)iter.next();
                    ((ParameterDeclaration)parameterList.getChildNoTransform(i)).setTypeAccess(a);
                }

            }
        } else
        {
            parameterList = methodDescriptor.parameterList();
            if(s != null)
            {
                int i = 0;
                for(Iterator iter = s.parameterTypes().iterator(); iter.hasNext();)
                {
                    Access a = (Access)iter.next();
                    ((ParameterDeclaration)parameterList.getChildNoTransform(i)).setTypeAccess(a);
                    i++;
                }

            }
        }
        if((flags & 0x80) != 0)
        {
            int lastIndex = parameterList.getNumChildNoTransform() - 1;
            ParameterDeclaration p = (ParameterDeclaration)parameterList.getChildNoTransform(lastIndex);
            parameterList.setChild(new VariableArityParameterDeclaration(p.getModifiersNoTransform(), ((ArrayTypeAccess)p.getTypeAccessNoTransform()).getAccessNoTransform(), p.getID()), lastIndex);
        }
        List exceptionList = s == null || !s.hasExceptionList() ? attributes.exceptionList() : s.exceptionList();
        if(attributes.parameterAnnotations != null)
        {
            for(int i = 0; i < attributes.parameterAnnotations.length; i++)
            {
                ParameterDeclaration p = (ParameterDeclaration)parameterList.getChildNoTransform(i);
                Modifier m;
                for(Iterator iter = attributes.parameterAnnotations[i].iterator(); iter.hasNext(); p.getModifiersNoTransform().addModifier(m))
                    m = (Modifier)iter.next();

            }

        }
        BodyDecl b;
        if(isConstructor())
            b = new ConstructorDecl(BytecodeParser.modifiers(flags), name, parameterList, exceptionList, new Opt(), new Block());
        else
        if(attributes.elementValue() != null)
            b = new AnnotationMethodDecl(BytecodeParser.modifiers(flags), returnType, name, parameterList, exceptionList, new Opt(new Block()), new Opt(attributes.elementValue()));
        else
        if(s != null && s.hasFormalTypeParameters())
            b = new GenericMethodDecl(BytecodeParser.modifiers(flags), returnType, name, parameterList, exceptionList, new Opt(new Block()), s.typeParameters());
        else
            b = new MethodDecl(BytecodeParser.modifiers(flags), returnType, name, parameterList, exceptionList, new Opt(new Block()));
        if(attributes.annotations != null)
        {
            Iterator iter = attributes.annotations.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(b instanceof MethodDecl)
                    ((MethodDecl)b).getModifiers().addModifier((Modifier)iter.next());
                else
                if(b instanceof ConstructorDecl)
                    ((ConstructorDecl)b).getModifiers().addModifier((Modifier)iter.next());
            } while(true);
        }
        return b;
    }

    private boolean isConstructor()
    {
        return name.equals("<init>");
    }

    public boolean isSynthetic()
    {
        return attributes.isSynthetic() || (flags & 0x1000) != 0;
    }

    private BytecodeParser p;
    String name;
    int flags;
    private MethodDescriptor methodDescriptor;
    private Attributes.MethodAttributes attributes;
}
