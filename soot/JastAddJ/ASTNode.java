// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTNode.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit, Problem, MethodDecl, SimpleSet, 
//            Variable, TypeDecl, List, Opt, 
//            Block, Body, Constant, IntType, 
//            BooleanType, Stmt, Options, EnumDecl, 
//            TryStmt, ConstructorDecl, LabeledStmt, Expr, 
//            VariableScope, Case, NameType, BodyDecl, 
//            ElementValue, Annotation, LUBType, GLBType, 
//            CatchClause, ClassInstanceExpr

public class ASTNode extends Symbol
    implements Cloneable, Iterable
{

    public void flushCache()
    {
    }

    public void flushCollectionCache()
    {
    }

    public ASTNode clone()
        throws CloneNotSupportedException
    {
        ASTNode node = (ASTNode)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ASTNode copy()
    {
        try
        {
            ASTNode node = clone();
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

    public ASTNode fullCopy()
    {
        ASTNode tree = copy();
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
    }

    protected void collectExceptions(Collection c, ASTNode target)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectExceptions(c, target);

    }

    public void collectBranches(Collection c)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectBranches(c);

    }

    public soot.JastAddJ.Stmt branchTarget(soot.JastAddJ.Stmt branchStmt)
    {
        if(getParent() != null)
            return getParent().branchTarget(branchStmt);
        else
            return null;
    }

    public void collectFinally(soot.JastAddJ.Stmt branchStmt, ArrayList list)
    {
        if(getParent() != null)
            getParent().collectFinally(branchStmt, list);
    }

    public int varChildIndex(Block b)
    {
        ASTNode node;
        for(node = this; node.getParent().getParent() != b; node = node.getParent());
        return b.getStmtListNoTransform().getIndexOfChild(node);
    }

    public int varChildIndex(TypeDecl t)
    {
        ASTNode node;
        for(node = this; node != null && node.getParent() != null && node.getParent().getParent() != t; node = node.getParent());
        if(node == null)
            return -1;
        else
            return t.getBodyDeclListNoTransform().getIndexOfChild(node);
    }

    public void definiteAssignment()
    {
    }

    protected boolean checkDUeverywhere(Variable v)
    {
        for(int i = 0; i < getNumChild(); i++)
            if(!getChild(i).checkDUeverywhere(v))
                return false;

        return true;
    }

    protected boolean isDescendantTo(ASTNode node)
    {
        if(this == node)
            return true;
        if(getParent() == null)
            return false;
        else
            return getParent().isDescendantTo(node);
    }

    protected String sourceFile()
    {
        ASTNode node;
        for(node = this; node != null && !(node instanceof CompilationUnit); node = node.getParent());
        if(node == null)
        {
            return "Unknown file";
        } else
        {
            CompilationUnit u = (CompilationUnit)node;
            return u.relativeName();
        }
    }

    public ASTNode setLocation(ASTNode node)
    {
        setStart(node.getStart());
        setEnd(node.getEnd());
        return this;
    }

    public ASTNode setStart(int i)
    {
        start = i;
        return this;
    }

    public int start()
    {
        return start;
    }

    public ASTNode setEnd(int i)
    {
        end = i;
        return this;
    }

    public int end()
    {
        return end;
    }

    public String location()
    {
        return (new StringBuilder()).append("").append(lineNumber()).toString();
    }

    public String errorPrefix()
    {
        return (new StringBuilder()).append(sourceFile()).append(":").append(location()).append(":\n  *** Semantic Error: ").toString();
    }

    public String warningPrefix()
    {
        return (new StringBuilder()).append(sourceFile()).append(":").append(location()).append(":\n  *** WARNING: ").toString();
    }

    public void error(String s)
    {
        ASTNode node;
        for(node = this; node != null && !(node instanceof CompilationUnit); node = node.getParent());
        CompilationUnit cu = (CompilationUnit)node;
        if(getNumChild() == 0 && getStart() != 0 && getEnd() != 0)
        {
            int line = getLine(getStart());
            int column = getColumn(getStart());
            int endLine = getLine(getEnd());
            int endColumn = getColumn(getEnd());
            cu.errors.add(new Problem(sourceFile(), s, line, column, endLine, endColumn, Problem.Severity.ERROR, Problem.Kind.SEMANTIC));
        } else
        {
            cu.errors.add(new Problem(sourceFile(), s, lineNumber(), Problem.Severity.ERROR, Problem.Kind.SEMANTIC));
        }
    }

    public void warning(String s)
    {
        ASTNode node;
        for(node = this; node != null && !(node instanceof CompilationUnit); node = node.getParent());
        CompilationUnit cu = (CompilationUnit)node;
        cu.warnings.add(new Problem(sourceFile(), (new StringBuilder()).append("WARNING: ").append(s).toString(), lineNumber(), Problem.Severity.WARNING));
    }

    public void exceptionHandling()
    {
    }

    protected boolean reachedException(TypeDecl type)
    {
        for(int i = 0; i < getNumChild(); i++)
            if(getChild(i).reachedException(type))
                return true;

        return false;
    }

    public static Collection removeInstanceMethods(Collection c)
    {
        c = new LinkedList(c);
        Iterator iter = c.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(!m.isStatic())
                iter.remove();
        } while(true);
        return c;
    }

    protected static void putSimpleSetElement(HashMap map, Object key, Object value)
    {
        SimpleSet set = (SimpleSet)map.get(key);
        if(set == null)
            set = SimpleSet.emptySet;
        map.put(key, set.add(value));
    }

    public SimpleSet removeInstanceVariables(SimpleSet oldSet)
    {
        SimpleSet newSet = SimpleSet.emptySet;
        Iterator iter = oldSet.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Variable v = (Variable)iter.next();
            if(!v.isInstanceVariable())
                newSet = newSet.add(v);
        } while(true);
        return newSet;
    }

    void checkModifiers()
    {
    }

    public void nameCheck()
    {
    }

    public TypeDecl extractSingleType(SimpleSet c)
    {
        if(c.size() != 1)
            return null;
        else
            return (TypeDecl)c.iterator().next();
    }

    public Options options()
    {
        return state().options;
    }

    public String toString()
    {
        StringBuffer s = new StringBuffer();
        toString(s);
        return s.toString().trim();
    }

    public void toString(StringBuffer s)
    {
        throw new Error((new StringBuilder()).append("Operation toString(StringBuffer s) not implemented for ").append(getClass().getName()).toString());
    }

    public String dumpTree()
    {
        StringBuffer s = new StringBuffer();
        dumpTree(s, 0);
        return s.toString();
    }

    public void dumpTree(StringBuffer s, int j)
    {
        for(int i = 0; i < j; i++)
            s.append("  ");

        s.append((new StringBuilder()).append(dumpString()).append("\n").toString());
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).dumpTree(s, j + 1);

    }

    public String dumpTreeNoRewrite()
    {
        StringBuffer s = new StringBuffer();
        dumpTreeNoRewrite(s, 0);
        return s.toString();
    }

    protected void dumpTreeNoRewrite(StringBuffer s, int indent)
    {
        for(int i = 0; i < indent; i++)
            s.append("  ");

        s.append(dumpString());
        s.append("\n");
        for(int i = 0; i < getNumChildNoTransform(); i++)
            getChildNoTransform(i).dumpTreeNoRewrite(s, indent + 1);

    }

    public void typeCheck()
    {
    }

    void checkUnreachableStmt()
    {
    }

    public void clearLocations()
    {
        setStart(0);
        setEnd(0);
        for(int i = 0; i < getNumChildNoTransform(); i++)
            getChildNoTransform(i).clearLocations();

    }

    protected void transformEnumConstructors()
    {
        for(int i = 0; i < getNumChildNoTransform(); i++)
        {
            ASTNode child = getChildNoTransform(i);
            if(child != null)
                child.transformEnumConstructors();
        }

    }

    protected void checkEnum(EnumDecl enumDecl)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).checkEnum(enumDecl);

    }

    public void flushCaches()
    {
        flushCache();
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).flushCaches();

    }

    public void collectEnclosingVariables(HashSet set, TypeDecl typeDecl)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectEnclosingVariables(set, typeDecl);

    }

    public void transformation()
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).transformation();

    }

    protected ASTNode replace(ASTNode node)
    {
        state().replacePos = node.getParent().getIndexOfChild(node);
        node.getParent().in$Circle(true);
        return node.getParent();
    }

    protected ASTNode with(ASTNode node)
    {
        setChild(node, state().replacePos);
        in$Circle(false);
        return node;
    }

    public void jimplify1phase1()
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).jimplify1phase1();

    }

    public void jimplify1phase2()
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).jimplify1phase2();

    }

    public void jimplify2()
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).jimplify2();

    }

    public void jimplify2(Body b)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).jimplify2(b);

    }

    public Immediate asImmediate(Body b, Value v)
    {
        if(v instanceof Immediate)
            return (Immediate)v;
        else
            return b.newTemp(v);
    }

    public Local asLocal(Body b, Value v)
    {
        if(v instanceof Local)
            return (Local)v;
        else
            return b.newTemp(v);
    }

    public Local asLocal(Body b, Value v, Type t)
    {
        if(v instanceof Local)
        {
            return (Local)v;
        } else
        {
            Local local = b.newTemp(t);
            b.add(b.newAssignStmt(local, v, null));
            b.copyLocation(v, local);
            return local;
        }
    }

    public Value asRValue(Body b, Value v)
    {
        if(v instanceof Local)
            return v;
        if(v instanceof Constant)
            return v;
        if(v instanceof ConcreteRef)
            return v;
        if(v instanceof Expr)
            return v;
        else
            throw new Error((new StringBuilder()).append("Need to convert ").append(v.getClass().getName()).append(" to RValue").toString());
    }

    protected Stmt newLabel()
    {
        return Jimple.v().newNopStmt();
    }

    public void addAttributes()
    {
    }

    public static Value emitConstant(soot.JastAddJ.Constant constant)
    {
        if(constant instanceof Constant.ConstantInt)
            return IntType.emitConstant(constant.intValue());
        if(constant instanceof Constant.ConstantLong)
            return LongConstant.v(constant.longValue());
        if(constant instanceof Constant.ConstantFloat)
            return FloatConstant.v(constant.floatValue());
        if(constant instanceof Constant.ConstantDouble)
            return DoubleConstant.v(constant.doubleValue());
        if(constant instanceof Constant.ConstantChar)
            return IntType.emitConstant(constant.intValue());
        if(constant instanceof Constant.ConstantBoolean)
            return BooleanType.emitConstant(constant.booleanValue());
        if(constant instanceof Constant.ConstantString)
            return StringConstant.v(constant.stringValue());
        else
            throw new Error("Unexpected constant");
    }

    public void endExceptionRange(Body b, ArrayList list)
    {
        if(list != null)
        {
            Stmt label = newLabel();
            b.addLabel(label);
            list.add(label);
        }
    }

    public void beginExceptionRange(Body b, ArrayList list)
    {
        if(list != null)
            b.addNextStmt(list);
    }

    public ASTNode cloneSubtree()
    {
        try
        {
            ASTNode tree = clone();
            tree.setParent(null);
            if(children != null)
            {
                tree.children = new ASTNode[children.length];
                for(int i = 0; i < children.length; i++)
                    if(children[i] == null)
                    {
                        tree.children[i] = null;
                    } else
                    {
                        tree.children[i] = children[i].cloneSubtree();
                        tree.children[i].setParent(tree);
                    }

            }
            return tree;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public void checkUncheckedConversion(TypeDecl source, TypeDecl dest)
    {
        if(source.isUncheckedConversionTo(dest))
            warning((new StringBuilder()).append("unchecked conversion from raw type ").append(source.typeName()).append(" to generic type ").append(dest.typeName()).toString());
    }

    public void checkWarnings()
    {
    }

    public void collectTypesToHierarchy(Collection set)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectTypesToHierarchy(set);

    }

    public void collectTypesToSignatures(Collection set)
    {
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectTypesToSignatures(set);

    }

    public ASTNode()
    {
        in$Circle = false;
        is$Final = false;
        init$Children();
    }

    public void init$Children()
    {
    }

    public final State state()
    {
        return state;
    }

    public boolean in$Circle()
    {
        return in$Circle;
    }

    public void in$Circle(boolean b)
    {
        in$Circle = b;
    }

    public boolean is$Final()
    {
        return is$Final;
    }

    public void is$Final(boolean b)
    {
        is$Final = b;
    }

    public ASTNode getChild(int i)
    {
        ASTNode node = getChildNoTransform(i);
        if(node == null)
            return null;
        if(node.is$Final())
            return node;
        if(!node.mayHaveRewrite())
        {
            node.is$Final(is$Final());
            return node;
        }
        if(!node.in$Circle())
        {
            int num = state().boundariesCrossed;
            int rewriteState;
            do
            {
                state().push(1);
                ASTNode oldNode = node;
                oldNode.in$Circle(true);
                node = node.rewriteTo();
                if(node != oldNode)
                    setChild(node, i);
                oldNode.in$Circle(false);
                rewriteState = state().pop();
            } while(rewriteState == 1);
            if(rewriteState == 2 && is$Final())
            {
                node.is$Final(true);
                state().boundariesCrossed = num;
            }
        } else
        if(is$Final() != node.is$Final())
            state().boundariesCrossed++;
        return node;
    }

    public int getIndexOfChild(ASTNode node)
    {
        if(node != null && node.childIndex < getNumChildNoTransform() && node == getChildNoTransform(node.childIndex))
            return node.childIndex;
        for(int i = 0; i < getNumChildNoTransform(); i++)
            if(getChildNoTransform(i) == node)
            {
                node.childIndex = i;
                return i;
            }

        return -1;
    }

    public void addChild(ASTNode node)
    {
        setChild(node, getNumChildNoTransform());
    }

    public final ASTNode getChildNoTransform(int i)
    {
        return children == null ? null : children[i];
    }

    protected int numChildren()
    {
        return numChildren;
    }

    public int getNumChild()
    {
        return numChildren();
    }

    public final int getNumChildNoTransform()
    {
        return numChildren();
    }

    public void setChild(ASTNode node, int i)
    {
        if(children == null)
            children = new ASTNode[i + 1 <= 4 ? 4 : i + 1];
        else
        if(i >= children.length)
        {
            ASTNode c[] = new ASTNode[i << 1];
            System.arraycopy(children, 0, c, 0, children.length);
            children = c;
        }
        children[i] = node;
        if(i >= numChildren)
            numChildren = i + 1;
        if(node != null)
        {
            node.setParent(this);
            node.childIndex = i;
        }
    }

    public void insertChild(ASTNode node, int i)
    {
        if(children == null)
        {
            children = new ASTNode[i + 1 <= 4 ? 4 : i + 1];
            children[i] = node;
        } else
        {
            ASTNode c[] = new ASTNode[children.length + 1];
            System.arraycopy(children, 0, c, 0, i);
            c[i] = node;
            if(i < children.length)
            {
                System.arraycopy(children, i, c, i + 1, children.length - i);
                for(int j = i + 1; j < c.length; j++)
                    if(c[j] != null)
                        c[j].childIndex = j;

            }
            children = c;
        }
        numChildren++;
        if(node != null)
        {
            node.setParent(this);
            node.childIndex = i;
        }
    }

    public void removeChild(int i)
    {
        if(children != null)
        {
            ASTNode child = children[i];
            if(child != null)
            {
                child.parent = null;
                child.childIndex = -1;
            }
            if((this instanceof List) || (this instanceof Opt))
            {
                System.arraycopy(children, i + 1, children, i, children.length - i - 1);
                children[children.length - 1] = null;
                numChildren--;
                for(int j = i; j < numChildren; j++)
                    if(children[j] != null)
                    {
                        child = children[j];
                        child.childIndex = j;
                    }

            } else
            {
                children[i] = null;
            }
        }
    }

    public ASTNode getParent()
    {
        if(parent != null && parent.is$Final() != is$Final())
            state().boundariesCrossed++;
        return parent;
    }

    public void setParent(ASTNode node)
    {
        parent = node;
    }

    protected boolean duringImplicitConstructor()
    {
        if(state().duringImplicitConstructor == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringBoundNames()
    {
        if(state().duringBoundNames == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringNameResolution()
    {
        if(state().duringNameResolution == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringSyntacticClassification()
    {
        if(state().duringSyntacticClassification == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringAnonymousClasses()
    {
        if(state().duringAnonymousClasses == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringVariableDeclarationTransformation()
    {
        if(state().duringVariableDeclarationTransformation == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringLiterals()
    {
        if(state().duringLiterals == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringDU()
    {
        if(state().duringDU == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringAnnotations()
    {
        if(state().duringAnnotations == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringEnums()
    {
        if(state().duringEnums == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    protected boolean duringGenericTypeVariables()
    {
        if(state().duringGenericTypeVariables == 0)
        {
            return false;
        } else
        {
            state().pop();
            state().push(3);
            return true;
        }
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return counter < getNumChild();
            }

            public ASTNode next()
            {
                if(hasNext())
                    return getChild(counter++);
                else
                    return null;
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            private int counter;
            final ASTNode this$0;

            
            {
                this.this$0 = ASTNode.this;
                super();
                counter = 0;
            }
        }
;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void collectErrors()
    {
        nameCheck();
        typeCheck();
        accessControl();
        exceptionHandling();
        checkUnreachableStmt();
        definiteAssignment();
        checkModifiers();
        checkWarnings();
        for(int i = 0; i < getNumChild(); i++)
            getChild(i).collectErrors();

    }

    public boolean unassignedEverywhere(Variable v, TryStmt stmt)
    {
        State state = state();
        for(int i = 0; i < getNumChild(); i++)
            if(!getChild(i).unassignedEverywhere(v, stmt))
                return false;

        return true;
    }

    public int lineNumber()
    {
        State state = state();
        ASTNode n;
        for(n = this; n.getParent() != null && n.getStart() == 0; n = n.getParent());
        return getLine(n.getStart());
    }

    public String indent()
    {
        State state = state();
        String indent = extractIndent();
        return indent.startsWith("\n") ? indent : (new StringBuilder()).append("\n").append(indent).toString();
    }

    public String extractIndent()
    {
        State state = state();
        if(getParent() == null)
            return "";
        String indent = getParent().extractIndent();
        if(getParent().addsIndentationLevel())
            indent = (new StringBuilder()).append(indent).append("  ").toString();
        return indent;
    }

    public boolean addsIndentationLevel()
    {
        State state = state();
        return false;
    }

    public String dumpString()
    {
        State state = state();
        return getClass().getName();
    }

    public boolean usesTypeVariable()
    {
        State state = state();
        for(int i = 0; i < getNumChild(); i++)
            if(getChild(i).usesTypeVariable())
                return true;

        return false;
    }

    public boolean isStringAdd()
    {
        State state = state();
        return false;
    }

    public boolean definesLabel()
    {
        State state = state();
        return false;
    }

    public CompilationUnit compilationUnit()
    {
        State state = state();
        CompilationUnit compilationUnit_value = getParent().Define_CompilationUnit_compilationUnit(this, null);
        return compilationUnit_value;
    }

    public ASTNode rewriteTo()
    {
        if(state().peek() == 1)
        {
            state().pop();
            state().push(2);
        }
        return this;
    }

    public TypeDecl Define_TypeDecl_superType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_superType(this, caller);
    }

    public ConstructorDecl Define_ConstructorDecl_constructorDecl(ASTNode caller, ASTNode child)
    {
        return getParent().Define_ConstructorDecl_constructorDecl(this, caller);
    }

    public TypeDecl Define_TypeDecl_componentType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_componentType(this, caller);
    }

    public LabeledStmt Define_LabeledStmt_lookupLabel(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_LabeledStmt_lookupLabel(this, caller, name);
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isIncOrDec(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public TypeDecl Define_TypeDecl_typeException(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeException(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeRuntimeException(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeRuntimeException(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeError(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeError(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeNullPointerException(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeNullPointerException(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeThrowable(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeThrowable(this, caller);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        return getParent().Define_boolean_handlesException(this, caller, exceptionType);
    }

    public Collection Define_Collection_lookupConstructor(ASTNode caller, ASTNode child)
    {
        return getParent().Define_Collection_lookupConstructor(this, caller);
    }

    public Collection Define_Collection_lookupSuperConstructor(ASTNode caller, ASTNode child)
    {
        return getParent().Define_Collection_lookupSuperConstructor(this, caller);
    }

    public soot.JastAddJ.Expr Define_Expr_nestedScope(ASTNode caller, ASTNode child)
    {
        return getParent().Define_Expr_nestedScope(this, caller);
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_Collection_lookupMethod(this, caller, name);
    }

    public TypeDecl Define_TypeDecl_typeObject(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeObject(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeCloneable(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeCloneable(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeSerializable(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeSerializable(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeBoolean(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeBoolean(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeByte(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeByte(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeShort(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeShort(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeChar(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeChar(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeInt(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeInt(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeLong(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeLong(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeFloat(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeFloat(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeDouble(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeDouble(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeString(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeString(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeVoid(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeVoid(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeNull(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeNull(this, caller);
    }

    public TypeDecl Define_TypeDecl_unknownType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_unknownType(this, caller);
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        return getParent().Define_boolean_hasPackage(this, caller, packageName);
    }

    public TypeDecl Define_TypeDecl_lookupType(ASTNode caller, ASTNode child, String packageName, String typeName)
    {
        return getParent().Define_TypeDecl_lookupType(this, caller, packageName, typeName);
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_SimpleSet_lookupType(this, caller, name);
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public boolean Define_boolean_mayBePublic(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBePublic(this, caller);
    }

    public boolean Define_boolean_mayBeProtected(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeProtected(this, caller);
    }

    public boolean Define_boolean_mayBePrivate(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBePrivate(this, caller);
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeStatic(this, caller);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeFinal(this, caller);
    }

    public boolean Define_boolean_mayBeAbstract(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeAbstract(this, caller);
    }

    public boolean Define_boolean_mayBeVolatile(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeVolatile(this, caller);
    }

    public boolean Define_boolean_mayBeTransient(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeTransient(this, caller);
    }

    public boolean Define_boolean_mayBeStrictfp(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeStrictfp(this, caller);
    }

    public boolean Define_boolean_mayBeSynchronized(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeSynchronized(this, caller);
    }

    public boolean Define_boolean_mayBeNative(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_mayBeNative(this, caller);
    }

    public ASTNode Define_ASTNode_enclosingBlock(ASTNode caller, ASTNode child)
    {
        return getParent().Define_ASTNode_enclosingBlock(this, caller);
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        return getParent().Define_VariableScope_outerScope(this, caller);
    }

    public boolean Define_boolean_insideLoop(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_insideLoop(this, caller);
    }

    public boolean Define_boolean_insideSwitch(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_insideSwitch(this, caller);
    }

    public Case Define_Case_bind(ASTNode caller, ASTNode child, Case c)
    {
        return getParent().Define_Case_bind(this, caller, c);
    }

    public String Define_String_typeDeclIndent(ASTNode caller, ASTNode child)
    {
        return getParent().Define_String_typeDeclIndent(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_NameType_nameType(this, caller);
    }

    public boolean Define_boolean_isAnonymous(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isAnonymous(this, caller);
    }

    public Variable Define_Variable_unknownField(ASTNode caller, ASTNode child)
    {
        return getParent().Define_Variable_unknownField(this, caller);
    }

    public MethodDecl Define_MethodDecl_unknownMethod(ASTNode caller, ASTNode child)
    {
        return getParent().Define_MethodDecl_unknownMethod(this, caller);
    }

    public ConstructorDecl Define_ConstructorDecl_unknownConstructor(ASTNode caller, ASTNode child)
    {
        return getParent().Define_ConstructorDecl_unknownConstructor(this, caller);
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_declType(this, caller);
    }

    public BodyDecl Define_BodyDecl_enclosingBodyDecl(ASTNode caller, ASTNode child)
    {
        return getParent().Define_BodyDecl_enclosingBodyDecl(this, caller);
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isMemberType(this, caller);
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_hostType(this, caller);
    }

    public TypeDecl Define_TypeDecl_switchType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_switchType(this, caller);
    }

    public TypeDecl Define_TypeDecl_returnType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_returnType(this, caller);
    }

    public TypeDecl Define_TypeDecl_enclosingInstance(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_enclosingInstance(this, caller);
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        return getParent().Define_String_methodHost(this, caller);
    }

    public boolean Define_boolean_inExplicitConstructorInvocation(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_inExplicitConstructorInvocation(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_reportUnreachable(this, caller);
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isMethodParameter(this, caller);
    }

    public boolean Define_boolean_isConstructorParameter(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isConstructorParameter(this, caller);
    }

    public boolean Define_boolean_isExceptionHandlerParameter(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isExceptionHandlerParameter(this, caller);
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public ElementValue Define_ElementValue_lookupElementTypeValue(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_ElementValue_lookupElementTypeValue(this, caller, name);
    }

    public boolean Define_boolean_withinSuppressWarnings(ASTNode caller, ASTNode child, String s)
    {
        return getParent().Define_boolean_withinSuppressWarnings(this, caller, s);
    }

    public boolean Define_boolean_withinDeprecatedAnnotation(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_withinDeprecatedAnnotation(this, caller);
    }

    public Annotation Define_Annotation_lookupAnnotation(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        return getParent().Define_Annotation_lookupAnnotation(this, caller, typeDecl);
    }

    public TypeDecl Define_TypeDecl_enclosingAnnotationDecl(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_enclosingAnnotationDecl(this, caller);
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_assignConvertedType(this, caller);
    }

    public boolean Define_boolean_inExtendsOrImplements(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_inExtendsOrImplements(this, caller);
    }

    public TypeDecl Define_TypeDecl_typeWildcard(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_typeWildcard(this, caller);
    }

    public TypeDecl Define_TypeDecl_lookupWildcardExtends(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        return getParent().Define_TypeDecl_lookupWildcardExtends(this, caller, typeDecl);
    }

    public TypeDecl Define_TypeDecl_lookupWildcardSuper(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        return getParent().Define_TypeDecl_lookupWildcardSuper(this, caller, typeDecl);
    }

    public LUBType Define_LUBType_lookupLUBType(ASTNode caller, ASTNode child, Collection bounds)
    {
        return getParent().Define_LUBType_lookupLUBType(this, caller, bounds);
    }

    public GLBType Define_GLBType_lookupGLBType(ASTNode caller, ASTNode child, ArrayList bounds)
    {
        return getParent().Define_GLBType_lookupGLBType(this, caller, bounds);
    }

    public TypeDecl Define_TypeDecl_genericDecl(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_genericDecl(this, caller);
    }

    public boolean Define_boolean_variableArityValid(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_variableArityValid(this, caller);
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_expectedType(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public int Define_int_localNum(ASTNode caller, ASTNode child)
    {
        return getParent().Define_int_localNum(this, caller);
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_enclosedByExceptionHandler(this, caller);
    }

    public ArrayList Define_ArrayList_exceptionRanges(ASTNode caller, ASTNode child)
    {
        return getParent().Define_ArrayList_exceptionRanges(this, caller);
    }

    public boolean Define_boolean_isCatchParam(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isCatchParam(this, caller);
    }

    public CatchClause Define_CatchClause_catchClause(ASTNode caller, ASTNode child)
    {
        return getParent().Define_CatchClause_catchClause(this, caller);
    }

    public boolean Define_boolean_resourcePreviouslyDeclared(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_boolean_resourcePreviouslyDeclared(this, caller, name);
    }

    public ClassInstanceExpr Define_ClassInstanceExpr_getClassInstanceExpr(ASTNode caller, ASTNode child)
    {
        return getParent().Define_ClassInstanceExpr_getClassInstanceExpr(this, caller);
    }

    public boolean Define_boolean_isAnonymousDecl(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isAnonymousDecl(this, caller);
    }

    public boolean Define_boolean_isExplicitGenericConstructorAccess(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isExplicitGenericConstructorAccess(this, caller);
    }

    public CompilationUnit Define_CompilationUnit_compilationUnit(ASTNode caller, ASTNode child)
    {
        return getParent().Define_CompilationUnit_compilationUnit(this, caller);
    }

    public SimpleSet Define_SimpleSet_allImportedTypes(ASTNode caller, ASTNode child, String name)
    {
        return getParent().Define_SimpleSet_allImportedTypes(this, caller, name);
    }

    public String Define_String_packageName(ASTNode caller, ASTNode child)
    {
        return getParent().Define_String_packageName(this, caller);
    }

    public TypeDecl Define_TypeDecl_enclosingType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_TypeDecl_enclosingType(this, caller);
    }

    public boolean Define_boolean_isNestedType(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isNestedType(this, caller);
    }

    public boolean Define_boolean_isLocalClass(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_isLocalClass(this, caller);
    }

    public String Define_String_hostPackage(ASTNode caller, ASTNode child)
    {
        return getParent().Define_String_hostPackage(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_inhModifiedInScope(ASTNode caller, ASTNode child, Variable var)
    {
        return getParent().Define_boolean_inhModifiedInScope(this, caller, var);
    }

    public boolean Define_boolean_reachableCatchClause(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        return getParent().Define_boolean_reachableCatchClause(this, caller, exceptionType);
    }

    public Collection Define_Collection_TypeDecl__caughtExceptions(ASTNode caller, ASTNode child)
    {
        return getParent().Define_Collection_TypeDecl__caughtExceptions(this, caller);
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

    protected static final String PRIMITIVE_PACKAGE_NAME = "@primitive";
    public static final boolean generatedWithCircularEnabled = true;
    public static final boolean generatedWithCacheCycle = false;
    public static final boolean generatedWithComponentCheck = false;
    protected static State state = new State();
    public boolean in$Circle;
    public boolean is$Final;
    private int childIndex;
    protected int numChildren;
    protected ASTNode parent;
    protected ASTNode children[];


    private class State
    {
        static class IdentityHashSet extends AbstractSet
            implements Set
        {

            public Iterator iterator()
            {
                return map.keySet().iterator();
            }

            public int size()
            {
                return map.size();
            }

            public boolean isEmpty()
            {
                return map.isEmpty();
            }

            public boolean contains(Object o)
            {
                return map.containsKey(o);
            }

            public boolean add(Object o)
            {
                return map.put(o, PRESENT) == null;
            }

            public boolean remove(Object o)
            {
                return map.remove(o) == PRESENT;
            }

            public void clear()
            {
                map.clear();
            }

            private IdentityHashMap map;
            private static final Object PRESENT = new Object();


            public IdentityHashSet(int initialCapacity)
            {
                map = new IdentityHashMap(initialCapacity);
            }
        }

        public static class CircularValue
        {

            Object value;
            int visited;

            public CircularValue()
            {
                visited = -1;
            }
        }


        private void ensureSize(int size)
        {
            if(size < stack.length)
            {
                return;
            } else
            {
                int newStack[] = new int[stack.length * 2];
                System.arraycopy(stack, 0, newStack, 0, stack.length);
                stack = newStack;
                return;
            }
        }

        public void push(int i)
        {
            ensureSize(pos + 1);
            stack[pos++] = i;
        }

        public int pop()
        {
            return stack[--pos];
        }

        public int peek()
        {
            return stack[pos - 1];
        }

        public void reset()
        {
            IN_CIRCLE = false;
            CIRCLE_INDEX = 1;
            CHANGE = false;
            boundariesCrossed = 0;
            if(duringImplicitConstructor != 0)
            {
                System.out.println("Warning: resetting duringImplicitConstructor");
                duringImplicitConstructor = 0;
            }
            if(duringBoundNames != 0)
            {
                System.out.println("Warning: resetting duringBoundNames");
                duringBoundNames = 0;
            }
            if(duringNameResolution != 0)
            {
                System.out.println("Warning: resetting duringNameResolution");
                duringNameResolution = 0;
            }
            if(duringSyntacticClassification != 0)
            {
                System.out.println("Warning: resetting duringSyntacticClassification");
                duringSyntacticClassification = 0;
            }
            if(duringAnonymousClasses != 0)
            {
                System.out.println("Warning: resetting duringAnonymousClasses");
                duringAnonymousClasses = 0;
            }
            if(duringVariableDeclarationTransformation != 0)
            {
                System.out.println("Warning: resetting duringVariableDeclarationTransformation");
                duringVariableDeclarationTransformation = 0;
            }
            if(duringLiterals != 0)
            {
                System.out.println("Warning: resetting duringLiterals");
                duringLiterals = 0;
            }
            if(duringDU != 0)
            {
                System.out.println("Warning: resetting duringDU");
                duringDU = 0;
            }
            if(duringAnnotations != 0)
            {
                System.out.println("Warning: resetting duringAnnotations");
                duringAnnotations = 0;
            }
            if(duringEnums != 0)
            {
                System.out.println("Warning: resetting duringEnums");
                duringEnums = 0;
            }
            if(duringGenericTypeVariables != 0)
            {
                System.out.println("Warning: resetting duringGenericTypeVariables");
                duringGenericTypeVariables = 0;
            }
        }

        public boolean IN_CIRCLE;
        public int CIRCLE_INDEX;
        public boolean CHANGE;
        public boolean RESET_CYCLE;
        public static final int REWRITE_CHANGE = 1;
        public static final int REWRITE_NOCHANGE = 2;
        public static final int REWRITE_INTERRUPT = 3;
        public int boundariesCrossed;
        private int stack[];
        private int pos;
        public Options options;
        public int replacePos;
        protected int duringImplicitConstructor;
        protected int duringBoundNames;
        protected int duringNameResolution;
        protected int duringSyntacticClassification;
        protected int duringAnonymousClasses;
        protected int duringVariableDeclarationTransformation;
        protected int duringLiterals;
        protected int duringDU;
        protected int duringAnnotations;
        protected int duringEnums;
        protected int duringGenericTypeVariables;

        public State()
        {
            IN_CIRCLE = false;
            CIRCLE_INDEX = 1;
            CHANGE = false;
            RESET_CYCLE = false;
            boundariesCrossed = 0;
            options = new Options();
            replacePos = 0;
            duringImplicitConstructor = 0;
            duringBoundNames = 0;
            duringNameResolution = 0;
            duringSyntacticClassification = 0;
            duringAnonymousClasses = 0;
            duringVariableDeclarationTransformation = 0;
            duringLiterals = 0;
            duringDU = 0;
            duringAnnotations = 0;
            duringEnums = 0;
            duringGenericTypeVariables = 0;
            stack = new int[64];
            pos = 0;
        }
    }

}
