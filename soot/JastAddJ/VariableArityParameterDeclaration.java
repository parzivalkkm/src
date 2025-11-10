// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableArityParameterDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ParameterDeclaration, ASTNode, Modifiers, Access, 
//            TypeDecl

public class VariableArityParameterDeclaration extends ParameterDeclaration
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public VariableArityParameterDeclaration clone()
        throws CloneNotSupportedException
    {
        VariableArityParameterDeclaration node = (VariableArityParameterDeclaration)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public VariableArityParameterDeclaration copy()
    {
        try
        {
            VariableArityParameterDeclaration node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public VariableArityParameterDeclaration fullCopy()
    {
        VariableArityParameterDeclaration tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(!variableArityValid())
            error("only the last formal paramater may be of variable arity");
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ... ").append(name()).toString());
    }

    public VariableArityParameterDeclaration()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public VariableArityParameterDeclaration(Modifiers p0, Access p1, String p2)
    {
        type_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
    }

    public VariableArityParameterDeclaration(Modifiers p0, Access p1, Symbol p2)
    {
        type_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        return super.type().arrayType();
    }

    public boolean isVariableArity()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean variableArityValid()
    {
        ASTNode.State state = state();
        boolean variableArityValid_value = getParent().Define_boolean_variableArityValid(this, null);
        return variableArityValid_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ParameterDeclaration fullCopy()
    {
        return fullCopy();
    }

    public volatile ParameterDeclaration copy()
    {
        return copy();
    }

    public volatile ParameterDeclaration clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected boolean type_computed;
    protected TypeDecl type_value;
}
