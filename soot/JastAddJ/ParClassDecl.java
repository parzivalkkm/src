// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParClassDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ClassDecl, Opt, List, GenericTypeDecl, 
//            ParTypeAccess, TypeAccess, ASTNode, Modifiers, 
//            Access, BodyDecl, GenericClassDecl, BodyDeclList, 
//            ParTypeDecl, MethodDecl, SimpleSet, FieldDeclaration, 
//            TypeDecl, InterfaceDecl, ConstructorDecl, MemberTypeDecl, 
//            MemberSubstitutor, Parameterization, RawClassDecl, RawInterfaceDecl, 
//            MemberClassDecl, MemberInterfaceDecl, NameType, TypeVariable, 
//            ParInterfaceDecl, ReferenceType

public class ParClassDecl extends ClassDecl
    implements Cloneable, ParTypeDecl, MemberSubstitutor
{

    public void flushCache()
    {
        super.flushCache();
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        erasure_value = null;
        getSuperClassAccessOpt_computed = false;
        getSuperClassAccessOpt_value = null;
        getImplementsList_computed = false;
        getImplementsList_value = null;
        getBodyDeclList_computed = false;
        getBodyDeclList_value = null;
        subtype_TypeDecl_values = null;
        sameStructure_TypeDecl_values = null;
        instanceOf_TypeDecl_values = null;
        sameSignature_ArrayList_values = null;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        sourceTypeDecl_value = null;
        fullName_computed = false;
        fullName_value = null;
        typeName_computed = false;
        typeName_value = null;
        unimplementedMethods_computed = false;
        unimplementedMethods_value = null;
        localMethodsSignatureMap_computed = false;
        localMethodsSignatureMap_value = null;
        localFields_String_values = null;
        localTypeDecls_String_values = null;
        constructors_computed = false;
        constructors_value = null;
        genericDecl_computed = false;
        genericDecl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ParClassDecl clone()
        throws CloneNotSupportedException
    {
        ParClassDecl node = (ParClassDecl)super.clone();
        node.involvesTypeParameters_visited = -1;
        node.involvesTypeParameters_computed = false;
        node.involvesTypeParameters_initialized = false;
        node.erasure_computed = false;
        node.erasure_value = null;
        node.getSuperClassAccessOpt_computed = false;
        node.getSuperClassAccessOpt_value = null;
        node.getImplementsList_computed = false;
        node.getImplementsList_value = null;
        node.getBodyDeclList_computed = false;
        node.getBodyDeclList_value = null;
        node.subtype_TypeDecl_values = null;
        node.sameStructure_TypeDecl_values = null;
        node.instanceOf_TypeDecl_values = null;
        node.sameSignature_ArrayList_values = null;
        node.usesTypeVariable_visited = -1;
        node.usesTypeVariable_computed = false;
        node.usesTypeVariable_initialized = false;
        node.sourceTypeDecl_computed = false;
        node.sourceTypeDecl_value = null;
        node.fullName_computed = false;
        node.fullName_value = null;
        node.typeName_computed = false;
        node.typeName_value = null;
        node.unimplementedMethods_computed = false;
        node.unimplementedMethods_value = null;
        node.localMethodsSignatureMap_computed = false;
        node.localMethodsSignatureMap_value = null;
        node.localFields_String_values = null;
        node.localTypeDecls_String_values = null;
        node.constructors_computed = false;
        node.constructors_value = null;
        node.genericDecl_computed = false;
        node.genericDecl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ParClassDecl copy()
    {
        try
        {
            ParClassDecl node = clone();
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

    public ParClassDecl fullCopy()
    {
        ParClassDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 3: // '\003'
                    tree.children[i] = new Opt();
                    break;

                case 4: // '\004'
                case 5: // '\005'
                    tree.children[i] = new List();
                    break;

                default:
                    ASTNode child = children[i];
                    if(child != null)
                    {
                        child = child.fullCopy();
                        tree.setChild(child, i);
                    }
                    break;
                }

        }
        return tree;
    }

    public void collectErrors()
    {
    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("class ").append(getID()).toString());
        s.append('<');
        if(getNumArgument() > 0)
        {
            getArgument(0).toString(s);
            for(int i = 1; i < getNumArgument(); i++)
            {
                s.append(", ");
                getArgument(i).toString(s);
            }

        }
        s.append('>');
        if(hasSuperClassAccess())
        {
            s.append(" extends ");
            getSuperClassAccess().toString(s);
        }
        if(getNumImplements() > 0)
        {
            s.append(" implements ");
            getImplements(0).toString(s);
            for(int i = 1; i < getNumImplements(); i++)
            {
                s.append(", ");
                getImplements(i).toString(s);
            }

        }
        ppBodyDecls(s);
    }

    public TypeDecl substitute(TypeVariable typeVariable)
    {
        for(int i = 0; i < numTypeParameter(); i++)
            if(typeParameter(i) == typeVariable)
                return getArgument(i).type();

        return super.substitute(typeVariable);
    }

    public int numTypeParameter()
    {
        return ((GenericTypeDecl)original()).getNumTypeParameter();
    }

    public TypeVariable typeParameter(int index)
    {
        return ((GenericTypeDecl)original()).getTypeParameter(index);
    }

    public Access substitute(Parameterization parTypeDecl)
    {
        if(parTypeDecl.isRawType())
            return ((GenericTypeDecl)genericDecl()).rawType().createBoundAccess();
        if(!usesTypeVariable())
            return super.substitute(parTypeDecl);
        List list = new List();
        for(int i = 0; i < getNumArgument(); i++)
            list.add(getArgument(i).type().substitute(parTypeDecl));

        return new ParTypeAccess(genericDecl().createQualifiedAccess(), list);
    }

    public Access createQualifiedAccess()
    {
        List typeArgumentList = new List();
        for(int i = 0; i < getNumArgument(); i++)
        {
            Access a = getArgument(i);
            if(a instanceof TypeAccess)
                typeArgumentList.add(a.type().createQualifiedAccess());
            else
                typeArgumentList.add(a.fullCopy());
        }

        if(!isTopLevelType())
            if(isRawType())
                return enclosingType().createQualifiedAccess().qualifiesAccess(new TypeAccess("", getID()));
            else
                return enclosingType().createQualifiedAccess().qualifiesAccess(new ParTypeAccess(new TypeAccess("", getID()), typeArgumentList));
        if(isRawType())
            return new TypeAccess(packageName(), getID());
        else
            return new ParTypeAccess(new TypeAccess(packageName(), getID()), typeArgumentList);
    }

    public void transformation()
    {
    }

    public ParClassDecl()
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
        getBodyDeclList_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        unimplementedMethods_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
        genericDecl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[5];
        setChild(new List(), 1);
        setChild(new Opt(), 2);
        setChild(new List(), 3);
        setChild(new List(), 4);
    }

    public ParClassDecl(Modifiers p0, String p1, List p2)
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
        getBodyDeclList_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        unimplementedMethods_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
        genericDecl_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    public ParClassDecl(Modifiers p0, Symbol p1, List p2)
    {
        involvesTypeParameters_visited = -1;
        involvesTypeParameters_computed = false;
        involvesTypeParameters_initialized = false;
        erasure_computed = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
        getBodyDeclList_computed = false;
        usesTypeVariable_visited = -1;
        usesTypeVariable_computed = false;
        usesTypeVariable_initialized = false;
        sourceTypeDecl_computed = false;
        fullName_computed = false;
        typeName_computed = false;
        unimplementedMethods_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
        genericDecl_computed = false;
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

    public void setArgumentList(List list)
    {
        setChild(list, 1);
    }

    public int getNumArgument()
    {
        return getArgumentList().getNumChild();
    }

    public int getNumArgumentNoTransform()
    {
        return getArgumentListNoTransform().getNumChildNoTransform();
    }

    public Access getArgument(int i)
    {
        return (Access)getArgumentList().getChild(i);
    }

    public void addArgument(Access node)
    {
        List list = parent != null && state != null ? getArgumentList() : getArgumentListNoTransform();
        list.addChild(node);
    }

    public void addArgumentNoTransform(Access node)
    {
        List list = getArgumentListNoTransform();
        list.addChild(node);
    }

    public void setArgument(Access node, int i)
    {
        List list = getArgumentList();
        list.setChild(node, i);
    }

    public List getArguments()
    {
        return getArgumentList();
    }

    public List getArgumentsNoTransform()
    {
        return getArgumentListNoTransform();
    }

    public List getArgumentList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getArgumentListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setSuperClassAccessOpt(Opt opt)
    {
        setChild(opt, 2);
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

    public Opt getSuperClassAccessOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    protected int getSuperClassAccessOptChildPosition()
    {
        return 2;
    }

    public void setImplementsList(List list)
    {
        setChild(list, 3);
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

    public List getImplementsListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    protected int getImplementsListChildPosition()
    {
        return 3;
    }

    public void setBodyDeclList(List list)
    {
        setChild(list, 4);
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

    public List getBodyDeclListNoTransform()
    {
        return (List)getChildNoTransform(4);
    }

    protected int getBodyDeclListChildPosition()
    {
        return 4;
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
        for(int i = 0; i < getNumArgument(); i++)
            if(getArgument(i).type().involvesTypeParameters())
                return true;

        return false;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        return original();
    }

    public TypeDecl topLevelType()
    {
        ASTNode.State state = state();
        return erasure().topLevelType();
    }

    public boolean isRawType()
    {
        ASTNode.State state = state();
        return isNestedType() && enclosingType().isRawType();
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
        return genericDecl();
    }

    public Opt getSuperClassAccessOpt()
    {
        if(getSuperClassAccessOpt_computed)
            return (Opt)getChild(getSuperClassAccessOptChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getSuperClassAccessOpt_value = getSuperClassAccessOpt_compute();
        setSuperClassAccessOpt(getSuperClassAccessOpt_value);
        if(isFinal && num == state().boundariesCrossed)
            getSuperClassAccessOpt_computed = true;
        return (Opt)getChild(getSuperClassAccessOptChildPosition());
    }

    private Opt getSuperClassAccessOpt_compute()
    {
        GenericClassDecl decl = (GenericClassDecl)genericDecl();
        Opt opt;
        if(decl.hasSuperClassAccess())
            opt = new Opt(decl.getSuperClassAccess().type().substitute(this));
        else
            opt = new Opt();
        return opt;
    }

    public List getImplementsList()
    {
        if(getImplementsList_computed)
            return (List)getChild(getImplementsListChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getImplementsList_value = getImplementsList_compute();
        setImplementsList(getImplementsList_value);
        if(isFinal && num == state().boundariesCrossed)
            getImplementsList_computed = true;
        return (List)getChild(getImplementsListChildPosition());
    }

    private List getImplementsList_compute()
    {
        GenericClassDecl decl = (GenericClassDecl)genericDecl();
        List list = decl.getImplementsList().substitute(this);
        return list;
    }

    public List getBodyDeclList()
    {
        if(getBodyDeclList_computed)
            return (List)getChild(getBodyDeclListChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getBodyDeclList_value = getBodyDeclList_compute();
        setBodyDeclList(getBodyDeclList_value);
        if(isFinal && num == state().boundariesCrossed)
            getBodyDeclList_computed = true;
        return (List)getChild(getBodyDeclListChildPosition());
    }

    private List getBodyDeclList_compute()
    {
        return new BodyDeclList();
    }

    public boolean supertypeGenericClassDecl(GenericClassDecl type)
    {
        ASTNode.State state = state();
        return type.subtype(genericDecl().original());
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return super.supertypeClassDecl(type);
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
        return type.supertypeParClassDecl(this);
    }

    public boolean supertypeRawClassDecl(RawClassDecl type)
    {
        ASTNode.State state = state();
        return type.genericDecl().original().subtype(genericDecl().original());
    }

    public boolean supertypeRawInterfaceDecl(RawInterfaceDecl type)
    {
        ASTNode.State state = state();
        return type.genericDecl().original().subtype(genericDecl().original());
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
        if(!(t instanceof ParClassDecl))
            return false;
        ParClassDecl type = (ParClassDecl)t;
        if(type.genericDecl().original() == genericDecl().original() && type.getNumArgument() == getNumArgument())
        {
            for(int i = 0; i < getNumArgument(); i++)
                if(!type.getArgument(i).type().sameStructure(getArgument(i).type()))
                    return false;

            if(isNestedType() && type.isNestedType())
                return type.enclosingType().sameStructure(enclosingType());
            else
                return true;
        } else
        {
            return false;
        }
    }

    public boolean supertypeParClassDecl(ParClassDecl type)
    {
        ASTNode.State state = state();
        if(type.genericDecl().original() == genericDecl().original() && type.getNumArgument() == getNumArgument())
        {
            for(int i = 0; i < getNumArgument(); i++)
                if(!type.getArgument(i).type().containedIn(getArgument(i).type()))
                    return false;

            if(isNestedType() && type.isNestedType())
                return type.enclosingType().subtype(enclosingType());
            else
                return true;
        } else
        {
            return supertypeClassDecl(type);
        }
    }

    public boolean supertypeParInterfaceDecl(ParInterfaceDecl type)
    {
        ASTNode.State state = state();
        return false;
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
        if(isRawType())
            return true;
        for(int i = 0; i < getNumArgument(); i++)
            if(!getArgument(i).type().isWildcard())
                return false;

        return true;
    }

    public boolean isParameterizedType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean sameArgument(ParTypeDecl decl)
    {
        ASTNode.State state = state();
        if(this == decl)
            return true;
        if(genericDecl() != decl.genericDecl())
            return false;
        for(int i = 0; i < getNumArgument(); i++)
        {
            TypeDecl t1 = getArgument(i).type();
            TypeDecl t2 = decl.getArgument(i).type();
            if((t1 instanceof ParTypeDecl) && (t2 instanceof ParTypeDecl))
            {
                if(!((ParTypeDecl)t1).sameArgument((ParTypeDecl)t2))
                    return false;
                continue;
            }
            if(t1 != t2)
                return false;
        }

        return true;
    }

    public boolean sameSignature(Access a)
    {
        ASTNode.State state = state();
        if(a instanceof ParTypeAccess)
        {
            ParTypeAccess ta = (ParTypeAccess)a;
            if(genericDecl() != ta.genericDecl())
                return false;
            if(getNumArgument() != ta.getNumTypeArgument())
                return false;
            for(int i = 0; i < getNumArgument(); i++)
                if(!getArgument(i).type().sameSignature(ta.getTypeArgument(i)))
                    return false;

            return true;
        }
        if((a instanceof TypeAccess) && ((TypeAccess)a).isRaw())
            return false;
        else
            return super.sameSignature(a);
    }

    public boolean sameSignature(ArrayList list)
    {
        Object _parameters = list;
        if(sameSignature_ArrayList_values == null)
            sameSignature_ArrayList_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(sameSignature_ArrayList_values.containsKey(_parameters))
        {
            Object _o = sameSignature_ArrayList_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            sameSignature_ArrayList_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_sameSignature_ArrayList_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_sameSignature_ArrayList_value = sameSignature_compute(list);
                if(new_sameSignature_ArrayList_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_sameSignature_ArrayList_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                sameSignature_ArrayList_values.put(_parameters, Boolean.valueOf(new_sameSignature_ArrayList_value));
            } else
            {
                sameSignature_ArrayList_values.remove(_parameters);
                state.RESET_CYCLE = true;
                sameSignature_compute(list);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_sameSignature_ArrayList_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_sameSignature_ArrayList_value = sameSignature_compute(list);
            if(state.RESET_CYCLE)
                sameSignature_ArrayList_values.remove(_parameters);
            else
            if(new_sameSignature_ArrayList_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_sameSignature_ArrayList_value);
            }
            return new_sameSignature_ArrayList_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean sameSignature_compute(ArrayList list)
    {
        if(getNumArgument() != list.size())
            return false;
        for(int i = 0; i < list.size(); i++)
            if(getArgument(i).type() != list.get(i))
                return false;

        return true;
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
        if(super.usesTypeVariable())
            return true;
        for(int i = 0; i < getNumArgument(); i++)
            if(getArgument(i).type().usesTypeVariable())
                return true;

        return false;
    }

    public TypeDecl original()
    {
        ASTNode.State state = state();
        return genericDecl().original();
    }

    public TypeDecl sourceTypeDecl()
    {
        if(sourceTypeDecl_computed)
            return sourceTypeDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceTypeDecl_value = sourceTypeDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceTypeDecl_computed = true;
        return sourceTypeDecl_value;
    }

    private TypeDecl sourceTypeDecl_compute()
    {
        return genericDecl().original().sourceTypeDecl();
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
        if(isNestedType())
            return (new StringBuilder()).append(enclosingType().fullName()).append(".").append(nameWithArgs()).toString();
        String packageName = packageName();
        if(packageName.equals(""))
            return nameWithArgs();
        else
            return (new StringBuilder()).append(packageName).append(".").append(nameWithArgs()).toString();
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
        if(isNestedType())
            return (new StringBuilder()).append(enclosingType().typeName()).append(".").append(nameWithArgs()).toString();
        String packageName = packageName();
        if(packageName.equals("") || packageName.equals("@primitive"))
            return nameWithArgs();
        else
            return (new StringBuilder()).append(packageName).append(".").append(nameWithArgs()).toString();
    }

    public String nameWithArgs()
    {
        ASTNode.State state = state();
        StringBuffer s = new StringBuffer();
        s.append(name());
        s.append("<");
        for(int i = 0; i < getNumArgument(); i++)
        {
            if(i != 0)
                s.append(", ");
            s.append(getArgument(i).type().fullName());
        }

        s.append(">");
        return s.toString();
    }

    public Collection unimplementedMethods()
    {
        if(unimplementedMethods_computed)
            return unimplementedMethods_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unimplementedMethods_value = unimplementedMethods_compute();
        if(isFinal && num == state().boundariesCrossed)
            unimplementedMethods_computed = true;
        return unimplementedMethods_value;
    }

    private Collection unimplementedMethods_compute()
    {
        HashSet set = new HashSet();
        HashSet result = new HashSet();
        Iterator iter;
        MethodDecl m;
        for(iter = genericDecl().unimplementedMethods().iterator(); iter.hasNext(); set.add(m.sourceMethodDecl()))
            m = (MethodDecl)iter.next();

        iter = super.unimplementedMethods().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(set.contains(m.sourceMethodDecl()))
                result.add(m);
        } while(true);
        return result;
    }

    public HashMap localMethodsSignatureMap()
    {
        if(localMethodsSignatureMap_computed)
        {
            return localMethodsSignatureMap_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            localMethodsSignatureMap_value = localMethodsSignatureMap_compute();
            localMethodsSignatureMap_computed = true;
            return localMethodsSignatureMap_value;
        }
    }

    private HashMap localMethodsSignatureMap_compute()
    {
        HashMap map = new HashMap();
        MethodDecl decl;
        for(Iterator iter = original().localMethodsIterator(); iter.hasNext(); map.put(decl.signature(), decl))
        {
            decl = (MethodDecl)iter.next();
            if(!decl.isStatic() && (decl.usesTypeVariable() || isRawType()))
            {
                BodyDecl copyDecl = ((BodyDeclList)getBodyDeclList()).localMethodSignatureCopy(decl, this);
                decl = (MethodDecl)copyDecl;
            }
        }

        return map;
    }

    public SimpleSet localFields(String name)
    {
        Object _parameters = name;
        if(localFields_String_values == null)
            localFields_String_values = new HashMap(4);
        if(localFields_String_values.containsKey(_parameters))
        {
            return (SimpleSet)localFields_String_values.get(_parameters);
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            SimpleSet localFields_String_value = localFields_compute(name);
            localFields_String_values.put(_parameters, localFields_String_value);
            return localFields_String_value;
        }
    }

    private SimpleSet localFields_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        for(Iterator iter = original().localFields(name).iterator(); iter.hasNext();)
        {
            FieldDeclaration f = (FieldDeclaration)iter.next();
            if(!f.isStatic() && (f.usesTypeVariable() || isRawType()))
            {
                BodyDecl fCopy = ((BodyDeclList)getBodyDeclList()).localFieldCopy(f, this);
                f = (FieldDeclaration)fCopy;
            }
            set = set.add(f);
        }

        return set;
    }

    public SimpleSet localTypeDecls(String name)
    {
        Object _parameters = name;
        if(localTypeDecls_String_values == null)
            localTypeDecls_String_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(localTypeDecls_String_values.containsKey(_parameters))
        {
            Object _o = localTypeDecls_String_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return (SimpleSet)_o;
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            localTypeDecls_String_values.put(_parameters, _value);
            _value.value = SimpleSet.emptySet;
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            SimpleSet new_localTypeDecls_String_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_localTypeDecls_String_value = localTypeDecls_compute(name);
                if(new_localTypeDecls_String_value == null && (SimpleSet)_value.value != null || new_localTypeDecls_String_value != null && !new_localTypeDecls_String_value.equals((SimpleSet)_value.value))
                {
                    state.CHANGE = true;
                    _value.value = new_localTypeDecls_String_value;
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            localTypeDecls_String_values.put(_parameters, new_localTypeDecls_String_value);
            state.IN_CIRCLE = false;
            return new_localTypeDecls_String_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            SimpleSet new_localTypeDecls_String_value = localTypeDecls_compute(name);
            if(state.RESET_CYCLE)
                localTypeDecls_String_values.remove(_parameters);
            else
            if(new_localTypeDecls_String_value == null && (SimpleSet)_value.value != null || new_localTypeDecls_String_value != null && !new_localTypeDecls_String_value.equals((SimpleSet)_value.value))
            {
                state.CHANGE = true;
                _value.value = new_localTypeDecls_String_value;
            }
            return new_localTypeDecls_String_value;
        } else
        {
            return (SimpleSet)_value.value;
        }
    }

    private SimpleSet localTypeDecls_compute(String name)
    {
        SimpleSet set = SimpleSet.emptySet;
        Iterator iter = original().localTypeDecls(name).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl t = (TypeDecl)iter.next();
            if(t.isStatic())
                set = set.add(t);
            else
            if(t instanceof ClassDecl)
            {
                MemberClassDecl copy = ((BodyDeclList)getBodyDeclList()).localClassDeclCopy((ClassDecl)t, this);
                set = set.add(copy.getClassDecl());
            } else
            if(t instanceof InterfaceDecl)
            {
                MemberInterfaceDecl copy = ((BodyDeclList)getBodyDeclList()).localInterfaceDeclCopy((InterfaceDecl)t, this);
                set = set.add(copy.getInterfaceDecl());
            }
        } while(true);
        return set;
    }

    public Collection constructors()
    {
        if(constructors_computed)
            return constructors_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constructors_value = constructors_compute();
        if(isFinal && num == state().boundariesCrossed)
            constructors_computed = true;
        return constructors_value;
    }

    private Collection constructors_compute()
    {
        Collection set = new ArrayList();
        BodyDecl b;
        for(Iterator iter = original().constructors().iterator(); iter.hasNext(); set.add(b))
        {
            ConstructorDecl c = (ConstructorDecl)iter.next();
            b = ((BodyDeclList)getBodyDeclList()).constructorCopy(c, this);
        }

        return set;
    }

    public TypeDecl genericDecl()
    {
        if(genericDecl_computed)
            return genericDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        genericDecl_value = getParent().Define_TypeDecl_genericDecl(this, null);
        if(isFinal && num == state().boundariesCrossed)
            genericDecl_computed = true;
        return genericDecl_value;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getArgumentListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return super.Define_NameType_nameType(caller, child);
        }
    }

    public TypeDecl Define_TypeDecl_genericDecl(ASTNode caller, ASTNode child)
    {
        if(caller == getBodyDeclListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            if(getBodyDecl(index) instanceof MemberTypeDecl)
            {
                MemberTypeDecl m = (MemberTypeDecl)getBodyDecl(index);
                return extractSingleType(genericDecl().memberTypes(m.typeDecl().name()));
            } else
            {
                return genericDecl();
            }
        } else
        {
            return getParent().Define_TypeDecl_genericDecl(this, caller);
        }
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

    protected int involvesTypeParameters_visited;
    protected boolean involvesTypeParameters_computed;
    protected boolean involvesTypeParameters_initialized;
    protected boolean involvesTypeParameters_value;
    protected boolean erasure_computed;
    protected TypeDecl erasure_value;
    protected boolean getSuperClassAccessOpt_computed;
    protected Opt getSuperClassAccessOpt_value;
    protected boolean getImplementsList_computed;
    protected List getImplementsList_value;
    protected boolean getBodyDeclList_computed;
    protected List getBodyDeclList_value;
    protected Map subtype_TypeDecl_values;
    protected Map sameStructure_TypeDecl_values;
    protected Map instanceOf_TypeDecl_values;
    protected Map sameSignature_ArrayList_values;
    protected int usesTypeVariable_visited;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_initialized;
    protected boolean usesTypeVariable_value;
    protected boolean sourceTypeDecl_computed;
    protected TypeDecl sourceTypeDecl_value;
    protected boolean fullName_computed;
    protected String fullName_value;
    protected boolean typeName_computed;
    protected String typeName_value;
    protected boolean unimplementedMethods_computed;
    protected Collection unimplementedMethods_value;
    protected boolean localMethodsSignatureMap_computed;
    protected HashMap localMethodsSignatureMap_value;
    protected Map localFields_String_values;
    protected Map localTypeDecls_String_values;
    protected boolean constructors_computed;
    protected Collection constructors_value;
    protected boolean genericDecl_computed;
    protected TypeDecl genericDecl_value;
}
