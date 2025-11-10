// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodNodeFactory.java

package soot.jimple.spark.builder;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.internal.ClientAccessibilityOracle;
import soot.jimple.spark.internal.SparkLibraryHelper;
import soot.jimple.spark.pag.*;
import soot.options.CGOptions;
import soot.options.SparkOptions;
import soot.shimple.AbstractShimpleValueSwitch;
import soot.shimple.PhiExpr;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.jimple.spark.builder:
//            GlobalNodeFactory

public class MethodNodeFactory extends AbstractShimpleValueSwitch
{

    public MethodNodeFactory(PAG pag, MethodPAG mpag)
    {
        accessibilityOracle = Scene.v().getClientAccessibilityOracle();
        this.pag = pag;
        this.mpag = mpag;
        setCurrentMethod(mpag.getMethod());
    }

    private void setCurrentMethod(SootMethod m)
    {
        method = m;
        if(!m.isStatic())
        {
            SootClass c = m.getDeclaringClass();
            if(c == null)
                throw new RuntimeException((new StringBuilder()).append("Method ").append(m).append(" has no declaring class").toString());
            caseThis();
        }
        for(int i = 0; i < m.getParameterCount(); i++)
            if(m.getParameterType(i) instanceof RefLikeType)
                caseParm(i);

        Type retType = m.getReturnType();
        if(retType instanceof RefLikeType)
            caseRet();
    }

    public Node getNode(Value v)
    {
        v.apply(this);
        return getNode();
    }

    public final void handleStmt(Stmt s)
    {
        if(s.containsInvokeExpr())
        {
            if(!pag.getCGOpts().types_for_invoke())
                return;
            InvokeExpr iexpr = s.getInvokeExpr();
            if(iexpr instanceof VirtualInvokeExpr)
            {
                if(!isReflectionNewInstance(iexpr))
                    return;
            } else
            if(!(iexpr instanceof StaticInvokeExpr))
                return;
        }
        s.apply(new AbstractStmtSwitch() {

            public final void caseAssignStmt(AssignStmt as)
            {
                Value l = as.getLeftOp();
                Value r = as.getRightOp();
                if(!(l.getType() instanceof RefLikeType))
                    return;
                if(!$assertionsDisabled && !(r.getType() instanceof RefLikeType))
                    throw new AssertionError((new StringBuilder()).append("Type mismatch in assignment ").append(as).append(" in method ").append(method.getSignature()).toString());
                l.apply(MethodNodeFactory.this);
                Node dest = getNode();
                r.apply(MethodNodeFactory.this);
                Node src = getNode();
                if(l instanceof InstanceFieldRef)
                {
                    ((InstanceFieldRef)l).getBase().apply(MethodNodeFactory.this);
                    pag.addDereference((VarNode)getNode());
                }
                if(r instanceof InstanceFieldRef)
                {
                    ((InstanceFieldRef)r).getBase().apply(MethodNodeFactory.this);
                    pag.addDereference((VarNode)getNode());
                } else
                if(r instanceof StaticFieldRef)
                {
                    StaticFieldRef sfr = (StaticFieldRef)r;
                    SootFieldRef s = sfr.getFieldRef();
                    if(pag.getOpts().empties_as_allocs())
                        if(s.declaringClass().getName().equals("java.util.Collections"))
                        {
                            if(s.name().equals("EMPTY_SET"))
                                src = pag.makeAllocNode(rtHashSet, rtHashSet, method);
                            else
                            if(s.name().equals("EMPTY_MAP"))
                                src = pag.makeAllocNode(rtHashMap, rtHashMap, method);
                            else
                            if(s.name().equals("EMPTY_LIST"))
                                src = pag.makeAllocNode(rtLinkedList, rtLinkedList, method);
                        } else
                        if(s.declaringClass().getName().equals("java.util.Hashtable"))
                            if(s.name().equals("emptyIterator"))
                                src = pag.makeAllocNode(rtHashtableEmptyIterator, rtHashtableEmptyIterator, method);
                            else
                            if(s.name().equals("emptyEnumerator"))
                                src = pag.makeAllocNode(rtHashtableEmptyEnumerator, rtHashtableEmptyEnumerator, method);
                }
                mpag.addInternalEdge(src, dest);
            }

            public final void caseReturnStmt(ReturnStmt rs)
            {
                if(!(rs.getOp().getType() instanceof RefLikeType))
                {
                    return;
                } else
                {
                    rs.getOp().apply(MethodNodeFactory.this);
                    Node retNode = getNode();
                    mpag.addInternalEdge(retNode, caseRet());
                    return;
                }
            }

            public final void caseIdentityStmt(IdentityStmt is)
            {
                if(!(is.getLeftOp().getType() instanceof RefLikeType))
                    return;
                Value leftOp = is.getLeftOp();
                Value rightOp = is.getRightOp();
                leftOp.apply(MethodNodeFactory.this);
                Node dest = getNode();
                rightOp.apply(MethodNodeFactory.this);
                Node src = getNode();
                mpag.addInternalEdge(src, dest);
                int libOption = pag.getCGOpts().library();
                if(libOption != 1 && accessibilityOracle.isAccessible(method) && (rightOp instanceof IdentityRef))
                {
                    Type rt = rightOp.getType();
                    rt.apply(new SparkLibraryHelper(pag, src, method));
                }
            }

            public final void caseThrowStmt(ThrowStmt ts)
            {
                ts.getOp().apply(MethodNodeFactory.this);
                mpag.addOutEdge(getNode(), pag.nodeFactory().caseThrow());
            }

            static final boolean $assertionsDisabled = !soot/jimple/spark/builder/MethodNodeFactory.desiredAssertionStatus();
            final MethodNodeFactory this$0;


            
            {
                this.this$0 = MethodNodeFactory.this;
                super();
            }
        }
);
    }

