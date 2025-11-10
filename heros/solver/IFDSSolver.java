// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSSolver.java

package heros.solver;

import heros.*;
import heros.edgefunc.*;
import java.util.Map;
import java.util.Set;

// Referenced classes of package heros.solver:
//            IDESolver

public class IFDSSolver extends IDESolver
{
    protected static final class BinaryDomain extends Enum
    {

        public static BinaryDomain[] values()
        {
            return (BinaryDomain[])$VALUES.clone();
        }

        public static BinaryDomain valueOf(String name)
        {
            return (BinaryDomain)Enum.valueOf(heros/solver/IFDSSolver$BinaryDomain, name);
        }

        public static final BinaryDomain TOP;
        public static final BinaryDomain BOTTOM;
        private static final BinaryDomain $VALUES[];

        static 
        {
            TOP = new BinaryDomain("TOP", 0);
            BOTTOM = new BinaryDomain("BOTTOM", 1);
            $VALUES = (new BinaryDomain[] {
                TOP, BOTTOM
            });
        }

        private BinaryDomain(String s, int i)
        {
            super(s, i);
        }
    }


    public IFDSSolver(IFDSTabulationProblem ifdsProblem)
    {
        super(createIDETabulationProblem(ifdsProblem));
    }

    static IDETabulationProblem createIDETabulationProblem(IFDSTabulationProblem ifdsProblem)
    {
        return new IDETabulationProblem(ifdsProblem) {
        class IFDSEdgeFunctions
            implements EdgeFunctions
        {

            public EdgeFunction getNormalEdgeFunction(Object src, Object srcNode, Object tgt, Object tgtNode)
            {
                if(srcNode == ifdsProblem.zeroValue())
                    return IFDSSolver.ALL_BOTTOM;
                else
                    return EdgeIdentity.v();
            }

            public EdgeFunction getCallEdgeFunction(Object callStmt, Object srcNode, Object destinationMethod, Object destNode)
            {
                if(srcNode == ifdsProblem.zeroValue())
                    return IFDSSolver.ALL_BOTTOM;
                else
                    return EdgeIdentity.v();
            }

            public EdgeFunction getReturnEdgeFunction(Object callSite, Object calleeMethod, Object exitStmt, Object exitNode, Object returnSite, Object retNode)
            {
                if(exitNode == ifdsProblem.zeroValue())
                    return IFDSSolver.ALL_BOTTOM;
                else
                    return EdgeIdentity.v();
            }

            public EdgeFunction getCallToReturnEdgeFunction(Object callStmt, Object callNode, Object returnSite, Object returnSideNode)
            {
                if(callNode == ifdsProblem.zeroValue())
                    return IFDSSolver.ALL_BOTTOM;
                else
                    return EdgeIdentity.v();
            }

            final _cls1 this$0;

            IFDSEdgeFunctions()
            {
                this.this$0 = _cls1.this;
                super();
            }
        }


            public FlowFunctions flowFunctions()
            {
                return ifdsProblem.flowFunctions();
            }

            public InterproceduralCFG interproceduralCFG()
            {
                return ifdsProblem.interproceduralCFG();
            }

            public Map initialSeeds()
            {
                return ifdsProblem.initialSeeds();
            }

            public Object zeroValue()
            {
                return ifdsProblem.zeroValue();
            }

            public EdgeFunctions edgeFunctions()
            {
                return new IFDSEdgeFunctions();
            }

            public MeetLattice meetLattice()
            {
                return new MeetLattice() {

                    public BinaryDomain topElement()
                    {
                        return BinaryDomain.TOP;
                    }

                    public BinaryDomain bottomElement()
                    {
                        return BinaryDomain.BOTTOM;
                    }

                    public BinaryDomain meet(BinaryDomain left, BinaryDomain right)
                    {
                        if(left == BinaryDomain.TOP && right == BinaryDomain.TOP)
                            return BinaryDomain.TOP;
                        else
                            return BinaryDomain.BOTTOM;
                    }

                    public volatile Object meet(Object obj, Object obj1)
                    {
                        return meet((BinaryDomain)obj, (BinaryDomain)obj1);
                    }

                    public volatile Object bottomElement()
                    {
                        return bottomElement();
                    }

                    public volatile Object topElement()
                    {
                        return topElement();
                    }

                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
                }
;
            }

            public EdgeFunction allTopFunction()
            {
                return new AllTop(BinaryDomain.TOP);
            }

            public boolean followReturnsPastSeeds()
            {
                return ifdsProblem.followReturnsPastSeeds();
            }

            public boolean autoAddZero()
            {
                return ifdsProblem.autoAddZero();
            }

            public int numThreads()
            {
                return ifdsProblem.numThreads();
            }

            public boolean computeValues()
            {
                return ifdsProblem.computeValues();
            }

            public boolean recordEdges()
            {
                return ifdsProblem.recordEdges();
            }

            final IFDSTabulationProblem val$ifdsProblem;

            
            {
                ifdsProblem = ifdstabulationproblem;
                super();
            }
        }
;
    }

    public Set ifdsResultsAt(Object statement)
    {
        return resultsAt(statement).keySet();
    }

    private static final EdgeFunction ALL_BOTTOM;

    static 
    {
        ALL_BOTTOM = new AllBottom(BinaryDomain.BOTTOM);
    }

}
