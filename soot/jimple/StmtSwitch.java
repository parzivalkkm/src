// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtSwitch.java

package soot.jimple;

import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            BreakpointStmt, InvokeStmt, AssignStmt, IdentityStmt, 
//            EnterMonitorStmt, ExitMonitorStmt, GotoStmt, IfStmt, 
//            LookupSwitchStmt, NopStmt, RetStmt, ReturnStmt, 
//            ReturnVoidStmt, TableSwitchStmt, ThrowStmt

public interface StmtSwitch
    extends Switch
{

    public abstract void caseBreakpointStmt(BreakpointStmt breakpointstmt);

    public abstract void caseInvokeStmt(InvokeStmt invokestmt);

    public abstract void caseAssignStmt(AssignStmt assignstmt);

    public abstract void caseIdentityStmt(IdentityStmt identitystmt);

    public abstract void caseEnterMonitorStmt(EnterMonitorStmt entermonitorstmt);

    public abstract void caseExitMonitorStmt(ExitMonitorStmt exitmonitorstmt);

    public abstract void caseGotoStmt(GotoStmt gotostmt);

    public abstract void caseIfStmt(IfStmt ifstmt);

    public abstract void caseLookupSwitchStmt(LookupSwitchStmt lookupswitchstmt);

    public abstract void caseNopStmt(NopStmt nopstmt);

    public abstract void caseRetStmt(RetStmt retstmt);

    public abstract void caseReturnStmt(ReturnStmt returnstmt);

    public abstract void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt);

    public abstract void caseTableSwitchStmt(TableSwitchStmt tableswitchstmt);

    public abstract void caseThrowStmt(ThrowStmt throwstmt);

    public abstract void defaultCase(Object obj);
}