    private boolean isReflectionNewInstance(InvokeExpr iexpr)
    {
        if(iexpr instanceof VirtualInvokeExpr)
        {
            VirtualInvokeExpr vie = (VirtualInvokeExpr)iexpr;
            if(vie.getBase().getType() instanceof RefType)
            {
                RefType rt = (RefType)vie.getBase().getType();
                if(rt.getSootClass().getName().equals("java.lang.Class") && vie.getMethodRef().name().equals("newInstance") && vie.getMethodRef().parameterTypes().size() == 0)
                    return true;
            }
        }
        return false;
    }

    public final Node getNode()
    {
        return (Node)getResult();
    }

    public final Node caseThis()
    {
        VarNode ret = pag.makeLocalVarNode(new Pair(method, "THIS_NODE"), method.getDeclaringClass().getType(), method);
        ret.setInterProcTarget();
        return ret;
    }

    public final Node caseParm(int index)
    {
        if(method.getParameterCount() < index + 1)
        {
            return null;
        } else
        {
            VarNode ret = pag.makeLocalVarNode(new Pair(method, new Integer(index)), method.getParameterType(index), method);
            ret.setInterProcTarget();
            return ret;
        }
    }

    public final void casePhiExpr(PhiExpr e)
    {
        Pair phiPair = new Pair(e, "PHI_NODE");
        Node phiNode = pag.makeLocalVarNode(phiPair, e.getType(), method);
        Node opNode;
        for(Iterator iterator = e.getValues().iterator(); iterator.hasNext(); mpag.addInternalEdge(opNode, phiNode))
        {
            Value op = (Value)iterator.next();
            op.apply(this);
            opNode = getNode();
        }

        setResult(phiNode);
    }

    public final Node caseRet()
    {
        VarNode ret = pag.makeLocalVarNode(Parm.v(method, -2), method.getReturnType(), method);
        ret.setInterProcSource();
        return ret;
    }

    public final Node caseArray(VarNode base)
    {
        return pag.makeFieldRefNode(base, ArrayElement.v());
    }

    public final void caseArrayRef(ArrayRef ar)
    {
        caseLocal((Local)ar.getBase());
        setResult(caseArray((VarNode)getNode()));
    }

    public final void caseCastExpr(CastExpr ce)
    {
        Pair castPair = new Pair(ce, "CAST_NODE");
        ce.getOp().apply(this);
        Node opNode = getNode();
        Node castNode = pag.makeLocalVarNode(castPair, ce.getCastType(), method);
        mpag.addInternalEdge(opNode, castNode);
        setResult(castNode);
    }

    public final void caseCaughtExceptionRef(CaughtExceptionRef cer)
    {
        setResult(pag.nodeFactory().caseThrow());
    }

    public final void caseInstanceFieldRef(InstanceFieldRef ifr)
    {
        if(pag.getOpts().field_based() || pag.getOpts().vta())
            setResult(pag.makeGlobalVarNode(ifr.getField(), ifr.getField().getType()));
        else
            setResult(pag.makeLocalFieldRefNode(ifr.getBase(), ifr.getBase().getType(), ifr.getField(), method));
    }

    public final void caseLocal(Local l)
    {
        setResult(pag.makeLocalVarNode(l, l.getType(), method));
    }

    public final void caseNewArrayExpr(NewArrayExpr nae)
    {
        setResult(pag.makeAllocNode(nae, nae.getType(), method));
    }

    private boolean isStringBuffer(Type t)
    {
        if(!(t instanceof RefType))
            return false;
        RefType rt = (RefType)t;
        String s = rt.toString();
        return s.equals("java.lang.StringBuffer") || s.equals("java.lang.StringBuilder");
    }

