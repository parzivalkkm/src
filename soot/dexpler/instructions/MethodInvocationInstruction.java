// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInvocationInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import soot.*;
import soot.dexpler.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction, MoveResultInstruction, DanglingInstruction

public abstract class MethodInvocationInstruction extends DexlibAbstractInstruction
    implements DanglingInstruction
{

    public MethodInvocationInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
        assign = null;
    }

    public void finalize(DexBody body, DexlibAbstractInstruction successor)
    {
        if(successor instanceof MoveResultInstruction)
        {
            assign = Jimple.v().newAssignStmt(body.getStoreResultLocal(), invocation);
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            unit = assign;
        } else
        {
            soot.jimple.InvokeStmt invoke = Jimple.v().newInvokeStmt(invocation);
            setUnit(invoke);
            addTags(invoke);
            body.add(invoke);
            unit = invoke;
        }
    }

    public Set introducedTypes()
    {
        Set types = new HashSet();
        MethodReference method = (MethodReference)(MethodReference)((ReferenceInstruction)instruction).getReference();
        types.add(DexType.toSoot(method.getDefiningClass()));
        types.add(DexType.toSoot(method.getReturnType()));
        List paramTypes = method.getParameterTypes();
        if(paramTypes != null)
        {
            CharSequence type;
            for(Iterator iterator = paramTypes.iterator(); iterator.hasNext(); types.add(DexType.toSoot(type.toString())))
                type = (CharSequence)iterator.next();

        }
        return types;
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        return isUsedAsFloatingPoint(body, register, false);
    }

    protected boolean isUsedAsFloatingPoint(DexBody body, int register, boolean isStatic)
    {
        MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
        List paramTypes = item.getParameterTypes();
        List regs = getUsedRegistersNums();
        if(paramTypes == null)
            return false;
        int i = 0;
        for(int j = 0; i < regs.size(); j++)
        {
            if(!isStatic && i == 0)
            {
                j--;
            } else
            {
                if(((Integer)regs.get(i)).intValue() == register && Util.isFloatLike(DexType.toSoot(((CharSequence)paramTypes.get(j)).toString())))
                    return true;
                if(DexType.isWide(((CharSequence)paramTypes.get(j)).toString()))
                    i++;
            }
            i++;
        }

        return false;
    }

    protected boolean isUsedAsObject(DexBody body, int register, boolean isStatic)
    {
        MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
        List paramTypes = item.getParameterTypes();
        List regs = getUsedRegistersNums();
        if(paramTypes == null)
            return false;
        if(!isStatic && ((Integer)regs.get(0)).intValue() == register)
            return true;
        int i = 0;
        for(int j = 0; i < regs.size(); j++)
        {
            if(!isStatic && i == 0)
            {
                j--;
            } else
            {
                if(((Integer)regs.get(i)).intValue() == register && (DexType.toSoot(((CharSequence)paramTypes.get(j)).toString()) instanceof RefType))
                    return true;
                if(DexType.isWide(((CharSequence)paramTypes.get(j)).toString()))
                    i++;
            }
            i++;
        }

        return false;
    }

    protected SootMethodRef getVirtualSootMethodRef()
    {
        return getNormalSootMethodRef(soot.jimple.MethodHandle.Kind.REF_INVOKE_VIRTUAL);
    }

    protected SootMethodRef getStaticSootMethodRef()
    {
        return getNormalSootMethodRef(soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC);
    }

    protected SootMethodRef getInterfaceSootMethodRef()
    {
        return getNormalSootMethodRef(soot.jimple.MethodHandle.Kind.REF_INVOKE_INTERFACE);
    }

    protected SootMethodRef getNormalSootMethodRef(soot.jimple.MethodHandle.Kind kind)
    {
        return getSootMethodRef((MethodReference)((ReferenceInstruction)instruction).getReference(), kind);
    }

    protected SootMethodRef getSootMethodRef(MethodReference mItem, soot.jimple.MethodHandle.Kind kind)
    {
        return getSootMethodRef(convertClassName(mItem.getDefiningClass(), kind), mItem.getName(), mItem.getReturnType(), mItem.getParameterTypes(), kind);
    }

    protected SootMethodRef getSootMethodRef(SootClass sc, String name, String returnType, List paramTypes, soot.jimple.MethodHandle.Kind kind)
    {
        return Scene.v().makeMethodRef(sc, name, convertParameterTypes(paramTypes), DexType.toSoot(returnType), kind == soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC);
    }

    protected SootFieldRef getSootFieldRef(FieldReference mItem, soot.jimple.MethodHandle.Kind kind)
    {
        return getSootFieldRef(convertClassName(mItem.getDefiningClass(), kind), mItem.getName(), mItem.getType(), kind);
    }

    protected SootFieldRef getSootFieldRef(SootClass sc, String name, String type, soot.jimple.MethodHandle.Kind kind)
    {
        return Scene.v().makeFieldRef(sc, name, DexType.toSoot(type), kind == soot.jimple.MethodHandle.Kind.REF_GET_FIELD_STATIC || kind == soot.jimple.MethodHandle.Kind.REF_PUT_FIELD_STATIC);
    }

    protected List convertParameterTypes(List paramTypes)
    {
        List parameterTypes = new ArrayList();
        if(paramTypes != null)
        {
            CharSequence type;
            for(Iterator iterator = paramTypes.iterator(); iterator.hasNext(); parameterTypes.add(DexType.toSoot(type.toString())))
                type = (CharSequence)iterator.next();

        }
        return parameterTypes;
    }

    protected SootClass convertClassName(String name, soot.jimple.MethodHandle.Kind kind)
    {
        if(name.startsWith("["))
            name = "java.lang.Object";
        else
            name = Util.dottedClassName(name);
        SootClass sc = SootResolver.v().makeClassRef(name);
        if(kind == soot.jimple.MethodHandle.Kind.REF_INVOKE_INTERFACE && sc.isPhantom())
            sc.setModifiers(sc.getModifiers() | 0x200);
        return sc;
    }

    protected List buildParameters(DexBody body, List paramTypes, boolean isStatic)
    {
        List parameters = new ArrayList();
        List regs = getUsedRegistersNums();
        int i = 0;
        for(int j = 0; i < regs.size(); j++)
        {
            parameters.add(body.getRegisterLocal(((Integer)regs.get(i)).intValue()));
            if(!isStatic && i == 0)
                j--;
            else
            if(paramTypes != null && DexType.isWide(((CharSequence)paramTypes.get(j)).toString()))
                i++;
            i++;
        }

        return parameters;
    }

    protected List getUsedRegistersNums()
    {
        if(instruction instanceof Instruction35c)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.FiveRegisterInstruction) ((Instruction35c)instruction)));
        if(instruction instanceof Instruction3rc)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.RegisterRangeInstruction) ((Instruction3rc)instruction)));
        if(instruction instanceof Instruction45cc)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.FiveRegisterInstruction) ((Instruction45cc)instruction)));
        if(instruction instanceof Instruction4rcc)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.RegisterRangeInstruction) ((Instruction4rcc)instruction)));
        else
            throw new RuntimeException("Instruction is neither a InvokeInstruction nor a InvokeRangeInstruction");
    }

    protected void jimplifyVirtual(DexBody body)
    {
        SootMethodRef ref = getVirtualSootMethodRef();
        if(ref.getDeclaringClass().isInterface())
        {
            jimplifyInterface(body);
            return;
        } else
        {
            MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
            List parameters = buildParameters(body, item.getParameterTypes(), false);
            invocation = Jimple.v().newVirtualInvokeExpr((Local)parameters.get(0), ref, parameters.subList(1, parameters.size()));
            body.setDanglingInstruction(this);
            return;
        }
    }

    protected void jimplifyInterface(DexBody body)
    {
        SootMethodRef ref = getInterfaceSootMethodRef();
        if(!ref.getDeclaringClass().isInterface())
        {
            jimplifyVirtual(body);
            return;
        } else
        {
            MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
            List parameters = buildParameters(body, item.getParameterTypes(), false);
            invocation = Jimple.v().newInterfaceInvokeExpr((Local)parameters.get(0), ref, parameters.subList(1, parameters.size()));
            body.setDanglingInstruction(this);
            return;
        }
    }

    protected void jimplifySpecial(DexBody body)
    {
        MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
        List parameters = buildParameters(body, item.getParameterTypes(), false);
        invocation = Jimple.v().newSpecialInvokeExpr((Local)parameters.get(0), getVirtualSootMethodRef(), parameters.subList(1, parameters.size()));
        body.setDanglingInstruction(this);
    }

    protected void jimplifyStatic(DexBody body)
    {
        MethodReference item = (MethodReference)((ReferenceInstruction)instruction).getReference();
        invocation = Jimple.v().newStaticInvokeExpr(getStaticSootMethodRef(), buildParameters(body, item.getParameterTypes(), true));
        body.setDanglingInstruction(this);
    }

    protected InvokeExpr invocation;
    protected AssignStmt assign;
}
