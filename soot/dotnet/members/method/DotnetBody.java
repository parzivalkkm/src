// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetBody.java

package soot.dotnet.members.method;

import soot.*;
import soot.dotnet.instructions.CilBlockContainer;
import soot.dotnet.members.DotnetMethod;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.members.method:
//            BlockEntryPointsManager, DotnetBodyVariableManager

public class DotnetBody
{

    public DotnetMethod getDotnetMethodSig()
    {
        return dotnetMethodSig;
    }

    public DotnetBody(DotnetMethod methodSignature, soot.dotnet.proto.ProtoIlInstructions.IlFunctionMsg ilFunctionMsg)
    {
        dotnetMethodSig = methodSignature;
        this.ilFunctionMsg = ilFunctionMsg;
        blockEntryPointsManager = new BlockEntryPointsManager();
    }

    public void jimplify(JimpleBody jb)
    {
        this.jb = jb;
        variableManager = new DotnetBodyVariableManager(this, this.jb);
        addThisStmt();
        variableManager.fillMethodParameter();
        variableManager.addInitLocalVariables(ilFunctionMsg.getVariablesList());
        CilBlockContainer blockContainer = new CilBlockContainer(ilFunctionMsg.getBody(), this);
        Body b = blockContainer.jimplify();
        this.jb.getUnits().addAll(b.getUnits());
        this.jb.getTraps().addAll(b.getTraps());
        blockEntryPointsManager.swapGotoEntriesInJBody(this.jb);
    }

    private void addThisStmt()
    {
        if(dotnetMethodSig.isStatic())
        {
            return;
        } else
        {
            RefType thisType = dotnetMethodSig.getDeclaringClass().getType();
            soot.Local l = Jimple.v().newLocal("this", thisType);
            soot.jimple.IdentityStmt identityStmt = Jimple.v().newIdentityStmt(l, Jimple.v().newThisRef(thisType));
            jb.getLocals().add(l);
            jb.getUnits().add(identityStmt);
            return;
        }
    }

    public static Value inlineCastExpr(Value v)
    {
        if(v instanceof Immediate)
            return v;
        if(v instanceof CastExpr)
            return inlineCastExpr(((CastExpr)v).getOp());
        else
            return v;
    }

    public static JimpleBody getEmptyJimpleBody(SootMethod m)
    {
        JimpleBody b = Jimple.v().newBody(m);
        resolveEmptyJimpleBody(b, m);
        return b;
    }

    public static void resolveEmptyJimpleBody(JimpleBody b, SootMethod m)
    {
        if(!m.isStatic())
        {
            RefType thisType = m.getDeclaringClass().getType();
            soot.Local l = Jimple.v().newLocal("this", thisType);
            soot.jimple.IdentityStmt identityStmt = Jimple.v().newIdentityStmt(l, Jimple.v().newThisRef(thisType));
            b.getLocals().add(l);
            b.getUnits().add(identityStmt);
        }
        for(int i = 0; i < m.getParameterCount(); i++)
        {
            soot.Type parameterType = m.getParameterType(i);
            soot.Local paramLocal = Jimple.v().newLocal((new StringBuilder()).append("arg").append(i).toString(), parameterType);
            b.getLocals().add(paramLocal);
            b.getUnits().add(Jimple.v().newIdentityStmt(paramLocal, Jimple.v().newParameterRef(parameterType, i)));
        }

        LocalGenerator lg = Scene.v().createLocalGenerator(b);
        b.getUnits().add(Jimple.v().newThrowStmt(lg.generateLocal(RefType.v("java.lang.Throwable"))));
        if(m.getReturnType() instanceof VoidType)
            b.getUnits().add(Jimple.v().newReturnVoidStmt());
        else
        if(m.getReturnType() instanceof PrimType)
            b.getUnits().add(Jimple.v().newReturnStmt(DotnetTypeFactory.initType(m.getReturnType())));
        else
            b.getUnits().add(Jimple.v().newReturnStmt(NullConstant.v()));
    }

    private final soot.dotnet.proto.ProtoIlInstructions.IlFunctionMsg ilFunctionMsg;
    private JimpleBody jb;
    public BlockEntryPointsManager blockEntryPointsManager;
    public DotnetBodyVariableManager variableManager;
    private final DotnetMethod dotnetMethodSig;
}
