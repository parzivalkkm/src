// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceType.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            TypeDecl, PrimitiveType, ASTNode, List, 
//            Modifiers, BodyDecl, Body, NullType

public abstract class ReferenceType extends TypeDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        narrowingConversionTo_TypeDecl_values = null;
        unboxed_computed = false;
        unboxed_value = null;
        jvmName_computed = false;
        jvmName_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ReferenceType clone()
        throws CloneNotSupportedException
    {
        ReferenceType node = (ReferenceType)super.clone();
        node.narrowingConversionTo_TypeDecl_values = null;
        node.unboxed_computed = false;
        node.unboxed_value = null;
        node.jvmName_computed = false;
        node.jvmName_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Value emitCastTo(Body b, Value v, TypeDecl type, ASTNode location)
    {
        if(this == type)
            return v;
        if(type instanceof PrimitiveType)
            return type.boxed().emitUnboxingOperation(b, emitCastTo(b, v, type.boxed(), location), location);
        else
            return super.emitCastTo(b, v, type, location);
    }

    public ReferenceType()
    {
        unboxed_computed = false;
        jvmName_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 1);
    }

    public ReferenceType(Modifiers p0, String p1, List p2)
    {
        unboxed_computed = false;
        jvmName_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    public ReferenceType(Modifiers p0, Symbol p1, List p2)
    {
        unboxed_computed = false;
        jvmName_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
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

    public void setBodyDeclList(List list)
    {
        setChild(list, 1);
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
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public boolean wideningConversionTo(TypeDecl type)
    {
        ASTNode.State state = state();
        return instanceOf(type);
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
        if(type.instanceOf(this))
            return true;
        if(isClassDecl() && !getModifiers().isFinal() && type.isInterfaceDecl())
            return true;
        if(isInterfaceDecl() && type.isClassDecl() && !type.getModifiers().isFinal())
            return true;
        if(isInterfaceDecl() && type.instanceOf(this))
            return true;
        if(fullName().equals("java.lang.Object") && type.isInterfaceDecl())
            return true;
        return isArrayDecl() && type.isArrayDecl() && elementType().instanceOf(type.elementType());
    }

    public boolean isReferenceType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isSupertypeOfNullType(NullType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isValidAnnotationMethodReturnType()
    {
        ASTNode.State state = state();
        if(isString())
            return true;
        if(fullName().equals("java.lang.Class"))
            return true;
        return erasure().fullName().equals("java.lang.Class");
    }

    public boolean unboxingConversionTo(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        return unboxed() == typeDecl;
    }

    public TypeDecl unboxed()
    {
        if(unboxed_computed)
            return unboxed_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unboxed_value = unboxed_compute();
        if(isFinal && num == state().boundariesCrossed)
            unboxed_computed = true;
        return unboxed_value;
    }

    private TypeDecl unboxed_compute()
    {
        if(packageName().equals("java.lang") && isTopLevelType())
        {
            String n = name();
            if(n.equals("Boolean"))
                return typeBoolean();
            if(n.equals("Byte"))
                return typeByte();
            if(n.equals("Character"))
                return typeChar();
            if(n.equals("Short"))
                return typeShort();
            if(n.equals("Integer"))
                return typeInt();
            if(n.equals("Long"))
                return typeLong();
            if(n.equals("Float"))
                return typeFloat();
            if(n.equals("Double"))
                return typeDouble();
        }
        return unknownType();
    }

    public TypeDecl unaryNumericPromotion()
    {
        ASTNode.State state = state();
        return ((TypeDecl) (!isNumericType() || isUnknown() ? this : unboxed().unaryNumericPromotion()));
    }

    public TypeDecl binaryNumericPromotion(TypeDecl type)
    {
        ASTNode.State state = state();
        return unboxed().binaryNumericPromotion(type);
    }

    public boolean isNumericType()
    {
        ASTNode.State state = state();
        return !unboxed().isUnknown() && unboxed().isNumericType();
    }

    public boolean isIntegralType()
    {
        ASTNode.State state = state();
        return !unboxed().isUnknown() && unboxed().isIntegralType();
    }

    public boolean isPrimitive()
    {
        ASTNode.State state = state();
        return !unboxed().isUnknown() && unboxed().isPrimitive();
    }

    public boolean isBoolean()
    {
        ASTNode.State state = state();
        return fullName().equals("java.lang.Boolean") && unboxed().isBoolean();
    }

    public boolean supertypeNullType(NullType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl stringPromotion()
    {
        ASTNode.State state = state();
        return typeObject();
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
        if(!isNestedType())
            return fullName();
        if(isAnonymous() || isLocalClass())
            return (new StringBuilder()).append(enclosingType().jvmName()).append("$").append(uniqueIndex()).append(name()).toString();
        else
            return (new StringBuilder()).append(enclosingType().jvmName()).append("$").append(name()).toString();
    }

    public String referenceClassFieldName()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append("class$").append(jvmName().replace('[', '$').replace('.', '$').replace(';', ' ').trim()).toString();
    }

    public TypeDecl typeBoolean()
    {
        ASTNode.State state = state();
        TypeDecl typeBoolean_value = getParent().Define_TypeDecl_typeBoolean(this, null);
        return typeBoolean_value;
    }

    public TypeDecl typeByte()
    {
        ASTNode.State state = state();
        TypeDecl typeByte_value = getParent().Define_TypeDecl_typeByte(this, null);
        return typeByte_value;
    }

    public TypeDecl typeChar()
    {
        ASTNode.State state = state();
        TypeDecl typeChar_value = getParent().Define_TypeDecl_typeChar(this, null);
        return typeChar_value;
    }

    public TypeDecl typeShort()
    {
        ASTNode.State state = state();
        TypeDecl typeShort_value = getParent().Define_TypeDecl_typeShort(this, null);
        return typeShort_value;
    }

    public TypeDecl typeInt()
    {
        ASTNode.State state = state();
        TypeDecl typeInt_value = getParent().Define_TypeDecl_typeInt(this, null);
        return typeInt_value;
    }

    public TypeDecl typeLong()
    {
        ASTNode.State state = state();
        TypeDecl typeLong_value = getParent().Define_TypeDecl_typeLong(this, null);
        return typeLong_value;
    }

    public TypeDecl typeFloat()
    {
        ASTNode.State state = state();
        TypeDecl typeFloat_value = getParent().Define_TypeDecl_typeFloat(this, null);
        return typeFloat_value;
    }

    public TypeDecl typeDouble()
    {
        ASTNode.State state = state();
        TypeDecl typeDouble_value = getParent().Define_TypeDecl_typeDouble(this, null);
        return typeDouble_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected Map narrowingConversionTo_TypeDecl_values;
    protected boolean unboxed_computed;
    protected TypeDecl unboxed_value;
    protected boolean jvmName_computed;
    protected String jvmName_value;
}
