// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueGraph.java

package soot.shimple.toolkits.graph;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.shimple.*;
import soot.toolkits.graph.*;
import soot.util.Switch;

public class ValueGraph
{
    protected static class TypeValueWrapper
        implements Value
    {

        public List getUseBoxes()
        {
            return Collections.emptyList();
        }

        public Type getType()
        {
            return type;
        }

        public Object clone()
        {
            return new TypeValueWrapper(type);
        }

        public void toString(UnitPrinter up)
        {
            up.literal((new StringBuilder()).append("[Wrapped] ").append(type).toString());
        }

        public void apply(Switch sw)
        {
            throw new RuntimeException("Not Implemented.");
        }

        public boolean equals(Object o)
        {
            if(!(o instanceof TypeValueWrapper))
                return false;
            else
                return getType().equals(((TypeValueWrapper)o).getType());
        }

        public int hashCode()
        {
            return getType().hashCode();
        }

        public boolean equivTo(Object o)
        {
            return equals(o);
        }

        public int equivHashCode()
        {
            return hashCode();
        }

        protected Type type;

        protected TypeValueWrapper(Type type)
        {
            this.type = type;
        }
    }

    public class Node
    {

        protected void patchStubs()
        {
            if(isStub())
                throw new RuntimeException("Assertion failed.");
            for(int i = 0; i < children.size(); i++)
            {
                Node child = (Node)children.get(i);
                if(!child.isStub())
                    continue;
                Node newChild = (Node)localToNode.get(child.node);
                if(newChild == null || newChild.isStub())
                    throw new RuntimeException("Assertion failed.");
                children.set(i, newChild);
            }

        }

        protected void checkIfStub()
        {
            if(isStub())
                throw new RuntimeException("Assertion failed:  Attempted operation on invalid node (stub)");
            else
                return;
        }

        protected void setNode(Value node)
        {
            this.node = node;
        }

        protected void setOrdered(boolean ordered)
        {
            this.ordered = ordered;
        }

        protected void setChildren(List children)
        {
            this.children = children;
        }

        protected void updateLabel()
        {
            if(!children.isEmpty())
            {
                nodeLabel = node.getClass().getName();
                if(node instanceof PhiExpr)
                    nodeLabel = (new StringBuilder()).append(nodeLabel).append(((PhiExpr)node).getBlockId()).toString();
            } else
            {
                nodeLabel = node.toString();
                if((node instanceof NewExpr) || (node instanceof NewArrayExpr) || (node instanceof NewMultiArrayExpr) || (node instanceof Ref) || (node instanceof InvokeExpr))
                    nodeLabel = (new StringBuilder()).append(nodeLabel).append(" ").append(getNodeNumber()).toString();
            }
        }

        public boolean isStub()
        {
            return stub;
        }

        public String getLabel()
        {
            checkIfStub();
            return nodeLabel;
        }

        public boolean isOrdered()
        {
            checkIfStub();
            return ordered;
        }

        public List getChildren()
        {
            checkIfStub();
            return children;
        }

        public int getNodeNumber()
        {
            checkIfStub();
            return nodeNumber;
        }

        public String toString()
        {
            checkIfStub();
            StringBuffer tmp = new StringBuffer();
            Local local = getLocal(this);
            if(local != null)
                tmp.append(local.toString());
            tmp.append((new StringBuilder()).append("\tNode ").append(getNodeNumber()).append(": ").append(getLabel()).toString());
            List children = getChildren();
            if(!children.isEmpty())
            {
                tmp.append((new StringBuilder()).append(" [").append(isOrdered() ? "ordered" : "unordered").append(": ").toString());
                for(int i = 0; i < children.size(); i++)
                {
                    if(i != 0)
                        tmp.append(", ");
                    tmp.append(((Node)children.get(i)).getNodeNumber());
                }

                tmp.append("]");
            }
            return tmp.toString();
        }

        protected int nodeNumber;
        protected Value node;
        protected String nodeLabel;
        protected boolean ordered;
        protected List children;
        protected boolean stub;
        final ValueGraph this$0;

        protected Node(Value local, boolean ignored)
        {
            this.this$0 = ValueGraph.this;
            super();
            stub = false;
            stub = true;
            setNode(local);
        }

        protected Node(Value node)
        {
            this(node, true, Collections.emptyList());
        }

        protected Node(Value node, boolean ordered, List children)
        {
            this.this$0 = ValueGraph.this;
            super();
            stub = false;
            setNode(node);
            setOrdered(ordered);
            setChildren(children);
            nodeNumber = currentNodeNumber++;
            updateLabel();
            nodeList.add(nodeNumber, this);
        }
    }


