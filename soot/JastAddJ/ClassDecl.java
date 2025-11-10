// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.coffi.CoffiMethodSource;
import soot.tagkit.SourceFileTag;

// Referenced classes of package soot.JastAddJ:
//            ReferenceType, MethodDecl, GenericClassDecl, Opt, 
//            TypeDecl, ClassDeclSubstituted, ASTNode, List, 
//            Modifiers, Access, BodyDecl, TypeVariable, 
//            ConstructorDecl, SimpleSet, InterfaceDecl, MethodDeclSubstituted, 
//            FieldDeclaration, Parameterization, Annotation, CompilationUnit, 
//            Options, Constant, Expr, ArrayDecl, 
//            NameType, Signatures

public class ClassDecl extends ReferenceType
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        interfacesMethodsSignatureMap_computed = false;
        interfacesMethodsSignatureMap_value = null;
        methodsSignatureMap_computed = false;
        methodsSignatureMap_value = null;
        ancestorMethods_String_values = null;
        memberTypes_String_values = null;
        memberFieldsMap_computed = false;
        memberFieldsMap_value = null;
        memberFields_String_values = null;
        unimplementedMethods_computed = false;
        unimplementedMethods_value = null;
        hasAbstract_computed = false;
        castingConversionTo_TypeDecl_values = null;
        isString_computed = false;
        isObject_computed = false;
        instanceOf_TypeDecl_values = null;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        implementedInterfaces_value = null;
        subtype_TypeDecl_values = null;
        sootClass_computed = false;
        sootClass_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ClassDecl clone()
        throws CloneNotSupportedException
    {
        ClassDecl node = (ClassDecl)super.clone();
        node.interfacesMethodsSignatureMap_computed = false;
        node.interfacesMethodsSignatureMap_value = null;
        node.methodsSignatureMap_computed = false;
        node.methodsSignatureMap_value = null;
        node.ancestorMethods_String_values = null;
        node.memberTypes_String_values = null;
        node.memberFieldsMap_computed = false;
        node.memberFieldsMap_value = null;
        node.memberFields_String_values = null;
        node.unimplementedMethods_computed = false;
        node.unimplementedMethods_value = null;
        node.hasAbstract_computed = false;
        node.castingConversionTo_TypeDecl_values = null;
        node.isString_computed = false;
        node.isObject_computed = false;
        node.instanceOf_TypeDecl_values = null;
        node.isCircular_visited = -1;
        node.isCircular_computed = false;
        node.isCircular_initialized = false;
        node.implementedInterfaces_computed = false;
        node.implementedInterfaces_value = null;
        node.subtype_TypeDecl_values = null;
        node.sootClass_computed = false;
        node.sootClass_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ClassDecl copy()
    {
        try
        {
            ClassDecl node = clone();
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

    public ClassDecl fullCopy()
    {
        ClassDecl tree = copy();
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

    public void accessControl()
    {
        super.accessControl();
        TypeDecl typeDecl = hasSuperclass() ? ((TypeDecl) (superclass())) : null;
        if(typeDecl != null && !typeDecl.accessibleFromExtend(this))
            error((new StringBuilder()).append("class ").append(fullName()).append(" may not extend non accessible type ").append(typeDecl.fullName()).toString());
        if(hasSuperclass() && !superclass().accessibleFrom(this))
            error((new StringBuilder()).append("a superclass must be accessible which ").append(superclass().name()).append(" is not").toString());
        for(int i = 0; i < getNumImplements(); i++)
        {
            TypeDecl decl = getImplements(i).type();
            if(!decl.isCircular() && !decl.accessibleFrom(this))
                error((new StringBuilder()).append("class ").append(fullName()).append(" can not implement non accessible type ").append(decl.fullName()).toString());
        }

    }

    public void exceptionHandling()
    {
        constructors();
        super.exceptionHandling();
    }

    public Iterator interfacesMethodsIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                if((inner == null || !inner.hasNext()) && outer.hasNext())
                    inner = ((SimpleSet)outer.next()).iterator();
                return inner != null ? inner.hasNext() : false;
            }

            public Object next()
            {
                return inner.next();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private Iterator outer;
            private Iterator inner;
            final ClassDecl this$0;

            
            {
                this.this$0 = ClassDecl.this;
                super();
                outer = interfacesMethodsSignatureMap().values().iterator();
                inner = null;
            }
        }
;
    }

    public void checkModifiers()
    {
        super.checkModifiers();
        TypeDecl typeDecl = hasSuperclass() ? ((TypeDecl) (superclass())) : null;
        if(typeDecl != null && typeDecl.isFinal())
            error((new StringBuilder()).append("class ").append(fullName()).append(" may not extend final class ").append(typeDecl.fullName()).toString());
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        s.append((new StringBuilder()).append("class ").append(name()).toString());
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

    public boolean hasSuperclass()
    {
        return !isObject();
    }

    public ClassDecl superclass()
    {
        if(isObject())
            return null;
        if(hasSuperClassAccess() && !isCircular() && getSuperClassAccess().type().isClassDecl())
            return (ClassDecl)getSuperClassAccess().type();
        else
            return (ClassDecl)typeObject();
    }

    public Iterator interfacesIterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                computeNextCurrent();
                return current != null;
            }

            public Object next()
            {
                return current;
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private void computeNextCurrent()
            {
                current = null;
                if(isObject() || isCircular())
                    return;
                while(index < getNumImplements()) 
                {
                    TypeDecl typeDecl = getImplements(index++).type();
                    if(!typeDecl.isCircular() && typeDecl.isInterfaceDecl())
                    {
                        current = typeDecl;
                        return;
                    }
                }
            }

            private int index;
            private TypeDecl current;
            final ClassDecl this$0;

            
            {
                this.this$0 = ClassDecl.this;
                super();
                index = 0;
                current = null;
            }
        }
;
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(hasSuperClassAccess() && !getSuperClassAccess().type().isClassDecl())
            error((new StringBuilder()).append("class may only inherit a class and not ").append(getSuperClassAccess().type().typeName()).toString());
        if(isObject() && hasSuperClassAccess())
            error("class Object may not have superclass");
        if(isObject() && getNumImplements() != 0)
            error("class Object may not implement interfaces");
        if(isCircular())
            error((new StringBuilder()).append("circular inheritance dependency in ").append(typeName()).toString());
        HashSet set = new HashSet();
        for(int i = 0; i < getNumImplements(); i++)
        {
            TypeDecl decl = getImplements(i).type();
            if(!decl.isInterfaceDecl() && !decl.isUnknown())
                error((new StringBuilder()).append("type ").append(fullName()).append(" tries to implement non interface type ").append(decl.fullName()).toString());
            if(set.contains(decl))
                error((new StringBuilder()).append("type ").append(decl.fullName()).append(" mentionened multiple times in implements clause").toString());
            set.add(decl);
        }

        for(Iterator iter = interfacesMethodsIterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            if(localMethodsSignature(m.signature()).isEmpty())
            {
                SimpleSet s = superclass().methodsSignature(m.signature());
                Iterator i2 = s.iterator();
                do
                {
                    if(!i2.hasNext())
                        break;
                    MethodDecl n = (MethodDecl)i2.next();
                    if(n.accessibleFrom(this))
                        interfaceMethodCompatibleWithInherited(m, n);
                } while(true);
                if(s.isEmpty())
                {
                    i2 = interfacesMethodsSignature(m.signature()).iterator();
                    while(i2.hasNext()) 
                    {
                        MethodDecl n = (MethodDecl)i2.next();
                        if(!n.mayOverrideReturn(m) && !m.mayOverrideReturn(n))
                            error((new StringBuilder()).append("Xthe return type of method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append(" does not match the return type of method ").append(n.signature()).append(" in ").append(n.hostType().typeName()).append(" and may thus not be overriden").toString());
                    }
                }
            }
        }

    }

    private void interfaceMethodCompatibleWithInherited(MethodDecl m, MethodDecl n)
    {
        if(n.isStatic())
            error("Xa static method may not hide an instance method");
        if(!n.isAbstract() && !n.isPublic())
            error((new StringBuilder()).append("Xoverriding access modifier error for ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append(" and ").append(n.hostType().typeName()).toString());
        if(!n.mayOverrideReturn(m) && !m.mayOverrideReturn(m))
            error((new StringBuilder()).append("Xthe return type of method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append(" does not match the return type of method ").append(n.signature()).append(" in ").append(n.hostType().typeName()).append(" and may thus not be overriden").toString());
        if(!n.isAbstract())
        {
            for(int i = 0; i < n.getNumException(); i++)
            {
                Access e = n.getException(i);
                boolean found = false;
                for(int j = 0; !found && j < m.getNumException(); j++)
                    if(e.type().instanceOf(m.getException(j).type()))
                        found = true;

                if(!found && e.type().isUncheckedException())
                    error((new StringBuilder()).append("X").append(n.signature()).append(" in ").append(n.hostType().typeName()).append(" may not throw more checked exceptions than overridden method ").append(m.signature()).append(" in ").append(m.hostType().typeName()).toString());
            }

        }
    }

    public TypeDecl makeGeneric(Signatures.ClassSignature s)
    {
        if(s.hasFormalTypeParameters())
        {
            ASTNode node = getParent();
            int index = node.getIndexOfChild(this);
            node.setChild(new GenericClassDecl(getModifiersNoTransform(), getID(), s.hasSuperclassSignature() ? new Opt(s.superclassSignature()) : getSuperClassAccessOptNoTransform(), s.hasSuperinterfaceSignature() ? s.superinterfaceSignature() : getImplementsListNoTransform(), getBodyDeclListNoTransform(), s.typeParameters()), index);
            return (TypeDecl)node.getChildNoTransform(index);
        }
        if(s.hasSuperclassSignature())
            setSuperClassAccessOpt(new Opt(s.superclassSignature()));
        if(s.hasSuperinterfaceSignature())
            setImplementsList(s.superinterfaceSignature());
        return this;
    }

    public ClassDecl substitutedClassDecl(Parameterization parTypeDecl)
    {
        ClassDecl c = new ClassDeclSubstituted(getModifiers().fullCopy(), getID(), hasSuperClassAccess() ? new Opt(getSuperClassAccess().type().substitute(parTypeDecl)) : new Opt(), getImplementsList().substitute(parTypeDecl), this);
        return c;
    }

    public void jimplify1phase2()
    {
        SootClass sc = getSootClassDecl();
        sc.setResolvingLevel(0);
        sc.setModifiers(sootTypeModifiers());
        sc.setApplicationClass();
        SourceFileTag st = new SourceFileTag(sourceNameWithoutPath());
        st.setAbsolutePath(compilationUnit().pathName());
        sc.addTag(st);
        if(hasSuperclass())
            sc.setSuperclass(superclass().getSootClassDecl());
        Iterator iter = interfacesIterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(!sc.implementsInterface(typeDecl.getSootClassDecl().getName()))
                sc.addInterface(typeDecl.getSootClassDecl());
        } while(true);
        if(isNestedType())
            sc.setOuterClass(enclosingType().getSootClassDecl());
        sc.setResolvingLevel(1);
        super.jimplify1phase2();
        sc.setResolvingLevel(2);
    }

    public ClassDecl()
    {
        interfacesMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        unimplementedMethods_computed = false;
        hasAbstract_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new Opt(), 1);
        setChild(new List(), 2);
        setChild(new List(), 3);
    }

    public ClassDecl(Modifiers p0, String p1, Opt p2, List p3, List p4)
    {
        interfacesMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        unimplementedMethods_computed = false;
        hasAbstract_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
    }

    public ClassDecl(Modifiers p0, Symbol p1, Opt p2, List p3, List p4)
    {
        interfacesMethodsSignatureMap_computed = false;
        methodsSignatureMap_computed = false;
        memberFieldsMap_computed = false;
        unimplementedMethods_computed = false;
        hasAbstract_computed = false;
        isString_computed = false;
        isObject_computed = false;
        isCircular_visited = -1;
        isCircular_computed = false;
        isCircular_initialized = false;
        implementedInterfaces_computed = false;
        sootClass_computed = false;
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

    private boolean refined_TypeConversion_ClassDecl_castingConversionTo_TypeDecl(TypeDecl type)
    {
        if(type.isArrayDecl())
            return isObject();
        if(type.isClassDecl())
            return this == type || instanceOf(type) || type.instanceOf(this);
        if(type.isInterfaceDecl())
            return !isFinal() || instanceOf(type);
        else
            return super.castingConversionTo(type);
    }

    private boolean refined_Generics_ClassDecl_castingConversionTo_TypeDecl(TypeDecl type)
    {
        TypeDecl S = this;
        TypeDecl T = type;
        if(T instanceof TypeVariable)
        {
            TypeVariable t = (TypeVariable)T;
            if(t.getNumTypeBound() == 0)
                return true;
            for(int i = 0; i < t.getNumTypeBound(); i++)
                if(castingConversionTo(t.getTypeBound(i).type()))
                    return true;

            return false;
        }
        if(T.isClassDecl() && (S.erasure() != S || T.erasure() != T))
            return S.erasure().castingConversionTo(T.erasure());
        else
            return refined_TypeConversion_ClassDecl_castingConversionTo_TypeDecl(type);
    }

    private SootClass refined_EmitJimpleRefinements_ClassDecl_sootClass()
    {
        boolean needAddclass = false;
        SootClass sc = null;
        if(Scene.v().containsClass(jvmName()))
        {
            SootClass cl = Scene.v().getSootClass(jvmName());
            try
            {
                soot.MethodSource source = cl.getMethodByName("<clinit>").getSource();
                if(source instanceof CoffiMethodSource)
                {
                    Scene.v().removeClass(cl);
                    needAddclass = true;
                }
            }
            catch(RuntimeException runtimeexception) { }
            sc = cl;
        } else
        {
            needAddclass = true;
        }
        if(needAddclass)
        {
            if(options().verbose())
                System.out.println((new StringBuilder()).append("Creating from source ").append(jvmName()).toString());
            sc = new SootClass(jvmName());
            sc.setResolvingLevel(0);
            Scene.v().addClass(sc);
        }
        return sc;
    }

    public Constant cast(Constant c)
    {
        ASTNode.State state = state();
        return Constant.create(c.stringValue());
    }

    public Constant add(Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create((new StringBuilder()).append(c1.stringValue()).append(c2.stringValue()).toString());
    }

    public Constant questionColon(Constant cond, Constant c1, Constant c2)
    {
        ASTNode.State state = state();
        return Constant.create(cond.booleanValue() ? c1.stringValue() : c2.stringValue());
    }

    public boolean eqIsTrue(Expr left, Expr right)
    {
        ASTNode.State state = state();
        return isString() && left.constant().stringValue().equals(right.constant().stringValue());
    }

    public int lineNumber()
    {
        ASTNode.State state = state();
        return getLine(IDstart);
    }

    public Collection lookupSuperConstructor()
    {
        ASTNode.State state = state();
        return ((Collection) (hasSuperclass() ? superclass().constructors() : Collections.EMPTY_LIST));
    }

    public boolean noConstructor()
    {
        ASTNode.State state = state();
        if(!compilationUnit().fromSource())
            return false;
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i) instanceof ConstructorDecl)
                return false;

        return true;
    }

    public SimpleSet interfacesMethodsSignature(String signature)
    {
        ASTNode.State state = state();
        SimpleSet set = (SimpleSet)interfacesMethodsSignatureMap().get(signature);
        if(set != null)
            return set;
        else
            return SimpleSet.emptySet;
    }

    public HashMap interfacesMethodsSignatureMap()
    {
        if(interfacesMethodsSignatureMap_computed)
            return interfacesMethodsSignatureMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        interfacesMethodsSignatureMap_value = interfacesMethodsSignatureMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            interfacesMethodsSignatureMap_computed = true;
        return interfacesMethodsSignatureMap_value;
    }

    private HashMap interfacesMethodsSignatureMap_compute()
    {
        HashMap map = new HashMap();
        for(Iterator iter = interfacesIterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (InterfaceDecl)iter.next();
            Iterator i2 = typeDecl.methodsIterator();
            while(i2.hasNext()) 
            {
                MethodDecl m = (MethodDecl)i2.next();
                putSimpleSetElement(map, m.signature(), m);
            }
        }

        return map;
    }

    public HashMap methodsSignatureMap()
    {
        if(methodsSignatureMap_computed)
            return methodsSignatureMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        methodsSignatureMap_value = methodsSignatureMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            methodsSignatureMap_computed = true;
        return methodsSignatureMap_value;
    }

    private HashMap methodsSignatureMap_compute()
    {
        HashMap map = new HashMap(localMethodsSignatureMap());
        if(hasSuperclass())
        {
            Iterator iter = superclass().methodsIterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                if(!m.isPrivate() && m.accessibleFrom(this) && !localMethodsSignatureMap().containsKey(m.signature()) && (!(m instanceof MethodDeclSubstituted) || !localMethodsSignatureMap().containsKey(m.sourceMethodDecl().signature())))
                    putSimpleSetElement(map, m.signature(), m);
            } while(true);
        }
        for(Iterator outerIter = interfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)outerIter.next();
            Iterator iter = typeDecl.methodsIterator();
            while(iter.hasNext()) 
            {
                MethodDecl m = (MethodDecl)iter.next();
                if(!m.isPrivate() && m.accessibleFrom(this) && !localMethodsSignatureMap().containsKey(m.signature()) && (!(m instanceof MethodDeclSubstituted) || !localMethodsSignatureMap().containsKey(m.sourceMethodDecl().signature())) && allMethodsAbstract((SimpleSet)map.get(m.signature())) && (!(m instanceof MethodDeclSubstituted) || allMethodsAbstract((SimpleSet)map.get(m.sourceMethodDecl().signature()))))
                    putSimpleSetElement(map, m.signature(), m);
            }
        }

        return map;
    }

    public SimpleSet ancestorMethods(String signature)
    {
        Object _parameters = signature;
        if(ancestorMethods_String_values == null)
            ancestorMethods_String_values = new HashMap(4);
        if(ancestorMethods_String_values.containsKey(_parameters))
            return (SimpleSet)ancestorMethods_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet ancestorMethods_String_value = ancestorMethods_compute(signature);
        if(isFinal && num == state().boundariesCrossed)
            ancestorMethods_String_values.put(_parameters, ancestorMethods_String_value);
        return ancestorMethods_String_value;
    }

    private SimpleSet ancestorMethods_compute(String signature)
    {
        SimpleSet set = SimpleSet.emptySet;
        if(hasSuperclass())
        {
            Iterator iter = superclass().localMethodsSignature(signature).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                if(!m.isPrivate())
                    set = set.add(m);
            } while(true);
        }
        if(set.size() != 1 || ((MethodDecl)set.iterator().next()).isAbstract())
        {
            for(Iterator iter = interfacesMethodsSignature(signature).iterator(); iter.hasNext();)
            {
                MethodDecl m = (MethodDecl)iter.next();
                set = set.add(m);
            }

        }
        if(!hasSuperclass())
            return set;
        if(set.size() == 1)
        {
            MethodDecl m = (MethodDecl)set.iterator().next();
            if(!m.isAbstract())
            {
                boolean done = true;
                Iterator iter = superclass().ancestorMethods(signature).iterator();
                do
                {
                    if(!iter.hasNext())
                        break;
                    MethodDecl n = (MethodDecl)iter.next();
                    if(n.isPrivate() || !n.accessibleFrom(m.hostType()))
                        done = false;
                } while(true);
                if(done)
                    return set;
            }
        }
        for(Iterator iter = superclass().ancestorMethods(signature).iterator(); iter.hasNext();)
        {
            MethodDecl m = (MethodDecl)iter.next();
            set = set.add(m);
        }

        return set;
    }

    public SimpleSet memberTypes(String name)
    {
        Object _parameters = name;
        if(memberTypes_String_values == null)
            memberTypes_String_values = new HashMap(4);
        if(memberTypes_String_values.containsKey(_parameters))
            return (SimpleSet)memberTypes_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet memberTypes_String_value = memberTypes_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            memberTypes_String_values.put(_parameters, memberTypes_String_value);
        return memberTypes_String_value;
    }

    private SimpleSet memberTypes_compute(String name)
    {
        SimpleSet set = localTypeDecls(name);
        if(!set.isEmpty())
            return set;
        for(Iterator outerIter = interfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl type = (TypeDecl)outerIter.next();
            Iterator iter = type.memberTypes(name).iterator();
            while(iter.hasNext()) 
            {
                TypeDecl decl = (TypeDecl)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this))
                    set = set.add(decl);
            }
        }

        if(hasSuperclass())
        {
            Iterator iter = superclass().memberTypes(name).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                TypeDecl decl = (TypeDecl)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this))
                    set = set.add(decl);
            } while(true);
        }
        return set;
    }

    public HashMap memberFieldsMap()
    {
        if(memberFieldsMap_computed)
            return memberFieldsMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        memberFieldsMap_value = memberFieldsMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            memberFieldsMap_computed = true;
        return memberFieldsMap_value;
    }

    private HashMap memberFieldsMap_compute()
    {
        HashMap map = new HashMap(localFieldsMap());
        if(hasSuperclass())
        {
            Iterator iter = superclass().fieldsIterator();
            do
            {
                if(!iter.hasNext())
                    break;
                FieldDeclaration decl = (FieldDeclaration)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this) && !localFieldsMap().containsKey(decl.name()))
                    putSimpleSetElement(map, decl.name(), decl);
            } while(true);
        }
        for(Iterator outerIter = interfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl type = (TypeDecl)outerIter.next();
            Iterator iter = type.fieldsIterator();
            while(iter.hasNext()) 
            {
                FieldDeclaration decl = (FieldDeclaration)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this) && !localFieldsMap().containsKey(decl.name()))
                    putSimpleSetElement(map, decl.name(), decl);
            }
        }

        return map;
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
        SimpleSet fields = localFields(name);
        if(!fields.isEmpty())
            return fields;
        if(hasSuperclass())
        {
            Iterator iter = superclass().memberFields(name).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                FieldDeclaration decl = (FieldDeclaration)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this))
                    fields = fields.add(decl);
            } while(true);
        }
        for(Iterator outerIter = interfacesIterator(); outerIter.hasNext();)
        {
            TypeDecl type = (TypeDecl)outerIter.next();
            Iterator iter = type.memberFields(name).iterator();
            while(iter.hasNext()) 
            {
                FieldDeclaration decl = (FieldDeclaration)iter.next();
                if(!decl.isPrivate() && decl.accessibleFrom(this))
                    fields = fields.add(decl);
            }
        }

        return fields;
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
        Collection c = new ArrayList();
        Iterator iter = interfacesMethodsIterator();
