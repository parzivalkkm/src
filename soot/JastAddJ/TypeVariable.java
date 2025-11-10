// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVariable.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ReferenceType, MethodDecl, WildcardType, WildcardExtendsType, 
//            WildcardSuperType, ASTNode, List, Modifiers, 
//            BodyDecl, Access, InterfaceDecl, FieldDeclaration, 
//            SimpleSet, TypeDecl, TypeAccess, Parameterization, 
//            ArrayDecl, ClassDecl, NameType

public class TypeVariable extends ReferenceType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        toInterface_computed = false;
        toInterface_value = null;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        memberFields_String_values = null;
        castingConversionTo_TypeDecl_values = null;
        erasure_computed = false;
        erasure_value = null;
        fullName_computed = false;
        fullName_value = null;
        lubType_computed = false;
        lubType_value = null;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        accessibleFrom_TypeDecl_values = null;
        typeName_computed = false;
        typeName_value = null;
        sameStructure_TypeDecl_values = null;
        subtype_TypeDecl_values = null;
        getSubstitutedTypeBound_int_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public TypeVariable clone()
        throws CloneNotSupportedException
    {
        TypeVariable node = (TypeVariable)super.clone();
        node.toInterface_computed = false;
        node.toInterface_value = null;
        node.involvesTypeParameters_visited = -1;
        node.involvesTypeParameters_computed = false;
        node.involvesTypeParameters_initialized = false;
        node.memberFields_String_values = null;
        node.castingConversionTo_TypeDecl_values = null;
        node.erasure_computed = false;
        node.erasure_value = null;
        node.fullName_computed = false;
        node.fullName_value = null;
        node.lubType_computed = false;
        node.lubType_value = null;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.accessibleFrom_TypeDecl_values = null;
        node.typeName_computed = false;
        node.typeName_value = null;
        node.sameStructure_TypeDecl_values = null;
        node.subtype_TypeDecl_values = null;
        node.getSubstitutedTypeBound_int_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public TypeVariable copy()
    {
        try
        {
            TypeVariable node = clone();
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

    public TypeVariable fullCopy()
    {
        TypeVariable tree = copy();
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
        if(extractSingleType(lookupType(name())) != this)
            error((new StringBuilder()).append("*** Semantic Error: type variable ").append(name()).append(" is multiply declared").toString());
    }

    public void typeCheck()
    {
        if(!getTypeBound(0).type().isTypeVariable() && !getTypeBound(0).type().isClassDecl() && !getTypeBound(0).type().isInterfaceDecl())
            error((new StringBuilder()).append("the first type bound must be either a type variable, or a class or interface type which ").append(getTypeBound(0).type().fullName()).append(" is not").toString());
        for(int i = 1; i < getNumTypeBound(); i++)
            if(!getTypeBound(i).type().isInterfaceDecl())
                error((new StringBuilder()).append("type bound ").append(i).append(" must be an interface type which ").append(getTypeBound(i).type().fullName()).append(" is not").toString());

        HashSet typeSet = new HashSet();
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            TypeDecl type = getTypeBound(i).type();
            TypeDecl erasure = type.erasure();
            if(typeSet.contains(erasure))
                if(type != erasure)
                    error((new StringBuilder()).append("the erasure ").append(erasure.fullName()).append(" of typebound ").append(getTypeBound(i)).append(" is multiply declared in ").append(this).toString());
                else
                    error((new StringBuilder()).append(type.fullName()).append(" is multiply declared").toString());
            typeSet.add(erasure);
        }

        for(int i = 0; i < getNumTypeBound(); i++)
        {
            TypeDecl type = getTypeBound(i).type();
            for(Iterator iter = type.methodsIterator(); iter.hasNext();)
            {
                MethodDecl m = (MethodDecl)iter.next();
                int j = i + 1;
                while(j < getNumTypeBound()) 
                {
                    TypeDecl destType = getTypeBound(j).type();
                    Iterator destIter = destType.memberMethods(m.name()).iterator();
                    do
                    {
                        if(!destIter.hasNext())
                            break;
                        MethodDecl n = (MethodDecl)destIter.next();
                        if(m.sameSignature(n) && m.type() != n.type())
                            error((new StringBuilder()).append("the two bounds, ").append(type.name()).append(" and ").append(destType.name()).append(", in type variable ").append(name()).append(" have a method ").append(m.signature()).append(" with conflicting return types ").append(m.type().name()).append(" and ").append(n.type().name()).toString());
                    } while(true);
                    j++;
                }
            }

        }

    }

    public Access substitute(Parameterization parTypeDecl)
    {
        if(parTypeDecl.isRawType())
            return erasure().createBoundAccess();
        else
            return parTypeDecl.substitute(this).createBoundAccess();
    }

    public Access substituteReturnType(Parameterization parTypeDecl)
    {
        if(parTypeDecl.isRawType())
            return erasure().createBoundAccess();
        TypeDecl typeDecl = parTypeDecl.substitute(this);
        if(typeDecl instanceof WildcardType)
            return createBoundAccess();
        if(typeDecl instanceof WildcardExtendsType)
            if(typeDecl.instanceOf(this))
                return ((WildcardExtendsType)typeDecl).extendsType().createBoundAccess();
            else
                return createBoundAccess();
        if(typeDecl instanceof WildcardSuperType)
            return createBoundAccess();
        else
            return typeDecl.createBoundAccess();
    }

    public Access substituteParameterType(Parameterization parTypeDecl)
    {
        if(parTypeDecl.isRawType())
            return erasure().createBoundAccess();
        TypeDecl typeDecl = parTypeDecl.substitute(this);
        if(typeDecl instanceof WildcardType)
            return typeNull().createQualifiedAccess();
        if(typeDecl instanceof WildcardExtendsType)
            return typeNull().createQualifiedAccess();
        if(typeDecl instanceof WildcardSuperType)
            return ((WildcardSuperType)typeDecl).superType().createBoundAccess();
        else
            return typeDecl.createBoundAccess();
    }

    public Access createQualifiedAccess()
    {
        return createBoundAccess();
    }

    public void toString(StringBuffer s)
    {
        s.append(name());
        if(getNumTypeBound() > 0)
        {
            s.append(" extends ");
            s.append(getTypeBound(0).type().fullName());
            for(int i = 1; i < getNumTypeBound(); i++)
            {
                s.append(" & ");
                s.append(getTypeBound(i).type().fullName());
            }

        }
    }

    public TypeVariable()
    {
        toInterface_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        fullName_computed = false;
        lubType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        typeName_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new soot.JastAddJ.List(), 1);
        setChild(new soot.JastAddJ.List(), 2);
    }

    public TypeVariable(Modifiers p0, String p1, soot.JastAddJ.List p2, soot.JastAddJ.List p3)
    {
        toInterface_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        fullName_computed = false;
        lubType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        typeName_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public TypeVariable(Modifiers p0, Symbol p1, soot.JastAddJ.List p2, soot.JastAddJ.List p3)
    {
        toInterface_computed = false;
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        fullName_computed = false;
        lubType_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        typeName_computed = false;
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
        return true;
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

    public void setBodyDeclList(soot.JastAddJ.List list)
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
        soot.JastAddJ.List list = parent != null && state != null ? getBodyDeclList() : getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void addBodyDeclNoTransform(BodyDecl node)
    {
        soot.JastAddJ.List list = getBodyDeclListNoTransform();
        list.addChild(node);
    }

    public void setBodyDecl(BodyDecl node, int i)
    {
        soot.JastAddJ.List list = getBodyDeclList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getBodyDecls()
    {
        return getBodyDeclList();
    }

    public soot.JastAddJ.List getBodyDeclsNoTransform()
    {
        return getBodyDeclListNoTransform();
    }

    public soot.JastAddJ.List getBodyDeclList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(1);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getBodyDeclListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(1);
    }

    public void setTypeBoundList(soot.JastAddJ.List list)
    {
        setChild(list, 2);
    }

    public int getNumTypeBound()
    {
        return getTypeBoundList().getNumChild();
    }

    public int getNumTypeBoundNoTransform()
    {
        return getTypeBoundListNoTransform().getNumChildNoTransform();
    }

    public Access getTypeBound(int i)
    {
        return (Access)getTypeBoundList().getChild(i);
    }

    public void addTypeBound(Access node)
    {
        soot.JastAddJ.List list = parent != null && state != null ? getTypeBoundList() : getTypeBoundListNoTransform();
        list.addChild(node);
    }

    public void addTypeBoundNoTransform(Access node)
    {
        soot.JastAddJ.List list = getTypeBoundListNoTransform();
        list.addChild(node);
    }

    public void setTypeBound(Access node, int i)
    {
        soot.JastAddJ.List list = getTypeBoundList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getTypeBounds()
    {
        return getTypeBoundList();
    }

    public soot.JastAddJ.List getTypeBoundsNoTransform()
    {
        return getTypeBoundListNoTransform();
    }

    public soot.JastAddJ.List getTypeBoundList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(2);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getTypeBoundListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(2);
    }

    public TypeDecl toInterface()
    {
        if(toInterface_computed)
        {
            return toInterface_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            toInterface_value = toInterface_compute();
            toInterface_value.setParent(this);
            toInterface_value.is$Final = true;
            toInterface_computed = true;
            return toInterface_value;
        }
    }

    private TypeDecl toInterface_compute()
    {
        InterfaceDecl ITj = new InterfaceDecl();
        ITj.setID((new StringBuilder()).append("ITj_").append(hashCode()).toString());
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            TypeDecl bound = getTypeBound(i).type();
            for(int j = 0; j < bound.getNumBodyDecl(); j++)
            {
                BodyDecl bd = bound.getBodyDecl(j);
                if(bd instanceof FieldDeclaration)
                {
                    FieldDeclaration fd = (FieldDeclaration)bd.fullCopy();
                    if(fd.isPublic())
                        ITj.addBodyDecl(fd);
                    continue;
                }
                if(!(bd instanceof MethodDecl))
                    continue;
                MethodDecl md = (MethodDecl)bd;
                if(md.isPublic())
                    ITj.addBodyDecl(md.fullCopy());
            }

        }

        return ITj;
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
        return true;
    }

    public TypeDecl lowerBound()
    {
        ASTNode.State state = state();
        return getTypeBound(0).type();
    }

    public Collection memberMethods(String name)
    {
        ASTNode.State state = state();
        Collection list = new HashSet();
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            MethodDecl decl;
            for(Iterator iter = getTypeBound(i).type().memberMethods(name).iterator(); iter.hasNext(); list.add(decl))
                decl = (MethodDecl)iter.next();

        }

        return list;
    }

    public SimpleSet memberFields(String name)
    {
        Object _parameters = name;
        if(memberFields_String_values == null)
            memberFields_String_values = new HashMap(4);
        if(memberFields_String_values.containsKey(_parameters))
            return (SimpleSet)memberFields_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet memberFields_String_value = memberFields_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            memberFields_String_values.put(_parameters, memberFields_String_value);
        return memberFields_String_value;
    }

    private SimpleSet memberFields_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            for(Iterator iter = getTypeBound(i).type().memberFields(name).iterator(); iter.hasNext();)
            {
                FieldDeclaration decl = (FieldDeclaration)iter.next();
                set = set.add(decl);
            }

        }

        return set;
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
        if(!type.isReferenceType())
            return false;
        if(getNumTypeBound() == 0)
            return true;
        for(int i = 0; i < getNumTypeBound(); i++)
            if(getTypeBound(i).type().castingConversionTo(type))
                return true;

        return false;
    }

    public boolean isNestedType()
    {
        ASTNode.State state = state();
        return false;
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
        return getTypeBound(0).type().erasure();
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
        if(getParent().getParent() instanceof TypeDecl)
        {
            TypeDecl typeDecl = (TypeDecl)getParent().getParent();
            return (new StringBuilder()).append(typeDecl.fullName()).append("@").append(name()).toString();
        } else
        {
            return super.fullName();
        }
    }

    public boolean sameSignature(Access a)
    {
        ASTNode.State state = state();
        return a.type() == this;
    }

    public TypeDecl lubType()
    {
        if(lubType_computed)
            return lubType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        lubType_value = lubType_compute();
        if(isFinal && num == state().boundariesCrossed)
            lubType_computed = true;
        return lubType_value;
    }

    private TypeDecl lubType_compute()
    {
        ArrayList list = new ArrayList();
        for(int i = 0; i < getNumTypeBound(); i++)
            list.add(getTypeBound(i).type());

        return lookupLUBType(list);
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
        return true;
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
        return true;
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
        return name();
    }

    public boolean isTypeVariable()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypeWildcard(WildcardType type)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean supertypeWildcardExtends(WildcardExtendsType type)
    {
        ASTNode.State state = state();
        return type.extendsType().subtype(this);
    }

    public boolean supertypeWildcardSuper(WildcardSuperType type)
    {
        ASTNode.State state = state();
        return type.superType().subtype(this);
    }

    public boolean sameStructure(TypeDecl t)
    {
        Object _parameters = t;
        if(sameStructure_TypeDecl_values == null)
            sameStructure_TypeDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(sameStructure_TypeDecl_values.containsKey(_parameters))
        {
            Object _o = sameStructure_TypeDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            sameStructure_TypeDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_sameStructure_TypeDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_sameStructure_TypeDecl_value = sameStructure_compute(t);
                if(new_sameStructure_TypeDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_sameStructure_TypeDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                sameStructure_TypeDecl_values.put(_parameters, Boolean.valueOf(new_sameStructure_TypeDecl_value));
            } else
            {
                sameStructure_TypeDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                sameStructure_compute(t);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_sameStructure_TypeDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_sameStructure_TypeDecl_value = sameStructure_compute(t);
            if(state.RESET_CYCLE)
                sameStructure_TypeDecl_values.remove(_parameters);
            else
            if(new_sameStructure_TypeDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_sameStructure_TypeDecl_value);
            }
            return new_sameStructure_TypeDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean sameStructure_compute(TypeDecl t)
    {
        if(!(t instanceof TypeVariable))
            return false;
        if(t == this)
            return true;
        TypeVariable type = (TypeVariable)t;
        if(type.getNumTypeBound() != getNumTypeBound())
            return false;
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            boolean found = false;
            for(int j = i; !found && j < getNumTypeBound(); j++)
                if(getTypeBound(i).type().sameStructure(type.getTypeBound(j).type()))
                    found = true;

            if(!found)
                return false;
        }

        return true;
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeBound(); i++)
            if(type.subtype(getTypeBound(i).type()))
                return true;

        return false;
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
        return type.supertypeTypeVariable(this);
    }

    public boolean supertypeTypeVariable(TypeVariable type)
    {
        ASTNode.State state = state();
        if(type == this)
            return true;
        for(int i = 0; i < getNumTypeBound(); i++)
        {
            boolean found = false;
            for(int j = 0; !found && j < type.getNumTypeBound(); j++)
                if(type.getSubstitutedTypeBound(j, this).type().subtype(getTypeBound(i).type()))
                    found = true;

            if(!found)
                return false;
        }

        return true;
    }

    public Access getSubstitutedTypeBound(int i, TypeDecl type)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(i));
        _parameters.add(type);
        if(getSubstitutedTypeBound_int_TypeDecl_values == null)
            getSubstitutedTypeBound_int_TypeDecl_values = new HashMap(4);
        if(getSubstitutedTypeBound_int_TypeDecl_values.containsKey(_parameters))
            return (Access)getSubstitutedTypeBound_int_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Access getSubstitutedTypeBound_int_TypeDecl_value = getSubstitutedTypeBound_compute(i, type);
        if(isFinal && num == state().boundariesCrossed)
            getSubstitutedTypeBound_int_TypeDecl_values.put(_parameters, getSubstitutedTypeBound_int_TypeDecl_value);
        return getSubstitutedTypeBound_int_TypeDecl_value;
    }

    private Access getSubstitutedTypeBound_compute(int i, TypeDecl type)
    {
        Access bound = getTypeBound(i);
        if(!bound.type().usesTypeVariable())
        {
            return bound;
        } else
        {
            final TypeDecl typeDecl = type;
            Access access = bound.type().substitute(new Parameterization() {

                public boolean isRawType()
                {
                    return false;
                }

                public TypeDecl substitute(TypeVariable typeVariable)
                {
                    return ((TypeDecl) (typeVariable != TypeVariable.this ? typeVariable : typeDecl));
                }

                final TypeDecl val$typeDecl;
                final TypeVariable this$0;

            
            {
                this.this$0 = TypeVariable.this;
                typeDecl = typedecl;
                super();
            }
            }
);
            access.setParent(this);
            return access;
        }
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeBound(); i++)
            if(!type.subtype(getSubstitutedTypeBound(i, type).type()))
                return false;

        return true;
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeBound(); i++)
            if(!type.subtype(getSubstitutedTypeBound(i, type).type()))
                return false;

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

    public boolean isReifiable()
    {
        ASTNode.State state = state();
        return false;
    }

    public TypeDecl typeObject()
    {
        ASTNode.State state = state();
        TypeDecl typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        return typeObject_value;
    }

    public TypeDecl typeNull()
    {
        ASTNode.State state = state();
        TypeDecl typeNull_value = getParent().Define_TypeDecl_typeNull(this, null);
        return typeNull_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeBoundListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return super.Define_NameType_nameType(caller, child);
        }
    }

    public ASTNode rewriteTo()
    {
        if(getNumTypeBound() == 0)
        {
            state().duringGenericTypeVariables++;
            ASTNode result = rewriteRule0();
            state().duringGenericTypeVariables--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private TypeVariable rewriteRule0()
    {
        addTypeBound(new TypeAccess("java.lang", "Object"));
        return this;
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

    protected boolean toInterface_computed;
    protected TypeDecl toInterface_value;
    protected int involvesTypeParameters_visited;
    protected boolean involvesTypeParameters_computed;
    protected boolean involvesTypeParameters_initialized;
    protected boolean involvesTypeParameters_value;
    protected Map memberFields_String_values;
    protected Map castingConversionTo_TypeDecl_values;
    protected boolean erasure_computed;
    protected TypeDecl erasure_value;
    protected boolean fullName_computed;
    protected String fullName_value;
    protected boolean lubType_computed;
    protected TypeDecl lubType_value;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected Map accessibleFrom_TypeDecl_values;
    protected boolean typeName_computed;
    protected String typeName_value;
    protected Map sameStructure_TypeDecl_values;
    protected Map subtype_TypeDecl_values;
    protected Map getSubstitutedTypeBound_int_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
}
