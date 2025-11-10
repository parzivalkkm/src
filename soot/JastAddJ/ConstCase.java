// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstCase.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Case, VarAccess, EnumConstant, IntegerLiteral, 
//            ASTNode, Expr, TypeDecl, SimpleSet, 
//            Constant, Stmt

public class ConstCase extends Case
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ConstCase clone()
        throws CloneNotSupportedException
    {
        ConstCase node = (ConstCase)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ConstCase copy()
    {
        try
        {
            ConstCase node = clone();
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

    public ConstCase fullCopy()
    {
        ConstCase tree = copy();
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
        if(getValue().isConstant() && bind(this) != this)
            error((new StringBuilder()).append("constant expression ").append(getValue()).append(" is multiply declared in two case statements").toString());
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("case ");
        getValue().toString(s);
        s.append(":");
    }

    public void transformation()
    {
        if((getValue() instanceof VarAccess) && (getValue().varDecl() instanceof EnumConstant))
        {
            int i = hostType().createEnumIndex((EnumConstant)getValue().varDecl());
            setValue(new IntegerLiteral((new Integer(i)).toString()));
        }
        super.transformation();
    }

    public ConstCase()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ConstCase(Expr p0)
    {
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setValue(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getValue()
    {
        return (Expr)getChild(0);
    }

    public Expr getValueNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void refined_Enums_ConstCase_typeCheck()
    {
        boolean isEnumConstant = getValue().isEnumConstant();
        if(switchType().isEnumDecl() && !isEnumConstant)
        {
            error("Unqualified enumeration constant required");
        } else
        {
            TypeDecl switchType = switchType();
            TypeDecl type = getValue().type();
            if(!type.assignConversionTo(switchType, getValue()))
                error("Constant expression must be assignable to Expression");
            if(!getValue().isConstant() && !getValue().type().isUnknown() && !isEnumConstant)
                error("Switch expression must be constant");
        }
    }

    public void typeCheck()
    {
        boolean isEnumConstant = getValue().isEnumConstant();
        TypeDecl switchType = switchType();
        TypeDecl type = getValue().type();
        if(switchType.isEnumDecl() && !isEnumConstant)
            error("Unqualified enumeration constant required");
        if(!type.assignConversionTo(switchType, getValue()))
            error((new StringBuilder()).append("Case label has incompatible type ").append(switchType.name()).append(", expected type compatible with ").append(type.name()).toString());
        if(!getValue().isConstant() && !getValue().type().isUnknown() && !isEnumConstant)
            error("Case label must have constant expression");
    }

    private boolean refined_NameCheck_ConstCase_constValue_Case(Case c)
    {
        if(!(c instanceof ConstCase) || !getValue().isConstant())
            return false;
        if(!getValue().type().assignableToInt() || !((ConstCase)c).getValue().type().assignableToInt())
            return false;
        else
            return getValue().constant().intValue() == ((ConstCase)c).getValue().constant().intValue();
    }

    private boolean refined_Enums_ConstCase_constValue_Case(Case c)
    {
        if(switchType().isEnumDecl())
        {
            if(!(c instanceof ConstCase) || !getValue().isConstant())
                return false;
            else
                return getValue().varDecl() == ((ConstCase)c).getValue().varDecl();
        } else
        {
            return refined_NameCheck_ConstCase_constValue_Case(c);
        }
    }

    public boolean constValue(Case c)
    {
        ASTNode.State state = state();
        if(isDefaultCase() || c.isDefaultCase())
            return isDefaultCase() && c.isDefaultCase();
        Expr myValue = getValue();
        Expr otherValue = ((ConstCase)c).getValue();
        TypeDecl myType = myValue.type();
        TypeDecl otherType = otherValue.type();
        if(myType.isString() || otherType.isString())
        {
            if(!myType.isString() || !otherType.isString())
                return false;
            if(!myValue.isConstant() || !otherValue.isConstant())
                return false;
            else
                return myValue.constant().stringValue().equals(otherValue.constant().stringValue());
        } else
        {
            return refined_Enums_ConstCase_constValue_Case(c);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getValueNoTransform())
            return switchType().isEnumDecl() ? switchType().memberFields(name) : lookupVariable(name);
        else
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Case clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Stmt clone()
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
}
