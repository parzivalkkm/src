// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnonymousDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashSet;
import java.util.Iterator;

// Referenced classes of package soot.JastAddJ:
//            ClassDecl, Opt, List, ASTNode, 
//            Modifiers, BodyDecl, Access, VariableArityParameterDeclaration, 
//            ArrayDecl, ParameterDeclaration, Modifier, ConstructorDecl, 
//            Block, VarAccess, ExprStmt, SuperConstructorAccess, 
//            InstanceInitializer, FieldDeclaration, TypeDecl, ReferenceType

public class AnonymousDecl extends ClassDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        getSuperClassAccessOpt_computed = false;
        getSuperClassAccessOpt_value = null;
        getImplementsList_computed = false;
        getImplementsList_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AnonymousDecl clone()
        throws CloneNotSupportedException
    {
        AnonymousDecl node = (AnonymousDecl)super.clone();
        node.isCircular_visited = -1;
        node.isCircular_computed = false;
        node.isCircular_initialized = false;
        node.getSuperClassAccessOpt_computed = false;
        node.getSuperClassAccessOpt_value = null;
        node.getImplementsList_computed = false;
        node.getImplementsList_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AnonymousDecl copy()
    {
        try
        {
            AnonymousDecl node = clone();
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

    public AnonymousDecl fullCopy()
    {
        AnonymousDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 3: // '\003'
                    tree.children[i] = new Opt();
                    break;

                case 4: // '\004'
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

    public AnonymousDecl()
    {
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 1);
        setChild(new Opt(), 2);
        setChild(new List(), 3);
    }

    public AnonymousDecl(Modifiers p0, String p1, List p2)
    {
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
    }

    public AnonymousDecl(Modifiers p0, Symbol p1, List p2)
    {
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        getSuperClassAccessOpt_computed = false;
        getImplementsList_computed = false;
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

    protected List constructorParameterList(ConstructorDecl decl)
    {
        List parameterList = new List();
        for(int i = 0; i < decl.getNumParameter(); i++)
        {
            ParameterDeclaration param = decl.getParameter(i);
            if(param instanceof VariableArityParameterDeclaration)
                parameterList.add(new VariableArityParameterDeclaration(new Modifiers(new List()), ((ArrayDecl)param.type()).componentType().createBoundAccess(), param.name()));
            else
                parameterList.add(new ParameterDeclaration(param.type().createBoundAccess(), param.name()));
        }

        return parameterList;
    }

    public boolean isCircular()
    {
        if(isCircular_computed)
            return isCircular_value;
        ASTNode.State state = state();
        if(!isCircular_initialized)
        {
            isCircular_initialized = true;
            isCircular_value = true;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                isCircular_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_isCircular_value = isCircular_compute();
                if(new_isCircular_value != isCircular_value)
                    state.CHANGE = true;
                isCircular_value = new_isCircular_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isCircular_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                isCircular_compute();
                state.RESET_CYCLE = false;
                isCircular_computed = false;
                isCircular_initialized = false;
            }
            state.IN_CIRCLE = false;
            return isCircular_value;
        }
        if(isCircular_visited != state.CIRCLE_INDEX)
        {
            isCircular_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                isCircular_computed = false;
                isCircular_initialized = false;
                isCircular_visited = -1;
                return isCircular_value;
            }
            boolean new_isCircular_value = isCircular_compute();
            if(new_isCircular_value != isCircular_value)
                state.CHANGE = true;
            isCircular_value = new_isCircular_value;
            return isCircular_value;
        } else
        {
            return isCircular_value;
        }
    }

    private boolean isCircular_compute()
    {
        return false;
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
        if(superType().isInterfaceDecl())
            return new Opt(typeObject().createQualifiedAccess());
        else
            return new Opt(superType().createBoundAccess());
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
        if(superType().isInterfaceDecl())
            return (new List()).add(superType().createBoundAccess());
        else
            return new List();
    }

    public TypeDecl superType()
    {
        ASTNode.State state = state();
        TypeDecl superType_value = getParent().Define_TypeDecl_superType(this, null);
        return superType_value;
    }

    public ConstructorDecl constructorDecl()
    {
        ASTNode.State state = state();
        ConstructorDecl constructorDecl_value = getParent().Define_ConstructorDecl_constructorDecl(this, null);
        return constructorDecl_value;
    }

    public TypeDecl typeNullPointerException()
    {
        ASTNode.State state = state();
        TypeDecl typeNullPointerException_value = getParent().Define_TypeDecl_typeNullPointerException(this, null);
        return typeNullPointerException_value;
    }

    public ASTNode rewriteTo()
    {
        if(noConstructor())
        {
            state().duringAnonymousClasses++;
            ASTNode result = rewriteRule0();
            state().duringAnonymousClasses--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private AnonymousDecl rewriteRule0()
    {
        setModifiers(new Modifiers((new List()).add(new Modifier("final"))));
        ConstructorDecl decl = constructorDecl();
        Modifiers modifiers = decl.getModifiers().fullCopy();
        String anonName = (new StringBuilder()).append("Anonymous").append(nextAnonymousIndex()).toString();
        ConstructorDecl constructor = new ConstructorDecl(modifiers, anonName, constructorParameterList(decl), new List(), new Opt(), new Block());
        constructor.setDefaultConstructor();
        addBodyDecl(constructor);
        setID(anonName);
        List argList = new List();
        for(int i = 0; i < constructor.getNumParameter(); i++)
            argList.add(new VarAccess(constructor.getParameter(i).name()));

        constructor.setConstructorInvocation(new ExprStmt(new SuperConstructorAccess("super", argList)));
        HashSet set = new HashSet();
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(getBodyDecl(i) instanceof InstanceInitializer)
            {
                InstanceInitializer init = (InstanceInitializer)getBodyDecl(i);
                set.addAll(init.exceptions());
                continue;
            }
            if(!(getBodyDecl(i) instanceof FieldDeclaration))
                continue;
            FieldDeclaration f = (FieldDeclaration)getBodyDecl(i);
            if(f.isInstanceVariable())
                set.addAll(f.exceptions());
        }

        List exceptionList = new List();
        TypeDecl exceptionType;
        for(Iterator iter = set.iterator(); iter.hasNext(); exceptionList.add(exceptionType.createQualifiedAccess()))
        {
            exceptionType = (TypeDecl)iter.next();
            if(exceptionType.isNull())
                exceptionType = typeNullPointerException();
        }

        constructor.setExceptionList(exceptionList);
        return this;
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

    protected int isCircular_visited;
    protected boolean isCircular_computed;
    protected boolean isCircular_initialized;
    protected boolean isCircular_value;
    protected boolean getSuperClassAccessOpt_computed;
    protected Opt getSuperClassAccessOpt_value;
    protected boolean getImplementsList_computed;
    protected List getImplementsList_value;
}
