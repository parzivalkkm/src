// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AddSwitches.java

package soot.jbco.jimpleTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jbco.jimpleTransformations:
//            New2InitFlowAnalysis, FieldRenamer

public class AddSwitches extends BodyTransformer
    implements IJbcoTransform
{

    public AddSwitches()
    {
        switchesadded = 0;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Switches added: ").append(switchesadded).toString());
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public boolean checkTraps(Unit u, Body b)
    {
        for(Iterator it = b.getTraps().iterator(); it.hasNext();)
        {
            Trap t = (Trap)it.next();
            if(t.getBeginUnit() == u || t.getEndUnit() == u || t.getHandlerUnit() == u)
                return true;
        }

        return false;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(b.getMethod().getSignature().indexOf("<clinit>") >= 0)
            return;
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        New2InitFlowAnalysis fa = new New2InitFlowAnalysis(new BriefUnitGraph(b));
        Vector zeroheight = new Vector();
        PatchingChain units = b.getUnits();
        Unit first = null;
        Iterator it = units.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit unit = (Unit)it.next();
            if(unit instanceof IdentityStmt)
                continue;
            first = unit;
            break;
        } while(true);
        it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit unit = (Unit)it.next();
            if(!(unit instanceof IdentityStmt) && !checkTraps(unit, b) && (((FlowSet)fa.getFlowAfter(unit)).isEmpty() && ((FlowSet)fa.getFlowBefore(unit)).isEmpty()))
                zeroheight.add(unit);
        } while(true);
        if(zeroheight.size() < 3)
            return;
        int idx = 0;
        Unit u = null;
        int i = 0;
        do
        {
            if(i >= zeroheight.size())
                break;
            idx = Rand.getInt(zeroheight.size() - 1) + 1;
            u = (Unit)zeroheight.get(idx);
            if(u.fallsThrough())
                break;
            u = null;
            i++;
        } while(true);
        if(u == null || Rand.getInt(10) > weight)
            return;
        zeroheight.remove(idx);
        for(; zeroheight.size() > (weight <= 3 ? 3 : weight); zeroheight.remove(Rand.getInt(zeroheight.size())));
        Collection locals = b.getLocals();
        List targs = new ArrayList();
        targs.addAll(zeroheight);
        SootField ops[] = FieldRenamer.v().getRandomOpaques();
        Local b1 = Jimple.v().newLocal("addswitchesbool1", BooleanType.v());
        locals.add(b1);
        Local b2 = Jimple.v().newLocal("addswitchesbool2", BooleanType.v());
        locals.add(b2);
        if(ops[0].getType() instanceof PrimType)
        {
            units.insertBefore(Jimple.v().newAssignStmt(b1, Jimple.v().newStaticFieldRef(ops[0].makeRef())), u);
        } else
        {
            RefType rt = (RefType)ops[0].getType();
            SootMethod m = rt.getSootClass().getMethodByName("booleanValue");
            Local B = Jimple.v().newLocal("addswitchesBOOL1", rt);
            locals.add(B);
            units.insertBefore(Jimple.v().newAssignStmt(B, Jimple.v().newStaticFieldRef(ops[0].makeRef())), u);
            units.insertBefore(Jimple.v().newAssignStmt(b1, Jimple.v().newVirtualInvokeExpr(B, m.makeRef(), Collections.emptyList())), u);
        }
        if(ops[1].getType() instanceof PrimType)
        {
            units.insertBefore(Jimple.v().newAssignStmt(b2, Jimple.v().newStaticFieldRef(ops[1].makeRef())), u);
        } else
        {
            RefType rt = (RefType)ops[1].getType();
            SootMethod m = rt.getSootClass().getMethodByName("booleanValue");
            Local B = Jimple.v().newLocal("addswitchesBOOL2", rt);
            locals.add(B);
            units.insertBefore(Jimple.v().newAssignStmt(B, Jimple.v().newStaticFieldRef(ops[1].makeRef())), u);
            units.insertBefore(Jimple.v().newAssignStmt(b2, Jimple.v().newVirtualInvokeExpr(B, m.makeRef(), Collections.emptyList())), u);
        }
        IfStmt ifstmt = Jimple.v().newIfStmt(Jimple.v().newNeExpr(b1, b2), u);
        units.insertBefore(ifstmt, u);
        Local l = Jimple.v().newLocal("addswitchlocal", IntType.v());
        locals.add(l);
        units.insertBeforeNoRedirect(Jimple.v().newAssignStmt(l, IntConstant.v(0)), first);
        units.insertAfter(Jimple.v().newTableSwitchStmt(l, 1, zeroheight.size(), targs, u), ifstmt);
        switchesadded += zeroheight.size() + 1;
        Iterator tit = targs.iterator();
        do
        {
            if(!tit.hasNext())
                break;
            Unit nxt = (Unit)tit.next();
            if(Rand.getInt(5) < 4)
                units.insertBefore(Jimple.v().newAssignStmt(l, Jimple.v().newAddExpr(l, IntConstant.v(Rand.getInt(3) + 1))), nxt);
        } while(true);
        ifstmt.setTarget(u);
    }

    int switchesadded;
    public static String dependancies[] = {
        "wjtp.jbco_fr", "jtp.jbco_adss", "bb.jbco_ful"
    };
    public static String name = "jtp.jbco_adss";

}
