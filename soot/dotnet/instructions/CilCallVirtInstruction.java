// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilCallVirtInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.members.AbstractDotnetMember;
import soot.dotnet.members.DotnetMethod;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.InvokeStmt;
import soot.jimple.Jimple;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstruction, CilInstructionFactory, CilBlock

public class CilCallVirtInstruction extends AbstractCilnstruction
{
    private static class MethodParams
    {

        public Local Base;
        public SootMethodRef MethodRef;
        public List ArgumentVariables;

        public MethodParams(Local base, SootMethodRef methodRef, List argumentVariables)
        {
            Base = base;
            MethodRef = methodRef;
            ArgumentVariables = argumentVariables;
        }
    }


    public CilCallVirtInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction, dotnetBody, cilBlock);
        Value value = cilExpr.jimplifyExpr(jb);
        InvokeStmt invokeStmt = Jimple.v().newInvokeStmt(value);
        if(cilExpr instanceof CilCallVirtInstruction)
        {
            List locals = ((CilCallVirtInstruction)cilExpr).getLocalsToCastForCall();
            if(locals.size() != 0)
            {
                soot.jimple.AssignStmt assignStmt;
                for(Iterator iterator = locals.iterator(); iterator.hasNext(); jb.getUnits().add(assignStmt))
                {
                    Pair pair = (Pair)iterator.next();
                    soot.jimple.CastExpr castExpr = Jimple.v().newCastExpr((Value)pair.getO1(), ((Local)pair.getO2()).getType());
                    assignStmt = Jimple.v().newAssignStmt((Value)pair.getO2(), castExpr);
                }

            }
        }
        jb.getUnits().add(invokeStmt);
    }

    public Value jimplifyExpr(Body jb)
    {
        clazz = Scene.v().getSootClass(instruction.getMethod().getDeclaringType().getFullname());
        method = new DotnetMethod(instruction.getMethod(), clazz);
        if(method.isStatic())
        {
            checkMethodAvailable();
            List argsVariables = new ArrayList();
            List argsTypes = new ArrayList();
            Value rewriteField = AbstractDotnetMember.checkRewriteCilSpecificMember(clazz, method.getName());
            if(rewriteField != null)
                return rewriteField;
            for(int z = 0; z < instruction.getArgumentsCount(); z++)
            {
                Value variableValue = CilInstructionFactory.fromInstructionMsg(instruction.getArguments(z), dotnetBody, cilBlock).jimplifyExpr(jb);
                checkVariabelIsLocal(variableValue, z, false);
                Local variable = (Local)variableValue;
                argsVariables.add(variable);
            }

            soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition parameterDefinition;
            for(Iterator iterator = method.getParameterDefinitions().iterator(); iterator.hasNext(); argsTypes.add(DotnetTypeFactory.toSootType(parameterDefinition.getType())))
                parameterDefinition = (soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition)iterator.next();

            String methodName = method.getUniqueName();
            SootMethodRef methodRef = Scene.v().makeMethodRef(clazz, DotnetMethod.convertCtorName(methodName), argsTypes, DotnetTypeFactory.toSootType(method.getReturnType()), true);
            return Jimple.v().newStaticInvokeExpr(methodRef, argsVariables);
        }
        if(clazz.isInterface())
        {
            MethodParams methodParams = getMethodCallParams(jb);
            return Jimple.v().newInterfaceInvokeExpr(methodParams.Base, methodParams.MethodRef, methodParams.ArgumentVariables);
        }
        if(instruction.getMethod().getIsConstructor() || instruction.getMethod().getAccessibility().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.Accessibility.PRIVATE))
        {
            MethodParams methodParams = getMethodCallParams(jb);
            return Jimple.v().newSpecialInvokeExpr(methodParams.Base, methodParams.MethodRef, methodParams.ArgumentVariables);
        } else
        {
            MethodParams methodParams = getMethodCallParams(jb);
            return Jimple.v().newVirtualInvokeExpr(methodParams.Base, methodParams.MethodRef, methodParams.ArgumentVariables);
        }
    }

    public List getLocalsToCastForCall()
    {
        return localsToCastForCall;
    }

    private MethodParams getMethodCallParams(Body jb)
    {
        checkMethodAvailable();
        List argsVariables = new ArrayList();
        List methodParamTypes = new ArrayList();
        if(instruction.getArgumentsCount() == 0)
            throw new RuntimeException((new StringBuilder()).append("Opcode: ").append(instruction.getOpCode()).append(": Given method ").append(method.getName()).append(" of declared type ").append(method.getDeclaringClass().getName()).append(" has no arguments! This means there is no base variable for the virtual invoke!").toString());
        Value baseValue = CilInstructionFactory.fromInstructionMsg(instruction.getArguments(0), dotnetBody, cilBlock).jimplifyExpr(jb);
        checkVariabelIsLocal(baseValue, 0, true);
        Local base = (Local)baseValue;
        if(instruction.getArgumentsCount() > 1)
        {
            for(int z = 1; z < instruction.getArgumentsCount(); z++)
            {
                Value variableValue = CilInstructionFactory.fromInstructionMsg(instruction.getArguments(z), dotnetBody, cilBlock).jimplifyExpr(jb);
                checkVariabelIsLocal(variableValue, z, false);
                Local variable = (Local)variableValue;
                argsVariables.add(variable);
            }

            soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition parameterDefinition;
            for(Iterator iterator = instruction.getMethod().getParameterList().iterator(); iterator.hasNext(); methodParamTypes.add(DotnetTypeFactory.toSootType(parameterDefinition.getType())))
                parameterDefinition = (soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition)iterator.next();

        }
        for(int i = 0; i < argsVariables.size(); i++)
        {
            Local arg = (Local)argsVariables.get(i);
            Type methodParam = (Type)methodParamTypes.get(i);
            if(arg.getType().toString().equals("System.Object") && !methodParam.toString().equals("System.Object"))
            {
                Local castLocal = dotnetBody.variableManager.localGenerator.generateLocal(methodParam);
                localsToCastForCall.add(new Pair(arg, castLocal));
                argsVariables.set(i, castLocal);
            }
        }

        String methodName = method.getUniqueName();
        Type return_type;
        if(method.getReturnType().getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.POINTER) && method.getReturnType().getFullname().equals("System.Void"))
            return_type = DotnetTypeFactory.toSootType(method.getProtoMessage().getDeclaringType());
        else
            return_type = DotnetTypeFactory.toSootType(method.getProtoMessage().getReturnType());
        SootMethodRef methodRef = Scene.v().makeMethodRef(clazz, DotnetMethod.convertCtorName(methodName), methodParamTypes, return_type, false);
        return new MethodParams(base, methodRef, argsVariables);
    }

    private void checkMethodAvailable()
    {
        if(method.getName().trim().isEmpty())
            throw new RuntimeException((new StringBuilder()).append("Opcode: ").append(instruction.getOpCode()).append(": Given method ").append(method.getName()).append(" of declared type ").append(method.getDeclaringClass().getName()).append(" has no method name!").toString());
        else
            return;
    }

    private void checkVariabelIsLocal(Value var, int argPos, boolean isBase)
    {
        String err = "CALL: The given argument ";
        err = (new StringBuilder()).append(err).append(argPos).toString();
        err = (new StringBuilder()).append(err).append(" ").toString();
        if(isBase)
            err = (new StringBuilder()).append(err).append("(base variable)").toString();
        err = (new StringBuilder()).append(err).append(" of invoked method ").append(method.getName()).append(" declared in ").append(clazz.getName()).append(" is not a local! The value is: ").append(var.toString()).append(" of type ").append(var.getType()).append("! The resolving method body is: ").append(dotnetBody.getDotnetMethodSig().getSootMethodSignature().getSignature()).toString();
        if(!(var instanceof Local))
            throw new RuntimeException(err);
        else
            return;
    }

    private SootClass clazz;
    private DotnetMethod method;
    private final List localsToCastForCall = new ArrayList();
}
