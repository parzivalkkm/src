// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementConstantValue.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Collection;
import soot.tagkit.*;

// Referenced classes of package soot.JastAddJ:
//            ElementValue, ASTNode, Expr, EnumConstant, 
//            TypeDecl, Variable, Constant, Annotation, 
//            NameType

public class ElementConstantValue extends ElementValue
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

    public ElementConstantValue clone()
        throws CloneNotSupportedException
    {
        ElementConstantValue node = (ElementConstantValue)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ElementConstantValue copy()
    {
        try
        {
            ElementConstantValue node = clone();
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

    public ElementConstantValue fullCopy()
    {
        ElementConstantValue tree = copy();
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
        if(enclosingAnnotationDecl().fullName().equals("java.lang.annotation.Target"))
        {
            Variable v = getExpr().varDecl();
            if(v != null && v.hostType().fullName().equals("java.lang.annotation.ElementType") && lookupElementTypeValue(v.name()) != this)
                error("repeated annotation target");
        }
    }

    public void toString(StringBuffer s)
    {
        getExpr().toString(s);
    }

    public void appendAsAttributeTo(Collection list, String name)
    {
        if(getExpr().isConstant() && !getExpr().type().isEnumDecl())
        {
            char kind = getExpr().type().isString() ? 's' : getExpr().type().typeDescriptor().charAt(0);
            TypeDecl type = getExpr().type();
            if(type.isLong())
                list.add(new AnnotationLongElem(getExpr().constant().longValue(), kind, name));
            else
            if(type.isDouble())
                list.add(new AnnotationDoubleElem(getExpr().constant().doubleValue(), kind, name));
            else
            if(type.isFloat())
                list.add(new AnnotationFloatElem(getExpr().constant().floatValue(), kind, name));
            else
            if(type.isString())
                list.add(new AnnotationStringElem(getExpr().constant().stringValue(), kind, name));
            else
            if(type.isIntegralType())
                list.add(new AnnotationIntElem(getExpr().constant().intValue(), kind, name));
            else
            if(type().isBoolean())
                list.add(new AnnotationBooleanElem(getExpr().constant().booleanValue(), kind, name));
            else
                throw new UnsupportedOperationException((new StringBuilder()).append("Unsupported attribute constant type ").append(type.typeName()).toString());
        } else
        if(getExpr().isClassAccess())
        {
            list.add(new AnnotationClassElem(getExpr().type().typeDescriptor(), 'c', name));
        } else
        {
            Variable v = getExpr().varDecl();
            if(v == null)
                throw new Error("Expected Enumeration constant");
            list.add(new AnnotationEnumElem(v.type().typeDescriptor(), v.name(), 'e', name));
        }
    }

    public ElementConstantValue()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ElementConstantValue(Expr p0)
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

    public void setExpr(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(0);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public boolean validTarget(Annotation a)
    {
        ASTNode.State state = state();
        Variable v = getExpr().varDecl();
        if(v == null)
            return true;
        else
            return v.hostType().fullName().equals("java.lang.annotation.ElementType") && a.mayUseAnnotationTarget(v.name());
    }

    public ElementValue definesElementTypeValue(String name)
    {
        ASTNode.State state = state();
        Variable v = getExpr().varDecl();
        if(v != null && v.hostType().fullName().equals("java.lang.annotation.ElementType") && v.name().equals(name))
            return this;
        else
            return null;
    }

    public boolean hasValue(String s)
    {
        ASTNode.State state = state();
        return getExpr().type().isString() && getExpr().isConstant() && getExpr().constant().stringValue().equals(s);
    }

    public boolean commensurateWithTypeDecl(TypeDecl type)
    {
        ASTNode.State state = state();
        Expr v = getExpr();
        if(!v.type().assignConversionTo(type, v))
            return false;
        if((type.isPrimitive() || type.isString()) && !v.isConstant())
            return false;
        if(v.type().isNull())
            return false;
        if(type.fullName().equals("java.lang.Class") && !v.isClassAccess())
            return false;
        return !type.isEnumDecl() || v.varDecl() != null && (v.varDecl() instanceof EnumConstant);
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return getExpr().type();
    }

    public ElementValue lookupElementTypeValue(String name)
    {
        ASTNode.State state = state();
        ElementValue lookupElementTypeValue_String_value = getParent().Define_ElementValue_lookupElementTypeValue(this, null, name);
        return lookupElementTypeValue_String_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getExprNoTransform())
            return NameType.AMBIGUOUS_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        if(caller == getExprNoTransform())
            return enclosingAnnotationDecl().typeName();
        else
            return getParent().Define_String_methodHost(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ElementValue clone()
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
