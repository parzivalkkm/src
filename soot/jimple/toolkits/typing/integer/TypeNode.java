// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeNode.java

package soot.jimple.toolkits.typing.integer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Type;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            ClassHierarchy

class TypeNode
{

    public TypeNode(int id, Type type)
    {
        this.id = id;
        this.type = type;
    }

    public int id()
    {
        return id;
    }

    public Type type()
    {
        return type;
    }

    public boolean hasAncestor_1(TypeNode typeNode)
    {
        if(typeNode == this)
            return true;
        else
            return ClassHierarchy.v().hasAncestor_1(id, typeNode.id);
    }

    public boolean hasAncestor_2(TypeNode typeNode)
    {
        if(typeNode == this)
            return true;
        else
            return ClassHierarchy.v().hasAncestor_2(id, typeNode.id);
    }

    public TypeNode lca_1(TypeNode typeNode)
    {
        return ClassHierarchy.v().lca_1(id, typeNode.id);
    }

    public TypeNode lca_2(TypeNode typeNode)
    {
        return ClassHierarchy.v().lca_2(id, typeNode.id);
    }

    public TypeNode gcd_1(TypeNode typeNode)
    {
        return ClassHierarchy.v().gcd_1(id, typeNode.id);
    }

    public TypeNode gcd_2(TypeNode typeNode)
    {
        return ClassHierarchy.v().gcd_2(id, typeNode.id);
    }

    public String toString()
    {
        if(type != null)
            return (new StringBuilder()).append(type).append("(").append(id).append(")").toString();
        ClassHierarchy classHierarchy = ClassHierarchy.v();
        if(this == classHierarchy.TOP)
            return (new StringBuilder()).append("TOP(").append(id).append(")").toString();
        if(this == classHierarchy.R0_1)
            return (new StringBuilder()).append("R0_1(").append(id).append(")").toString();
        if(this == classHierarchy.R0_127)
            return (new StringBuilder()).append("R0_127(").append(id).append(")").toString();
        if(this == classHierarchy.R0_32767)
            return (new StringBuilder()).append("R0_32767(").append(id).append(")").toString();
        else
            return "ERROR!!!!";
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/integer/TypeNode);
    public static final boolean DEBUG = false;
    private final int id;
    private final Type type;

}
