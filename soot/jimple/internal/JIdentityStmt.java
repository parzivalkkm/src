// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JIdentityStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractDefinitionStmt

public class JIdentityStmt extends AbstractDefinitionStmt
    implements IdentityStmt
{

    public JIdentityStmt(Value local, Value identityValue)
    {
        this(Jimple.v().newLocalBox(local), Jimple.v().newIdentityRefBox(identityValue));
    }

    protected JIdentityStmt(ValueBox localBox, ValueBox identityValueBox)
    {
        super(localBox, identityValueBox);
    }

    public Object clone()
    {
        return new JIdentityStmt(Jimple.cloneIfNecessary(getLeftOp()), Jimple.cloneIfNecessary(getRightOp()));
    }

    public String toString()
    {
        return (new StringBuilder()).append(leftBox.getValue().toString()).append(" := ").append(rightBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        leftBox.toString(up);
        up.literal(" := ");
        rightBox.toString(up);
    }

    public void setLeftOp(Value local)
    {
        leftBox.setValue(local);
    }

    public void setRightOp(Value identityRef)
    {
        rightBox.setValue(identityRef);
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseIdentityStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Value currentRhs = getRightOp();
        Value newRhs;
        Unit u;
        if(currentRhs instanceof ThisRef)
            newRhs = Baf.v().newThisRef((RefType)((ThisRef)currentRhs).getType());
        else
        if(currentRhs instanceof ParameterRef)
        {
            ParameterRef rhsPRef = (ParameterRef)currentRhs;
            newRhs = Baf.v().newParameterRef(rhsPRef.getType(), rhsPRef.getIndex());
        } else
        if(currentRhs instanceof CaughtExceptionRef)
        {
            u = Baf.v().newStoreInst(RefType.v(), context.getBafLocalOfJimpleLocal((Local)getLeftOp()));
            u.addAllTagsOf(this);
            out.add(u);
            return;
        } else
        {
            throw new RuntimeException("Don't know how to convert unknown rhs");
        }
        u = Baf.v().newIdentityInst(context.getBafLocalOfJimpleLocal((Local)getLeftOp()), newRhs);
        u.addAllTagsOf(this);
        out.add(u);
    }
}