    public ValueGraph(BlockGraph cfg)
    {
        if(!(cfg.getBody() instanceof ShimpleBody))
            throw new RuntimeException("ValueGraph requires SSA form");
        localToNode = new HashMap();
        nodeToLocal = new HashMap();
        nodeList = new ArrayList();
        currentNodeNumber = 0;
        Orderer pto = new PseudoTopologicalOrderer();
        List blocks = pto.newList(cfg, false);
        for(Iterator blocksIt = blocks.iterator(); blocksIt.hasNext();)
        {
            Block block = (Block)blocksIt.next();
            Iterator blockIt = block.iterator();
            while(blockIt.hasNext()) 
                handleStmt((Stmt)blockIt.next());
        }

        Node node;
        for(Iterator iterator = nodeList.iterator(); iterator.hasNext(); node.patchStubs())
            node = (Node)iterator.next();

    }

    protected void handleStmt(Stmt stmt)
    {
        if(!(stmt instanceof DefinitionStmt))
            return;
        DefinitionStmt dStmt = (DefinitionStmt)stmt;
        Value leftOp = dStmt.getLeftOp();
        if(!(leftOp instanceof Local))
            return;
        Value rightOp = dStmt.getRightOp();
        Node node = fetchGraph(rightOp);
        localToNode.put(leftOp, node);
        if(!(rightOp instanceof Local) && !node.isStub())
            nodeToLocal.put(node, leftOp);
    }

    protected Node fetchNode(Value value)
    {
        Node ret = null;
        if(value instanceof Local)
        {
            ret = getNode(value);
            if(ret == null)
                ret = new Node(value, true);
        } else
        {
            ret = new Node(value);
        }
        return ret;
    }

