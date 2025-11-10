// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiamondAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Access, MethodDecl, ParClassDecl, GenericClassDecl, 
//            GenericMethodDecl, TypeDecl, Constraints, VariableArityParameterDeclaration, 
//            ASTNode, ClassInstanceExpr, List, SimpleSet, 
//            TypeVariable, Expr, ParameterDeclaration

public class DiamondAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
        typeArguments_MethodDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public DiamondAccess clone()
        throws CloneNotSupportedException
    {
        DiamondAccess node = (DiamondAccess)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.typeArguments_MethodDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public DiamondAccess copy()
    {
        try
        {
            DiamondAccess node = clone();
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

    public DiamondAccess fullCopy()
    {
        DiamondAccess tree = copy();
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

    protected static SimpleSet mostSpecific(SimpleSet maxSpecific, MethodDecl decl)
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

    protected SimpleSet chooseConstructor()
    {
        ClassInstanceExpr instanceExpr = getClassInstanceExpr();
        TypeDecl type = getTypeAccess().type();
        if(!$assertionsDisabled && instanceExpr == null)
            throw new AssertionError();
        if(!$assertionsDisabled && !(type instanceof ParClassDecl))
            throw new AssertionError();
        GenericClassDecl genericType = (GenericClassDecl)((ParClassDecl)type).genericDecl();
        soot.JastAddJ.List placeholderMethods = genericType.getPlaceholderMethodList();
        SimpleSet maxSpecific = SimpleSet.emptySet;
        Collection potentiallyApplicable = potentiallyApplicable(placeholderMethods);
        Iterator iterator = potentiallyApplicable.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            MethodDecl candidate = (MethodDecl)iterator.next();
            if(applicableBySubtyping(instanceExpr, candidate) || applicableByMethodInvocationConversion(instanceExpr, candidate) || applicableByVariableArity(instanceExpr, candidate))
                maxSpecific = mostSpecific(maxSpecific, candidate);
        } while(true);
        return maxSpecific;
    }

    protected Collection potentiallyApplicable(soot.JastAddJ.List candidates)
    {
        Collection potentiallyApplicable = new LinkedList();
        Iterator iterator = candidates.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            GenericMethodDecl candidate = (GenericMethodDecl)iterator.next();
            if(potentiallyApplicable(candidate))
            {
                MethodDecl decl = candidate.lookupParMethodDecl(typeArguments(candidate));
                potentiallyApplicable.add(decl);
            }
        } while(true);
        return potentiallyApplicable;
    }

    protected boolean potentiallyApplicable(GenericMethodDecl candidate)
    {
        if(candidate.isVariableArity() && getClassInstanceExpr().arity() < candidate.arity() - 1)
            return false;
        if(!candidate.isVariableArity() && getClassInstanceExpr().arity() != candidate.arity())
            return false;
        List typeArgs = typeArguments(candidate);
        if(typeArgs.size() != 0)
        {
            if(candidate.getNumTypeParameter() != typeArgs.size())
                return false;
            for(int i = 0; i < candidate.getNumTypeParameter(); i++)
                if(!((TypeDecl)typeArgs.get(i)).subtype(candidate.original().getTypeParameter(i)))
                    return false;

        }
        return true;
    }

    public Collection computeConstraints(GenericMethodDecl decl)
    {
        Constraints c = new Constraints();
        for(int i = 0; i < decl.original().getNumTypeParameter(); i++)
            c.addTypeVariable(decl.original().getTypeParameter(i));

        ClassInstanceExpr instanceExpr = getClassInstanceExpr();
        for(int i = 0; i < instanceExpr.getNumArg(); i++)
        {
            TypeDecl A = instanceExpr.getArg(i).type();
            int index = i < decl.getNumParameter() ? i : decl.getNumParameter() - 1;
            TypeDecl F = decl.getParameter(index).type();
            if((decl.getParameter(index) instanceof VariableArityParameterDeclaration) && (instanceExpr.getNumArg() != decl.getNumParameter() || !A.isArrayDecl()))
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
            if(R.isVoid())
                R = typeObject();
            c.convertibleFrom(S, R);
            c.resolveEqualityConstraints();
            c.resolveSupertypeConstraints();
            c.resolveSubtypeConstraints();
        }
        return c.typeArguments();
    }

    protected boolean applicableBySubtyping(ClassInstanceExpr expr, MethodDecl method)
    {
        if(method.getNumParameter() != expr.getNumArg())
            return false;
        for(int i = 0; i < method.getNumParameter(); i++)
            if(!expr.getArg(i).type().instanceOf(method.getParameter(i).type()))
                return false;

        return true;
    }

    protected boolean applicableByMethodInvocationConversion(ClassInstanceExpr expr, MethodDecl method)
    {
        if(method.getNumParameter() != expr.getNumArg())
            return false;
        for(int i = 0; i < method.getNumParameter(); i++)
            if(!expr.getArg(i).type().methodInvocationConversionTo(method.getParameter(i).type()))
                return false;

        return true;
    }

    protected boolean applicableByVariableArity(ClassInstanceExpr expr, MethodDecl method)
    {
        for(int i = 0; i < method.getNumParameter() - 1; i++)
            if(!expr.getArg(i).type().methodInvocationConversionTo(method.getParameter(i).type()))
                return false;

        for(int i = method.getNumParameter() - 1; i < expr.getNumArg(); i++)
            if(!expr.getArg(i).type().methodInvocationConversionTo(method.lastParameter().type().componentType()))
                return false;

        return true;
    }

    public void typeCheck()
    {
        if(isAnonymousDecl())
            error("the diamond operator can not be used with anonymous classes");
        if(isExplicitGenericConstructorAccess())
            error("the diamond operator may not be used with generic constructors with explicit type parameters");
        if(getClassInstanceExpr() == null)
            error("the diamond operator can only be used in class instance expressions");
        if(!(getTypeAccess().type() instanceof ParClassDecl))
            error("the diamond operator can only be used to instantiate generic classes");
    }

    public void toString(StringBuffer sb)
    {
        getTypeAccess().toString(sb);
        sb.append("<>");
    }

    public DiamondAccess()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public DiamondAccess(Access p0)
    {
        type_computed = false;
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setTypeAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(0);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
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
        TypeDecl accessType = getTypeAccess().type();
        if(isAnonymousDecl())
            return accessType;
        if(getClassInstanceExpr() == null)
            return accessType;
        if(!(accessType instanceof ParClassDecl))
            return accessType;
        SimpleSet maxSpecific = chooseConstructor();
        if(maxSpecific.isEmpty())
        {
            return getTypeAccess().type();
        } else
        {
            MethodDecl constructor = (MethodDecl)maxSpecific.iterator().next();
            return constructor.type();
        }
    }

    public boolean isDiamond()
    {
        ASTNode.State state = state();
        return true;
    }

    public List typeArguments(MethodDecl decl)
    {
        Object _parameters = decl;
        if(typeArguments_MethodDecl_values == null)
            typeArguments_MethodDecl_values = new HashMap(4);
        if(typeArguments_MethodDecl_values.containsKey(_parameters))
            return (List)typeArguments_MethodDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        List typeArguments_MethodDecl_value = typeArguments_compute(decl);
        if(isFinal && num == state().boundariesCrossed)
            typeArguments_MethodDecl_values.put(_parameters, typeArguments_MethodDecl_value);
        return typeArguments_MethodDecl_value;
    }

    private List typeArguments_compute(MethodDecl decl)
    {
        List typeArguments = new LinkedList();
        if(decl instanceof GenericMethodDecl)
        {
            GenericMethodDecl method = (GenericMethodDecl)decl;
            Collection arguments = computeConstraints(method);
            if(arguments.isEmpty())
                return typeArguments;
            int i = 0;
            for(Iterator iterator = arguments.iterator(); iterator.hasNext();)
            {
                TypeDecl argument = (TypeDecl)iterator.next();
                if(argument == null)
                {
                    TypeVariable v = method.original().getTypeParameter(i);
                    if(v.getNumTypeBound() == 0)
                        argument = typeObject();
                    else
                    if(v.getNumTypeBound() == 1)
                        argument = v.getTypeBound(0).type();
                    else
                        argument = v.lubType();
                }
                typeArguments.add(argument);
                i++;
            }

        }
        return typeArguments;
    }

    public ClassInstanceExpr getClassInstanceExpr()
    {
        ASTNode.State state = state();
        ClassInstanceExpr getClassInstanceExpr_value = getParent().Define_ClassInstanceExpr_getClassInstanceExpr(this, null);
        return getClassInstanceExpr_value;
    }

    public TypeDecl typeObject()
    {
        ASTNode.State state = state();
        TypeDecl typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        return typeObject_value;
    }

    public boolean isAnonymousDecl()
    {
        ASTNode.State state = state();
        boolean isAnonymousDecl_value = getParent().Define_boolean_isAnonymousDecl(this, null);
        return isAnonymousDecl_value;
    }

    public boolean isExplicitGenericConstructorAccess()
    {
        ASTNode.State state = state();
        boolean isExplicitGenericConstructorAccess_value = getParent().Define_boolean_isExplicitGenericConstructorAccess(this, null);
        return isExplicitGenericConstructorAccess_value;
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

    protected boolean type_computed;
    protected TypeDecl type_value;
    protected Map typeArguments_MethodDecl_values;
    static final boolean $assertionsDisabled = !soot/JastAddJ/DiamondAccess.desiredAssertionStatus();

}
