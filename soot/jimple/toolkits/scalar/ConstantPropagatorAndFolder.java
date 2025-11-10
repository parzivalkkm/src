// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantPropagatorAndFolder.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            Evaluator

public class ConstantPropagatorAndFolder extends BodyTransformer
{

    public ConstantPropagatorAndFolder(soot.Singletons.Global g)
    {
    }

    public static ConstantPropagatorAndFolder v()
    {
        return G.v().soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int numFolded = 0;
        int numPropagated = 0;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Propagating and folding constants...").toString());
        UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
        LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(g);
        for(Iterator iterator = (new PseudoTopologicalOrderer()).newList(g, false).iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Iterator iterator1 = u.getUseBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ValueBox useBox = (ValueBox)iterator1.next();
                Value value = useBox.getValue();
                if(value instanceof Local)
                {
                    Local local = (Local)value;
                    List defsOfUse = localDefs.getDefsOfAt(local, u);
                    if(defsOfUse.size() == 1)
                    {
                        DefinitionStmt defStmt = (DefinitionStmt)defsOfUse.get(0);
                        Value rhs = defStmt.getRightOp();
                        if((rhs instanceof NumericConstant) || (rhs instanceof StringConstant) || (rhs instanceof NullConstant))
                        {
                            if(useBox.canContainValue(rhs))
                            {
                                useBox.setValue(rhs);
                                numPropagated++;
                            }
                        } else
                        if(rhs instanceof CastExpr)
                        {
                            CastExpr ce = (CastExpr)rhs;
                            if((ce.getCastType() instanceof RefType) && (ce.getOp() instanceof NullConstant))
                            {
                                defStmt.getRightOpBox().setValue(NullConstant.v());
                                numPropagated++;
                            }
                        }
                    }
                }
            } while(true);
            iterator1 = u.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox useBox = (ValueBox)iterator1.next();
                Value value = useBox.getValue();
                if(!(value instanceof Constant) && Evaluator.isValueConstantValued(value))
                {
                    Value constValue = Evaluator.getConstantValueOf(value);
                    if(useBox.canContainValue(constValue))
                    {
                        useBox.setValue(constValue);
                        numFolded++;
                    }
                }
            }
        }

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Propagated: ").append(numPropagated).append(", Folded:  ").append(numFolded).toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/ConstantPropagatorAndFolder);

}