    protected Node fetchGraph(Value value)
    {
        AbstractShimpleValueSwitch vs;
        value.apply(vs = new AbstractShimpleValueSwitch() {

            public void defaultCase(Object object)
            {
                throw new RuntimeException((new StringBuilder()).append("Internal error: ").append(object).append(" unhandled case.").toString());
            }

            public void caseLocal(Local l)
            {
                setResult(fetchNode(l));
            }

            public void handleConstant(Constant constant)
            {
                setResult(fetchNode(constant));
            }

            public void handleRef(Ref ref)
            {
                setResult(fetchNode(ref));
            }

            public void handleBinop(BinopExpr binop, boolean ordered)
            {
                Node nop1 = fetchNode(binop.getOp1());
                Node nop2 = fetchNode(binop.getOp2());
                List children = new ArrayList();
                children.add(nop1);
                children.add(nop2);
                setResult(new Node(binop, ordered, children));
            }

            public void handleUnknown(Expr expr)
            {
                setResult(fetchNode(expr));
            }

            public void handleUnop(UnopExpr unop)
            {
                Node nop = fetchNode(unop.getOp());
                List child = Collections.singletonList(nop);
                setResult(new Node(unop, true, child));
            }

            public void caseFloatConstant(FloatConstant v)
            {
                handleConstant(v);
            }

            public void caseIntConstant(IntConstant v)
            {
                handleConstant(v);
            }

            public void caseLongConstant(LongConstant v)
            {
                handleConstant(v);
            }

            public void caseNullConstant(NullConstant v)
            {
                handleConstant(v);
            }

            public void caseStringConstant(StringConstant v)
            {
                handleConstant(v);
            }

            public void caseArrayRef(ArrayRef v)
            {
                handleRef(v);
            }

            public void caseStaticFieldRef(StaticFieldRef v)
            {
                handleRef(v);
            }

            public void caseInstanceFieldRef(InstanceFieldRef v)
            {
                handleRef(v);
            }

            public void caseParameterRef(ParameterRef v)
            {
                handleRef(v);
            }

            public void caseCaughtExceptionRef(CaughtExceptionRef v)
            {
                handleRef(v);
            }

            public void caseThisRef(ThisRef v)
            {
                handleRef(v);
            }

            public void caseAddExpr(AddExpr v)
            {
                handleBinop(v, false);
            }

            public void caseAndExpr(AndExpr v)
            {
                handleBinop(v, false);
            }

            public void caseCmpExpr(CmpExpr v)
            {
                handleBinop(v, true);
            }

            public void caseCmpgExpr(CmpgExpr v)
            {
                handleBinop(v, true);
            }

            public void caseCmplExpr(CmplExpr v)
            {
                handleBinop(v, true);
            }

            public void caseDivExpr(DivExpr v)
            {
                handleBinop(v, true);
            }

            public void caseEqExpr(EqExpr v)
            {
                handleBinop(v, false);
            }

            public void caseNeExpr(NeExpr v)
            {
                handleBinop(v, false);
            }

            public void caseGeExpr(GeExpr v)
            {
                handleBinop(v, true);
            }

            public void caseGtExpr(GtExpr v)
            {
                handleBinop(v, true);
            }

            public void caseLeExpr(LeExpr v)
            {
                handleBinop(v, true);
            }

            public void caseLtExpr(LtExpr v)
            {
                handleBinop(v, true);
            }

            public void caseMulExpr(MulExpr v)
            {
                handleBinop(v, false);
            }

            public void caseOrExpr(OrExpr v)
            {
                handleBinop(v, false);
            }

            public void caseRemExpr(RemExpr v)
            {
                handleBinop(v, true);
            }

            public void caseShlExpr(ShlExpr v)
            {
                handleBinop(v, true);
            }

            public void caseShrExpr(ShrExpr v)
            {
                handleBinop(v, true);
            }

            public void caseUshrExpr(UshrExpr v)
            {
                handleBinop(v, true);
            }

            public void caseSubExpr(SubExpr v)
            {
                handleBinop(v, true);
            }

            public void caseXorExpr(XorExpr v)
            {
                handleBinop(v, false);
            }

            public void caseInterfaceInvokeExpr(InterfaceInvokeExpr v)
            {
                handleUnknown(v);
            }

            public void caseSpecialInvokeExpr(SpecialInvokeExpr v)
            {
                handleUnknown(v);
            }

            public void caseStaticInvokeExpr(StaticInvokeExpr v)
            {
                handleUnknown(v);
            }

            public void caseVirtualInvokeExpr(VirtualInvokeExpr v)
            {
                handleUnknown(v);
            }

            public void caseCastExpr(CastExpr v)
            {
                setResult(fetchNode(v.getOp()));
            }

            public void caseInstanceOfExpr(InstanceOfExpr v)
            {
                Node nop1 = fetchNode(v.getOp());
                Value op2 = new TypeValueWrapper(v.getCheckType());
                Node nop2 = fetchNode(op2);
                List children = new ArrayList();
                children.add(nop1);
                children.add(nop2);
                setResult(new Node(v, true, children));
            }

            public void caseNewArrayExpr(NewArrayExpr v)
            {
                handleUnknown(v);
            }

            public void caseNewMultiArrayExpr(NewMultiArrayExpr v)
            {
                handleUnknown(v);
            }

            public void caseNewExpr(NewExpr v)
            {
                handleUnknown(v);
            }

            public void caseLengthExpr(LengthExpr v)
            {
                handleUnop(v);
            }

            public void caseNegExpr(NegExpr v)
            {
                handleUnop(v);
            }

            public void casePhiExpr(PhiExpr v)
            {
                List children = new ArrayList();
                Value arg;
                for(Iterator argsIt = v.getValues().iterator(); argsIt.hasNext(); children.add(fetchNode(arg)))
                    arg = (Value)argsIt.next();

                setResult(new Node(v, true, children));
            }

            final ValueGraph this$0;

            
            {
                this.this$0 = ValueGraph.this;
                super();
            }
        }
);
        return (Node)vs.getResult();
    }

    public Node getNode(Value local)
    {
        return (Node)localToNode.get(local);
    }

    public Collection getTopNodes()
    {
        return localToNode.values();
    }

    public Local getLocal(Node node)
    {
        return (Local)nodeToLocal.get(node);
    }

    public String toString()
    {
        StringBuffer tmp = new StringBuffer();
        for(int i = 0; i < nodeList.size(); i++)
        {
            tmp.append(nodeList.get(i));
            tmp.append("\n");
        }

        return tmp.toString();
    }

    public static void main(String args[])
    {
        Scene.v().loadClassAndSupport(args[0]);
        SootClass sc = Scene.v().getSootClass(args[0]);
        SootMethod sm = sc.getMethod(args[1]);
        soot.Body b = sm.retrieveActiveBody();
        ShimpleBody sb = Shimple.v().newBody(b);
        CompleteBlockGraph cfg = new CompleteBlockGraph(sb);
        ValueGraph vg = new ValueGraph(cfg);
        System.out.println(vg);
    }

    protected Map localToNode;
    protected Map nodeToLocal;
    protected List nodeList;
    protected int currentNodeNumber;
}
