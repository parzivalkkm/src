// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericClassDeclSubstituted.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            GenericClassDecl, List, ASTNode, Opt, 
//            Modifiers, Access, TypeVariable, BodyDecl, 
//            BodyDeclList, MethodDecl, SimpleSet, FieldDeclaration, 
//            TypeDecl, ClassDecl, InterfaceDecl, ConstructorDecl, 
//            MemberSubstitutor, MemberClassDecl, MemberInterfaceDecl, ReferenceType

public class GenericClassDeclSubstituted extends GenericClassDecl
    implements Cloneable, MemberSubstitutor
{

    public void flushCache()
    {
        super.flushCache();
        getBodyDeclList_computed = false;
        getBodyDeclList_value = null;
        sourceTypeDecl_computed = false;
        sourceTypeDecl_value = null;
        instanceOf_TypeDecl_values = null;
        subtype_TypeDecl_values = null;
        localMethodsSignatureMap_computed = false;
        localMethodsSignatureMap_value = null;
        localFields_String_values = null;
        localTypeDecls_String_values = null;
        constructors_computed = false;
        constructors_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public GenericClassDeclSubstituted clone()
        throws CloneNotSupportedException
    {
        GenericClassDeclSubstituted node = (GenericClassDeclSubstituted)super.clone();
        node.getBodyDeclList_computed = false;
        node.getBodyDeclList_value = null;
        node.sourceTypeDecl_computed = false;
        node.sourceTypeDecl_value = null;
        node.instanceOf_TypeDecl_values = null;
        node.subtype_TypeDecl_values = null;
        node.localMethodsSignatureMap_computed = false;
        node.localMethodsSignatureMap_value = null;
        node.localFields_String_values = null;
        node.localTypeDecls_String_values = null;
        node.constructors_computed = false;
        node.constructors_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public GenericClassDeclSubstituted copy()
    {
        try
        {
            GenericClassDeclSubstituted node = clone();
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

    public GenericClassDeclSubstituted fullCopy()
    {
        GenericClassDeclSubstituted tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 6: // '\006'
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

    public GenericClassDeclSubstituted()
    {
        getBodyDeclList_computed = false;
        sourceTypeDecl_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[5];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new List(), 4);
    }

    public GenericClassDeclSubstituted(Modifiers p0, String p1, Opt p2, List p3, List p4, TypeDecl p5)
    {
        getBodyDeclList_computed = false;
        sourceTypeDecl_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setOriginal(p5);
    }

    public GenericClassDeclSubstituted(Modifiers p0, Symbol p1, Opt p2, List p3, List p4, TypeDecl p5)
    {
        getBodyDeclList_computed = false;
        sourceTypeDecl_computed = false;
        localMethodsSignatureMap_computed = false;
        constructors_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setOriginal(p5);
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

    public void setTypeParameterList(List list)
    {
        setChild(list, 3);
    }

    public int getNumTypeParameter()
    {
        return getTypeParameterList().getNumChild();
    }

    public int getNumTypeParameterNoTransform()
    {
        return getTypeParameterListNoTransform().getNumChildNoTransform();
    }

    public TypeVariable getTypeParameter(int i)
    {
        return (TypeVariable)getTypeParameterList().getChild(i);
    }

    public void addTypeParameter(TypeVariable node)
    {
        List list = parent != null && state != null ? getTypeParameterList() : getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void addTypeParameterNoTransform(TypeVariable node)
    {
        List list = getTypeParameterListNoTransform();
        list.addChild(node);
    }

    public void setTypeParameter(TypeVariable node, int i)
    {
        List list = getTypeParameterList();
        list.setChild(node, i);
    }

    public List getTypeParameters()
    {
        return getTypeParameterList();
    }

    public List getTypeParametersNoTransform()
    {
        return getTypeParameterListNoTransform();
    }

    public List getTypeParameterList()
    {
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getTypeParameterListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public void setOriginal(TypeDecl value)
    {
        tokenTypeDecl_Original = value;
    }

    public TypeDecl getOriginal()
    {
        return tokenTypeDecl_Original;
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

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        return getOriginal();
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

    public TypeDecl original()
    {
        ASTNode.State state = state();
        return getOriginal().original();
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
        return original().sourceTypeDecl();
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
        return type.supertypeGenericClassDeclSubstituted(this);
    }

    public boolean supertypeGenericClassDeclSubstituted(GenericClassDeclSubstituted type)
    {
        ASTNode.State state = state();
        return original() == type.original() && type.enclosingType().subtype(enclosingType()) || super.supertypeGenericClassDeclSubstituted(type);
    }

    public boolean supertypeGenericClassDecl(GenericClassDecl type)
    {
        ASTNode.State state = state();
        return super.supertypeGenericClassDecl(type) || original().supertypeGenericClassDecl(type);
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile GenericClassDecl fullCopy()
    {
        return fullCopy();
    }

    public volatile GenericClassDecl copy()
    {
        return copy();
    }

    public volatile GenericClassDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected TypeDecl tokenTypeDecl_Original;
    protected boolean getBodyDeclList_computed;
    protected List getBodyDeclList_value;
    protected boolean sourceTypeDecl_computed;
    protected TypeDecl sourceTypeDecl_value;
    protected Map instanceOf_TypeDecl_values;
    protected Map subtype_TypeDecl_values;
    protected boolean localMethodsSignatureMap_computed;
    protected HashMap localMethodsSignatureMap_value;
    protected Map localFields_String_values;
    protected Map localTypeDecls_String_values;
    protected boolean constructors_computed;
    protected Collection constructors_value;
}
