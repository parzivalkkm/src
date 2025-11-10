// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtTemplatePrinter.java

package soot.sootify;

import java.util.*;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.sootify:
//            ValueTemplatePrinter, TemplatePrinter

class StmtTemplatePrinter
    implements StmtSwitch
{

    public StmtTemplatePrinter(TemplatePrinter templatePrinter, final PatchingChain units)
    {
        jumpTargets = new ArrayList();
        p = templatePrinter;
        vtp = new ValueTemplatePrinter(p);
        for(Iterator iterator = units.iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Iterator iterator1 = u.getUnitBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                UnitBox ub = (UnitBox)iterator1.next();
                jumpTargets.add(ub.getUnit());
            }
        }

        Collections.sort(jumpTargets, new Comparator() {

            public int compare(Unit o1, Unit o2)
            {
                return unitsList.indexOf(o1) - unitsList.indexOf(o2);
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((Unit)obj, (Unit)obj1);
            }

            final List unitsList;
            final PatchingChain val$units;
            final StmtTemplatePrinter this$0;

            
            {
                this.this$0 = StmtTemplatePrinter.this;
                units = patchingchain;
                super();
                unitsList = new ArrayList(units);
            }
        }
);
        for(int i = 0; i < jumpTargets.size(); i++)
            p.println((new StringBuilder()).append("NopStmt jumpTarget").append(i).append("= Jimple.v().newNopStmt();").toString());

    }

    private String nameOfJumpTarget(Unit u)
    {
        if(!isJumpTarget(u))
            throw new InternalError((new StringBuilder()).append("not a jumpt target! ").append(u).toString());
        else
            return (new StringBuilder()).append("jumpTarget").append(jumpTargets.indexOf(u)).toString();
    }

    private boolean isJumpTarget(Unit u)
    {
        return jumpTargets.contains(u);
    }

    private String printValueAssignment(Value value, String varName)
    {
        return vtp.printValueAssignment(value, varName);
    }

    private transient void printStmt(Unit u, String ops[])
    {
        String stmtClassName = u.getClass().getSimpleName();
        if(stmtClassName.charAt(0) == 'J')
            stmtClassName = stmtClassName.substring(1);
        if(isJumpTarget(u))
        {
            String nameOfJumpTarget = nameOfJumpTarget(u);
            p.println((new StringBuilder()).append("units.add(").append(nameOfJumpTarget).append(");").toString());
        }
        p.print("units.add(");
        printFactoryMethodCall(stmtClassName, ops);
        p.printlnNoIndent(");");
    }

    private transient void printFactoryMethodCall(String stmtClassName, String ops[])
    {
        p.printNoIndent("Jimple.v().new");
        p.printNoIndent(stmtClassName);
        p.printNoIndent("(");
        int i = 1;
        String as[] = ops;
        int j = as.length;
        for(int k = 0; k < j; k++)
        {
            String op = as[k];
            p.printNoIndent(op);
            if(i < ops.length)
                p.printNoIndent(",");
            i++;
        }

        p.printNoIndent(")");
    }

    public void caseThrowStmt(ThrowStmt stmt)
    {
        String varName = printValueAssignment(stmt.getOp(), "op");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        p.openBlock();
        String varName = printValueAssignment(stmt.getKey(), "key");
        int lowIndex = stmt.getLowIndex();
        p.println((new StringBuilder()).append("int lowIndex=").append(lowIndex).append(";").toString());
        int highIndex = stmt.getHighIndex();
        p.println((new StringBuilder()).append("int highIndex=").append(highIndex).append(";").toString());
        p.println("List<Unit> targets = new LinkedList<Unit>();");
        String nameOfJumpTarget;
        for(Iterator iterator = stmt.getTargets().iterator(); iterator.hasNext(); p.println((new StringBuilder()).append("targets.add(").append(nameOfJumpTarget).append(")").toString()))
        {
            Unit s = (Unit)iterator.next();
            nameOfJumpTarget = nameOfJumpTarget(s);
        }

        Unit defaultTarget = stmt.getDefaultTarget();
        p.println((new StringBuilder()).append("Unit defaultTarget = ").append(nameOfJumpTarget(defaultTarget)).append(";").toString());
        printStmt(stmt, new String[] {
            varName, "lowIndex", "highIndex", "targets", "defaultTarget"
        });
        p.closeBlock();
    }

    public void caseReturnVoidStmt(ReturnVoidStmt stmt)
    {
        printStmt(stmt, new String[0]);
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        String varName = printValueAssignment(stmt.getOp(), "retVal");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseRetStmt(RetStmt stmt)
    {
        String varName = printValueAssignment(stmt.getStmtAddress(), "stmtAddress");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseNopStmt(NopStmt stmt)
    {
        printStmt(stmt, new String[0]);
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        p.openBlock();
        String keyVarName = printValueAssignment(stmt.getKey(), "key");
        p.println("List<IntConstant> lookupValues = new LinkedList<IntConstant>();");
        int i = 0;
        for(Iterator iterator = stmt.getLookupValues().iterator(); iterator.hasNext(); p.println((new StringBuilder()).append("lookupValues.add(lookupValue").append(i).append(");").toString()))
        {
            IntConstant c = (IntConstant)iterator.next();
            vtp.suggestVariableName((new StringBuilder()).append("lookupValue").append(i).toString());
            c.apply(vtp);
            i++;
        }

        p.println("List<Unit> targets = new LinkedList<Unit>();");
        String nameOfJumpTarget;
        for(Iterator iterator1 = stmt.getTargets().iterator(); iterator1.hasNext(); p.println((new StringBuilder()).append("targets.add(").append(nameOfJumpTarget).append(")").toString()))
        {
            Unit u = (Unit)iterator1.next();
            nameOfJumpTarget = nameOfJumpTarget(u);
        }

        Unit defaultTarget = stmt.getDefaultTarget();
        p.println((new StringBuilder()).append("Unit defaultTarget=").append(defaultTarget.toString()).append(";").toString());
        printStmt(stmt, new String[] {
            keyVarName, "lookupValues", "targets", "defaultTarget"
        });
        p.closeBlock();
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        String varName = printValueAssignment(stmt.getInvokeExpr(), "ie");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseIfStmt(IfStmt stmt)
    {
        String varName = printValueAssignment(stmt.getCondition(), "condition");
        Unit target = stmt.getTarget();
        vtp.suggestVariableName("target");
        String targetName = vtp.getLastAssignedVarName();
        p.println((new StringBuilder()).append("Unit ").append(targetName).append("=").append(nameOfJumpTarget(target)).append(";").toString());
        printStmt(stmt, new String[] {
            varName, targetName
        });
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        String varName = printValueAssignment(stmt.getLeftOp(), "lhs");
        String varName2 = printValueAssignment(stmt.getRightOp(), "idRef");
        printStmt(stmt, new String[] {
            varName, varName2
        });
    }

    public void caseGotoStmt(GotoStmt stmt)
    {
        Unit target = stmt.getTarget();
        vtp.suggestVariableName("target");
        String targetName = vtp.getLastAssignedVarName();
        p.println((new StringBuilder()).append("Unit ").append(targetName).append("=").append(nameOfJumpTarget(target)).append(";").toString());
        printStmt(stmt, new String[] {
            targetName
        });
    }

    public void caseExitMonitorStmt(ExitMonitorStmt stmt)
    {
        String varName = printValueAssignment(stmt.getOp(), "monitor");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
    {
        String varName = printValueAssignment(stmt.getOp(), "monitor");
        printStmt(stmt, new String[] {
            varName
        });
    }

    public void caseBreakpointStmt(BreakpointStmt stmt)
    {
        printStmt(stmt, new String[0]);
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        String varName = printValueAssignment(stmt.getLeftOp(), "lhs");
        String varName2 = printValueAssignment(stmt.getRightOp(), "rhs");
        printStmt(stmt, new String[] {
            varName, varName2
        });
    }

    public void defaultCase(Object obj)
    {
        throw new InternalError("should never be called");
    }

    private final TemplatePrinter p;
    private final ValueTemplatePrinter vtp;
    private List jumpTargets;
}
