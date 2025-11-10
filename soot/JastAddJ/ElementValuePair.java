// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementValuePair.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Map;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, ElementValue, MethodDecl, ElementConstantValue, 
//            ElementArrayValue, List, TypeDecl

public class ElementValuePair extends ASTNode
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

    public ElementValuePair clone()
        throws CloneNotSupportedException
    {
        ElementValuePair node = (ElementValuePair)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ElementValuePair copy()
    {
        try
        {
            ElementValuePair node = clone();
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

    public ElementValuePair fullCopy()
    {
        ElementValuePair tree = copy();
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

    public void typeCheck()
    {
        if(!type().commensurateWith(getElementValue()))
            error((new StringBuilder()).append("can not construct annotation with ").append(getName()).append(" = ").append(getElementValue().toString()).append("; ").append(type().typeName()).append(" is not commensurate with ").append(getElementValue().type().typeName()).toString());
    }

    public void toString(StringBuffer s)
    {
        s.append((new StringBuilder()).append(getName()).append(" = ").toString());
        getElementValue().toString(s);
    }

    public ElementValuePair()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ElementValuePair(String p0, ElementValue p1)
    {
        type_computed = false;
        setName(p0);
        setChild(p1, 0);
    }

    public ElementValuePair(Symbol p0, ElementValue p1)
    {
        type_computed = false;
        setName(p0);
        setChild(p1, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setName(String value)
    {
        tokenString_Name = value;
    }

    public void setName(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setName is only valid for String lexemes");
        } else
        {
            tokenString_Name = (String)symbol.value;
            Namestart = symbol.getStart();
            Nameend = symbol.getEnd();
            return;
        }
    }

    public String getName()
    {
        return tokenString_Name == null ? "" : tokenString_Name;
    }

    public void setElementValue(ElementValue node)
    {
        setChild(node, 0);
    }

    public ElementValue getElementValue()
    {
        return (ElementValue)getChild(0);
    }

    public ElementValue getElementValueNoTransform()
    {
        return (ElementValue)getChildNoTransform(0);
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
        Map methodMap = enclosingAnnotationDecl().localMethodsSignatureMap();
        MethodDecl method = (MethodDecl)methodMap.get((new StringBuilder()).append(getName()).append("()").toString());
        if(method != null)
            return method.type();
        else
            return unknownType();
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
    }

    public TypeDecl enclosingAnnotationDecl()
    {
        ASTNode.State state = state();
        TypeDecl enclosingAnnotationDecl_value = getParent().Define_TypeDecl_enclosingAnnotationDecl(this, null);
        return enclosingAnnotationDecl_value;
    }

    public ASTNode rewriteTo()
    {
        if(type().isArrayDecl() && (getElementValue() instanceof ElementConstantValue))
        {
            state().duringAnnotations++;
            ASTNode result = rewriteRule0();
            state().duringAnnotations--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private ElementValuePair rewriteRule0()
    {
        setElementValue(new ElementArrayValue((new List()).add(getElementValue())));
        return this;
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

    protected String tokenString_Name;
    public int Namestart;
    public int Nameend;
    protected boolean type_computed;
    protected TypeDecl type_value;
}
