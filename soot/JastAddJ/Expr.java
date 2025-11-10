// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Expr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.BooleanType;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, TypeDecl, Variable, FieldDeclaration, 
//            Dot, ConstructorDecl, BooleanType, AbstractDot, 
//            Stmt, SimpleSet, Access, Body, 
//            Constant, List, NameType, BodyDecl

public abstract class Expr extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        false_label_computed = false;
        false_label_value = null;
        true_label_computed = false;
        true_label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Expr clone()
        throws CloneNotSupportedException
    {
        Expr node = (Expr)super.clone();
        node.false_label_computed = false;
        node.false_label_value = null;
        node.true_label_computed = false;
        node.true_label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SimpleSet keepAccessibleTypes(SimpleSet oldSet)
    {
        SimpleSet newSet = SimpleSet.emptySet;
        TypeDecl hostType = hostType();
        Iterator iter = oldSet.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl t = (TypeDecl)iter.next();
            if(hostType != null && t.accessibleFrom(hostType) || hostType == null && t.accessibleFromPackage(hostPackage()))
                newSet = newSet.add(t);
        } while(true);
        return newSet;
    }

    public SimpleSet keepAccessibleFields(SimpleSet oldSet)
    {
        SimpleSet newSet = SimpleSet.emptySet;
        Iterator iter = oldSet.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Variable v = (Variable)iter.next();
            if(v instanceof FieldDeclaration)
            {
                FieldDeclaration f = (FieldDeclaration)v;
                if(mayAccess(f))
                    newSet = newSet.add(f);
            }
        } while(true);
        return newSet;
    }

    public boolean mayAccess(FieldDeclaration f)
    {
        if(f.isPublic())
            return true;
        if(f.isProtected())
            if(f.hostPackage().equals(hostPackage()))
                return true;
            else
                return hostType().mayAccess(this, f);
        if(f.isPrivate())
            return f.hostType().topLevelType() == hostType().topLevelType();
        else
            return f.hostPackage().equals(hostType().hostPackage());
    }

    public Dot qualifiesAccess(Access access)
    {
        Dot dot = new Dot(this, access);
        dot.setStart(getStart());
        dot.setEnd(access.getEnd());
        return dot;
    }

    protected SimpleSet chooseConstructor(Collection constructors, List argList)
    {
        SimpleSet potentiallyApplicable = SimpleSet.emptySet;
        Iterator iter = constructors.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            ConstructorDecl decl = (ConstructorDecl)iter.next();
            if(decl.potentiallyApplicable(argList) && decl.accessibleFrom(hostType()))
                potentiallyApplicable = potentiallyApplicable.add(decl);
        } while(true);
        SimpleSet maxSpecific = SimpleSet.emptySet;
        Iterator iter = potentiallyApplicable.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            ConstructorDecl decl = (ConstructorDecl)iter.next();
            if(decl.applicableBySubtyping(argList))
                maxSpecific = mostSpecific(maxSpecific, decl);
        } while(true);
        if(maxSpecific.isEmpty())
        {
            iter = potentiallyApplicable.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                ConstructorDecl decl = (ConstructorDecl)iter.next();
                if(decl.applicableByMethodInvocationConversion(argList))
                    maxSpecific = mostSpecific(maxSpecific, decl);
            } while(true);
        }
        if(maxSpecific.isEmpty())
        {
            iter = potentiallyApplicable.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                ConstructorDecl decl = (ConstructorDecl)iter.next();
                if(decl.isVariableArity() && decl.applicableVariableArity(argList))
                    maxSpecific = mostSpecific(maxSpecific, decl);
            } while(true);
        }
        return maxSpecific;
    }

    protected static SimpleSet mostSpecific(SimpleSet maxSpecific, ConstructorDecl decl)
    {
        if(maxSpecific.isEmpty())
            maxSpecific = maxSpecific.add(decl);
        else
        if(decl.moreSpecificThan((ConstructorDecl)maxSpecific.iterator().next()))
            maxSpecific = SimpleSet.emptySet.add(decl);
        else
        if(!((ConstructorDecl)maxSpecific.iterator().next()).moreSpecificThan(decl))
            maxSpecific = maxSpecific.add(decl);
        return maxSpecific;
    }

    protected Value emitBooleanCondition(Body b)
    {
        b.setLine(this);
        emitEvalBranch(b);
        Stmt end_label = newLabel();
        b.addLabel(false_label());
        soot.Local result = b.newTemp(BooleanType.v());
        b.add(b.newAssignStmt(result, BooleanType.emitConstant(false), this));
        b.add(b.newGotoStmt(end_label, this));
        b.addLabel(true_label());
        b.add(b.newAssignStmt(result, BooleanType.emitConstant(true), this));
        b.addLabel(end_label);
        return result;
    }

    public void refined_BooleanExpressions_Expr_emitEvalBranch(Body b)
    {
        b.setLine(this);
        if(isTrue())
            b.add(b.newGotoStmt(true_label(), this));
        else
        if(isFalse())
        {
            b.add(b.newGotoStmt(false_label(), this));
        } else
        {
            b.add(b.newIfStmt(b.newEqExpr(asImmediate(b, eval(b)), BooleanType.emitConstant(false), this), false_label(), this));
            b.add(b.newGotoStmt(true_label(), this));
        }
    }

    public Value eval(Body b)
    {
        throw new Error((new StringBuilder()).append("Operation eval not supported for ").append(getClass().getName()).toString());
    }

    public Value emitStore(Body b, Value lvalue, Value rvalue, ASTNode location)
    {
        b.setLine(this);
        b.add(b.newAssignStmt(lvalue, asLocal(b, rvalue, lvalue.getType()), location));
        return rvalue;
    }

    public void collectTypesToHierarchy(Collection set)
    {
        super.collectTypesToHierarchy(set);
        addDependencyIfNeeded(set, type());
    }

    protected void addDependencyIfNeeded(Collection set, TypeDecl type)
    {
        type = type.elementType().erasure();
        if(type.isReferenceType() && !type.isUnknown())
            set.add(type.getSootType());
    }

    public Expr()
    {
        false_label_computed = false;
        true_label_computed = false;
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void emitEvalBranch(Body b)
    {
        if(type().isReferenceType())
        {
            b.setLine(this);
            b.add(b.newIfStmt(b.newEqExpr(asImmediate(b, type().emitUnboxingOperation(b, eval(b), this)), BooleanType.emitConstant(false), this), false_label(), this));
            b.add(b.newGotoStmt(true_label(), this));
        } else
        {
            refined_BooleanExpressions_Expr_emitEvalBranch(b);
        }
    }

    public abstract TypeDecl type();

    public Constant constant()
    {
        ASTNode.State state = state();
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation constant not supported for type ").append(getClass().getName()).toString());
    }

    public boolean isPositive()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean representableIn(TypeDecl t)
    {
        ASTNode.State state = state();
        if(!type().isByte() && !type().isChar() && !type().isShort() && !type().isInt())
            return false;
        if(t.isByte())
            return constant().intValue() >= -128 && constant().intValue() <= 127;
        if(t.isChar())
            return constant().intValue() >= 0 && constant().intValue() <= 65535;
        if(t.isShort())
            return constant().intValue() >= -32768 && constant().intValue() <= 32767;
        if(t.isInt())
            return constant().intValue() >= 0x80000000 && constant().intValue() <= 0x7fffffff;
        else
            return false;
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isTrue()
    {
        ASTNode.State state = state();
        return isConstant() && (type() instanceof soot.JastAddJ.BooleanType) && constant().booleanValue();
    }

    public boolean isFalse()
    {
        ASTNode.State state = state();
        return isConstant() && (type() instanceof soot.JastAddJ.BooleanType) && !constant().booleanValue();
    }

    public Variable varDecl()
    {
        ASTNode.State state = state();
        return null;
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isTrue() || isDAbefore(v);
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isFalse() || isDAbefore(v);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return isDAafterFalse(v) && isDAafterTrue(v) || isDAbefore(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        if(isTrue())
            return true;
        else
            return isDUbefore(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        if(isFalse())
            return true;
        else
            return isDUbefore(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return isDUafterFalse(v) && isDUafterTrue(v) || isDUbefore(v);
    }

    public SimpleSet mostSpecificConstructor(Collection constructors)
    {
        ASTNode.State state = state();
        SimpleSet maxSpecific = SimpleSet.emptySet;
        Iterator iter = constructors.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            ConstructorDecl decl = (ConstructorDecl)iter.next();
            if(applicableAndAccessible(decl))
                if(maxSpecific.isEmpty())
                    maxSpecific = maxSpecific.add(decl);
                else
                if(decl.moreSpecificThan((ConstructorDecl)maxSpecific.iterator().next()))
                    maxSpecific = SimpleSet.emptySet.add(decl);
                else
                if(!((ConstructorDecl)maxSpecific.iterator().next()).moreSpecificThan(decl))
                    maxSpecific = maxSpecific.add(decl);
        } while(true);
        return maxSpecific;
    }

    public boolean applicableAndAccessible(ConstructorDecl decl)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean hasQualifiedPackage(String packageName)
    {
        ASTNode.State state = state();
        return false;
    }

    public SimpleSet qualifiedLookupType(String name)
    {
        ASTNode.State state = state();
        return keepAccessibleTypes(type().memberTypes(name));
    }

    public SimpleSet qualifiedLookupVariable(String name)
    {
        ASTNode.State state = state();
        if(type().accessibleFrom(hostType()))
            return keepAccessibleFields(type().memberFields(name));
        else
            return SimpleSet.emptySet;
    }

    public String packageName()
    {
        ASTNode.State state = state();
        return "";
    }

    public String typeName()
    {
        ASTNode.State state = state();
        return "";
    }

    public boolean isTypeAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isMethodAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isFieldAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isSuperAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isThisAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isPackageAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isArrayAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isClassAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isSuperConstructorAccess()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isLeftChildOfDot()
    {
        ASTNode.State state = state();
        return hasParentDot() && parentDot().getLeft() == this;
    }

    public boolean isRightChildOfDot()
    {
        ASTNode.State state = state();
        return hasParentDot() && parentDot().getRight() == this;
    }

    public AbstractDot parentDot()
    {
        ASTNode.State state = state();
        return (getParent() instanceof AbstractDot) ? (AbstractDot)getParent() : null;
    }

    public boolean hasParentDot()
    {
        ASTNode.State state = state();
        return parentDot() != null;
    }

    public Access nextAccess()
    {
        ASTNode.State state = state();
        return parentDot().nextAccess();
    }

    public boolean hasNextAccess()
    {
        ASTNode.State state = state();
        return isLeftChildOfDot();
    }

    public soot.JastAddJ.Stmt enclosingStmt()
    {
        ASTNode.State state = state();
        ASTNode node;
        for(node = this; node != null && !(node instanceof soot.JastAddJ.Stmt); node = node.getParent());
        return (soot.JastAddJ.Stmt)node;
    }

    public boolean isVariable()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isUnknown()
    {
        ASTNode.State state = state();
        return type().isUnknown();
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isEnumConstant()
    {
        ASTNode.State state = state();
        return false;
    }

    public Stmt false_label()
    {
        if(false_label_computed)
            return false_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        false_label_value = false_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            false_label_computed = true;
        return false_label_value;
    }

    private Stmt false_label_compute()
    {
        return getParent().definesLabel() ? condition_false_label() : newLabel();
    }

    public Stmt true_label()
    {
        if(true_label_computed)
            return true_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        true_label_value = true_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            true_label_computed = true;
        return true_label_value;
    }

    private Stmt true_label_compute()
    {
        return getParent().definesLabel() ? condition_true_label() : newLabel();
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return !isFalse();
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return !isTrue();
    }

    public Collection throwTypes()
    {
        ASTNode.State state = state();
        Collection tts = new LinkedList();
        tts.add(type());
        return tts;
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isVariable(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isDest()
    {
        ASTNode.State state = state();
        boolean isDest_value = getParent().Define_boolean_isDest(this, null);
        return isDest_value;
    }

    public boolean isSource()
    {
        ASTNode.State state = state();
        boolean isSource_value = getParent().Define_boolean_isSource(this, null);
        return isSource_value;
    }

    public boolean isIncOrDec()
    {
        ASTNode.State state = state();
        boolean isIncOrDec_value = getParent().Define_boolean_isIncOrDec(this, null);
        return isIncOrDec_value;
    }

    public boolean isDAbefore(Variable v)
    {
        ASTNode.State state = state();
        boolean isDAbefore_Variable_value = getParent().Define_boolean_isDAbefore(this, null, v);
        return isDAbefore_Variable_value;
    }

    public boolean isDUbefore(Variable v)
    {
        ASTNode.State state = state();
        boolean isDUbefore_Variable_value = getParent().Define_boolean_isDUbefore(this, null, v);
        return isDUbefore_Variable_value;
    }

    public Collection lookupMethod(String name)
    {
        ASTNode.State state = state();
        Collection lookupMethod_String_value = getParent().Define_Collection_lookupMethod(this, null, name);
        return lookupMethod_String_value;
    }

    public TypeDecl typeBoolean()
    {
        ASTNode.State state = state();
        TypeDecl typeBoolean_value = getParent().Define_TypeDecl_typeBoolean(this, null);
        return typeBoolean_value;
    }

    public TypeDecl typeByte()
    {
        ASTNode.State state = state();
        TypeDecl typeByte_value = getParent().Define_TypeDecl_typeByte(this, null);
        return typeByte_value;
    }

    public TypeDecl typeShort()
    {
        ASTNode.State state = state();
        TypeDecl typeShort_value = getParent().Define_TypeDecl_typeShort(this, null);
        return typeShort_value;
    }

    public TypeDecl typeChar()
    {
        ASTNode.State state = state();
        TypeDecl typeChar_value = getParent().Define_TypeDecl_typeChar(this, null);
        return typeChar_value;
    }

    public TypeDecl typeInt()
    {
        ASTNode.State state = state();
        TypeDecl typeInt_value = getParent().Define_TypeDecl_typeInt(this, null);
        return typeInt_value;
    }

    public TypeDecl typeLong()
    {
        ASTNode.State state = state();
        TypeDecl typeLong_value = getParent().Define_TypeDecl_typeLong(this, null);
        return typeLong_value;
    }

    public TypeDecl typeFloat()
    {
        ASTNode.State state = state();
        TypeDecl typeFloat_value = getParent().Define_TypeDecl_typeFloat(this, null);
        return typeFloat_value;
    }

    public TypeDecl typeDouble()
    {
        ASTNode.State state = state();
        TypeDecl typeDouble_value = getParent().Define_TypeDecl_typeDouble(this, null);
        return typeDouble_value;
    }

    public TypeDecl typeString()
    {
        ASTNode.State state = state();
        TypeDecl typeString_value = getParent().Define_TypeDecl_typeString(this, null);
        return typeString_value;
    }

    public TypeDecl typeVoid()
    {
        ASTNode.State state = state();
        TypeDecl typeVoid_value = getParent().Define_TypeDecl_typeVoid(this, null);
        return typeVoid_value;
    }

    public TypeDecl typeNull()
    {
        ASTNode.State state = state();
        TypeDecl typeNull_value = getParent().Define_TypeDecl_typeNull(this, null);
        return typeNull_value;
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
    }

    public boolean hasPackage(String packageName)
    {
        ASTNode.State state = state();
        boolean hasPackage_String_value = getParent().Define_boolean_hasPackage(this, null, packageName);
        return hasPackage_String_value;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public SimpleSet lookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        return lookupType_String_value;
    }

    public SimpleSet lookupVariable(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        return lookupVariable_String_value;
    }

    public NameType nameType()
    {
        ASTNode.State state = state();
        NameType nameType_value = getParent().Define_NameType_nameType(this, null);
        return nameType_value;
    }

    public BodyDecl enclosingBodyDecl()
    {
        ASTNode.State state = state();
        BodyDecl enclosingBodyDecl_value = getParent().Define_BodyDecl_enclosingBodyDecl(this, null);
        return enclosingBodyDecl_value;
    }

    public String hostPackage()
    {
        ASTNode.State state = state();
        String hostPackage_value = getParent().Define_String_hostPackage(this, null);
        return hostPackage_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public String methodHost()
    {
        ASTNode.State state = state();
        String methodHost_value = getParent().Define_String_methodHost(this, null);
        return methodHost_value;
    }

    public boolean inStaticContext()
    {
        ASTNode.State state = state();
        boolean inStaticContext_value = getParent().Define_boolean_inStaticContext(this, null);
        return inStaticContext_value;
    }

    public TypeDecl assignConvertedType()
    {
        ASTNode.State state = state();
        TypeDecl assignConvertedType_value = getParent().Define_TypeDecl_assignConvertedType(this, null);
        return assignConvertedType_value;
    }

    public boolean inExtendsOrImplements()
    {
        ASTNode.State state = state();
        boolean inExtendsOrImplements_value = getParent().Define_boolean_inExtendsOrImplements(this, null);
        return inExtendsOrImplements_value;
    }

    public Stmt condition_false_label()
    {
        ASTNode.State state = state();
        Stmt condition_false_label_value = getParent().Define_soot_jimple_Stmt_condition_false_label(this, null);
        return condition_false_label_value;
    }

    public Stmt condition_true_label()
    {
        ASTNode.State state = state();
        Stmt condition_true_label_value = getParent().Define_soot_jimple_Stmt_condition_true_label(this, null);
        return condition_true_label_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected boolean false_label_computed;
    protected Stmt false_label_value;
    protected boolean true_label_computed;
    protected Stmt true_label_value;
}
