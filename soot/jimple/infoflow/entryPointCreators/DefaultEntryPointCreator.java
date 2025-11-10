// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultEntryPointCreator.java

package soot.jimple.infoflow.entryPointCreators;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;
import soot.jimple.toolkits.scalar.NopEliminator;

// Referenced classes of package soot.jimple.infoflow.entryPointCreators:
//            BaseEntryPointCreator

public class DefaultEntryPointCreator extends BaseEntryPointCreator
{

    public DefaultEntryPointCreator(Collection methodsToCall)
    {
        this.methodsToCall = methodsToCall;
        setAllowNonPublicConstructors(true);
    }

    protected SootMethod createDummyMainInternal()
    {
        Map classMap = SootMethodRepresentationParser.v().parseClassNames(methodsToCall, false);
        HashMap localVarsForClasses = new HashMap();
        for(Iterator iterator = classMap.keySet().iterator(); iterator.hasNext();)
        {
            String className = (String)iterator.next();
            SootClass createdClass = Scene.v().forceResolve(className, 3);
            createdClass.setApplicationClass();
            Local localVal = generateClassConstructor(createdClass);
            if(localVal == null)
                logger.warn("Cannot generate constructor for class: {}", createdClass);
            else
                localVarsForClasses.put(className, localVal);
        }

        int conditionCounter = 0;
        Jimple jimple = Jimple.v();
        NopStmt startStmt = jimple.newNopStmt();
        NopStmt endStmt = jimple.newNopStmt();
        Value intCounter = generator.generateLocal(IntType.v());
        body.getUnits().add(startStmt);
        for(Iterator iterator1 = classMap.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            Local classLocal = (Local)localVarsForClasses.get(entry.getKey());
            Iterator iterator2 = ((Set)entry.getValue()).iterator();
            while(iterator2.hasNext()) 
            {
                String method = (String)iterator2.next();
                SootMethodAndClass methodAndClass = SootMethodRepresentationParser.v().parseSootMethodString(method);
                SootMethod currentMethod = findMethod(Scene.v().getSootClass(methodAndClass.getClassName()), methodAndClass.getSubSignature());
                if(currentMethod == null)
                {
                    logger.warn("Entry point not found: {}", method);
                } else
                {
                    soot.jimple.EqExpr cond = jimple.newEqExpr(intCounter, IntConstant.v(conditionCounter));
                    conditionCounter++;
                    NopStmt thenStmt = jimple.newNopStmt();
                    soot.jimple.IfStmt ifStmt = jimple.newIfStmt(cond, thenStmt);
                    body.getUnits().add(ifStmt);
                    buildMethodCall(currentMethod, classLocal);
                    body.getUnits().add(thenStmt);
                }
            }
        }

        body.getUnits().add(endStmt);
        soot.jimple.GotoStmt gotoStart = jimple.newGotoStmt(startStmt);
        body.getUnits().add(gotoStart);
        body.getUnits().add(Jimple.v().newReturnVoidStmt());
        NopEliminator.v().transform(body);
        eliminateSelfLoops();
        return mainMethod;
    }

    public Collection getRequiredClasses()
    {
        return SootMethodRepresentationParser.v().parseClassNames(methodsToCall, false).keySet();
    }

    public Collection getAdditionalMethods()
    {
        return null;
    }

    public Collection getAdditionalFields()
    {
        return null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/entryPointCreators/DefaultEntryPointCreator);
    private final Collection methodsToCall;

}
