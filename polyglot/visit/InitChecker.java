// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitChecker.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;

// Referenced classes of package polyglot.visit:
//            DataFlow, FlowGraph, CFGBuilder, NodeVisitor

public class InitChecker extends DataFlow
{
    static class DataFlowItem extends DataFlow.Item
    {

        public String toString()
        {
            return initStatus.toString();
        }

        public boolean equals(Object o)
        {
            if(o instanceof DataFlowItem)
                return initStatus.equals(((DataFlowItem)o).initStatus);
            else
                return false;
        }

        public int hashCode()
        {
            return initStatus.hashCode();
        }

        Map initStatus;

        DataFlowItem(Map m)
        {
            initStatus = Collections.unmodifiableMap(m);
        }
    }

    protected static class MinMaxInitCount
    {

        InitCount getMin()
        {
            return min;
        }

        InitCount getMax()
        {
            return max;
        }

        public int hashCode()
        {
            return min.hashCode() * 4 + max.hashCode();
        }

        public String toString()
        {
            return "[ min: " + min + "; max: " + max + " ]";
        }

        public boolean equals(Object o)
        {
            if(o instanceof MinMaxInitCount)
                return min.equals(((MinMaxInitCount)o).min) && max.equals(((MinMaxInitCount)o).max);
            else
                return false;
        }

        static MinMaxInitCount join(MinMaxInitCount initCount1, MinMaxInitCount initCount2)
        {
            if(initCount1 == null)
                return initCount2;
            if(initCount2 == null)
            {
                return initCount1;
            } else
            {
                MinMaxInitCount t = new MinMaxInitCount(InitCount.min(initCount1.getMin(), initCount2.getMin()), InitCount.max(initCount1.getMax(), initCount2.getMax()));
                return t;
            }
        }

        protected InitCount min;
        protected InitCount max;

        MinMaxInitCount(InitCount min, InitCount max)
        {
            this.min = min;
            this.max = max;
        }
    }

    protected static class InitCount
    {

        public int hashCode()
        {
            return count;
        }

        public boolean equals(Object o)
        {
            if(o instanceof InitCount)
                return count == ((InitCount)o).count;
            else
                return false;
        }

        public String toString()
        {
            if(count == 0)
                return "0";
            if(count == 1)
                return "1";
            if(count == 2)
                return "many";
            else
                throw new RuntimeException("Unexpected value for count");
        }

        public InitCount increment()
        {
            if(count == 0)
                return ONE;
            else
                return MANY;
        }

        public static InitCount min(InitCount a, InitCount b)
        {
            if(ZERO.equals(a) || ZERO.equals(b))
                return ZERO;
            if(ONE.equals(a) || ONE.equals(b))
                return ONE;
            else
                return MANY;
        }

        public static InitCount max(InitCount a, InitCount b)
        {
            if(MANY.equals(a) || MANY.equals(b))
                return MANY;
            if(ONE.equals(a) || ONE.equals(b))
                return ONE;
            else
                return ZERO;
        }

        static InitCount ZERO = new InitCount(0);
        static InitCount ONE = new InitCount(1);
        static InitCount MANY = new InitCount(2);
        protected int count;


        protected InitCount(int i)
        {
            count = i;
        }
    }

    protected static class ClassBodyInfo
    {

        ClassBodyInfo outer;
        CodeDecl currCodeDecl;
        Map currClassFinalFieldInitCounts;
        List allConstructors;
        Map constructorCalls;
        Map fieldsConstructorInitializes;
        Set outerLocalsUsed;
        Map localsUsedInClassBodies;
        Set localDeclarations;

        protected ClassBodyInfo()
        {
            outer = null;
            currCodeDecl = null;
            currClassFinalFieldInitCounts = new HashMap();
            allConstructors = new ArrayList();
            constructorCalls = new HashMap();
            fieldsConstructorInitializes = new HashMap();
            outerLocalsUsed = new HashSet();
            localsUsedInClassBodies = new HashMap();
            localDeclarations = new HashSet();
        }
    }


