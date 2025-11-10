// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ClassDecl, Opt, MethodDecl, List, 
//            EnumConstant, FieldDeclaration, Modifiers, Modifier, 
//            ArrayCreationExpr, ArrayTypeWithSizeAccess, ArrayInit, Block, 
//            ReturnStmt, CastExpr, MethodAccess, ParameterDeclaration, 
//            ClassAccess, VarAccess, ConstructorDecl, InstanceInitializer, 
//            ASTNode, Access, BodyDecl, ParTypeAccess, 
//            TypeAccess, ClassInstanceExpr, ExprStmt, SuperConstructorAccess, 
//            SimpleSet, TypeDecl, Literal, Stmt, 
//            ReferenceType

public class EnumDecl extends ClassDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isStatic_computed = false;
        getSuperClassAccessOpt_computed = false;
        getSuperClassAccessOpt_value = null;
        enumConstants_computed = false;
        enumConstants_value = null;
        unimplementedMethods_computed = false;
        unimplementedMethods_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public EnumDecl clone()
        throws CloneNotSupportedException
    {
        EnumDecl node = (EnumDecl)super.clone();
        node.isStatic_computed = false;
        node.getSuperClassAccessOpt_computed = false;
        node.getSuperClassAccessOpt_value = null;
        node.enumConstants_computed = false;
        node.enumConstants_value = null;
        node.unimplementedMethods_computed = false;
        node.unimplementedMethods_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public EnumDecl copy()
    {
        try
        {
            EnumDecl node = clone();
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

    public EnumDecl fullCopy()
    {
        EnumDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 4: // '\004'
                    tree.children[i] = new Opt();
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

    public void typeCheck()
    {
        super.typeCheck();
        Iterator iter = memberMethods("finalize").iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(m.getNumParameter() == 0 && m.hostType() == this)
                error("an enum may not declare a finalizer");
        } while(true);
        checkEnum(this);
    }

    private boolean done()
    {
        if(done)
        {
            return true;
        } else
        {
            done = true;
            return false;
        }
    }

    private void addValues()
    {
        int numConstants = enumConstants().size();
        List initValues = new List();
        EnumConstant c;
        for(Iterator iter = enumConstants().iterator(); iter.hasNext(); initValues.add(c.createBoundFieldAccess()))
            c = (EnumConstant)iter.next();

        FieldDeclaration values = new FieldDeclaration(new Modifiers((new List()).add(new Modifier("private")).add(new Modifier("static")).add(new Modifier("final")).add(new Modifier("synthetic"))), arrayType().createQualifiedAccess(), "$VALUES", new Opt(new ArrayCreationExpr(new ArrayTypeWithSizeAccess(createQualifiedAccess(), Literal.buildIntegerLiteral(enumConstants().size())), new Opt(new ArrayInit(initValues)))));
        addBodyDecl(values);
        addBodyDecl(new MethodDecl(new Modifiers((new List()).add(new Modifier("public")).add(new Modifier("static")).add(new Modifier("final")).add(new Modifier("synthetic"))), arrayType().createQualifiedAccess(), "values", new List(), new List(), new Opt(new Block((new List()).add(new ReturnStmt(new Opt(new CastExpr(arrayType().createQualifiedAccess(), values.createBoundFieldAccess().qualifiesAccess(new MethodAccess("clone", new List()))))))))));
        addBodyDecl(new MethodDecl(new Modifiers((new List()).add(new Modifier("public")).add(new Modifier("static")).add(new Modifier("synthetic"))), createQualifiedAccess(), "valueOf", (new List()).add(new ParameterDeclaration(new Modifiers(new List()), typeString().createQualifiedAccess(), "s")), new List(), new Opt(new Block((new List()).add(new ReturnStmt(new Opt(new CastExpr(createQualifiedAccess(), lookupType("java.lang", "Enum").createQualifiedAccess().qualifiesAccess(new MethodAccess("valueOf", (new List()).add(createQualifiedAccess().qualifiesAccess(new ClassAccess())).add(new VarAccess("s"))))))))))));
    }

    protected void checkEnum(EnumDecl enumDecl)
    {
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(getBodyDecl(i) instanceof ConstructorDecl)
            {
                getBodyDecl(i).checkEnum(enumDecl);
                continue;
            }
            if(getBodyDecl(i) instanceof InstanceInitializer)
            {
                getBodyDecl(i).checkEnum(enumDecl);
                continue;
            }
            if(!(getBodyDecl(i) instanceof FieldDeclaration))
                continue;
            FieldDeclaration f = (FieldDeclaration)getBodyDecl(i);
            if(!f.isStatic() && f.hasInit())
                f.checkEnum(enumDecl);
        }

    }

    public void toString(StringBuffer s)
    {
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("enum ").append(name()).toString());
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
        s.append(" {");
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            BodyDecl d = getBodyDecl(i);
            if(d instanceof EnumConstant)
            {
                d.toString(s);
                if(i + 1 < getNumBodyDecl() && !(getBodyDecl(i + 1) instanceof EnumConstant))
                    s.append((new StringBuilder()).append(indent()).append(";").toString());
                continue;
            }
            if(d instanceof ConstructorDecl)
            {
                ConstructorDecl c = (ConstructorDecl)d;
                if(c.isSynthetic())
                    continue;
                s.append(indent());
                c.getModifiers().toString(s);
                s.append((new StringBuilder()).append(c.name()).append("(").toString());
                if(c.getNumParameter() > 2)
                {
                    c.getParameter(2).toString(s);
                    for(int j = 3; j < c.getNumParameter(); j++)
                    {
                        s.append(", ");
                        c.getParameter(j).toString(s);
                    }

                }
                s.append(")");
                if(c.getNumException() > 0)
                {
                    s.append(" throws ");
                    c.getException(0).toString(s);
                    for(int j = 1; j < c.getNumException(); j++)
                    {
                        s.append(", ");
                        c.getException(j).toString(s);
                    }

                }
                s.append(" {");
                for(int j = 0; j < c.getBlock().getNumStmt(); j++)
                    c.getBlock().getStmt(j).toString(s);

                s.append(indent());
                s.append("}");
                continue;
            }
            if(d instanceof MethodDecl)
            {
                MethodDecl m = (MethodDecl)d;
                if(!m.isSynthetic())
                    m.toString(s);
                continue;
            }
            if(d instanceof FieldDeclaration)
            {
                FieldDeclaration f = (FieldDeclaration)d;
                if(!f.isSynthetic())
                    f.toString(s);
            } else
            {
                d.toString(s);
            }
        }

        s.append((new StringBuilder()).append(indent()).append("}").toString());
    }

    public void checkModifiers()
    {
        super.checkModifiers();
        if(!unimplementedMethods().isEmpty())
        {
            StringBuffer s = new StringBuffer();
            s.append((new StringBuilder()).append("").append(name()).append(" lacks implementations in one or more enum constants for the following methods:\n").toString());
            MethodDecl m;
            for(Iterator iter = unimplementedMethods().iterator(); iter.hasNext(); s.append((new StringBuilder()).append("  ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append("\n").toString()))
                m = (MethodDecl)iter.next();

            error(s.toString());
        }
    }

    public EnumDecl()
    {
        done = false;
        isStatic_computed = false;
        getSuperClassAccessOpt_computed = false;
        enumConstants_computed = false;
        unimplementedMethods_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 1);
        setChild(new List(), 2);
        setChild(new Opt(), 3);
    }

    public EnumDecl(Modifiers p0, String p1, List p2, List p3)
    {
        done = false;
        isStatic_computed = false;
        getSuperClassAccessOpt_computed = false;
        enumConstants_computed = false;
        unimplementedMethods_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public EnumDecl(Modifiers p0, Symbol p1, List p2, List p3)
    {
        done = false;
        isStatic_computed = false;
        getSuperClassAccessOpt_computed = false;
        enumConstants_computed = false;
        unimplementedMethods_computed = false;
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

    public void setImplementsList(List list)
    {
        setChild(list, 1);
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
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getImplementsListNoTransform()
    {
        return (List)getChildNoTransform(1);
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

    public void setSuperClassAccessOpt(Opt opt)
    {
        setChild(opt, 3);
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
        return (Opt)getChildNoTransform(3);
    }

    protected int getSuperClassAccessOptChildPosition()
    {
        return 3;
    }

    public boolean isValidAnnotationMethodReturnType()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isEnumDecl()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isStatic()
    {
        if(isStatic_computed)
            return isStatic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isStatic_value = isStatic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isStatic_computed = true;
        return isStatic_value;
    }

    private boolean isStatic_compute()
    {
        return isNestedType();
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
        return new Opt(new ParTypeAccess(new TypeAccess("java.lang", "Enum"), (new List()).add(createQualifiedAccess())));
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        for(Iterator iter = enumConstants().iterator(); iter.hasNext();)
        {
            EnumConstant c = (EnumConstant)iter.next();
            ClassInstanceExpr e = (ClassInstanceExpr)c.getInit();
            if(e.hasTypeDecl())
                return false;
        }

        return true;
    }

    public ArrayList enumConstants()
    {
        if(enumConstants_computed)
            return enumConstants_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        enumConstants_value = enumConstants_compute();
        if(isFinal && num == state().boundariesCrossed)
            enumConstants_computed = true;
        return enumConstants_value;
    }

    private ArrayList enumConstants_compute()
    {
        ArrayList list = new ArrayList();
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i).isEnumConstant())
                list.add(getBodyDecl(i));

        return list;
    }

    public boolean isAbstract()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumBodyDecl(); i++)
        {
            if(!(getBodyDecl(i) instanceof MethodDecl))
                continue;
            MethodDecl m = (MethodDecl)getBodyDecl(i);
            if(m.isAbstract())
                return true;
        }

        return false;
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
        Collection methods = new LinkedList();
        Iterator iter = interfacesMethodsIterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl method = (MethodDecl)iter.next();
            SimpleSet set = localMethodsSignature(method.signature());
            if(set.size() == 1)
            {
                MethodDecl n = (MethodDecl)set.iterator().next();
                if(!n.isAbstract())
                    continue;
            }
            boolean implemented = false;
            set = ancestorMethods(method.signature());
            Iterator i2 = set.iterator();
            do
            {
                if(!i2.hasNext())
                    break;
                MethodDecl n = (MethodDecl)i2.next();
                if(n.isAbstract())
                    continue;
                implemented = true;
                break;
            } while(true);
            if(!implemented)
                methods.add(method);
        } while(true);
        iter = localMethodsIterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl method = (MethodDecl)iter.next();
            if(method.isAbstract())
                methods.add(method);
        } while(true);
        Collection unimplemented = new ArrayList();
        Iterator iterator = methods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            MethodDecl method = (MethodDecl)iterator.next();
            if(enumConstants().isEmpty())
            {
                unimplemented.add(method);
                continue;
            }
            boolean missing = false;
            Iterator iter = enumConstants().iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                if(((EnumConstant)iter.next()).implementsMethod(method))
                    continue;
                missing = true;
                break;
            } while(true);
            if(missing)
                unimplemented.add(method);
        } while(true);
        return unimplemented;
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        return super.sootTypeModifiers() | 0x4000;
    }

    public TypeDecl typeString()
    {
        ASTNode.State state = state();
        TypeDecl typeString_value = getParent().Define_TypeDecl_typeString(this, null);
        return typeString_value;
    }

    public boolean Define_boolean_mayBeAbstract(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return false;
        else
            return super.Define_boolean_mayBeAbstract(caller, child);
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return isNestedType();
        else
            return super.Define_boolean_mayBeStatic(caller, child);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return false;
        else
            return super.Define_boolean_mayBeFinal(caller, child);
    }

    public ASTNode rewriteTo()
    {
        if(!done())
        {
            state().duringEnums++;
            ASTNode result = rewriteRule0();
            state().duringEnums--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private EnumDecl rewriteRule0()
    {
        if(noConstructor())
        {
            List parameterList = new List();
            parameterList.add(new ParameterDeclaration(new TypeAccess("java.lang", "String"), "p0"));
            parameterList.add(new ParameterDeclaration(new TypeAccess("int"), "p1"));
            addBodyDecl(new ConstructorDecl(new Modifiers((new List()).add(new Modifier("private")).add(new Modifier("synthetic"))), name(), parameterList, new List(), new Opt(new ExprStmt(new SuperConstructorAccess("super", (new List()).add(new VarAccess("p0")).add(new VarAccess("p1"))))), new Block(new List())));
        } else
        {
            transformEnumConstructors();
        }
        addValues();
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

    private boolean done;
    protected boolean isStatic_computed;
    protected boolean isStatic_value;
    protected boolean getSuperClassAccessOpt_computed;
    protected Opt getSuperClassAccessOpt_value;
    protected boolean enumConstants_computed;
    protected ArrayList enumConstants_value;
    protected boolean unimplementedMethods_computed;
    protected Collection unimplementedMethods_value;
}
