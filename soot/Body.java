// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Body.java

package soot;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.IdentityStmt;
import soot.jimple.ParameterRef;
import soot.jimple.ThisRef;
import soot.options.Options;
import soot.tagkit.AbstractHost;
import soot.tagkit.CodeAttribute;
import soot.tagkit.Tag;
import soot.util.Chain;
import soot.util.EscapedWriter;
import soot.util.HashChain;
import soot.validation.BodyValidator;
import soot.validation.CheckEscapingValidator;
import soot.validation.CheckInitValidator;
import soot.validation.CheckTypesValidator;
import soot.validation.CheckVoidLocalesValidator;
import soot.validation.LocalsValidator;
import soot.validation.TrapsValidator;
import soot.validation.UnitBoxesValidator;
import soot.validation.UsesValidator;
import soot.validation.ValidationException;
import soot.validation.ValueBoxesValidator;

// Referenced classes of package soot:
//            UnitPatchingChain, Unit, Trap, Local, 
//            UnitBox, ValueBox, Value, SootMethod, 
//            Printer

public abstract class Body extends AbstractHost
    implements Serializable
{
    private static class LazyValidatorsSingleton
    {

        static final BodyValidator V[] = {
            LocalsValidator.v(), TrapsValidator.v(), UnitBoxesValidator.v(), UsesValidator.v(), ValueBoxesValidator.v(), CheckTypesValidator.v(), CheckVoidLocalesValidator.v(), CheckEscapingValidator.v()
        };


        private LazyValidatorsSingleton()
        {
        }
    }


    public Object clone()
    {
        return clone(true);
    }

    public abstract Object clone(boolean flag);

    protected Body(SootMethod m)
    {
        method = null;
        localChain = new HashChain();
        trapChain = new HashChain();
        unitChain = new UnitPatchingChain(new HashChain());
        method = m;
    }

    protected Body()
    {
        method = null;
        localChain = new HashChain();
        trapChain = new HashChain();
        unitChain = new UnitPatchingChain(new HashChain());
    }

    public SootMethod getMethod()
    {
        if(method == null)
            throw new RuntimeException("no method associated w/ body");
        else
            return method;
    }

    public SootMethod getMethodUnsafe()
    {
        return method;
    }

    public void setMethod(SootMethod method)
    {
        this.method = method;
    }

    public int getLocalCount()
    {
        return localChain.size();
    }

    public Map importBodyContentsFrom(Body b)
    {
        return importBodyContentsFrom(b, false);
    }

    public Map importBodyContentsFrom(Body b, boolean noLocalsClone)
    {
        HashMap bindings = new HashMap();
        Unit original;
        Unit copy;
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext(); bindings.put(original, copy))
        {
            original = (Unit)iterator.next();
            copy = (Unit)original.clone();
            copy.addAllTagsOf(original);
            unitChain.addLast(copy);
        }

        Trap original;
        Trap copy;
        for(Iterator iterator1 = b.getTraps().iterator(); iterator1.hasNext(); bindings.put(original, copy))
        {
            original = (Trap)iterator1.next();
            copy = (Trap)original.clone();
            trapChain.addLast(copy);
        }

        if(!noLocalsClone)
        {
            Local original;
            Local copy;
            for(Iterator iterator2 = b.getLocals().iterator(); iterator2.hasNext(); bindings.put(original, copy))
            {
                original = (Local)iterator2.next();
                copy = (Local)original.clone();
                localChain.addLast(copy);
            }

        } else
        {
            localChain.addAll(b.getLocals());
        }
        Iterator iterator3 = getAllUnitBoxes().iterator();
        do
        {
            if(!iterator3.hasNext())
                break;
            UnitBox box = (UnitBox)iterator3.next();
            Unit newObject = (Unit)bindings.get(box.getUnit());
            if(newObject != null)
                box.setUnit(newObject);
        } while(true);
        if(!noLocalsClone)
        {
            Iterator iterator4 = getUseBoxes().iterator();
            do
            {
                if(!iterator4.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator4.next();
                Value val = vb.getValue();
                if(val instanceof Local)
                    vb.setValue((Value)bindings.get(val));
            } while(true);
            iterator4 = getDefBoxes().iterator();
            do
            {
                if(!iterator4.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator4.next();
                Value val = vb.getValue();
                if(val instanceof Local)
                    vb.setValue((Value)bindings.get(val));
            } while(true);
        }
        return bindings;
    }

    protected void runValidation(BodyValidator validator)
    {
        List exceptionList = new ArrayList();
        validator.validate(this, exceptionList);
        if(!exceptionList.isEmpty())
            throw (ValidationException)exceptionList.get(0);
        else
            return;
    }

    public void validate()
    {
        List exceptionList = new ArrayList();
        validate(exceptionList);
        if(!exceptionList.isEmpty())
            throw (ValidationException)exceptionList.get(0);
        else
            return;
    }

    public void validate(List exceptionList)
    {
        boolean runAllValidators = Options.v().debug() || Options.v().validate();
        BodyValidator abodyvalidator[] = LazyValidatorsSingleton.V;
        int i = abodyvalidator.length;
        for(int j = 0; j < i; j++)
        {
            BodyValidator validator = abodyvalidator[j];
            if(validator.isBasicValidator() || runAllValidators)
                validator.validate(this, exceptionList);
        }

    }

    public void validateValueBoxes()
    {
        runValidation(ValueBoxesValidator.v());
    }

    public void validateLocals()
    {
        runValidation(LocalsValidator.v());
    }

    public void validateTraps()
    {
        runValidation(TrapsValidator.v());
    }

    public void validateUnitBoxes()
    {
        runValidation(UnitBoxesValidator.v());
    }

    public void validateUses()
    {
        runValidation(UsesValidator.v());
    }

    public void checkInit()
    {
        runValidation(CheckInitValidator.v());
    }

    public Chain getLocals()
    {
        return localChain;
    }

    public Chain getTraps()
    {
        return trapChain;
    }

    public Unit getThisUnit()
    {
        for(Iterator iterator = getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if((u instanceof IdentityStmt) && (((IdentityStmt)u).getRightOp() instanceof ThisRef))
                return u;
        }

        throw new RuntimeException((new StringBuilder()).append("couldn't find this-assignment! in ").append(getMethod()).toString());
    }

    public Local getThisLocal()
    {
        return (Local)(Local)((IdentityStmt)getThisUnit()).getLeftOp();
    }

    public Local getParameterLocal(int i)
    {
        for(Iterator iterator = getUnits().iterator(); iterator.hasNext();)
        {
            Unit s = (Unit)iterator.next();
            if(s instanceof IdentityStmt)
            {
                IdentityStmt is = (IdentityStmt)s;
                Value rightOp = is.getRightOp();
                if(rightOp instanceof ParameterRef)
                {
                    ParameterRef pr = (ParameterRef)rightOp;
                    if(pr.getIndex() == i)
                        return (Local)is.getLeftOp();
                }
            }
        }

        throw new RuntimeException((new StringBuilder()).append("couldn't find parameterref").append(i).append(" in ").append(getMethod()).toString());
    }

    public List getParameterLocals()
    {
        int numParams = getMethod().getParameterCount();
        Local res[] = new Local[numParams];
        int numFound = 0;
        Iterator iterator = getUnits().iterator();
label0:
        do
        {
            IdentityStmt is;
            Value rightOp;
            do
            {
                Unit u;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    u = (Unit)iterator.next();
                } while(!(u instanceof IdentityStmt));
                is = (IdentityStmt)u;
                rightOp = is.getRightOp();
            } while(!(rightOp instanceof ParameterRef));
            int idx = ((ParameterRef)rightOp).getIndex();
            if(res[idx] != null)
                throw new RuntimeException((new StringBuilder()).append("duplicate parameterref").append(idx).append(" in ").append(getMethod()).toString());
            res[idx] = (Local)is.getLeftOp();
        } while(++numFound < numParams);
        if(numFound != numParams)
        {
            for(int i = 0; i < numParams; i++)
                if(res[i] == null)
                    throw new RuntimeException((new StringBuilder()).append("couldn't find parameterref").append(i).append(" in ").append(getMethod()).toString());

            throw new RuntimeException((new StringBuilder()).append("couldn't find parameterref? in ").append(getMethod()).toString());
        } else
        {
            return Arrays.asList(res);
        }
    }

    public List getParameterRefs()
    {
        int numParams = getMethod().getParameterCount();
        Value res[] = new Value[numParams];
        int numFound = 0;
        Iterator iterator = getUnits().iterator();
label0:
        do
        {
            Value rightOp;
            do
            {
                Unit u;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    u = (Unit)iterator.next();
                } while(!(u instanceof IdentityStmt));
                rightOp = ((IdentityStmt)u).getRightOp();
            } while(!(rightOp instanceof ParameterRef));
            ParameterRef pr = (ParameterRef)rightOp;
            int idx = pr.getIndex();
            if(res[idx] != null)
                throw new RuntimeException((new StringBuilder()).append("duplicate parameterref").append(idx).append(" in ").append(getMethod()).toString());
            res[idx] = pr;
        } while(++numFound < numParams);
        return Arrays.asList(res);
    }

    public UnitPatchingChain getUnits()
    {
        return unitChain;
    }

    public List getAllUnitBoxes()
    {
        ArrayList unitBoxList = new ArrayList();
        Unit item;
        for(Iterator iterator = unitChain.iterator(); iterator.hasNext(); unitBoxList.addAll(item.getUnitBoxes()))
            item = (Unit)iterator.next();

        Trap item;
        for(Iterator iterator1 = trapChain.iterator(); iterator1.hasNext(); unitBoxList.addAll(item.getUnitBoxes()))
            item = (Trap)iterator1.next();

        Iterator iterator2 = getTags().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Tag t = (Tag)iterator2.next();
            if(t instanceof CodeAttribute)
                unitBoxList.addAll(((CodeAttribute)t).getUnitBoxes());
        } while(true);
        return unitBoxList;
    }

    public List getUnitBoxes(boolean branchTarget)
    {
        ArrayList unitBoxList = new ArrayList();
        Iterator iterator = unitChain.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit item = (Unit)iterator.next();
            if(item.branches() == branchTarget)
                unitBoxList.addAll(item.getUnitBoxes());
        } while(true);
        Trap item;
        for(iterator = trapChain.iterator(); iterator.hasNext(); unitBoxList.addAll(item.getUnitBoxes()))
            item = (Trap)iterator.next();

        iterator = getTags().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Tag t = (Tag)iterator.next();
            if(t instanceof CodeAttribute)
                unitBoxList.addAll(((CodeAttribute)t).getUnitBoxes());
        } while(true);
        return unitBoxList;
    }

    public List getUseBoxes()
    {
        ArrayList useBoxList = new ArrayList();
        Unit item;
        for(Iterator iterator = unitChain.iterator(); iterator.hasNext(); useBoxList.addAll(item.getUseBoxes()))
            item = (Unit)iterator.next();

        return useBoxList;
    }

    public List getDefBoxes()
    {
        ArrayList defBoxList = new ArrayList();
        Unit item;
        for(Iterator iterator = unitChain.iterator(); iterator.hasNext(); defBoxList.addAll(item.getDefBoxes()))
            item = (Unit)iterator.next();

        return defBoxList;
    }

    public List getUseAndDefBoxes()
    {
        ArrayList useAndDefBoxList = new ArrayList();
        Unit item;
        for(Iterator iterator = unitChain.iterator(); iterator.hasNext(); useAndDefBoxList.addAll(item.getDefBoxes()))
        {
            item = (Unit)iterator.next();
            useAndDefBoxList.addAll(item.getUseBoxes());
        }

        return useAndDefBoxList;
    }

    public String toString()
    {
        ByteArrayOutputStream streamOut = new ByteArrayOutputStream();
        PrintWriter writerOut;
        Throwable throwable;
        writerOut = new PrintWriter(new EscapedWriter(new OutputStreamWriter(streamOut)));
        throwable = null;
        try
        {
            Printer.v().printTo(this, writerOut);
            writerOut.flush();
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(writerOut != null)
            if(throwable != null)
                try
                {
                    writerOut.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                writerOut.close();
        break MISSING_BLOCK_LABEL_138;
        Exception exception;
        exception;
        if(writerOut != null)
            if(throwable != null)
                try
                {
                    writerOut.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                writerOut.close();
        throw exception;
        RuntimeException e;
        e;
        logger.error(e.getMessage(), e);
        return streamOut.toString();
    }

    public long getModificationCount()
    {
        return localChain.getModificationCount() + unitChain.getModificationCount() + trapChain.getModificationCount();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/Body);
    protected transient SootMethod method;
    protected Chain localChain;
    protected Chain trapChain;
    protected UnitPatchingChain unitChain;

}
