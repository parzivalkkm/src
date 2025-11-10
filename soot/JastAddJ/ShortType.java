// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.Type;

// Referenced classes of package soot.JastAddJ:
//            IntegralType, ASTNode, Opt, List, 
//            Modifiers, Access, BodyDecl, TypeDecl, 
//            Constant, NumericType, PrimitiveType

public class ShortType extends IntegralType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        narrowingConversionTo_TypeDecl_values = null;
        unaryNumericPromotion_computed = false;
        unaryNumericPromotion_value = null;
        boxed_computed = false;
        boxed_value = null;
        jvmName_computed = false;
        jvmName_value = null;
        getSootType_computed = false;
        getSootType_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ShortType clone()
        throws CloneNotSupportedException
    {
        ShortType node = (ShortType)super.clone();
        node.narrowingConversionTo_TypeDecl_values = null;
        node.unaryNumericPromotion_computed = false;
        node.unaryNumericPromotion_value = null;
        node.boxed_computed = false;
        node.boxed_value = null;
        node.jvmName_computed = false;
        node.jvmName_value = null;
        node.getSootType_computed = false;
        node.getSootType_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ShortType copy()
    {
        try
        {
            ShortType node = clone();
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

    public ShortType fullCopy()
    {
        ShortType tree = copy();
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

    public void toString(StringBuffer s)
    {
        s.append("short");
    }

    public ShortType()
    {
        unaryNumericPromotion_computed = false;
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
    }

    public ShortType(Modifiers p0, String p1, Opt p2, List p3)
    {
        unaryNumericPromotion_computed = false;
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public ShortType(Modifiers p0, Symbol p1, Opt p2, List p3)
    {
        unaryNumericPromotion_computed = false;
        boxed_computed = false;
        jvmName_computed = false;
        getSootType_computed = false;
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

    public Constant cast(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create((short)c.intValue());
    }

    public boolean narrowingConversionTo(TypeDecl type)
    {
        Object _parameters = type;
        if(narrowingConversionTo_TypeDecl_values == null)
            narrowingConversionTo_TypeDecl_values = new HashMap(4);
        if(narrowingConversionTo_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)narrowingConversionTo_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean narrowingConversionTo_TypeDecl_value = narrowingConversionTo_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            narrowingConversionTo_TypeDecl_values.put(_parameters, Boolean.valueOf(narrowingConversionTo_TypeDecl_value));
        return narrowingConversionTo_TypeDecl_value;
    }

    private boolean narrowingConversionTo_compute(TypeDecl type)
    {
        return type.isByte() || type.isChar();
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
        return typeInt();
    }

    public boolean isShort()
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl boxed()
    {
        if(boxed_computed)
            return boxed_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boxed_value = boxed_compute();
        if(isFinal && num == state().boundariesCrossed)
            boxed_computed = true;
        return boxed_value;
    }

    private TypeDecl boxed_compute()
    {
        return lookupType("java.lang", "Short");
    }

    public TypeDecl stringPromotion()
    {
        ASTNode.State state = state();
        return typeInt();
    }

    public String jvmName()
    {
        if(jvmName_computed)
            return jvmName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        jvmName_value = jvmName_compute();
        if(isFinal && num == state().boundariesCrossed)
            jvmName_computed = true;
        return jvmName_value;
    }

    private String jvmName_compute()
    {
        return "S";
    }

    public String primitiveClassName()
    {
        ASTNode.State state = state();
        return "Short";
    }

    public Type getSootType()
    {
        if(getSootType_computed)
            return getSootType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSootType_value = getSootType_compute();
        if(isFinal && num == state().boundariesCrossed)
            getSootType_computed = true;
        return getSootType_value;
    }

    private Type getSootType_compute()
    {
        return soot.ShortType.v();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile IntegralType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile NumericType clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile PrimitiveType fullCopy()
    {
        return fullCopy();
    }

    public volatile PrimitiveType copy()
    {
        return copy();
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

    protected Map narrowingConversionTo_TypeDecl_values;
    protected boolean unaryNumericPromotion_computed;
    protected TypeDecl unaryNumericPromotion_value;
    protected boolean boxed_computed;
    protected TypeDecl boxed_value;
    protected boolean jvmName_computed;
    protected String jvmName_value;
    protected boolean getSootType_computed;
    protected Type getSootType_value;
}
