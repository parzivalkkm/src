// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrimpBody.java

package soot.grimp;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.StmtBox;
import soot.options.Options;
import soot.tagkit.*;
import soot.util.Chain;

// Referenced classes of package soot.grimp:
//            Grimp

public class GrimpBody extends StmtBody
{

    GrimpBody(SootMethod m)
    {
        super(m);
    }

    public Object clone()
    {
        Body b = Grimp.v().newBody(getMethodUnsafe());
        b.importBodyContentsFrom(this);
        return b;
    }

    public Object clone(boolean noLocalsClone)
    {
        Body b = Grimp.v().newBody(getMethod());
        b.importBodyContentsFrom(this, true);
        return b;
    }

    GrimpBody(Body body)
    {
        super(body.getMethod());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(getMethod().getName()).append("] Constructing GrimpBody...").toString());
        if(!(body instanceof JimpleBody))
            throw new RuntimeException("Can only construct GrimpBody's from JimpleBody's (for now)");
        JimpleBody jBody = (JimpleBody)body;
        Chain thisLocals = getLocals();
        Local loc;
        for(Iterator iterator = jBody.getLocals().iterator(); iterator.hasNext(); thisLocals.add(loc))
            loc = (Local)iterator.next();

        final Grimp grimp = Grimp.v();
        Chain thisUnits = getUnits();
        final HashMap oldToNew = new HashMap(thisUnits.size() * 2 + 1, 0.7F);
        ArrayList updates = new ArrayList();
        AbstractStmtSwitch tgtUpdateSwitch = jBody.getUnits().iterator();
        do
        {
            if(!tgtUpdateSwitch.hasNext())
                break;
            Unit u = (Unit)tgtUpdateSwitch.next();
            Stmt oldStmt = (Stmt)u;
            final StmtBox newStmtBox = (StmtBox)grimp.newStmtBox(null);
            final StmtBox updateStmtBox = (StmtBox)grimp.newStmtBox(null);
            oldStmt.apply(new AbstractStmtSwitch() {

                public void caseAssignStmt(AssignStmt s)
                {
                    newStmtBox.setUnit(grimp.newAssignStmt(s));
                }

                public void caseIdentityStmt(IdentityStmt s)
                {
                    newStmtBox.setUnit(grimp.newIdentityStmt(s));
                }

                public void caseBreakpointStmt(BreakpointStmt s)
                {
                    newStmtBox.setUnit(grimp.newBreakpointStmt(s));
                }

                public void caseInvokeStmt(InvokeStmt s)
                {
                    newStmtBox.setUnit(grimp.newInvokeStmt(s));
                }

                public void caseEnterMonitorStmt(EnterMonitorStmt s)
                {
                    newStmtBox.setUnit(grimp.newEnterMonitorStmt(s));
                }

                public void caseExitMonitorStmt(ExitMonitorStmt s)
                {
                    newStmtBox.setUnit(grimp.newExitMonitorStmt(s));
                }

                public void caseGotoStmt(GotoStmt s)
                {
                    newStmtBox.setUnit(grimp.newGotoStmt(s));
                    updateStmtBox.setUnit(s);
                }

                public void caseIfStmt(IfStmt s)
                {
                    newStmtBox.setUnit(grimp.newIfStmt(s));
                    updateStmtBox.setUnit(s);
                }

                public void caseLookupSwitchStmt(LookupSwitchStmt s)
                {
                    newStmtBox.setUnit(grimp.newLookupSwitchStmt(s));
                    updateStmtBox.setUnit(s);
                }

                public void caseNopStmt(NopStmt s)
                {
                    newStmtBox.setUnit(grimp.newNopStmt(s));
                }

                public void caseReturnStmt(ReturnStmt s)
                {
                    newStmtBox.setUnit(grimp.newReturnStmt(s));
                }

                public void caseReturnVoidStmt(ReturnVoidStmt s)
                {
                    newStmtBox.setUnit(grimp.newReturnVoidStmt(s));
                }

                public void caseTableSwitchStmt(TableSwitchStmt s)
                {
                    newStmtBox.setUnit(grimp.newTableSwitchStmt(s));
                    updateStmtBox.setUnit(s);
                }

                public void caseThrowStmt(ThrowStmt s)
                {
                    newStmtBox.setUnit(grimp.newThrowStmt(s));
                }

                final StmtBox val$newStmtBox;
                final Grimp val$grimp;
                final StmtBox val$updateStmtBox;
                final GrimpBody this$0;

            
            {
                this.this$0 = GrimpBody.this;
                newStmtBox = stmtbox;
                grimp = grimp1;
                updateStmtBox = stmtbox1;
                super();
            }
            }
);
            Stmt newStmt = (Stmt)newStmtBox.getUnit();
            ValueBox box;
            for(Iterator iterator3 = newStmt.getUseBoxes().iterator(); iterator3.hasNext(); box.setValue(grimp.newExpr(box.getValue())))
                box = (ValueBox)iterator3.next();

            ValueBox box;
            for(Iterator iterator4 = newStmt.getDefBoxes().iterator(); iterator4.hasNext(); box.setValue(grimp.newExpr(box.getValue())))
                box = (ValueBox)iterator4.next();

            thisUnits.add(newStmt);
            oldToNew.put(oldStmt, newStmt);
            if(updateStmtBox.getUnit() != null)
                updates.add(updateStmtBox.getUnit());
            Tag lnTag = oldStmt.getTag("LineNumberTag");
            if(lnTag != null)
                newStmt.addTag(lnTag);
            Tag slpTag = oldStmt.getTag("SourceLnPosTag");
            if(slpTag != null)
                newStmt.addTag(slpTag);
        } while(true);
        tgtUpdateSwitch = new AbstractStmtSwitch() {

            public void caseGotoStmt(GotoStmt s)
            {
                GotoStmt newStmt = (GotoStmt)oldToNew.get(s);
                newStmt.setTarget((Unit)oldToNew.get((Stmt)newStmt.getTarget()));
            }

            public void caseIfStmt(IfStmt s)
            {
                IfStmt newStmt = (IfStmt)oldToNew.get(s);
                newStmt.setTarget((Unit)oldToNew.get(newStmt.getTarget()));
            }

            public void caseLookupSwitchStmt(LookupSwitchStmt s)
            {
                LookupSwitchStmt newStmt = (LookupSwitchStmt)oldToNew.get(s);
                newStmt.setDefaultTarget((Unit)oldToNew.get((Stmt)newStmt.getDefaultTarget()));
                Unit newTargList[] = new Unit[newStmt.getTargetCount()];
                for(int i = 0; i < newTargList.length; i++)
                    newTargList[i] = (Unit)oldToNew.get((Stmt)newStmt.getTarget(i));

                newStmt.setTargets(newTargList);
            }

            public void caseTableSwitchStmt(TableSwitchStmt s)
            {
                TableSwitchStmt newStmt = (TableSwitchStmt)oldToNew.get(s);
                newStmt.setDefaultTarget((Unit)oldToNew.get((Stmt)newStmt.getDefaultTarget()));
                int tc = (newStmt.getHighIndex() - newStmt.getLowIndex()) + 1;
                LinkedList newTargList = new LinkedList();
                for(int i = 0; i < tc; i++)
                    newTargList.add(oldToNew.get((Stmt)newStmt.getTarget(i)));

                newStmt.setTargets(newTargList);
            }

            final HashMap val$oldToNew;
            final GrimpBody this$0;

            
            {
                this.this$0 = GrimpBody.this;
                oldToNew = hashmap;
                super();
            }
        }
;
        Unit u;
        for(Iterator iterator1 = updates.iterator(); iterator1.hasNext(); u.apply(tgtUpdateSwitch))
            u = (Unit)iterator1.next();

        Chain thisTraps = getTraps();
        Trap oldTrap;
        for(Iterator iterator2 = jBody.getTraps().iterator(); iterator2.hasNext(); thisTraps.add(grimp.newTrap(oldTrap.getException(), (Unit)oldToNew.get((Stmt)oldTrap.getBeginUnit()), (Unit)oldToNew.get((Stmt)oldTrap.getEndUnit()), (Unit)oldToNew.get((Stmt)oldTrap.getHandlerUnit()))))
            oldTrap = (Trap)iterator2.next();

        PackManager.v().getPack("gb").apply(this);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/grimp/GrimpBody);

}
