// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;

// Referenced classes of package soot.JastAddJ:
//            Access, TypeDecl, MethodDecl, Constraints, 
//            VariableArityParameterDeclaration, GenericMethodDecl, ASTNode, List, 
//            Expr, ArrayTypeAccess, ArrayCreationExpr, Opt, 
//            ArrayInit, GenericClassDecl, SimpleSet, ParameterDeclaration, 
//            Body, Variable, TypeVariable, NameType

public class MethodAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        computeDAbefore_int_Variable_values = null;
        exceptionCollection_computed = false;
        exceptionCollection_value = null;
        decls_computed = false;
        decls_value = null;
        decl_computed = false;
        decl_value = null;
        type_computed = false;
        type_value = null;
        typeArguments_MethodDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public MethodAccess clone()
        throws CloneNotSupportedException
    {
        MethodAccess node = (MethodAccess)super.clone();
        node.computeDAbefore_int_Variable_values = null;
        node.exceptionCollection_computed = false;
        node.exceptionCollection_value = null;
        node.decls_computed = false;
        node.decls_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.type_computed = false;
        node.type_value = null;
        node.typeArguments_MethodDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MethodAccess copy()
    {
        try
        {
            MethodAccess node = clone();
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

    public MethodAccess fullCopy()
    {
        MethodAccess tree = copy();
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

    protected void collectExceptions(Collection c, ASTNode target)
    {
        super.collectExceptions(c, target);
        for(int i = 0; i < decl().getNumException(); i++)
            c.add(decl().getException(i).type());

    }

    public void exceptionHandling()
    {
        Iterator iter = exceptionCollection().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl exceptionType = (TypeDecl)iter.next();
            if(!handlesException(exceptionType))
                error((new StringBuilder()).append("").append(decl().hostType().fullName()).append(".").append(this).append(" invoked in ").append(hostType().fullName()).append(" may throw uncaught exception ").append(exceptionType.fullName()).toString());
        } while(true);
    }

    protected boolean reachedException(TypeDecl catchType)
    {
        for(Iterator iter = exceptionCollection().iterator(); iter.hasNext();)
        {
            TypeDecl exceptionType = (TypeDecl)iter.next();
            if(catchType.mayCatch(exceptionType))
                return true;
        }

        return super.reachedException(catchType);
    }

    private static SimpleSet removeInstanceMethods(SimpleSet c)
    {
        SimpleSet set = SimpleSet.emptySet;
        Iterator iter = c.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(m.isStatic())
                set = set.add(m);
        } while(true);
        return set;
    }

    public boolean applicable(MethodDecl decl)
    {
        if(getNumArg() != decl.getNumParameter())
            return false;
        if(!name().equals(decl.name()))
            return false;
        for(int i = 0; i < getNumArg(); i++)
            if(!getArg(i).type().instanceOf(decl.getParameter(i).type()))
                return false;

        return true;
    }

    public MethodAccess(String name, soot.JastAddJ.List args, int start, int end)
    {
        this(name, args);
        setStart(start);
        setEnd(end);
    }

    public void toString(StringBuffer s)
    {
        s.append(name());
        s.append("(");
        if(getNumArg() > 0)
        {
            getArg(0).toString(s);
            for(int i = 1; i < getNumArg(); i++)
            {
                s.append(", ");
                getArg(i).toString(s);
            }

        }
        s.append(")");
    }

    public void nameCheck()
    {
        if(isQualified() && qualifier().isPackageAccess() && !qualifier().isUnknown())
            error((new StringBuilder()).append("The method ").append(decl().signature()).append(" can not be qualified by a package name.").toString());
        if(isQualified() && decl().isAbstract() && qualifier().isSuperAccess())
            error("may not access abstract methods in superclass");
        if(decls().isEmpty() && (!isQualified() || !qualifier().isUnknown()))
        {
            StringBuffer s = new StringBuffer();
            s.append((new StringBuilder()).append("no method named ").append(name()).toString());
            s.append("(");
            for(int i = 0; i < getNumArg(); i++)
            {
                if(i != 0)
                    s.append(", ");
                s.append(getArg(i).type().typeName());
            }

            s.append((new StringBuilder()).append(") in ").append(methodHost()).append(" matches.").toString());
            if(singleCandidateDecl() != null)
                s.append((new StringBuilder()).append(" However, there is a method ").append(singleCandidateDecl().signature()).toString());
            error(s.toString());
        }
        if(decls().size() > 1)
        {
            boolean allAbstract = true;
            Iterator iter = decls().iterator();
            do
            {
                if(!iter.hasNext() || !allAbstract)
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                if(!m.isAbstract() && !m.hostType().isObject())
                    allAbstract = false;
            } while(true);
            if(!allAbstract && validArgs())
            {
                StringBuffer s = new StringBuffer();
                s.append((new StringBuilder()).append("several most specific methods for ").append(this).append("\n").toString());
                MethodDecl m;
                for(Iterator iter = decls().iterator(); iter.hasNext(); s.append((new StringBuilder()).append("    ").append(m.signature()).append(" in ").append(m.hostType().typeName()).append("\n").toString()))
                    m = (MethodDecl)iter.next();

                error(s.toString());
            }
        }
    }

    public void checkModifiers()
    {
        if(decl().isDeprecated() && !withinDeprecatedAnnotation() && hostType().topLevelType() != decl().hostType().topLevelType() && !withinSuppressWarnings("deprecation"))
            warning((new StringBuilder()).append(decl().signature()).append(" in ").append(decl().hostType().typeName()).append(" has been deprecated").toString());
    }

    public Collection computeConstraints(GenericMethodDecl decl)
    {
        Constraints c = new Constraints();
        for(int i = 0; i < decl.original().getNumTypeParameter(); i++)
            c.addTypeVariable(decl.original().getTypeParameter(i));

        for(int i = 0; i < getNumArg(); i++)
        {
            TypeDecl A = getArg(i).type();
            int index = i < decl.getNumParameter() ? i : decl.getNumParameter() - 1;
            TypeDecl F = decl.getParameter(index).type();
            if((decl.getParameter(index) instanceof VariableArityParameterDeclaration) && (getNumArg() != decl.getNumParameter() || !A.isArrayDecl()))
                F = F.componentType();
            c.convertibleTo(A, F);
        }

        if(c.rawAccess)
            return new ArrayList();
        c.resolveEqualityConstraints();
        c.resolveSupertypeConstraints();
        if(c.unresolvedTypeArguments())
        {
            TypeDecl S = assignConvertedType();
            if(S.isUnboxedPrimitive())
                S = S.boxed();
            TypeDecl R = decl.type();
            TypeDecl Rprime = R;
            if(R.isVoid())
                R = typeObject();
            c.convertibleFrom(S, R);
            c.resolveEqualityConstraints();
            c.resolveSupertypeConstraints();
            c.resolveSubtypeConstraints();
        }
        return c.typeArguments();
    }

    protected SimpleSet potentiallyApplicable(Collection candidates)
    {
        SimpleSet potentiallyApplicable = SimpleSet.emptySet;
        Iterator iter = candidates.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl decl = (MethodDecl)iter.next();
            if(potentiallyApplicable(decl) && accessible(decl))
            {
                if(decl instanceof GenericMethodDecl)
                    decl = ((GenericMethodDecl)decl).lookupParMethodDecl(typeArguments(decl));
                potentiallyApplicable = potentiallyApplicable.add(decl);
            }
        } while(true);
        return potentiallyApplicable;
    }

    protected SimpleSet applicableBySubtyping(SimpleSet potentiallyApplicable)
    {
        SimpleSet maxSpecific = SimpleSet.emptySet;
        Iterator iter = potentiallyApplicable.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl decl = (MethodDecl)iter.next();
            if(applicableBySubtyping(decl))
                maxSpecific = mostSpecific(maxSpecific, decl);
        } while(true);
        return maxSpecific;
    }

    protected SimpleSet applicableByMethodInvocationConversion(SimpleSet potentiallyApplicable, SimpleSet maxSpecific)
    {
        if(maxSpecific.isEmpty())
        {
            Iterator iter = potentiallyApplicable.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl decl = (MethodDecl)iter.next();
                if(applicableByMethodInvocationConversion(decl))
                    maxSpecific = mostSpecific(maxSpecific, decl);
            } while(true);
        }
        return maxSpecific;
    }

    protected SimpleSet applicableVariableArity(SimpleSet potentiallyApplicable, SimpleSet maxSpecific)
    {
        if(maxSpecific.isEmpty())
        {
            Iterator iter = potentiallyApplicable.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl decl = (MethodDecl)iter.next();
                if(decl.isVariableArity() && applicableVariableArity(decl))
                    maxSpecific = mostSpecific(maxSpecific, decl);
            } while(true);
        }
        return maxSpecific;
    }

    private static SimpleSet mostSpecific(SimpleSet maxSpecific, MethodDecl decl)
    {
        if(maxSpecific.isEmpty())
            maxSpecific = maxSpecific.add(decl);
        else
        if(decl.moreSpecificThan((MethodDecl)maxSpecific.iterator().next()))
            maxSpecific = SimpleSet.emptySet.add(decl);
        else
        if(!((MethodDecl)maxSpecific.iterator().next()).moreSpecificThan(decl))
            maxSpecific = maxSpecific.add(decl);
        return maxSpecific;
    }

    private TypeDecl refined_InnerClasses_MethodAccess_methodQualifierType()
    {
        if(hasPrevExpr())
            return prevExpr().type();
        TypeDecl typeDecl;
        for(typeDecl = hostType(); typeDecl != null && !typeDecl.hasMethod(name()); typeDecl = typeDecl.enclosingType());
        if(typeDecl != null)
            return typeDecl;
        else
            return decl().hostType();
    }

    public TypeDecl superAccessorTarget()
    {
        TypeDecl targetDecl = prevExpr().type();
        TypeDecl enclosing = hostType();
        do
            enclosing = enclosing.enclosingType();
        while(!enclosing.instanceOf(targetDecl));
        return enclosing;
    }

    public void refined_Transformations_MethodAccess_transformation()
    {
        MethodDecl m = decl();
        if(requiresAccessor())
        {
            super.transformation();
            replace(this).with(decl().createAccessor(methodQualifierType()).createBoundAccess(getArgList()));
            return;
        }
        if(!m.isStatic() && isQualified() && prevExpr().isSuperAccess() && !hostType().instanceOf(prevExpr().type()))
            decl().createSuperAccessor(superAccessorTarget());
        super.transformation();
    }

    public void checkWarnings()
    {
        MethodDecl decl = decl();
        if(decl.getNumParameter() == 0)
            return;
        if(decl.getNumParameter() > getNumArg())
            return;
        ParameterDeclaration param = decl.getParameter(decl.getNumParameter() - 1);
        if(!withinSuppressWarnings("unchecked") && !decl.hasAnnotationSafeVarargs() && param.isVariableArity() && !param.type().isReifiable())
            warning((new StringBuilder()).append("unchecked array creation for variable arity parameter of ").append(decl().name()).toString());
    }

    public void collectTypesToSignatures(Collection set)
    {
        super.collectTypesToSignatures(set);
        addDependencyIfNeeded(set, methodQualifierType());
    }

    public MethodAccess()
    {
        exceptionCollection_computed = false;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new soot.JastAddJ.List(), 0);
    }

    public MethodAccess(String p0, soot.JastAddJ.List p1)
    {
        exceptionCollection_computed = false;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setID(p0);
        setChild(p1, 0);
    }

    public MethodAccess(Symbol p0, soot.JastAddJ.List p1)
    {
        exceptionCollection_computed = false;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setID(p0);
        setChild(p1, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    public void setArgList(soot.JastAddJ.List list)
    {
        setChild(list, 0);
    }

    public int getNumArg()
    {
        return getArgList().getNumChild();
    }

    public int getNumArgNoTransform()
    {
        return getArgListNoTransform().getNumChildNoTransform();
    }

    public Expr getArg(int i)
    {
        return (Expr)getArgList().getChild(i);
    }

    public void addArg(Expr node)
    {
        soot.JastAddJ.List list = parent != null && state != null ? getArgList() : getArgListNoTransform();
        list.addChild(node);
    }

    public void addArgNoTransform(Expr node)
    {
        soot.JastAddJ.List list = getArgListNoTransform();
        list.addChild(node);
    }

    public void setArg(Expr node, int i)
    {
        soot.JastAddJ.List list = getArgList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getArgs()
    {
        return getArgList();
    }

    public soot.JastAddJ.List getArgsNoTransform()
    {
        return getArgListNoTransform();
    }

    public soot.JastAddJ.List getArgList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(0);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getArgListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(0);
    }

    protected SimpleSet maxSpecific(Collection candidates)
    {
        SimpleSet potentiallyApplicable = potentiallyApplicable(candidates);
        SimpleSet maxSpecific = applicableBySubtyping(potentiallyApplicable);
        maxSpecific = applicableByMethodInvocationConversion(potentiallyApplicable, maxSpecific);
        maxSpecific = applicableVariableArity(potentiallyApplicable, maxSpecific);
        return maxSpecific;
    }

    public void typeCheck()
    {
        if(isQualified() && decl().isAbstract() && qualifier().isSuperAccess())
            error("may not access abstract methods in superclass");
        if(!decl().isVariableArity() || invokesVariableArityAsArray())
        {
            for(int i = 0; i < decl().getNumParameter(); i++)
            {
                TypeDecl exprType = getArg(i).type();
                TypeDecl parmType = decl().getParameter(i).type();
                if(!exprType.methodInvocationConversionTo(parmType) && !exprType.isUnknown() && !parmType.isUnknown())
                    error((new StringBuilder()).append("#The type ").append(exprType.typeName()).append(" of expr ").append(getArg(i)).append(" is not compatible with the method parameter ").append(decl().getParameter(i)).toString());
            }

        }
    }

    protected TypeDecl refined_GenericsCodegen_MethodAccess_methodQualifierType()
    {
        TypeDecl typeDecl = refined_InnerClasses_MethodAccess_methodQualifierType();
        if(typeDecl == null)
            return null;
        typeDecl = typeDecl.erasure();
        MethodDecl m = decl().sourceMethodDecl();
        Collection methods = typeDecl.memberMethods(m.name());
        if(!methods.contains(decl()) && !methods.contains(m))
            return m.hostType();
        else
            return typeDecl.erasure();
    }

    public void transformation()
    {
        if(decl().isVariableArity() && !invokesVariableArityAsArray())
        {
            soot.JastAddJ.List list = new soot.JastAddJ.List();
            for(int i = 0; i < decl().getNumParameter() - 1; i++)
                list.add(getArg(i).fullCopy());

            soot.JastAddJ.List last = new soot.JastAddJ.List();
            for(int i = decl().getNumParameter() - 1; i < getNumArg(); i++)
                last.add(getArg(i).fullCopy());

            Access typeAccess = decl().lastParameter().type().elementType().createQualifiedAccess();
            for(int i = 0; i < decl().lastParameter().type().dimension(); i++)
                typeAccess = new ArrayTypeAccess(typeAccess);

            list.add(new ArrayCreationExpr(typeAccess, new Opt(new ArrayInit(last))));
            setArgList(list);
        }
        refined_Transformations_MethodAccess_transformation();
    }

    private ArrayList buildArgList(Body b)
    {
        ArrayList list = new ArrayList();
        for(int i = 0; i < getNumArg(); i++)
            list.add(asImmediate(b, getArg(i).type().emitCastTo(b, getArg(i), decl().getParameter(i).type())));

        return list;
    }

    public Value eval(Body b)
    {
        MethodDecl decl = decl().erasedMethod();
        if(!decl().isStatic() && isQualified() && prevExpr().isSuperAccess())
        {
            Local left = asLocal(b, createLoadQualifier(b));
            ArrayList list = buildArgList(b);
            Value result;
            if(!hostType().instanceOf(prevExpr().type()))
            {
                MethodDecl m = decl.createSuperAccessor(superAccessorTarget());
                if(methodQualifierType().isInterfaceDecl())
                    result = b.newInterfaceInvokeExpr(left, m.sootRef(), list, this);
                else
                    result = b.newVirtualInvokeExpr(left, m.sootRef(), list, this);
            } else
            {
                result = b.newSpecialInvokeExpr(left, sootRef(), list, this);
            }
            if(decl.type() != decl().type())
                result = decl.type().emitCastTo(b, result, decl().type(), this);
            return ((Value) (type().isVoid() ? result : asLocal(b, result)));
        }
        Value result;
        if(!decl().isStatic())
        {
            Local left = asLocal(b, createLoadQualifier(b));
            ArrayList list = buildArgList(b);
            if(methodQualifierType().isInterfaceDecl())
                result = b.newInterfaceInvokeExpr(left, sootRef(), list, this);
            else
                result = b.newVirtualInvokeExpr(left, sootRef(), list, this);
        } else
        {
            if(isQualified() && !qualifier().isTypeAccess())
                b.newTemp(qualifier().eval(b));
            ArrayList list = buildArgList(b);
            result = b.newStaticInvokeExpr(sootRef(), list, this);
        }
        if(decl.type() != decl().type())
            result = decl.type().emitCastTo(b, result, decl().type(), this);
        return ((Value) (type().isVoid() ? result : asLocal(b, result)));
    }

    private SootMethodRef sootRef()
    {
        MethodDecl decl = decl().erasedMethod();
        ArrayList parameters = new ArrayList();
        for(int i = 0; i < decl.getNumParameter(); i++)
            parameters.add(decl.getParameter(i).type().getSootType());

        SootMethodRef ref = Scene.v().makeMethodRef(methodQualifierType().getSootClassDecl(), decl.name(), parameters, decl.type().getSootType(), decl.isStatic());
        return ref;
    }

    private Value createLoadQualifier(Body b)
    {
        MethodDecl m = decl().erasedMethod();
        if(hasPrevExpr())
        {
            Value v = prevExpr().eval(b);
            if(v == null)
            {
                throw new Error((new StringBuilder()).append("Problems evaluating ").append(prevExpr().getClass().getName()).toString());
            } else
            {
                Local qualifier = asLocal(b, v);
                return qualifier;
            }
        }
        if(!m.isStatic())
            return emitThis(b, methodQualifierType());
        else
            throw new Error((new StringBuilder()).append("createLoadQualifier not supported for ").append(m.getClass().getName()).toString());
    }

    protected TypeDecl methodQualifierType()
    {
        TypeDecl typeDecl = refined_GenericsCodegen_MethodAccess_methodQualifierType();
        if(typeDecl != null)
            return typeDecl;
        else
            return decl().hostType();
    }

    private TypeDecl refined_TypeAnalysis_MethodAccess_type()
    {
        return decl().type();
    }

    public boolean computeDAbefore(int i, Variable v)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(i));
        _parameters.add(v);
        if(computeDAbefore_int_Variable_values == null)
            computeDAbefore_int_Variable_values = new HashMap(4);
        if(computeDAbefore_int_Variable_values.containsKey(_parameters))
            return ((Boolean)computeDAbefore_int_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean computeDAbefore_int_Variable_value = computeDAbefore_compute(i, v);
        if(isFinal && num == state().boundariesCrossed)
            computeDAbefore_int_Variable_values.put(_parameters, Boolean.valueOf(computeDAbefore_int_Variable_value));
        return computeDAbefore_int_Variable_value;
    }

    private boolean computeDAbefore_compute(int i, Variable v)
    {
        return i != 0 ? getArg(i - 1).isDAafter(v) : isDAbefore(v);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getNumArg() != 0 ? getArg(getNumArg() - 1).isDAafter(v) : isDAbefore(v);
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return (getNumArg() != 0 ? getArg(getNumArg() - 1).isDAafter(v) : isDAbefore(v)) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return (getNumArg() != 0 ? getArg(getNumArg() - 1).isDAafter(v) : isDAbefore(v)) || isTrue();
    }

    public Collection exceptionCollection()
    {
        if(exceptionCollection_computed)
            return exceptionCollection_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        exceptionCollection_value = exceptionCollection_compute();
        if(isFinal && num == state().boundariesCrossed)
            exceptionCollection_computed = true;
        return exceptionCollection_value;
    }

    private Collection exceptionCollection_compute()
    {
        HashSet set = new HashSet();
        Iterator iter = decls().iterator();
        if(!iter.hasNext())
            return set;
        MethodDecl m = (MethodDecl)iter.next();
        for(int i = 0; i < m.getNumException(); i++)
        {
            TypeDecl exceptionType = m.getException(i).type();
            set.add(exceptionType);
        }

        while(iter.hasNext()) 
        {
            HashSet first = new HashSet();
            first.addAll(set);
            HashSet second = new HashSet();
            m = (MethodDecl)iter.next();
            for(int i = 0; i < m.getNumException(); i++)
            {
                TypeDecl exceptionType = m.getException(i).type();
                second.add(exceptionType);
            }

            set = new HashSet();
            Iterator i1 = first.iterator();
            while(i1.hasNext()) 
            {
                TypeDecl firstType = (TypeDecl)i1.next();
                Iterator i2 = second.iterator();
                while(i2.hasNext()) 
                {
                    TypeDecl secondType = (TypeDecl)i2.next();
                    if(firstType.instanceOf(secondType))
                        set.add(firstType);
                    else
                    if(secondType.instanceOf(firstType))
                        set.add(secondType);
                }
            }
        }
        return set;
    }

    public MethodDecl singleCandidateDecl()
    {
        ASTNode.State state = state();
        MethodDecl result = null;
        Iterator iter = lookupMethod(name()).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(result == null)
                result = m;
            else
            if(m.getNumParameter() == getNumArg() && result.getNumParameter() != getNumArg())
                result = m;
        } while(true);
        return result;
    }

    public SimpleSet decls()
    {
        if(decls_computed)
            return decls_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decls_value = decls_compute();
        if(isFinal && num == state().boundariesCrossed)
            decls_computed = true;
        return decls_value;
    }

    private SimpleSet decls_compute()
    {
        SimpleSet maxSpecific = maxSpecific(lookupMethod(name()));
        if(isQualified() ? qualifier().staticContextQualifier() : inStaticContext())
            maxSpecific = removeInstanceMethods(maxSpecific);
        return maxSpecific;
    }

    public MethodDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private MethodDecl decl_compute()
    {
        SimpleSet decls = decls();
        if(decls.size() == 1)
            return (MethodDecl)decls.iterator().next();
        boolean allAbstract = true;
        Iterator iter = decls.iterator();
        do
        {
            if(!iter.hasNext() || !allAbstract)
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(!m.isAbstract() && !m.hostType().isObject())
                allAbstract = false;
        } while(true);
        if(decls.size() > 1 && allAbstract)
            return (MethodDecl)decls.iterator().next();
        else
            return unknownMethod();
    }

    public boolean accessible(MethodDecl m)
    {
        ASTNode.State state = state();
        if(!isQualified())
            return true;
        if(!m.accessibleFrom(hostType()))
            return false;
        if(!qualifier().type().accessibleFrom(hostType()))
            return false;
        if(m.isProtected() && !m.hostPackage().equals(hostPackage()) && !m.isStatic() && !qualifier().isSuperAccess())
            return hostType().mayAccess(this, m);
        else
            return true;
    }

    public boolean validArgs()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumArg(); i++)
            if(getArg(i).type().isUnknown())
                return false;

        return true;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public boolean isMethodAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.AMBIGUOUS_NAME;
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        if(getNumArg() == 0 && name().equals("getClass") && decl().hostType().isObject())
        {
            TypeDecl bound = isQualified() ? qualifier().type() : hostType();
            ArrayList args = new ArrayList();
            args.add(bound.erasure().asWildcardExtends());
            return ((GenericClassDecl)lookupType("java.lang", "Class")).lookupParTypeDecl(args);
        } else
        {
            return refined_TypeAnalysis_MethodAccess_type();
        }
    }

    public boolean applicableBySubtyping(MethodDecl m)
    {
        ASTNode.State state = state();
        if(m.getNumParameter() != getNumArg())
            return false;
        for(int i = 0; i < m.getNumParameter(); i++)
            if(!getArg(i).type().instanceOf(m.getParameter(i).type()))
                return false;

        return true;
    }

    public boolean applicableByMethodInvocationConversion(MethodDecl m)
    {
        ASTNode.State state = state();
        if(m.getNumParameter() != getNumArg())
            return false;
        for(int i = 0; i < m.getNumParameter(); i++)
            if(!getArg(i).type().methodInvocationConversionTo(m.getParameter(i).type()))
                return false;

        return true;
    }

    public boolean applicableVariableArity(MethodDecl m)
    {
        ASTNode.State state = state();
        for(int i = 0; i < m.getNumParameter() - 1; i++)
            if(!getArg(i).type().methodInvocationConversionTo(m.getParameter(i).type()))
                return false;

        for(int i = m.getNumParameter() - 1; i < getNumArg(); i++)
            if(!getArg(i).type().methodInvocationConversionTo(m.lastParameter().type().componentType()))
                return false;

        return true;
    }

    public boolean potentiallyApplicable(MethodDecl m)
    {
        ASTNode.State state = state();
        if(!m.name().equals(name()))
            return false;
        if(!m.accessibleFrom(hostType()))
            return false;
        if(m.isVariableArity() && arity() < m.arity() - 1)
            return false;
        if(!m.isVariableArity() && m.arity() != arity())
            return false;
        if(m instanceof GenericMethodDecl)
        {
            GenericMethodDecl gm = (GenericMethodDecl)m;
            ArrayList list = typeArguments(m);
            if(list.size() != 0)
            {
                if(gm.getNumTypeParameter() != list.size())
                    return false;
                for(int i = 0; i < gm.getNumTypeParameter(); i++)
                    if(!((TypeDecl)list.get(i)).subtype(gm.original().getTypeParameter(i)))
                        return false;

            }
        }
        return true;
    }

    public int arity()
    {
        ASTNode.State state = state();
        return getNumArg();
    }

    public ArrayList typeArguments(MethodDecl m)
    {
        Object _parameters = m;
        if(typeArguments_MethodDecl_values == null)
            typeArguments_MethodDecl_values = new HashMap(4);
        if(typeArguments_MethodDecl_values.containsKey(_parameters))
            return (ArrayList)typeArguments_MethodDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        ArrayList typeArguments_MethodDecl_value = typeArguments_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            typeArguments_MethodDecl_values.put(_parameters, typeArguments_MethodDecl_value);
        return typeArguments_MethodDecl_value;
    }

    private ArrayList typeArguments_compute(MethodDecl m)
    {
        ArrayList typeArguments = new ArrayList();
        if(m instanceof GenericMethodDecl)
        {
            GenericMethodDecl g = (GenericMethodDecl)m;
            Collection arguments = computeConstraints(g);
            if(arguments.isEmpty())
                return typeArguments;
            int i = 0;
            for(Iterator iter = arguments.iterator(); iter.hasNext();)
            {
                TypeDecl typeDecl = (TypeDecl)iter.next();
                if(typeDecl == null)
                {
                    TypeVariable v = g.original().getTypeParameter(i);
                    if(v.getNumTypeBound() == 0)
                        typeDecl = typeObject();
                    else
                    if(v.getNumTypeBound() == 1)
                        typeDecl = v.getTypeBound(0).type();
                    else
                        typeDecl = v.lubType();
                }
                typeArguments.add(typeDecl);
                i++;
            }

        }
        return typeArguments;
    }

    public boolean invokesVariableArityAsArray()
    {
        ASTNode.State state = state();
        if(!decl().isVariableArity())
            return false;
        if(arity() != decl().arity())
            return false;
        else
            return getArg(getNumArg() - 1).type().methodInvocationConversionTo(decl().lastParameter().type());
    }

    public boolean requiresAccessor()
    {
        ASTNode.State state = state();
        MethodDecl m = decl();
        if(m.isPrivate() && m.hostType() != hostType())
            return true;
        return m.isProtected() && !m.hostPackage().equals(hostPackage()) && !hostType().hasMethod(m.name());
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        return handlesException_TypeDecl_value;
    }

    public MethodDecl unknownMethod()
    {
        ASTNode.State state = state();
        MethodDecl unknownMethod_value = getParent().Define_MethodDecl_unknownMethod(this, null);
        return unknownMethod_value;
    }

    public boolean inExplicitConstructorInvocation()
    {
        ASTNode.State state = state();
        boolean inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        return inExplicitConstructorInvocation_value;
    }

    public TypeDecl typeObject()
    {
        ASTNode.State state = state();
        TypeDecl typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        return typeObject_value;
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getArgListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return computeDAbefore(i, v);
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupMethod(name);
        } else
        {
            return getParent().Define_Collection_lookupMethod(this, caller, name);
        }
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().hasPackage(packageName);
        } else
        {
            return getParent().Define_boolean_hasPackage(this, caller, packageName);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupType(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.EXPRESSION_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unqualifiedScope().methodHost();
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return typeObject();
        } else
        {
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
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

    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map computeDAbefore_int_Variable_values;
    protected boolean exceptionCollection_computed;
    protected Collection exceptionCollection_value;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean decl_computed;
    protected MethodDecl decl_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected Map typeArguments_MethodDecl_values;
}