    public final void caseNewExpr(NewExpr ne)
    {
        if(pag.getOpts().merge_stringbuffer() && isStringBuffer(ne.getType()))
            setResult(pag.makeAllocNode(ne.getType(), ne.getType(), null));
        else
            setResult(pag.makeAllocNode(ne, ne.getType(), method));
    }

    public final void caseNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        ArrayType type = (ArrayType)nmae.getType();
        AllocNode prevAn = pag.makeAllocNode(new Pair(nmae, new Integer(type.numDimensions)), type, method);
        VarNode prevVn = pag.makeLocalVarNode(prevAn, prevAn.getType(), method);
        mpag.addInternalEdge(prevAn, prevVn);
        setResult(prevAn);
        do
        {
            Type t = type.getElementType();
            if(t instanceof ArrayType)
            {
                type = (ArrayType)t;
                AllocNode an = pag.makeAllocNode(new Pair(nmae, new Integer(type.numDimensions)), type, method);
                VarNode vn = pag.makeLocalVarNode(an, an.getType(), method);
                mpag.addInternalEdge(an, vn);
                mpag.addInternalEdge(vn, pag.makeFieldRefNode(prevVn, ArrayElement.v()));
                prevAn = an;
                prevVn = vn;
            } else
            {
                return;
            }
        } while(true);
    }

    public final void caseParameterRef(ParameterRef pr)
    {
        setResult(caseParm(pr.getIndex()));
    }

    public final void caseStaticFieldRef(StaticFieldRef sfr)
    {
        setResult(pag.makeGlobalVarNode(sfr.getField(), sfr.getField().getType()));
    }

    public final void caseStringConstant(StringConstant sc)
    {
        AllocNode stringConstant;
        if(pag.getOpts().string_constants() || Scene.v().containsClass(sc.value) || sc.value.length() > 0 && sc.value.charAt(0) == '[')
            stringConstant = pag.makeStringConstantNode(sc.value);
        else
            stringConstant = pag.makeAllocNode("STRING_NODE", rtStringType, null);
        VarNode stringConstantLocal = pag.makeGlobalVarNode(stringConstant, rtStringType);
        pag.addEdge(stringConstant, stringConstantLocal);
        setResult(stringConstantLocal);
    }

    public final void caseThisRef(ThisRef tr)
    {
        setResult(caseThis());
    }

    public final void caseNullConstant(NullConstant nr)
    {
        setResult(null);
    }

    public final void caseClassConstant(ClassConstant cc)
    {
        AllocNode classConstant = pag.makeClassConstantNode(cc);
        VarNode classConstantLocal = pag.makeGlobalVarNode(classConstant, rtClass);
        pag.addEdge(classConstant, classConstantLocal);
        setResult(classConstantLocal);
    }

    public final void defaultCase(Object v)
    {
        throw new RuntimeException((new StringBuilder()).append("failed to handle ").append(v).toString());
    }

    public void caseStaticInvokeExpr(StaticInvokeExpr v)
    {
        SootMethodRef ref = v.getMethodRef();
        if(v.getArgCount() == 1 && (v.getArg(0) instanceof StringConstant) && ref.name().equals("forName") && ref.declaringClass().getName().equals("java.lang.Class") && ref.parameterTypes().size() == 1)
        {
            StringConstant classNameConst = (StringConstant)v.getArg(0);
            caseClassConstant(ClassConstant.v((new StringBuilder()).append("L").append(classNameConst.value.replaceAll("\\.", "/")).append(";").toString()));
        }
    }

    public void caseVirtualInvokeExpr(VirtualInvokeExpr v)
    {
        if(isReflectionNewInstance(v))
        {
            soot.jimple.spark.pag.NewInstanceNode newInstanceNode = pag.makeNewInstanceNode(v, Scene.v().getObjectType(), method);
            v.getBase().apply(this);
            Node srcNode = getNode();
            mpag.addInternalEdge(srcNode, newInstanceNode);
            setResult(newInstanceNode);
        } else
        {
            throw new RuntimeException("Unhandled case of VirtualInvokeExpr");
        }
    }

    protected final RefType rtClass = RefType.v("java.lang.Class");
    protected final RefType rtStringType = RefType.v("java.lang.String");
    protected final RefType rtHashSet = RefType.v("java.util.HashSet");
    protected final RefType rtHashMap = RefType.v("java.util.HashMap");
    protected final RefType rtLinkedList = RefType.v("java.util.LinkedList");
    protected final RefType rtHashtableEmptyIterator = RefType.v("java.util.Hashtable$EmptyIterator");
    protected final RefType rtHashtableEmptyEnumerator = RefType.v("java.util.Hashtable$EmptyEnumerator");
    protected final PAG pag;
    protected final MethodPAG mpag;
    protected SootMethod method;
    protected ClientAccessibilityOracle accessibilityOracle;
}
