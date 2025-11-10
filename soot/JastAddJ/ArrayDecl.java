// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.*;

// Referenced classes of package soot.JastAddJ:
//            ClassDecl, ArrayTypeAccess, ASTNode, Opt, 
//            List, Modifiers, Access, BodyDecl, 
//            TypeVariable, TypeDecl, ElementValue, Parameterization, 
//            ReferenceType

public class ArrayDecl extends ClassDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        accessibleFrom_TypeDecl_values = null;
        dimension_computed = false;
        elementType_computed = false;
        elementType_value = null;
        fullName_computed = false;
        fullName_value = null;
        typeName_computed = false;
        typeName_value = null;
        castingConversionTo_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        erasure_value = null;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        subtype_TypeDecl_values = null;
        jvmName_computed = false;
        jvmName_value = null;
        getSootClassDecl_computed = false;
        getSootClassDecl_value = null;
        getSootType_computed = false;
        getSootType_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ArrayDecl clone()
        throws CloneNotSupportedException
    {
        ArrayDecl node = (ArrayDecl)super.clone();
        node.accessibleFrom_TypeDecl_values = null;
        node.dimension_computed = false;
        node.elementType_computed = false;
        node.elementType_value = null;
        node.fullName_computed = false;
        node.fullName_value = null;
        node.typeName_computed = false;
        node.typeName_value = null;
        node.castingConversionTo_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.involvesTypeParameters_visited = -1;
        node.involvesTypeParameters_computed = false;
        node.involvesTypeParameters_initialized = false;
        node.erasure_computed = false;
        node.erasure_value = null;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.subtype_TypeDecl_values = null;
        node.jvmName_computed = false;
        node.jvmName_value = null;
        node.getSootClassDecl_computed = false;
        node.getSootClassDecl_value = null;
        node.getSootType_computed = false;
        node.getSootType_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayDecl copy()
    {
        try
        {
            ArrayDecl node = clone();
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

    public ArrayDecl fullCopy()
    {
        ArrayDecl tree = copy();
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

    public Access createQualifiedAccess()
    {
        return new ArrayTypeAccess(componentType().createQualifiedAccess());
    }

    public Access substitute(Parameterization parTypeDecl)
    {
        return new ArrayTypeAccess(componentType().substitute(parTypeDecl));
    }

    public Access substituteReturnType(Parameterization parTypeDecl)
    {
        return new ArrayTypeAccess(componentType().substituteReturnType(parTypeDecl));
    }

    public ArrayDecl()
    {
        dimension_computed = false;
        elementType_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
    }

    public ArrayDecl(Modifiers p0, String p1, Opt p2, List p3, List p4)
    {
        dimension_computed = false;
        elementType_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    public ArrayDecl(Modifiers p0, Symbol p1, Opt p2, List p3, List p4)
    {
        dimension_computed = false;
        elementType_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        jvmName_computed = false;
        getSootClassDecl_computed = false;
        getSootType_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    protected int numChildren()
    {
        return 4;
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

    public void setImplementsList(List list)
    {
        setChild(list, 2);
    }

    public int getNumImplements()
    {
        return getImplementsList().getNumChild();
    }

    public int getNumImplementsNoTransform()
    {
        return getImplementsListNoTransform().getNumChildNoTransform();
    }

    public Access getImplements(int i)
    {
        return (Access)getImplementsList().getChild(i);
    }

    public void addImplements(Access node)
    {
        List list = parent != null && state != null ? getImplementsList() : getImplementsListNoTransform();
        list.addChild(node);
    }

    public void addImplementsNoTransform(Access node)
    {
        List list = getImplementsListNoTransform();
        list.addChild(node);
    }

    public void setImplements(Access node, int i)
    {
        List list = getImplementsList();
        list.setChild(node, i);
    }

    public List getImplementss()
    {
        return getImplementsList();
    }

    public List getImplementssNoTransform()
    {
        return getImplementsListNoTransform();
    }

    public List getImplementsList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getImplementsListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 3);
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
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    private boolean refined_TypeConversion_ArrayDecl_castingConversionTo_TypeDecl(TypeDecl type)
    {
        if(type.isArrayDecl())
        {
            TypeDecl SC = componentType();
            TypeDecl TC = type.componentType();
            if(SC.isPrimitiveType() && TC.isPrimitiveType() && SC == TC)
                return true;
            if(SC.isReferenceType() && TC.isReferenceType())
                return SC.castingConversionTo(TC);
            else
                return false;
        }
        if(type.isClassDecl())
            return type.isObject();
        if(type.isInterfaceDecl())
            return type == typeSerializable() || type == typeCloneable();
        else
            return super.castingConversionTo(type);
    }

    public boolean accessibleFrom(TypeDecl type)
    {
        Object _parameters = type;
        if(accessibleFrom_TypeDecl_values == null)
            accessibleFrom_TypeDecl_values = new HashMap(4);
        if(accessibleFrom_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)accessibleFrom_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean accessibleFrom_TypeDecl_value = accessibleFrom_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            accessibleFrom_TypeDecl_values.put(_parameters, Boolean.valueOf(accessibleFrom_TypeDecl_value));
        return accessibleFrom_TypeDecl_value;
    }

    private boolean accessibleFrom_compute(TypeDecl type)
    {
        return elementType().accessibleFrom(type);
    }

    public int dimension()
    {
        if(dimension_computed)
            return dimension_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        dimension_value = dimension_compute();
        if(isFinal && num == state().boundariesCrossed)
            dimension_computed = true;
        return dimension_value;
    }

    private int dimension_compute()
    {
        return componentType().dimension() + 1;
    }

    public TypeDecl elementType()
    {
        if(elementType_computed)
            return elementType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        elementType_value = elementType_compute();
        if(isFinal && num == state().boundariesCrossed)
            elementType_computed = true;
        return elementType_value;
    }

    private TypeDecl elementType_compute()
    {
        return componentType().elementType();
    }

    public String name()
    {
        ASTNode.State state = state();
        return fullName();
    }

    public String fullName()
    {
        if(fullName_computed)
            return fullName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        fullName_value = fullName_compute();
        if(isFinal && num == state().boundariesCrossed)
            fullName_computed = true;
        return fullName_value;
    }

    private String fullName_compute()
    {
        return getID();
    }

    public String typeName()
    {
        if(typeName_computed)
            return typeName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeName_value = typeName_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeName_computed = true;
        return typeName_value;
    }

    private String typeName_compute()
    {
        return (new StringBuilder()).append(componentType().typeName()).append("[]").toString();
    }

    public boolean castingConversionTo(TypeDecl type)
    {
        Object _parameters = type;
        if(castingConversionTo_TypeDecl_values == null)
            castingConversionTo_TypeDecl_values = new HashMap(4);
        if(castingConversionTo_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)castingConversionTo_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean castingConversionTo_TypeDecl_value = castingConversionTo_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            castingConversionTo_TypeDecl_values.put(_parameters, Boolean.valueOf(castingConversionTo_TypeDecl_value));
        return castingConversionTo_TypeDecl_value;
    }

    private boolean castingConversionTo_compute(TypeDecl type)
    {
        TypeDecl S = this;
        TypeDecl T = type;
        if(T instanceof TypeVariable)
        {
            TypeVariable t = (TypeVariable)T;
            if(!type.isReferenceType())
                return false;
            if(t.getNumTypeBound() == 0)
                return true;
            for(int i = 0; i < t.getNumTypeBound(); i++)
            {
                TypeDecl bound = t.getTypeBound(i).type();
                if(bound.isObject() || bound == typeSerializable() || bound == typeCloneable())
                    return true;
                if(bound.isTypeVariable() && castingConversionTo(bound))
                    return true;
                if(bound.isArrayDecl() && castingConversionTo(bound))
                    return true;
            }

            return false;
        } else
        {
            return refined_TypeConversion_ArrayDecl_castingConversionTo_TypeDecl(type);
        }
    }

    public boolean isArrayDecl()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean instanceOf(TypeDecl type)
    {
        Object _parameters = type;
        if(instanceOf_TypeDecl_values == null)
            instanceOf_TypeDecl_values = new HashMap(4);
        if(instanceOf_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)instanceOf_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean instanceOf_TypeDecl_value = instanceOf_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            instanceOf_TypeDecl_values.put(_parameters, Boolean.valueOf(instanceOf_TypeDecl_value));
        return instanceOf_TypeDecl_value;
    }

    private boolean instanceOf_compute(TypeDecl type)
    {
        return subtype(type);
    }

    public boolean isSupertypeOfArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(type.elementType().isPrimitive() && elementType().isPrimitive())
            return type.dimension() == dimension() && type.elementType() == elementType();
        else
            return type.componentType().instanceOf(componentType());
    }

    public boolean isValidAnnotationMethodReturnType()
    {
        ASTNode.State state = state();
        return componentType().isValidAnnotationMethodReturnType();
    }

    public boolean commensurateWith(ElementValue value)
    {
        ASTNode.State state = state();
        return value.commensurateWithArrayDecl(this);
    }

    public boolean involvesTypeParameters()
    {
        if(involvesTypeParameters_computed)
            return involvesTypeParameters_value;
        ASTNode.State state = state();
        if(!involvesTypeParameters_initialized)
        {
            involvesTypeParameters_initialized = true;
            involvesTypeParameters_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                involvesTypeParameters_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_involvesTypeParameters_value = involvesTypeParameters_compute();
                if(new_involvesTypeParameters_value != involvesTypeParameters_value)
                    state.CHANGE = true;
                involvesTypeParameters_value = new_involvesTypeParameters_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                involvesTypeParameters_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                involvesTypeParameters_compute();
                state.RESET_CYCLE = false;
                involvesTypeParameters_computed = false;
                involvesTypeParameters_initialized = false;
            }
            state.IN_CIRCLE = false;
            return involvesTypeParameters_value;
        }
        if(involvesTypeParameters_visited != state.CIRCLE_INDEX)
        {
            involvesTypeParameters_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                involvesTypeParameters_computed = false;
                involvesTypeParameters_initialized = false;
                involvesTypeParameters_visited = -1;
                return involvesTypeParameters_value;
            }
            boolean new_involvesTypeParameters_value = involvesTypeParameters_compute();
            if(new_involvesTypeParameters_value != involvesTypeParameters_value)
                state.CHANGE = true;
            involvesTypeParameters_value = new_involvesTypeParameters_value;
            return involvesTypeParameters_value;
        } else
        {
            return involvesTypeParameters_value;
        }
    }

    private boolean involvesTypeParameters_compute()
    {
        return componentType().involvesTypeParameters();
    }

    public TypeDecl erasure()
    {
        if(erasure_computed)
            return erasure_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        erasure_value = erasure_compute();
        if(isFinal && num == state().boundariesCrossed)
            erasure_computed = true;
        return erasure_value;
    }

    private TypeDecl erasure_compute()
    {
        return componentType().erasure().arrayType();
    }

    public boolean usesTypeVariable()
    {
        if(usesTypeVariable_computed)
            return usesTypeVariable_value;
        ASTNode.State state = state();
        if(!usesTypeVariable_initialized)
        {
            usesTypeVariable_initialized = true;
            usesTypeVariable_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                usesTypeVariable_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_usesTypeVariable_value = usesTypeVariable_compute();
                if(new_usesTypeVariable_value != usesTypeVariable_value)
                    state.CHANGE = true;
                usesTypeVariable_value = new_usesTypeVariable_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                usesTypeVariable_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                usesTypeVariable_compute();
                state.RESET_CYCLE = false;
                usesTypeVariable_computed = false;
                usesTypeVariable_initialized = false;
            }
            state.IN_CIRCLE = false;
            return usesTypeVariable_value;
        }
        if(usesTypeVariable_visited != state.CIRCLE_INDEX)
        {
            usesTypeVariable_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                usesTypeVariable_computed = false;
                usesTypeVariable_initialized = false;
                usesTypeVariable_visited = -1;
                return usesTypeVariable_value;
            }
            boolean new_usesTypeVariable_value = usesTypeVariable_compute();
            if(new_usesTypeVariable_value != usesTypeVariable_value)
                state.CHANGE = true;
            usesTypeVariable_value = new_usesTypeVariable_value;
            return usesTypeVariable_value;
        } else
        {
            return usesTypeVariable_value;
        }
    }

    private boolean usesTypeVariable_compute()
    {
        return elementType().usesTypeVariable();
    }

    public boolean subtype(TypeDecl type)
    {
        Object _parameters = type;
        if(subtype_TypeDecl_values == null)
            subtype_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(subtype_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = subtype_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            subtype_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_subtype_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_subtype_TypeDecl_value = subtype_compute(type);
                if(new_subtype_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_subtype_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                subtype_TypeDecl_values.put(_parameters, Boolean.valueOf(new_subtype_TypeDecl_value));
            } else
            {
                subtype_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                subtype_compute(type);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_subtype_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_subtype_TypeDecl_value = subtype_compute(type);
            if(state.RESET_CYCLE)
                subtype_TypeDecl_values.remove(_parameters);
            else
            if(new_subtype_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_subtype_TypeDecl_value);
            }
            return new_subtype_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean subtype_compute(TypeDecl type)
    {
        return type.supertypeArrayDecl(this);
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(type.elementType().isPrimitive() && elementType().isPrimitive())
            return type.dimension() == dimension() && type.elementType() == elementType();
        else
            return type.componentType().subtype(componentType());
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
        StringBuffer dim = new StringBuffer();
        for(int i = 0; i < dimension(); i++)
            dim.append("[");

        if(elementType().isReferenceType())
            return (new StringBuilder()).append(dim.toString()).append("L").append(elementType().jvmName()).append(";").toString();
        else
            return (new StringBuilder()).append(dim.toString()).append(elementType().jvmName()).toString();
    }

    public String referenceClassFieldName()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append("array").append(jvmName().replace('[', '$').replace('.', '$').replace(';', ' ').trim()).toString();
    }

    public SootClass getSootClassDecl()
    {
        if(getSootClassDecl_computed)
            return getSootClassDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSootClassDecl_value = getSootClassDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            getSootClassDecl_computed = true;
        return getSootClassDecl_value;
    }

    private SootClass getSootClassDecl_compute()
    {
        return typeObject().getSootClassDecl();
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
        return ArrayType.v(elementType().getSootType(), dimension());
    }

    public boolean isReifiable()
    {
        ASTNode.State state = state();
        return elementType().isReifiable();
    }

    public TypeDecl typeSerializable()
    {
        ASTNode.State state = state();
        TypeDecl typeSerializable_value = getParent().Define_TypeDecl_typeSerializable(this, null);
        return typeSerializable_value;
    }

    public TypeDecl typeCloneable()
    {
        ASTNode.State state = state();
        TypeDecl typeCloneable_value = getParent().Define_TypeDecl_typeCloneable(this, null);
        return typeCloneable_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ClassDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile ClassDecl copy()
    {
        return copy();
    }

    public volatile ClassDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ReferenceType clone()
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

    protected Map accessibleFrom_TypeDecl_values;
    protected boolean dimension_computed;
    protected int dimension_value;
    protected boolean elementType_computed;
    protected TypeDecl elementType_value;
    protected boolean fullName_computed;
    protected String fullName_value;
    protected boolean typeName_computed;
    protected String typeName_value;
    protected Map castingConversionTo_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
    protected int involvesTypeParameters_visited;
    protected boolean involvesTypeParameters_computed;
    protected boolean involvesTypeParameters_initialized;
    protected boolean involvesTypeParameters_value;
    protected boolean erasure_computed;
    protected TypeDecl erasure_value;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected Map subtype_TypeDecl_values;
    protected boolean jvmName_computed;
    protected String jvmName_value;
    protected boolean getSootClassDecl_computed;
    protected SootClass getSootClassDecl_value;
    protected boolean getSootType_computed;
    protected Type getSootType_value;
}
