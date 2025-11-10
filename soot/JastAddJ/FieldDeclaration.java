// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDeclaration.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;
import soot.tagkit.*;

// Referenced classes of package soot.JastAddJ:
//            MemberDecl, BoundFieldAccess, ThisAccess, StaticInitializer, 
//            InstanceInitializer, ConstructorDecl, Variable, Opt, 
//            FieldDeclarationSubstituted, MethodDecl, Modifiers, List, 
//            Modifier, ParameterDeclaration, Block, ReturnStmt, 
//            ExprStmt, AssignSimpleExpr, VarAccess, ASTNode, 
//            Access, Expr, PrimitiveType, TypeDecl, 
//            SimpleSet, Constant, NameType, FieldDecl, 
//            Parameterization, BodyDecl

public class FieldDeclaration extends MemberDecl
    implements Cloneable, SimpleSet, Iterator, Variable
{

    public void flushCache()
    {
        super.flushCache();
        accessibleFrom_TypeDecl_values = null;
        exceptions_computed = false;
        exceptions_value = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        constant_computed = false;
        constant_value = null;
        usesTypeVariable_computed = false;
        sourceVariableDecl_computed = false;
        sourceVariableDecl_value = null;
        sootRef_computed = false;
        sootRef_value = null;
        throwTypes_computed = false;
        throwTypes_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public FieldDeclaration clone()
        throws CloneNotSupportedException
    {
        FieldDeclaration node = (FieldDeclaration)super.clone();
        node.accessibleFrom_TypeDecl_values = null;
        node.exceptions_computed = false;
        node.exceptions_value = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.constant_computed = false;
        node.constant_value = null;
        node.usesTypeVariable_computed = false;
        node.sourceVariableDecl_computed = false;
        node.sourceVariableDecl_value = null;
        node.sootRef_computed = false;
        node.sootRef_value = null;
        node.throwTypes_computed = false;
        node.throwTypes_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public FieldDeclaration copy()
    {
        try
        {
            FieldDeclaration node = clone();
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

    public FieldDeclaration fullCopy()
    {
        FieldDeclaration tree = copy();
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

    public Access createQualifiedBoundAccess()
    {
        if(isStatic())
            return hostType().createQualifiedAccess().qualifiesAccess(new BoundFieldAccess(this));
        else
            return (new ThisAccess("this")).qualifiesAccess(new BoundFieldAccess(this));
    }

    public Access createBoundFieldAccess()
    {
        return createQualifiedBoundAccess();
    }

    public SimpleSet add(Object o)
    {
        return (new SimpleSet.SimpleSetImpl()).add(this).add(o);
    }

    public boolean isSingleton()
    {
        return true;
    }

    public boolean isSingleton(Object o)
    {
        return contains(o);
    }

    public Iterator iterator()
    {
        iterElem = this;
        return this;
    }

    public boolean hasNext()
    {
        return iterElem != null;
    }

    public Object next()
    {
        Object o = iterElem;
        iterElem = null;
        return o;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void definiteAssignment()
    {
        super.definiteAssignment();
        if(isBlank() && isFinal() && isClassVariable())
        {
            boolean found = false;
            TypeDecl typeDecl = hostType();
            for(int i = 0; i < typeDecl.getNumBodyDecl(); i++)
            {
                if(typeDecl.getBodyDecl(i) instanceof StaticInitializer)
                {
                    StaticInitializer s = (StaticInitializer)typeDecl.getBodyDecl(i);
                    if(s.isDAafter(this))
                        found = true;
                    continue;
                }
                if(!(typeDecl.getBodyDecl(i) instanceof FieldDeclaration))
                    continue;
                FieldDeclaration f = (FieldDeclaration)typeDecl.getBodyDecl(i);
                if(f.isStatic() && f.isDAafter(this))
                    found = true;
            }

            if(!found)
                error((new StringBuilder()).append("blank final class variable ").append(name()).append(" in ").append(hostType().typeName()).append(" is not definitely assigned in static initializer").toString());
        }
        if(isBlank() && isFinal() && isInstanceVariable())
        {
            TypeDecl typeDecl = hostType();
            boolean found = false;
            for(int i = 0; !found && i < typeDecl.getNumBodyDecl(); i++)
            {
                if(typeDecl.getBodyDecl(i) instanceof FieldDeclaration)
                {
                    FieldDeclaration f = (FieldDeclaration)typeDecl.getBodyDecl(i);
                    if(!f.isStatic() && f.isDAafter(this))
                        found = true;
                    continue;
                }
                if(!(typeDecl.getBodyDecl(i) instanceof InstanceInitializer))
                    continue;
                InstanceInitializer ii = (InstanceInitializer)typeDecl.getBodyDecl(i);
                if(ii.getBlock().isDAafter(this))
                    found = true;
            }

            Iterator iter = typeDecl.constructors().iterator();
            do
            {
                if(found || !iter.hasNext())
                    break;
                ConstructorDecl c = (ConstructorDecl)iter.next();
                if(!c.isDAafter(this))
                    error((new StringBuilder()).append("blank final instance variable ").append(name()).append(" in ").append(hostType().typeName()).append(" is not definitely assigned after ").append(c.signature()).toString());
            } while(true);
        }
        if(isBlank() && hostType().isInterfaceDecl())
            error((new StringBuilder()).append("variable  ").append(name()).append(" in ").append(hostType().typeName()).append(" which is an interface must have an initializer").toString());
    }

    public void checkModifiers()
    {
        super.checkModifiers();
        if(hostType().isInterfaceDecl())
        {
            if(isProtected())
                error("an interface field may not be protected");
            if(isPrivate())
                error("an interface field may not be private");
            if(isTransient())
                error("an interface field may not be transient");
            if(isVolatile())
                error("an interface field may not be volatile");
        }
    }

    public void nameCheck()
    {
        super.nameCheck();
        Iterator iter = hostType().memberFields(name()).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Variable v = (Variable)iter.next();
            if(v != this && v.hostType() == hostType())
                error((new StringBuilder()).append("field named ").append(name()).append(" is multiply declared in type ").append(hostType().typeName()).toString());
        } while(true);
    }

    public FieldDeclaration(Modifiers m, Access type, String name)
    {
        this(m, type, name, new Opt());
    }

    public FieldDeclaration(Modifiers m, Access type, String name, Expr init)
    {
        this(m, type, name, new Opt(init));
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(name()).toString());
        if(hasInit())
        {
            s.append(" = ");
            getInit().toString(s);
        }
        s.append(";");
    }

    public void typeCheck()
    {
        if(hasInit())
        {
            TypeDecl source = getInit().type();
            TypeDecl dest = type();
            if(!source.assignConversionTo(dest, getInit()))
                error((new StringBuilder()).append("can not assign field ").append(name()).append(" of type ").append(dest.typeName()).append(" a value of type ").append(source.typeName()).toString());
        }
    }

    public FieldDecl getFieldDecl()
    {
        return fieldDecl;
    }

    public void setFieldDecl(FieldDecl fieldDecl)
    {
        this.fieldDecl = fieldDecl;
    }

    public BodyDecl substitutedBodyDecl(Parameterization parTypeDecl)
    {
        FieldDeclaration f = new FieldDeclarationSubstituted(getModifiers().fullCopy(), getTypeAccess().type().substituteReturnType(parTypeDecl), getID(), new Opt(), this);
        return f;
    }

    public MethodDecl createAccessor(TypeDecl fieldQualifier)
    {
        MethodDecl m = (MethodDecl)fieldQualifier.getAccessor(this, "field_read");
        if(m != null)
            return m;
        int accessorIndex = fieldQualifier.accessorCounter++;
        Modifiers modifiers = new Modifiers(new List());
        modifiers.addModifier(new soot.JastAddJ.Modifier("static"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("synthetic"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("public"));
        List parameters = new List();
        if(!isStatic())
            parameters.add(new ParameterDeclaration(fieldQualifier.createQualifiedAccess(), "that"));
        m = new MethodDecl(modifiers, type().createQualifiedAccess(), (new StringBuilder()).append("get$").append(name()).append("$access$").append(accessorIndex).toString(), parameters, new List(), new Opt(new Block((new List()).add(new ReturnStmt(createAccess())))));
        m = fieldQualifier.addMemberMethod(m);
        fieldQualifier.addAccessor(this, "field_read", m);
        return m;
    }

    public MethodDecl createAccessorWrite(TypeDecl fieldQualifier)
    {
        MethodDecl m = (MethodDecl)fieldQualifier.getAccessor(this, "field_write");
        if(m != null)
            return m;
        int accessorIndex = fieldQualifier.accessorCounter++;
        Modifiers modifiers = new Modifiers(new List());
        modifiers.addModifier(new soot.JastAddJ.Modifier("static"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("synthetic"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("public"));
        List parameters = new List();
        if(!isStatic())
            parameters.add(new ParameterDeclaration(fieldQualifier.createQualifiedAccess(), "that"));
        parameters.add(new ParameterDeclaration(type().createQualifiedAccess(), "value"));
        m = new MethodDecl(modifiers, type().createQualifiedAccess(), (new StringBuilder()).append("set$").append(name()).append("$access$").append(accessorIndex).toString(), parameters, new List(), new Opt(new Block((new List()).add(new ExprStmt(new AssignSimpleExpr(createAccess(), new VarAccess("value")))).add(new ReturnStmt(new Opt(new VarAccess("value")))))));
        m = fieldQualifier.addMemberMethod(m);
        fieldQualifier.addAccessor(this, "field_write", m);
        return m;
    }

    private Access createAccess()
    {
        Access fieldAccess = new BoundFieldAccess(this);
        return ((Access) (isStatic() ? fieldAccess : (new VarAccess("that")).qualifiesAccess(fieldAccess)));
    }

    public void jimplify1phase2()
    {
        String name = name();
        Type type = type().getSootType();
        int modifiers = sootTypeModifiers();
        if(!hostType().getSootClassDecl().declaresFieldByName(name))
        {
            SootField f = Scene.v().makeSootField(name, type, modifiers);
            hostType().getSootClassDecl().addField(f);
            if(isStatic() && isFinal() && isConstant() && (type().isPrimitive() || type().isString()))
                if(type().isString())
                    f.addTag(new StringConstantValueTag(constant().stringValue()));
                else
                if(type().isLong())
                    f.addTag(new LongConstantValueTag(constant().longValue()));
                else
                if(type().isDouble())
                    f.addTag(new DoubleConstantValueTag(constant().doubleValue()));
                else
                if(type().isFloat())
                    f.addTag(new FloatConstantValueTag(constant().floatValue()));
                else
                if(type().isIntegralType())
                    f.addTag(new IntegerConstantValueTag(constant().intValue()));
            sootField = f;
        } else
        {
            sootField = hostType().getSootClassDecl().getFieldByName(name);
        }
        addAttributes();
    }

    public void addAttributes()
    {
        super.addAttributes();
        ArrayList c = new ArrayList();
        getModifiers().addRuntimeVisibleAnnotationsAttribute(c);
        getModifiers().addRuntimeInvisibleAnnotationsAttribute(c);
        getModifiers().addSourceOnlyAnnotations(c);
        Tag tag;
        for(Iterator iter = c.iterator(); iter.hasNext(); sootField.addTag(tag))
            tag = (Tag)iter.next();

    }

    public void checkWarnings()
    {
        if(hasInit() && !suppressWarnings("unchecked"))
            checkUncheckedConversion(getInit().type(), type());
    }

    public FieldDeclaration()
    {
        fieldDecl = null;
        exceptions_computed = false;
        constant_computed = false;
        usesTypeVariable_computed = false;
        sourceVariableDecl_computed = false;
        sootRef_computed = false;
        throwTypes_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 2);
    }

    public FieldDeclaration(Modifiers p0, Access p1, String p2, Opt p3)
    {
        fieldDecl = null;
        exceptions_computed = false;
        constant_computed = false;
        usesTypeVariable_computed = false;
        sourceVariableDecl_computed = false;
        sootRef_computed = false;
        throwTypes_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
    }

    public FieldDeclaration(Modifiers p0, Access p1, Symbol p2, Opt p3)
    {
        fieldDecl = null;
        exceptions_computed = false;
        constant_computed = false;
        usesTypeVariable_computed = false;
        sourceVariableDecl_computed = false;
        sootRef_computed = false;
        throwTypes_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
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

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasInit()
    {
        return getInitOpt().getNumChild() != 0;
    }

    public Expr getInit()
    {
        return (Expr)getInitOpt().getChild(0);
    }

    public void setInit(Expr node)
    {
        getInitOpt().setChild(node, 0);
    }

    public Opt getInitOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return isFinal() && hasInit() && getInit().isConstant() && ((type() instanceof PrimitiveType) || type().isString());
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
        if(isPublic())
            return true;
        if(isProtected())
        {
            if(hostPackage().equals(type.hostPackage()))
                return true;
            return type.withinBodyThatSubclasses(hostType()) != null;
        }
        if(isPrivate())
            return hostType().topLevelType() == type.topLevelType();
        else
            return hostPackage().equals(type.hostPackage());
    }

    public Collection exceptions()
    {
        if(exceptions_computed)
            return exceptions_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        exceptions_value = exceptions_compute();
        if(isFinal && num == state().boundariesCrossed)
            exceptions_computed = true;
        return exceptions_value;
    }

    private Collection exceptions_compute()
    {
        HashSet set = new HashSet();
        if(isInstanceVariable() && hasInit())
        {
            collectExceptions(set, this);
            Iterator iter = set.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                TypeDecl typeDecl = (TypeDecl)iter.next();
                if(!getInit().reachedException(typeDecl))
                    iter.remove();
            } while(true);
        }
        return set;
    }

    public int size()
    {
        ASTNode.State state = state();
        return 1;
    }

    public boolean isEmpty()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean contains(Object o)
    {
        ASTNode.State state = state();
        return this == o;
    }

    public boolean isDAafter(Variable v)
    {
        Object _parameters = v;
        if(isDAafter_Variable_values == null)
            isDAafter_Variable_values = new HashMap(4);
        if(isDAafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafter_Variable_value = isDAafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafter_Variable_values.put(_parameters, Boolean.valueOf(isDAafter_Variable_value));
        return isDAafter_Variable_value;
    }

    private boolean isDAafter_compute(Variable v)
    {
        if(v == this)
            return hasInit();
        else
            return hasInit() ? getInit().isDAafter(v) : isDAbefore(v);
    }

    public boolean isDUafter(Variable v)
    {
        Object _parameters = v;
        if(isDUafter_Variable_values == null)
            isDUafter_Variable_values = new HashMap(4);
        if(isDUafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafter_Variable_value = isDUafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafter_Variable_values.put(_parameters, Boolean.valueOf(isDUafter_Variable_value));
        return isDUafter_Variable_value;
    }

    private boolean isDUafter_compute(Variable v)
    {
        if(v == this)
            return !hasInit();
        else
            return hasInit() ? getInit().isDUafter(v) : isDUbefore(v);
    }

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return getModifiers().isSynthetic();
    }

    public boolean isPublic()
    {
        ASTNode.State state = state();
        return getModifiers().isPublic() || hostType().isInterfaceDecl();
    }

    public boolean isPrivate()
    {
        ASTNode.State state = state();
        return getModifiers().isPrivate();
    }

    public boolean isProtected()
    {
        ASTNode.State state = state();
        return getModifiers().isProtected();
    }

    public boolean isStatic()
    {
        ASTNode.State state = state();
        return getModifiers().isStatic() || hostType().isInterfaceDecl();
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        return getModifiers().isFinal() || hostType().isInterfaceDecl();
    }

    public boolean isTransient()
    {
        ASTNode.State state = state();
        return getModifiers().isTransient();
    }

    public boolean isVolatile()
    {
        ASTNode.State state = state();
        return getModifiers().isVolatile();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return getTypeAccess().type();
    }

    public boolean isVoid()
    {
        ASTNode.State state = state();
        return type().isVoid();
    }

    public boolean isParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isClassVariable()
    {
        ASTNode.State state = state();
        return isStatic() || hostType().isInterfaceDecl();
    }

    public boolean isInstanceVariable()
    {
        ASTNode.State state = state();
        return (hostType().isClassDecl() || hostType().isAnonymous()) && !isStatic();
    }

    public boolean isMethodParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isConstructorParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isExceptionHandlerParameter()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLocalVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isBlank()
    {
        ASTNode.State state = state();
        return !hasInit();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public Constant constant()
    {
        if(constant_computed)
            return constant_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constant_value = constant_compute();
        if(isFinal && num == state().boundariesCrossed)
            constant_computed = true;
        return constant_value;
    }

    private Constant constant_compute()
    {
        return type().cast(getInit().constant());
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSuppressWarnings(s);
    }

    public boolean isDeprecated()
    {
        ASTNode.State state = state();
        return getModifiers().hasDeprecatedAnnotation();
    }

    public boolean usesTypeVariable()
    {
        if(usesTypeVariable_computed)
            return usesTypeVariable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        usesTypeVariable_value = usesTypeVariable_compute();
        if(isFinal && num == state().boundariesCrossed)
            usesTypeVariable_computed = true;
        return usesTypeVariable_value;
    }

    private boolean usesTypeVariable_compute()
    {
        return getTypeAccess().usesTypeVariable();
    }

    public Variable sourceVariableDecl()
    {
        if(sourceVariableDecl_computed)
            return sourceVariableDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceVariableDecl_value = sourceVariableDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceVariableDecl_computed = true;
        return sourceVariableDecl_value;
    }

    private Variable sourceVariableDecl_compute()
    {
        return this;
    }

    public boolean visibleTypeParameters()
    {
        ASTNode.State state = state();
        return !isStatic();
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        int result = 0;
        if(isPublic())
            result |= 1;
        if(isProtected())
            result |= 4;
        if(isPrivate())
            result |= 2;
        if(isFinal())
            result |= 0x10;
        if(isStatic())
            result |= 8;
        return result;
    }

    public SootFieldRef sootRef()
    {
        if(sootRef_computed)
            return sootRef_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sootRef_value = sootRef_compute();
        if(isFinal && num == state().boundariesCrossed)
            sootRef_computed = true;
        return sootRef_value;
    }

    private SootFieldRef sootRef_compute()
    {
        return Scene.v().makeFieldRef(hostType().getSootClassDecl(), name(), type().getSootType(), isStatic());
    }

    public FieldDeclaration erasedField()
    {
        ASTNode.State state = state();
        return this;
    }

    public Collection throwTypes()
    {
        if(throwTypes_computed)
            return throwTypes_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        throwTypes_value = throwTypes_compute();
        if(isFinal && num == state().boundariesCrossed)
            throwTypes_computed = true;
        return throwTypes_value;
    }

    private Collection throwTypes_compute()
    {
        Collection tts = new LinkedList();
        tts.add(type());
        return tts;
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSafeVarargs();
    }

    public boolean suppressWarnings(String type)
    {
        ASTNode.State state = state();
        return hasAnnotationSuppressWarnings(type) || withinSuppressWarnings(type);
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        return handlesException_TypeDecl_value;
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getInitOptNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getInitOptNoTransform())
        {
            if(hostType().isAnonymous())
                return true;
            if(!exceptionType.isUncheckedException())
                return true;
            for(Iterator iter = hostType().constructors().iterator(); iter.hasNext();)
            {
                ConstructorDecl decl = (ConstructorDecl)iter.next();
                if(!decl.throwsException(exceptionType))
                    return false;
            }

            return true;
        } else
        {
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
        }
    }

    public boolean Define_boolean_mayBePublic(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePublic(this, caller);
    }

    public boolean Define_boolean_mayBeProtected(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeProtected(this, caller);
    }

    public boolean Define_boolean_mayBePrivate(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePrivate(this, caller);
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeStatic(this, caller);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeFinal(this, caller);
    }

    public boolean Define_boolean_mayBeTransient(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeTransient(this, caller);
    }

    public boolean Define_boolean_mayBeVolatile(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeVolatile(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_declType(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return isStatic() || hostType().isInterfaceDecl();
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("FIELD");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitOptNoTransform())
            return type().componentType();
        else
            return getParent().Define_TypeDecl_expectedType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile MemberDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile BodyDecl clone()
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

    private FieldDeclaration iterElem;
    private FieldDecl fieldDecl;
    public SootField sootField;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map accessibleFrom_TypeDecl_values;
    protected boolean exceptions_computed;
    protected Collection exceptions_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean constant_computed;
    protected Constant constant_value;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_value;
    protected boolean sourceVariableDecl_computed;
    protected Variable sourceVariableDecl_value;
    protected boolean sootRef_computed;
    protected SootFieldRef sootRef_value;
    protected boolean throwTypes_computed;
    protected Collection throwTypes_value;
}