label0:
        do
        {
            MethodDecl m;
            boolean implemented;
label1:
            {
                if(!iter.hasNext())
                    break label0;
                m = (MethodDecl)iter.next();
                implemented = false;
                SimpleSet set = localMethodsSignature(m.signature());
                if(set.size() == 1)
                {
                    MethodDecl n = (MethodDecl)set.iterator().next();
                    if(!n.isAbstract())
                        implemented = true;
                }
                if(implemented)
                    break label1;
                set = ancestorMethods(m.signature());
                Iterator i2 = set.iterator();
                MethodDecl n;
                do
                {
                    if(!i2.hasNext())
                        break label1;
                    n = (MethodDecl)i2.next();
                } while(n.isAbstract());
                implemented = true;
            }
            if(!implemented)
                c.add(m);
        } while(true);
        if(hasSuperclass())
        {
            iter = superclass().unimplementedMethods().iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                SimpleSet set = localMethodsSignature(m.signature());
                if(set.size() == 1)
                {
                    MethodDecl n = (MethodDecl)set.iterator().next();
                    if(n.isAbstract() || !n.overrides(m))
                        c.add(m);
                } else
                {
                    c.add(m);
                }
            } while(true);
        }
        iter = localMethodsIterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(m.isAbstract())
                c.add(m);
        } while(true);
        return c;
    }

    public boolean hasAbstract()
    {
        if(hasAbstract_computed)
            return hasAbstract_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        hasAbstract_value = hasAbstract_compute();
        if(isFinal && num == state().boundariesCrossed)
            hasAbstract_computed = true;
        return hasAbstract_value;
    }

    private boolean hasAbstract_compute()
    {
        return !unimplementedMethods().isEmpty();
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
        if(refined_Generics_ClassDecl_castingConversionTo_TypeDecl(type))
            return true;
        boolean canUnboxThis = !unboxed().isUnknown();
        boolean canUnboxType = !type.unboxed().isUnknown();
        if(canUnboxThis && !canUnboxType)
            return unboxed().wideningConversionTo(type);
        else
            return false;
    }

    public boolean isClassDecl()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isString()
    {
        if(isString_computed)
            return isString_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isString_value = isString_compute();
        if(isFinal && num == state().boundariesCrossed)
            isString_computed = true;
        return isString_value;
    }

    private boolean isString_compute()
    {
        return fullName().equals("java.lang.String");
    }

    public boolean isObject()
    {
        if(isObject_computed)
            return isObject_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isObject_value = isObject_compute();
        if(isFinal && num == state().boundariesCrossed)
            isObject_computed = true;
        return isObject_value;
    }

    private boolean isObject_compute()
    {
        return name().equals("Object") && packageName().equals("java.lang");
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

    public boolean isSupertypeOfClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        if(super.isSupertypeOfClassDecl(type))
            return true;
        else
            return type.hasSuperclass() && type.superclass() != null && type.superclass().instanceOf(this);
    }

    public boolean isSupertypeOfInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return isObject();
    }

    public boolean isSupertypeOfArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(super.isSupertypeOfArrayDecl(type))
            return true;
        else
            return type.hasSuperclass() && type.superclass() != null && type.superclass().instanceOf(this);
    }

    public boolean isInnerClass()
    {
        ASTNode.State state = state();
        return isNestedType() && !isStatic() && enclosingType().isClassDecl();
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
        if(hasSuperClassAccess())
        {
            for(Access a = getSuperClassAccess().lastAccess(); a != null; a = !a.isQualified() || !a.qualifier().isTypeAccess() ? null : (Access)a.qualifier())
                if(a.type().isCircular())
                    return true;

        }
        for(int i = 0; i < getNumImplements(); i++)
        {
            for(Access a = getImplements(i).lastAccess(); a != null; a = !a.isQualified() || !a.qualifier().isTypeAccess() ? null : (Access)a.qualifier())
                if(a.type().isCircular())
                    return true;

        }

        return false;
    }

    public Annotation annotation(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        Annotation a = super.annotation(typeDecl);
        if(a != null)
            return a;
        if(hasSuperclass() && typeDecl.annotation(lookupType("java.lang.annotation", "Inherited")) != null)
            return superclass().annotation(typeDecl);
        else
            return null;
    }

    public HashSet implementedInterfaces()
    {
        if(implementedInterfaces_computed)
            return implementedInterfaces_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        implementedInterfaces_value = implementedInterfaces_compute();
        if(isFinal && num == state().boundariesCrossed)
            implementedInterfaces_computed = true;
        return implementedInterfaces_value;
    }

    private HashSet implementedInterfaces_compute()
    {
        HashSet set = new HashSet();
        if(hasSuperclass())
            set.addAll(superclass().implementedInterfaces());
        InterfaceDecl decl;
        for(Iterator iter = interfacesIterator(); iter.hasNext(); set.addAll(decl.implementedInterfaces()))
        {
            decl = (InterfaceDecl)iter.next();
            set.add(decl);
        }

        return set;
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
        return type.supertypeClassDecl(this);
    }

    public boolean supertypeClassDecl(ClassDecl type)
    {
        ASTNode.State state = state();
        return super.supertypeClassDecl(type) || type.hasSuperclass() && type.superclass() != null && type.superclass().subtype(this);
    }

    public boolean supertypeInterfaceDecl(InterfaceDecl type)
    {
        ASTNode.State state = state();
        return isObject();
    }

    public boolean supertypeArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        if(super.supertypeArrayDecl(type))
            return true;
        else
            return type.hasSuperclass() && type.superclass() != null && type.superclass().subtype(this);
    }

    public TypeDecl superEnclosing()
    {
        ASTNode.State state = state();
        return superclass().erasure().enclosing();
    }

    public SootClass sootClass()
    {
        if(sootClass_computed)
            return sootClass_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sootClass_value = sootClass_compute();
        if(isFinal && num == state().boundariesCrossed)
            sootClass_computed = true;
        return sootClass_value;
    }

    private SootClass sootClass_compute()
    {
        if(!Scene.v().isIncrementalBuild())
            return refined_EmitJimpleRefinements_ClassDecl_sootClass();
        if(Scene.v().containsClass(jvmName()))
            Scene.v().removeClass(Scene.v().getSootClass(jvmName()));
        SootClass sc = null;
        if(options().verbose())
            System.out.println((new StringBuilder()).append("Creating from source ").append(jvmName()).toString());
        sc = new SootClass(jvmName());
        sc.setResolvingLevel(0);
        Scene.v().addClass(sc);
        return sc;
    }

    public String typeDescriptor()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append("L").append(jvmName().replace('.', '/')).append(";").toString();
    }

    public SimpleSet bridgeCandidates(String signature)
    {
        ASTNode.State state = state();
        SimpleSet set = ancestorMethods(signature);
        for(Iterator iter = interfacesMethodsSignature(signature).iterator(); iter.hasNext();)
            set = set.add(iter.next());

        return set;
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return super.Define_boolean_mayBeFinal(caller, child);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getImplementsListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        }
        if(caller == getSuperClassAccessOptNoTransform())
            return NameType.TYPE_NAME;
        else
            return super.Define_NameType_nameType(caller, child);
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        if(caller == getImplementsListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return hostType();
        }
        if(caller == getSuperClassAccessOptNoTransform())
            return hostType();
        else
            return super.Define_TypeDecl_hostType(caller, child);
    }

    public boolean Define_boolean_withinSuppressWarnings(ASTNode caller, ASTNode child, String s)
    {
        if(caller == getImplementsListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return hasAnnotationSuppressWarnings(s) || withinSuppressWarnings(s);
        }
        if(caller == getSuperClassAccessOptNoTransform())
            return hasAnnotationSuppressWarnings(s) || withinSuppressWarnings(s);
        else
            return super.Define_boolean_withinSuppressWarnings(caller, child, s);
    }

    public boolean Define_boolean_withinDeprecatedAnnotation(ASTNode caller, ASTNode child)
    {
        if(caller == getImplementsListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return isDeprecated() || withinDeprecatedAnnotation();
        }
        if(caller == getSuperClassAccessOptNoTransform())
            return isDeprecated() || withinDeprecatedAnnotation();
        else
            return super.Define_boolean_withinDeprecatedAnnotation(caller, child);
    }

    public boolean Define_boolean_inExtendsOrImplements(ASTNode caller, ASTNode child)
    {
        if(caller == getImplementsListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return true;
        }
        if(caller == getSuperClassAccessOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_inExtendsOrImplements(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected boolean interfacesMethodsSignatureMap_computed;
    protected HashMap interfacesMethodsSignatureMap_value;
    protected boolean methodsSignatureMap_computed;
    protected HashMap methodsSignatureMap_value;
    protected Map ancestorMethods_String_values;
    protected Map memberTypes_String_values;
    protected boolean memberFieldsMap_computed;
    protected HashMap memberFieldsMap_value;
    protected Map memberFields_String_values;
    protected boolean unimplementedMethods_computed;
    protected Collection unimplementedMethods_value;
    protected boolean hasAbstract_computed;
    protected boolean hasAbstract_value;
    protected Map castingConversionTo_TypeDecl_values;
    protected boolean isString_computed;
    protected boolean isString_value;
    protected boolean isObject_computed;
    protected boolean isObject_value;
    protected Map instanceOf_TypeDecl_values;
    protected int isCircular_visited;
    protected boolean isCircular_computed;
    protected boolean isCircular_initialized;
    protected boolean isCircular_value;
    protected boolean implementedInterfaces_computed;
    protected HashSet implementedInterfaces_value;
    protected Map subtype_TypeDecl_values;
    protected boolean sootClass_computed;
    protected SootClass sootClass_value;
}
