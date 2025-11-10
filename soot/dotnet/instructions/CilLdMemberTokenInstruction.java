// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilLdMemberTokenInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.DotnetMethod;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.MethodHandle;
import soot.jimple.StringConstant;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock

public class CilLdMemberTokenInstruction extends AbstractCilnstruction
{

    public CilLdMemberTokenInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        if(instruction.hasField())
        {
            soot.dotnet.proto.ProtoAssemblyAllTypes.FieldDefinition field = instruction.getField();
            SootClass declaringClass = SootResolver.v().makeClassRef(field.getDeclaringType().getFullname());
            SootFieldRef sootFieldRef = Scene.v().makeFieldRef(declaringClass, field.getName(), DotnetTypeFactory.toSootType(field.getType()), field.getIsStatic());
            int kind = field.getIsStatic() ? soot.jimple.MethodHandle.Kind.REF_GET_FIELD_STATIC.getValue() : soot.jimple.MethodHandle.Kind.REF_GET_FIELD.getValue();
            return MethodHandle.v(sootFieldRef, kind);
        }
        if(instruction.hasMethod())
        {
            DotnetMethod method = new DotnetMethod(instruction.getMethod());
            SootClass declaringClass = method.getDeclaringClass();
            if(method.getName().trim().isEmpty())
                throw new RuntimeException((new StringBuilder()).append("Opcode: ").append(instruction.getOpCode()).append(": Given method ").append(method.getName()).append(" of declared type ").append(method.getDeclaringClass().getName()).append(" has no method name!").toString());
            String methodName = method.getUniqueName();
            List paramTypes = new ArrayList();
            soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition parameterDefinition;
            for(Iterator iterator = method.getParameterDefinitions().iterator(); iterator.hasNext(); paramTypes.add(DotnetTypeFactory.toSootType(parameterDefinition.getType())))
                parameterDefinition = (soot.dotnet.proto.ProtoAssemblyAllTypes.ParameterDefinition)iterator.next();

            SootMethodRef methodRef = Scene.v().makeMethodRef(declaringClass, DotnetMethod.convertCtorName(methodName), paramTypes, DotnetTypeFactory.toSootType(method.getReturnType()), method.isStatic());
            int kind;
            if(method.isConstructor())
                kind = soot.jimple.MethodHandle.Kind.REF_INVOKE_CONSTRUCTOR.getValue();
            else
            if(method.isStatic())
                kind = soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC.getValue();
            else
            if(declaringClass.isInterface())
                kind = soot.jimple.MethodHandle.Kind.REF_INVOKE_INTERFACE.getValue();
            else
                kind = soot.jimple.MethodHandle.Kind.REF_INVOKE_VIRTUAL.getValue();
            return MethodHandle.v(methodRef, kind);
        } else
        {
            return StringConstant.v(instruction.getValueConstantString());
        }
    }
}