    public InitChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf, true, false);
        currCBI = null;
    }

    protected FlowGraph initGraph(CodeDecl code, Term root)
    {
        currCBI.currCodeDecl = code;
        return new FlowGraph(root, forward);
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        if(n instanceof ClassBody)
            setupClassBody((ClassBody)n);
        return super.enterCall(n);
    }

    public Node leaveCall(Node n)
        throws SemanticException
    {
        if(n instanceof ConstructorDecl)
        {
            currCBI.allConstructors.add(n);
            return n;
        }
        if(n instanceof ClassBody)
        {
            ConstructorDecl cd;
            for(Iterator iter = currCBI.allConstructors.iterator(); iter.hasNext(); dataflow(cd))
                cd = (ConstructorDecl)iter.next();

            checkStaticFinalFieldsInit((ClassBody)n);
            checkNonStaticFinalFieldsInit((ClassBody)n);
            if(currCBI.outer != null)
                currCBI.outer.localsUsedInClassBodies.put(n, currCBI.outerLocalsUsed);
            currCBI = currCBI.outer;
        }
        return super.leaveCall(n);
    }

    protected void setupClassBody(ClassBody n)
        throws SemanticException
    {
        ClassBodyInfo newCDI = new ClassBodyInfo();
        newCDI.outer = currCBI;
        currCBI = newCDI;
        Iterator classMembers = n.members().iterator();
        do
        {
            if(!classMembers.hasNext())
                break;
            ClassMember cm = (ClassMember)classMembers.next();
            if(cm instanceof FieldDecl)
            {
                FieldDecl fd = (FieldDecl)cm;
                if(fd.flags().isFinal())
                {
                    MinMaxInitCount initCount;
                    if(fd.init() != null)
                    {
                        initCount = new MinMaxInitCount(InitCount.ONE, InitCount.ONE);
                        if(currCBI.outer != null)
                            dataflow(fd.init());
                    } else
                    {
                        initCount = new MinMaxInitCount(InitCount.ZERO, InitCount.ZERO);
                    }
                    newCDI.currClassFinalFieldInitCounts.put(fd.fieldInstance(), initCount);
                }
            }
        } while(true);
    }

    protected void checkStaticFinalFieldsInit(ClassBody cb)
        throws SemanticException
    {
        for(Iterator iter = currCBI.currClassFinalFieldInitCounts.entrySet().iterator(); iter.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iter.next();
            if(e.getKey() instanceof FieldInstance)
            {
                FieldInstance fi = (FieldInstance)e.getKey();
                if(fi.flags().isStatic() && fi.flags().isFinal())
                {
                    MinMaxInitCount initCount = (MinMaxInitCount)e.getValue();
                    if(InitCount.ZERO.equals(initCount.getMin()))
                        throw new SemanticException("field \"" + fi.name() + "\" might not have been initialized", cb.position());
                }
            }
        }

    }

    protected void checkNonStaticFinalFieldsInit(ClassBody cb)
        throws SemanticException
    {
        Iterator iter = currCBI.currClassFinalFieldInitCounts.keySet().iterator();
        FieldInstance fi;
        ConstructorInstance ciStart;
label0:
        do
            if(iter.hasNext())
            {
                fi = (FieldInstance)iter.next();
                if(!fi.flags().isFinal() || fi.flags().isStatic())
                    continue;
                boolean fieldInitializedBeforeConstructors = false;
                MinMaxInitCount ic = (MinMaxInitCount)currCBI.currClassFinalFieldInitCounts.get(fi);
                if(ic != null && !InitCount.ZERO.equals(ic.getMin()))
                    fieldInitializedBeforeConstructors = true;
                Iterator iter2 = currCBI.allConstructors.iterator();
                boolean isInitialized;
                do
                {
                    if(!iter2.hasNext())
                        continue label0;
                    ConstructorDecl cd = (ConstructorDecl)iter2.next();
                    ciStart = cd.constructorInstance();
                    ConstructorInstance ci = ciStart;
                    isInitialized = fieldInitializedBeforeConstructors;
                    for(; ci != null; ci = (ConstructorInstance)currCBI.constructorCalls.get(ci))
                    {
                        Set s = (Set)currCBI.fieldsConstructorInitializes.get(ci);
                        if(s == null || !s.contains(fi))
                            continue;
                        if(isInitialized)
                            throw new SemanticException("field \"" + fi.name() + "\" might have already been initialized", cd.position());
                        isInitialized = true;
                    }

                } while(isInitialized);
                break;
            } else
            {
                return;
            }
        while(true);
        throw new SemanticException("field \"" + fi.name() + "\" might not have been initialized", ciStart.position());
    }

    protected void dataflow(Expr root)
        throws SemanticException
    {
        FlowGraph g = new FlowGraph(root, forward);
        CFGBuilder v = createCFGBuilder(ts, g);
        v.visitGraph();
        dataflow(g);
        post(g, root);
    }

    public DataFlow.Item createInitialItem(FlowGraph graph, Term node)
    {
        if(node == graph.startNode())
            return createInitDFI();
        else
            return BOTTOM;
    }

    private DataFlowItem createInitDFI()
    {
        return new DataFlowItem(new HashMap(currCBI.currClassFinalFieldInitCounts));
    }

    protected DataFlow.Item confluence(List items, List itemKeys, Term node, FlowGraph graph)
    {
        if((node instanceof Initializer) || (node instanceof ConstructorDecl))
        {
            List filtered = filterItemsNonException(items, itemKeys);
            if(filtered.isEmpty())
                return createInitDFI();
            if(filtered.size() == 1)
                return (DataFlow.Item)filtered.get(0);
            else
                return confluence(filtered, node, graph);
        } else
        {
            return confluence(items, node, graph);
        }
    }

    public DataFlow.Item confluence(List inItems, Term node, FlowGraph graph)
    {
        Iterator iter = inItems.iterator();
        Map m = null;
        do
        {
            if(!iter.hasNext())
                break;
            DataFlow.Item itm = (DataFlow.Item)iter.next();
            if(itm != BOTTOM)
                if(m == null)
                {
                    m = new HashMap(((DataFlowItem)itm).initStatus);
                } else
                {
                    Map n = ((DataFlowItem)itm).initStatus;
                    Iterator iter2 = n.entrySet().iterator();
                    while(iter2.hasNext()) 
                    {
                        java.util.Map.Entry entry = (java.util.Map.Entry)iter2.next();
                        VarInstance v = (VarInstance)entry.getKey();
                        MinMaxInitCount initCount1 = (MinMaxInitCount)m.get(v);
                        MinMaxInitCount initCount2 = (MinMaxInitCount)entry.getValue();
                        m.put(v, MinMaxInitCount.join(initCount1, initCount2));
                    }
                }
        } while(true);
        if(m == null)
            return BOTTOM;
        else
            return new DataFlowItem(m);
    }

    protected Map flow(List inItems, List inItemKeys, FlowGraph graph, Term n, Set edgeKeys)
    {
        return flowToBooleanFlow(inItems, inItemKeys, graph, n, edgeKeys);
    }

    public Map flow(DataFlow.Item trueItem, DataFlow.Item falseItem, DataFlow.Item otherItem, FlowGraph graph, Term n, Set succEdgeKeys)
    {
        DataFlow.Item inItem = safeConfluence(trueItem, FlowGraph.EDGE_KEY_TRUE, falseItem, FlowGraph.EDGE_KEY_FALSE, otherItem, FlowGraph.EDGE_KEY_OTHER, n, graph);
        if(inItem == BOTTOM)
            return itemToMap(BOTTOM, succEdgeKeys);
        DataFlowItem inDFItem = (DataFlowItem)inItem;
        Map ret = null;
        if(n instanceof Formal)
            ret = flowFormal(inDFItem, graph, (Formal)n, succEdgeKeys);
        else
        if(n instanceof LocalDecl)
            ret = flowLocalDecl(inDFItem, graph, (LocalDecl)n, succEdgeKeys);
        else
        if(n instanceof LocalAssign)
            ret = flowLocalAssign(inDFItem, graph, (LocalAssign)n, succEdgeKeys);
        else
        if(n instanceof FieldAssign)
            ret = flowFieldAssign(inDFItem, graph, (FieldAssign)n, succEdgeKeys);
        else
        if(n instanceof ConstructorCall)
            ret = flowConstructorCall(inDFItem, graph, (ConstructorCall)n, succEdgeKeys);
        else
        if((n instanceof Expr) && ((Expr)n).type().isBoolean() && ((n instanceof Binary) || (n instanceof Unary)))
        {
            if(trueItem == null)
                trueItem = inDFItem;
            if(falseItem == null)
                falseItem = inDFItem;
            ret = flowBooleanConditions(trueItem, falseItem, inDFItem, graph, (Expr)n, succEdgeKeys);
        }
        if(ret != null)
            return ret;
        else
            return itemToMap(inItem, succEdgeKeys);
    }

    protected Map flowFormal(DataFlowItem inItem, FlowGraph graph, Formal f, Set succEdgeKeys)
    {
        Map m = new HashMap(inItem.initStatus);
        m.put(f.localInstance(), new MinMaxInitCount(InitCount.ONE, InitCount.ONE));
        currCBI.localDeclarations.add(f.localInstance());
        return itemToMap(new DataFlowItem(m), succEdgeKeys);
    }

    protected Map flowLocalDecl(DataFlowItem inItem, FlowGraph graph, LocalDecl ld, Set succEdgeKeys)
    {
        Map m = new HashMap(inItem.initStatus);
        MinMaxInitCount initCount = (MinMaxInitCount)m.get(ld.localInstance());
        if(ld.init() != null)
            initCount = new MinMaxInitCount(InitCount.ONE, InitCount.ONE);
        else
            initCount = new MinMaxInitCount(InitCount.ZERO, InitCount.ZERO);
        m.put(ld.localInstance(), initCount);
        currCBI.localDeclarations.add(ld.localInstance());
        return itemToMap(new DataFlowItem(m), succEdgeKeys);
    }

    protected Map flowLocalAssign(DataFlowItem inItem, FlowGraph graph, LocalAssign a, Set succEdgeKeys)
    {
        Local l = (Local)a.left();
        Map m = new HashMap(inItem.initStatus);
        MinMaxInitCount initCount = (MinMaxInitCount)m.get(l.localInstance());
        if(initCount == null)
            initCount = new MinMaxInitCount(InitCount.ZERO, InitCount.ZERO);
        initCount = new MinMaxInitCount(initCount.getMin().increment(), initCount.getMax().increment());
        m.put(l.localInstance(), initCount);
        return itemToMap(new DataFlowItem(m), succEdgeKeys);
    }

    protected Map flowFieldAssign(DataFlowItem inItem, FlowGraph graph, FieldAssign a, Set succEdgeKeys)
    {
        Field f = (Field)a.left();
        FieldInstance fi = f.fieldInstance();
        if(fi.flags().isFinal() && isFieldsTargetAppropriate(f))
        {
            Map m = new HashMap(inItem.initStatus);
            MinMaxInitCount initCount = (MinMaxInitCount)m.get(fi);
            if(initCount != null)
            {
                initCount = new MinMaxInitCount(initCount.getMin().increment(), initCount.getMax().increment());
                m.put(fi, initCount);
                return itemToMap(new DataFlowItem(m), succEdgeKeys);
            }
        }
        return null;
    }

    protected Map flowConstructorCall(DataFlowItem inItem, FlowGraph graph, ConstructorCall cc, Set succEdgeKeys)
    {
        if(ConstructorCall.THIS.equals(cc.kind()))
            currCBI.constructorCalls.put(((ConstructorDecl)currCBI.currCodeDecl).constructorInstance(), cc.constructorInstance());
        return null;
    }

    protected boolean isFieldsTargetAppropriate(Field f)
    {
        if(f.fieldInstance().flags().isStatic())
        {
            ClassType containingClass = (ClassType)currCBI.currCodeDecl.codeInstance().container();
            return containingClass.equals(f.fieldInstance().container());
        } else
        {
            return (f.target() instanceof Special) && Special.THIS.equals(((Special)f.target()).kind());
        }
    }

    public void check(FlowGraph graph, Term n, DataFlow.Item inItem, Map outItems)
        throws SemanticException
    {
        DataFlowItem dfIn = (DataFlowItem)inItem;
        if(dfIn == null)
            dfIn = createInitDFI();
        DataFlowItem dfOut = null;
        if(outItems != null && !outItems.isEmpty())
            dfOut = (DataFlowItem)outItems.values().iterator().next();
        if(n instanceof Local)
            checkLocal(graph, (Local)n, dfIn, dfOut);
        else
        if(n instanceof LocalAssign)
            checkLocalAssign(graph, (LocalAssign)n, dfIn, dfOut);
        else
        if(n instanceof FieldAssign)
            checkFieldAssign(graph, (FieldAssign)n, dfIn, dfOut);
        else
        if(n instanceof ClassBody)
        {
            Set localsUsed = (Set)currCBI.localsUsedInClassBodies.get(n);
            if(localsUsed != null)
                checkLocalsUsedByInnerClass(graph, (ClassBody)n, localsUsed, dfIn, dfOut);
        }
        if(n == graph.finishNode())
        {
            if(currCBI.currCodeDecl instanceof Initializer)
                finishInitializer(graph, (Initializer)currCBI.currCodeDecl, dfIn, dfOut);
            if(currCBI.currCodeDecl instanceof ConstructorDecl)
                finishConstructorDecl(graph, (ConstructorDecl)currCBI.currCodeDecl, dfIn, dfOut);
        }
    }

    protected void finishInitializer(FlowGraph graph, Initializer initializer, DataFlowItem dfIn, DataFlowItem dfOut)
    {
        Iterator iter = dfOut.initStatus.entrySet().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry e = (java.util.Map.Entry)iter.next();
            if(e.getKey() instanceof FieldInstance)
            {
                FieldInstance fi = (FieldInstance)e.getKey();
                if(fi.flags().isFinal())
                    currCBI.currClassFinalFieldInitCounts.put(fi, e.getValue());
            }
        } while(true);
    }

    protected void finishConstructorDecl(FlowGraph graph, ConstructorDecl cd, DataFlowItem dfIn, DataFlowItem dfOut)
    {
        ConstructorInstance ci = cd.constructorInstance();
        Set s = new HashSet();
        Iterator iter = dfOut.initStatus.entrySet().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            java.util.Map.Entry e = (java.util.Map.Entry)iter.next();
            if((e.getKey() instanceof FieldInstance) && ((FieldInstance)e.getKey()).flags().isFinal() && !((FieldInstance)e.getKey()).flags().isStatic())
            {
                FieldInstance fi = (FieldInstance)e.getKey();
                MinMaxInitCount initCount = (MinMaxInitCount)e.getValue();
                MinMaxInitCount origInitCount = (MinMaxInitCount)currCBI.currClassFinalFieldInitCounts.get(fi);
                if(initCount.getMin() == InitCount.ONE && (origInitCount == null || origInitCount.getMin() == InitCount.ZERO))
                    s.add(fi);
            }
        } while(true);
        if(!s.isEmpty())
            currCBI.fieldsConstructorInitializes.put(ci, s);
    }

    protected void checkLocal(FlowGraph graph, Local l, DataFlowItem dfIn, DataFlowItem dfOut)
        throws SemanticException
    {
        if(!currCBI.localDeclarations.contains(l.localInstance()))
        {
            currCBI.outerLocalsUsed.add(l.localInstance());
        } else
        {
            MinMaxInitCount initCount = (MinMaxInitCount)dfIn.initStatus.get(l.localInstance());
            if(initCount != null && InitCount.ZERO.equals(initCount.getMin()) && l.reachable())
                throw new SemanticException("Local variable \"" + l.name() + "\" may not have been initialized", l.position());
        }
    }

    protected void checkLocalAssign(FlowGraph graph, LocalAssign a, DataFlowItem dfIn, DataFlowItem dfOut)
        throws SemanticException
    {
        LocalInstance li = ((Local)a.left()).localInstance();
        if(!currCBI.localDeclarations.contains(li))
            throw new SemanticException("Final local variable \"" + li.name() + "\" cannot be assigned to in an inner class.", a.position());
        MinMaxInitCount initCount = (MinMaxInitCount)dfOut.initStatus.get(li);
        if(li.flags().isFinal() && InitCount.MANY.equals(initCount.getMax()))
            throw new SemanticException("variable \"" + li.name() + "\" might already have been assigned to", a.position());
        else
            return;
    }

    protected void checkFieldAssign(FlowGraph graph, FieldAssign a, DataFlowItem dfIn, DataFlowItem dfOut)
        throws SemanticException
    {
        Field f = (Field)a.left();
        FieldInstance fi = f.fieldInstance();
        if(fi.flags().isFinal())
            if(((currCBI.currCodeDecl instanceof ConstructorDecl) || (currCBI.currCodeDecl instanceof Initializer)) && isFieldsTargetAppropriate(f))
            {
                MinMaxInitCount initCount = (MinMaxInitCount)dfOut.initStatus.get(fi);
                if(InitCount.MANY.equals(initCount.getMax()))
                    throw new SemanticException("field \"" + fi.name() + "\" might already have been assigned to", a.position());
            } else
            {
                throw new SemanticException("Cannot assign a value to final field \"" + fi.name() + "\"", a.position());
            }
    }

    protected void checkLocalsUsedByInnerClass(FlowGraph graph, ClassBody cb, Set localsUsed, DataFlowItem dfIn, DataFlowItem dfOut)
        throws SemanticException
    {
label0:
        {
            LocalInstance li;
            MinMaxInitCount initCount;
label1:
            do
            {
                for(Iterator iter = localsUsed.iterator(); iter.hasNext(); currCBI.outerLocalsUsed.add(li))
                {
                    li = (LocalInstance)iter.next();
                    initCount = (MinMaxInitCount)dfOut.initStatus.get(li);
                    if(currCBI.localDeclarations.contains(li))
                        continue label1;
                }

                break label0;
            } while(initCount != null && !InitCount.ZERO.equals(initCount.getMin()));
            throw new SemanticException("Local variable \"" + li.name() + "\" must be initialized before the class " + "declaration.", cb.position());
        }
    }

    protected ClassBodyInfo currCBI;
    protected static final DataFlow.Item BOTTOM = new DataFlow.Item() {

        public boolean equals(Object i)
        {
            return i == this;
        }

        public int hashCode()
        {
            return 0xffa718d3;
        }

    }
;

}
