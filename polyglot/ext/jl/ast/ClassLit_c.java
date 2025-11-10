// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public class ClassLit_c extends Lit_c
    implements ClassLit
{

    public ClassLit_c(Position pos, TypeNode typeNode)
    {
        super(pos);
        this.typeNode = typeNode;
    }

    public TypeNode typeNode()
    {
        return typeNode;
    }

    public ClassLit typeNode(TypeNode typeNode)
    {
        if(this.typeNode == typeNode)
        {
            return this;
        } else
        {
            ClassLit_c n = (ClassLit_c)copy();
            n.typeNode = typeNode;
            return n;
        }
    }

    public Object objValue()
    {
        return null;
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode tn = (TypeNode)visitChild(typeNode, v);
        return typeNode(tn);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return type(tc.typeSystem().Class());
    }

    public String toString()
    {
        return typeNode.toString() + ".class";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.begin(0);
        print(typeNode, w, tr);
        w.write(".class");
        w.end();
    }

    public boolean isConstant()
    {
        return false;
    }

    public Object constantValue()
    {
        return null;
    }

    protected TypeNode typeNode;
}
