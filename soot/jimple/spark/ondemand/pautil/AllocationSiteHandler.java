// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocationSiteHandler.java

package soot.jimple.spark.ondemand.pautil;

import java.util.HashSet;
import java.util.Set;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.ondemand.genericutil.ImmutableStack;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.VirtualCalls;

public interface AllocationSiteHandler
{
    public static class VirtualCallHandler
        implements AllocationSiteHandler
    {

        public boolean handleAllocationSite(AllocNode allocNode, ImmutableStack callStack)
        {
            Type type = allocNode.getType();
            if(!pag.getTypeManager().castNeverFails(type, receiverType))
                return false;
            if(type instanceof AnySubType)
            {
                AnySubType any = (AnySubType)type;
                RefType refType = any.getBase();
                return pag.getTypeManager().getFastHierarchy().canStoreType(receiverType, refType) || pag.getTypeManager().getFastHierarchy().canStoreType(refType, receiverType);
            }
            if(type instanceof ArrayType)
                type = Scene.v().getSootClass(Scene.v().getObjectType().toString()).getType();
            RefType refType = (RefType)type;
            SootMethod targetMethod = null;
            targetMethod = VirtualCalls.v().resolveNonSpecial(refType, callee.makeRef());
            if(!possibleMethods.contains(targetMethod))
            {
                possibleMethods.add(targetMethod);
                if(possibleMethods.size() > 1)
                    return true;
            }
            return false;
        }

        public void resetState()
        {
            possibleMethods.clear();
        }

        public boolean shouldHandle(VarNode dst)
        {
            return false;
        }

        public PAG pag;
        public Type receiverType;
        public SootMethod callee;
        public Set possibleMethods;

        public VirtualCallHandler(PAG pag, Type receiverType, SootMethod callee)
        {
            possibleMethods = new HashSet();
            this.pag = pag;
            this.receiverType = receiverType;
            this.callee = callee;
        }
    }

    public static class CastCheckHandler
        implements AllocationSiteHandler
    {

        public boolean handleAllocationSite(AllocNode allocNode, ImmutableStack callStack)
        {
            castFailed = !manager.castNeverFails(allocNode.getType(), type);
            return castFailed;
        }

        public void setManager(TypeManager manager)
        {
            this.manager = manager;
        }

        public void setType(Type type)
        {
            this.type = type;
        }

        public void resetState()
        {
            throw new RuntimeException();
        }

        public boolean shouldHandle(VarNode dst)
        {
            P2SetVisitor v = new P2SetVisitor() {

                public void visit(Node n)
                {
                    if(!returnValue)
                        returnValue = !manager.castNeverFails(n.getType(), type);
                }

                final CastCheckHandler this$0;

                
                {
                    this.this$0 = CastCheckHandler.this;
                    super();
                }
            }
;
            dst.getP2Set().forall(v);
            return v.getReturnValue();
        }

        private Type type;
        private TypeManager manager;
        private boolean castFailed;



        public CastCheckHandler()
        {
            castFailed = false;
        }
    }

    public static class PointsToSetHandler
        implements AllocationSiteHandler
    {

        public boolean handleAllocationSite(AllocNode allocNode, ImmutableStack callStack)
        {
            p2set.add(allocNode);
            return false;
        }

        public PointsToSetInternal getP2set()
        {
            return p2set;
        }

        public void setP2set(PointsToSetInternal p2set)
        {
            this.p2set = p2set;
        }

        public void resetState()
        {
            throw new RuntimeException();
        }

        public boolean shouldHandle(VarNode dst)
        {
            return false;
        }

        private PointsToSetInternal p2set;

        public PointsToSetHandler()
        {
        }
    }


    public abstract boolean handleAllocationSite(AllocNode allocnode, ImmutableStack immutablestack);

    public abstract void resetState();

    public abstract boolean shouldHandle(VarNode varnode);
}
