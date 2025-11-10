// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FullSensitiveNodeGenerator.java

package soot.jimple.spark.geom.geomE;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Set;
import soot.jimple.spark.geom.dataRep.CgEdge;
import soot.jimple.spark.geom.dataRep.PlainConstraint;
import soot.jimple.spark.geom.geomPA.*;
import soot.jimple.spark.geom.utils.ZArrayNumberer;
import soot.jimple.spark.pag.*;
import soot.jimple.toolkits.callgraph.Edge;

// Referenced classes of package soot.jimple.spark.geom.geomE:
//            FullSensitiveNode, GeometricManager

public class FullSensitiveNodeGenerator extends IEncodingBroker
{

    public FullSensitiveNodeGenerator()
    {
    }

    public void initFlowGraph(GeomPointsTo ptAnalyzer)
    {
        int n_legal_cons = 0;
        Iterator iterator = ptAnalyzer.constraints.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PlainConstraint cons = (PlainConstraint)iterator.next();
            if(cons.isActive)
            {
                IVarAbstraction my_lhs = cons.getLHS().getRepresentative();
                IVarAbstraction my_rhs = cons.getRHS().getRepresentative();
                int nf1 = ptAnalyzer.getMethodIDFromPtr(my_lhs);
                int nf2 = ptAnalyzer.getMethodIDFromPtr(my_rhs);
                int code = (nf1 != 0 ? 0 : 1) << 1 | (nf2 != 0 ? 0 : 1);
label0:
                switch(cons.type)
                {
                case 0: // '\0'
                    if(code == 0)
                        my_rhs.add_points_to_3((AllocNode)my_lhs.getWrappedNode(), 1L, 1L, ptAnalyzer.context_size[nf1]);
                    else
                        my_rhs.add_points_to_4((AllocNode)my_lhs.getWrappedNode(), 1L, 1L, ptAnalyzer.context_size[nf2], ptAnalyzer.context_size[nf1]);
                    ptAnalyzer.getWorklist().push(my_rhs);
                    break;

                case 1: // '\001'
                    if(cons.interCallEdges != null)
                    {
                        Iterator it = cons.interCallEdges.iterator();
                        do
                        {
                            int k;
                            CgEdge q;
                            do
                            {
                                do
                                {
                                    if(!it.hasNext())
                                        break label0;
                                    Edge sEdge = (Edge)it.next();
                                    q = ptAnalyzer.getInternalEdgeFromSootEdge(sEdge);
                                } while(q.is_obsoleted);
                                if(nf2 == q.t)
                                {
                                    if(nf1 == 0)
                                        my_lhs.add_simple_constraint_4(my_rhs, 1L, q.map_offset, 1L, ptAnalyzer.max_context_size_block[q.s]);
                                    else
                                    if(q.s == q.t)
                                    {
                                        my_lhs.add_simple_constraint_3(my_rhs, 1L, 1L, ptAnalyzer.context_size[nf1]);
                                    } else
                                    {
                                        k = 0;
                                        while(k < ptAnalyzer.block_num[nf1]) 
                                        {
                                            my_lhs.add_simple_constraint_3(my_rhs, (long)k * ptAnalyzer.max_context_size_block[nf1] + 1L, q.map_offset, ptAnalyzer.max_context_size_block[nf1]);
                                            k++;
                                        }
                                    }
                                    continue;
                                }
                                if(q.s != q.t)
                                    break;
                                my_lhs.add_simple_constraint_3(my_rhs, 1L, 1L, ptAnalyzer.context_size[nf2]);
                            } while(true);
                            k = 0;
                            while(k < ptAnalyzer.block_num[nf2]) 
                            {
                                my_lhs.add_simple_constraint_3(my_rhs, q.map_offset, (long)k * ptAnalyzer.max_context_size_block[nf2] + 1L, ptAnalyzer.max_context_size_block[nf2]);
                                k++;
                            }
                        } while(true);
                    }
                    if(code == 0)
                        my_lhs.add_simple_constraint_3(my_rhs, 1L, 1L, ptAnalyzer.context_size[nf1]);
                    else
                        my_lhs.add_simple_constraint_4(my_rhs, 1L, 1L, ptAnalyzer.context_size[nf1], ptAnalyzer.context_size[nf2]);
                    break;

                case 2: // '\002'
                    cons.code = full_convertor[code];
                    cons.otherSide = my_rhs;
                    my_lhs.put_complex_constraint(cons);
                    break;

                case 3: // '\003'
                    cons.code = full_convertor[code];
                    cons.otherSide = my_lhs;
                    my_rhs.put_complex_constraint(cons);
                    break;

                default:
                    throw new RuntimeException("Invalid type");
                }
                n_legal_cons++;
            }
        } while(true);
        ptAnalyzer.ps.printf("Only %d (%.1f%%) constraints are needed for this run.\n", new Object[] {
            Integer.valueOf(n_legal_cons), Double.valueOf(((double)n_legal_cons / (double)ptAnalyzer.n_init_constraints) * 100D)
        });
    }

    public String getSignature()
    {
        return "Geom";
    }

    public IVarAbstraction generateNode(Node vNode)
    {
        IVarAbstraction ret;
        if((vNode instanceof AllocNode) || (vNode instanceof FieldRefNode))
            ret = new DummyNode(vNode);
        else
            ret = new FullSensitiveNode(vNode);
        return ret;
    }

    private static final int full_convertor[] = {
        0, 1, 1, 1
    };

}
