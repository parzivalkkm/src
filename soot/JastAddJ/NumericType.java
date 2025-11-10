// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            PrimitiveType, FloatingPointType, ASTNode, Opt, 
//            List, Modifiers, Access, BodyDecl, 
//            TypeDecl, Body

public abstract class NumericType extends PrimitiveType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        unaryNumericPromotion_computed = false;
        unaryNumericPromotion_value = null;
        binaryNumericPromotion_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public NumericType clone()
        throws CloneNotSupportedException
    {
        NumericType node = (NumericType)super.clone();
        node.unaryNumericPromotion_computed = false;
        node.unaryNumericPromotion_value = null;
        node.binaryNumericPromotion_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Value emitCastTo(Body b, Value v, TypeDecl type, ASTNode location)
    {
        if(type.isUnknown())
            throw new Error("Trying to cast to Unknown");
        if(type == this)
            return v;
        if((isLong() || (this instanceof FloatingPointType)) && type.isIntegralType())
        {
            v = b.newCastExpr(asImmediate(b, v), typeInt().getSootType(), location);
            return typeInt().emitCastTo(b, v, type, location);
        }
        if(type instanceof NumericType)
            return b.newCastExpr(asImmediate(b, v), type.getSootType(), location);
        if(!type.isNumericType())
            return emitCastTo(b, v, boxed(), location);
        else
            return boxed().emitBoxingOperation(b, emitCastTo(b, v, type.unboxed(), location), location);
    }

    public NumericType()
    {
        unaryNumericPromotion_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
    }

    public NumericType(Modifiers p0, String p1, Opt p2, List p3)
    {
        unaryNumericPromotion_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public NumericType(Modifiers p0, Symbol p1, Opt p2, List p3)
    {
        unaryNumericPromotion_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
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

    public void setSuperClassAccessOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasSuperClassAccess()
    {
        return getSuperClassAccessOpt().getNumChild() != 0;
    }

    public Access getSuperClassAccess()
    {
        return (Access)getSuperClassAccessOpt().getChild(0);
    }

    public void setSuperClassAccess(Access node)
    {
        getSuperClassAccessOpt().setChild(node, 0);
    }

    public Opt getSuperClassAccessOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getSuperClassAccessOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 2);
    }

    public int getNumBodyDecl()
    {
        return getBodyDeclList().getNumChild();
    }

    public int getNumBodyDeclNoTransform()
    {
        return getBodyDeclListNoTransform().getNumChildNoTransform();
    }

    public BodyDecl getBodyDecl(int i)
    {
        return (BodyDecl)getBodyDeclList().getChild(i);
    }

    public void addBodyDecl(BodyDecl node)
    {
        List list = parent != null && state != null ? getBodyDeclList() : getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void addBodyDeclNoTransform(BodyDecl node)
    {
        List list = getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void setBodyDecl(BodyDecl node, int i)
    {
        List list = getBodyDeclList();
        list.setChild(node, i);
    }

    public List getBodyDecls()
    {
        return getBodyDeclList();
    }

    public List getBodyDeclsNoTransform()
    {
        return getBodyDeclListNoTransform();
    }

    public List getBodyDeclList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    private TypeDecl refined_NumericPromotion_NumericType_binaryNumericPromotion_TypeDecl(TypeDecl type)
    {
        if(!type.isNumericType())
            return unknownType();
        else
            return unaryNumericPromotion().instanceOf(type) ? type : unaryNumericPromotion();
    }

    public TypeDecl unaryNumericPromotion()
    {
        if(unaryNumericPromotion_computed)
            return unaryNumericPromotion_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unaryNumericPromotion_value = unaryNumericPromotion_compute();
        if(isFinal && num == state().boundariesCrossed)
            unaryNumericPromotion_computed = true;
        return unaryNumericPromotion_value;
    }

    private TypeDecl unaryNumericPromotion_compute()
    {
        return this;
    }

    public TypeDecl binaryNumericPromotion(TypeDecl type)
    {
        Object _parameters = type;
        if(binaryNumericPromotion_TypeDecl_values == null)
            binaryNumericPromotion_TypeDecl_values = new HashMap(4);
        if(binaryNumericPromotion_TypeDecl_values.containsKey(_parameters))
            return (TypeDecl)binaryNumericPromotion_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl binaryNumericPromotion_TypeDecl_value = binaryNumericPromotion_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            binaryNumericPromotion_TypeDecl_values.put(_parameters, binaryNumericPromotion_TypeDecl_value);
        return binaryNumericPromotion_TypeDecl_value;
    }

    private TypeDecl binaryNumericPromotion_compute(TypeDecl type)
    {
        if(type.isReferenceType())
            type = type.unboxed();
        return refined_NumericPromotion_NumericType_binaryNumericPromotion_TypeDecl(type);
    }

    public boolean isNumericType()
    {
        ASTNode.State state = state();
        return true;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile PrimitiveType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile TypeDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean unaryNumericPromotion_computed;
    protected TypeDecl unaryNumericPromotion_value;
    protected Map binaryNumericPromotion_TypeDecl_values;
}
