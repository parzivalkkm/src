// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegisterAllocator.java

package soot.toDex;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.toDex:
//            Register, TemporaryRegisterLocal, SootToDexUtils, ConstantVisitor

public class RegisterAllocator
{

    public RegisterAllocator()
    {
        classConstantReg = new ArrayList();
        nullConstantReg = new ArrayList();
        floatConstantReg = new ArrayList();
        intConstantReg = new ArrayList();
        longConstantReg = new ArrayList();
        doubleConstantReg = new ArrayList();
        stringConstantReg = new ArrayList();
        classI = new AtomicInteger(0);
        nullI = new AtomicInteger(0);
        floatI = new AtomicInteger(0);
        intI = new AtomicInteger(0);
        longI = new AtomicInteger(0);
        doubleI = new AtomicInteger(0);
        stringI = new AtomicInteger(0);
        lockedRegisters = new HashSet();
        localToLastRegNum = new HashMap();
    }

    private Register asConstant(Constant c, ConstantVisitor constantV)
    {
        Register constantRegister = null;
        List rArray = null;
        AtomicInteger iI = null;
        if(c instanceof ClassConstant)
        {
            rArray = classConstantReg;
            iI = classI;
        } else
        if(c instanceof NullConstant)
        {
            rArray = nullConstantReg;
            iI = nullI;
        } else
        if(c instanceof FloatConstant)
        {
            rArray = floatConstantReg;
            iI = floatI;
        } else
        if(c instanceof IntConstant)
        {
            rArray = intConstantReg;
            iI = intI;
        } else
        if(c instanceof LongConstant)
        {
            rArray = longConstantReg;
            iI = longI;
        } else
        if(c instanceof DoubleConstant)
        {
            rArray = doubleConstantReg;
            iI = doubleI;
        } else
        if(c instanceof StringConstant)
        {
            rArray = stringConstantReg;
            iI = stringI;
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Error. Unknown constant type: '").append(c.getType()).append("'").toString());
        }
        for(boolean inConflict = true; inConflict; inConflict = lockedRegisters.contains(constantRegister))
        {
            if(rArray.size() == 0 || iI.intValue() >= rArray.size())
            {
                rArray.add(new Register(c.getType(), nextRegNum));
                nextRegNum += SootToDexUtils.getDexWords(c.getType());
            }
            constantRegister = ((Register)rArray.get(iI.getAndIncrement())).clone();
        }

        constantV.setDestination(constantRegister);
        c.apply(constantV);
        return constantRegister.clone();
    }

    public void resetImmediateConstantsPool()
    {
        classI = new AtomicInteger(0);
        nullI = new AtomicInteger(0);
        floatI = new AtomicInteger(0);
        intI = new AtomicInteger(0);
        longI = new AtomicInteger(0);
        doubleI = new AtomicInteger(0);
        stringI = new AtomicInteger(0);
    }

    public Map getLocalToRegisterMapping()
    {
        return localToLastRegNum;
    }

    public Register asLocal(Local local)
    {
        Integer oldRegNum = (Integer)localToLastRegNum.get(local);
        Register localRegister;
        if(oldRegNum != null)
        {
            localRegister = new Register(local.getType(), oldRegNum.intValue());
        } else
        {
            localRegister = new Register(local.getType(), nextRegNum);
            localToLastRegNum.put(local, Integer.valueOf(nextRegNum));
            nextRegNum += SootToDexUtils.getDexWords(local.getType());
        }
        return localRegister;
    }

    public void asParameter(SootMethod sm, Local l)
    {
        if(localToLastRegNum.containsKey(l))
            return;
        int paramRegNum = 0;
        boolean found = false;
        if(!sm.isStatic())
            try
            {
                if(sm.getActiveBody().getThisLocal() == l)
                {
                    paramRegNum = 0;
                    found = true;
                }
            }
            catch(RuntimeException runtimeexception) { }
        if(!found)
        {
            int i = 0;
            do
            {
                if(i >= sm.getParameterCount())
                    break;
                if(sm.getActiveBody().getParameterLocal(i) == l)
                {
                    if(!sm.isStatic())
                        paramRegNum++;
                    found = true;
                    break;
                }
                Type paramType = sm.getParameterType(i);
                paramRegNum += SootToDexUtils.getDexWords(paramType);
                i++;
            } while(true);
        }
        if(!found)
        {
            throw new RuntimeException("Parameter local not found");
        } else
        {
            localToLastRegNum.put(l, Integer.valueOf(paramRegNum));
            int wordsforParameters = SootToDexUtils.getDexWords(l.getType());
            nextRegNum = Math.max(nextRegNum + wordsforParameters, paramRegNum + wordsforParameters);
            paramRegCount += wordsforParameters;
            return;
        }
    }

    public Register asImmediate(Value v, ConstantVisitor constantV)
    {
        if(v instanceof Constant)
            return asConstant((Constant)v, constantV);
        if(v instanceof Local)
            return asLocal((Local)v);
        else
            throw new RuntimeException((new StringBuilder()).append("expected Immediate (Constant or Local), but was: ").append(v.getClass()).toString());
    }

    public Register asTmpReg(Type regType)
    {
        int newRegCount = getRegCount();
        if(lastReg == newRegCount)
        {
            return currentLocalRegister;
        } else
        {
            currentLocalRegister = asLocal(new TemporaryRegisterLocal(regType));
            lastReg = newRegCount;
            return currentLocalRegister;
        }
    }

    public void increaseRegCount(int amount)
    {
        nextRegNum += amount;
    }

    public int getParamRegCount()
    {
        return paramRegCount;
    }

    public int getRegCount()
    {
        return nextRegNum;
    }

    public void lockRegister(Register reg)
    {
        lockedRegisters.add(reg);
    }

    private int nextRegNum;
    private Map localToLastRegNum;
    private int paramRegCount;
    private List classConstantReg;
    private List nullConstantReg;
    private List floatConstantReg;
    private List intConstantReg;
    private List longConstantReg;
    private List doubleConstantReg;
    private List stringConstantReg;
    private AtomicInteger classI;
    private AtomicInteger nullI;
    private AtomicInteger floatI;
    private AtomicInteger intI;
    private AtomicInteger longI;
    private AtomicInteger doubleI;
    private AtomicInteger stringI;
    private Set lockedRegisters;
    private int lastReg;
    private Register currentLocalRegister;
}
