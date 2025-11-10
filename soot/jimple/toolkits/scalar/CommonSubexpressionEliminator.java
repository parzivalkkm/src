// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommonSubexpressionEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.pointer.PASideEffectTester;
import soot.options.Options;
import soot.tagkit.StringTag;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            FastAvailableExpressions, AvailableExpressions

public class CommonSubexpressionEliminator extends BodyTransformer
{

    public CommonSubexpressionEliminator(soot.Singletons.Global g)
    {
    }

    public static CommonSubexpressionEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_CommonSubexpressionEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Chain locals = b.getLocals();
        Set localNames = new HashSet(locals.size());
        Local loc;
        for(Iterator iterator = locals.iterator(); iterator.hasNext(); localNames.add(loc.getName()))
            loc = (Local)iterator.next();

        SideEffectTester sideEffect;
        if(Scene.v().hasCallGraph() && !PhaseOptions.getBoolean(options, "naive-side-effect"))
            sideEffect = new PASideEffectTester();
        else
            sideEffect = new NaiveSideEffectTester();
        sideEffect.newMethod(b.getMethod());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Eliminating common subexpressions ").append((sideEffect instanceof NaiveSideEffectTester) ? "(naively)" : "").append("...").toString());
        AvailableExpressions ae = new FastAvailableExpressions(b, sideEffect);
        int counter = 0;
        Chain units = b.getUnits();
        for(Iterator unitsIt = units.snapshotIterator(); unitsIt.hasNext();)
        {
            Unit u = (Unit)unitsIt.next();
            if(u instanceof AssignStmt)
            {
                Value v = ((AssignStmt)u).getRightOp();
                EquivalentValue ev = new EquivalentValue(v);
                if(ae.getAvailableEquivsBefore(u).contains(ev))
                {
                    Iterator iterator1 = ae.getAvailablePairsBefore(u).iterator();
                    while(iterator1.hasNext()) 
                    {
                        UnitValueBoxPair up = (UnitValueBoxPair)iterator1.next();
                        if(up.getValueBox().getValue().equivTo(v))
                        {
                            String newName;
                            do
                            {
                                newName = (new StringBuilder()).append("$cseTmp").append(counter).toString();
                                counter++;
                            } while(localNames.contains(newName));
                            Local l = Jimple.v().newLocal(newName, Type.toMachineType(v.getType()));
                            locals.add(l);
                            AssignStmt origCalc = (AssignStmt)up.getUnit();
                            Unit copier = Jimple.v().newAssignStmt(origCalc.getLeftOp(), l);
                            origCalc.setLeftOp(l);
                            units.insertAfter(copier, origCalc);
                            ((AssignStmt)u).setRightOp(l);
                            copier.addTag(new StringTag("Common sub-expression"));
                            u.addTag(new StringTag("Common sub-expression"));
                        }
                    }
                }
            }
        }

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Eliminating common subexpressions done!").toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/CommonSubexpressionEliminator);

}
