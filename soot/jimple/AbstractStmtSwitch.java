// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStmtSwitch.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            StmtSwitch, BreakpointStmt, InvokeStmt, AssignStmt, 
//            IdentityStmt, EnterMonitorStmt, ExitMonitorStmt, GotoStmt, 
//            IfStmt, LookupSwitchStmt, NopStmt, RetStmt, 
//            ReturnStmt, ReturnVoidStmt, TableSwitchStmt, ThrowStmt

public abstract class AbstractStmtSwitch
    implements StmtSwitch
{

    public AbstractStmtSwitch()
    {
    }

    public void caseBreakpointStmt(BreakpointStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseExitMonitorStmt(ExitMonitorStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseGotoStmt(GotoStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseIfStmt(IfStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseNopStmt(NopStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseRetStmt(RetStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseReturnVoidStmt(ReturnVoidStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        defaultCase(stmt);
    }

    public void caseThrowStmt(ThrowStmt stmt)
    {
        defaultCase(stmt);
    }

    public void defaultCase(Object obj1)
    {
    }

    public void setResult(Object result)
    {
        this.result = result;
    }

    public Object getResult()
    {
        return result;
    }

    Object result;
}
