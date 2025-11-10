// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleBody.java

package soot.jimple;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.validation.FieldRefValidator;
import soot.jimple.validation.IdentityStatementsValidator;
import soot.jimple.validation.IdentityValidator;
import soot.jimple.validation.InvokeArgumentValidator;
import soot.jimple.validation.JimpleTrapValidator;
import soot.jimple.validation.MethodValidator;
import soot.jimple.validation.NewValidator;
import soot.jimple.validation.ReturnStatementsValidator;
import soot.jimple.validation.TypesValidator;
import soot.options.Options;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

// Referenced classes of package soot.jimple:
//            StmtBody, IdentityStmt, Stmt, Jimple

public class JimpleBody extends StmtBody
{
    private static class LazyValidatorsSingleton
    {

        static final BodyValidator V[] = {
            IdentityStatementsValidator.v(), TypesValidator.v(), ReturnStatementsValidator.v(), InvokeArgumentValidator.v(), FieldRefValidator.v(), NewValidator.v(), JimpleTrapValidator.v(), IdentityValidator.v(), MethodValidator.v()
        };


        private LazyValidatorsSingleton()
        {
        }
    }


    public JimpleBody(SootMethod m)
    {
        super(m);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(getMethod().getName()).append("] Constructing JimpleBody...").toString());
    }

    public JimpleBody()
    {
    }

    public Object clone()
    {
        Body b = new JimpleBody(getMethodUnsafe());
        b.importBodyContentsFrom(this);
        return b;
    }

    public Object clone(boolean noLocalsClone)
    {
        Body b = new JimpleBody(getMethod());
        b.importBodyContentsFrom(this, true);
        return b;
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
        super.validate(exceptionList);
        boolean runAllValidators = Options.v().debug() || Options.v().validate();
        BodyValidator abodyvalidator[] = LazyValidatorsSingleton.V;
        int i = abodyvalidator.length;
        for(int j = 0; j < i; j++)
        {
            BodyValidator validator = abodyvalidator[j];
            if(runAllValidators || validator.isBasicValidator())
                validator.validate(this, exceptionList);
        }

    }

    public void validateIdentityStatements()
    {
        runValidation(IdentityStatementsValidator.v());
    }

    public void insertIdentityStmts()
    {
        insertIdentityStmts(getMethod().getDeclaringClass());
    }

    public void insertIdentityStmts(SootClass declaringClass)
    {
        Jimple jimple = Jimple.v();
        PatchingChain unitChain = getUnits();
        Chain localChain = getLocals();
        Unit lastUnit = null;
        if(!getMethod().isStatic())
        {
            if(declaringClass == null)
                throw new IllegalArgumentException(String.format("No declaring class given for method %s", new Object[] {
                    method.getSubSignature()
                }));
            Local l = jimple.newLocal("this", RefType.v(declaringClass));
            Stmt s = jimple.newIdentityStmt(l, jimple.newThisRef((RefType)l.getType()));
            localChain.add(l);
            unitChain.addFirst(s);
            lastUnit = s;
        }
        int i = 0;
        for(Iterator iterator = getMethod().getParameterTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            Local l = jimple.newLocal((new StringBuilder()).append("parameter").append(i).toString(), t);
            Stmt s = jimple.newIdentityStmt(l, jimple.newParameterRef(l.getType(), i));
            localChain.add(l);
            if(lastUnit == null)
                unitChain.addFirst(s);
            else
                unitChain.insertAfter(s, lastUnit);
            lastUnit = s;
            i++;
        }

    }

    public Stmt getFirstNonIdentityStmt()
    {
        Unit r = null;
        Iterator iterator = getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            r = u;
        } while(r instanceof IdentityStmt);
        if(r == null)
            throw new RuntimeException("no non-id statements!");
        else
            return (Stmt)r;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/JimpleBody);

}
