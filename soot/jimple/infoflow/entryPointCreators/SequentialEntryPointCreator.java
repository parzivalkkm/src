// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequentialEntryPointCreator.java

package soot.jimple.infoflow.entryPointCreators;

import java.util.*;
import org.slf4j.Logger;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;

// Referenced classes of package soot.jimple.infoflow.entryPointCreators:
//            BaseEntryPointCreator

public class SequentialEntryPointCreator extends BaseEntryPointCreator
{

    public SequentialEntryPointCreator(Collection methodsToCall)
    {
        this.methodsToCall = methodsToCall;
        setAllowNonPublicConstructors(true);
    }

    public Collection getRequiredClasses()
    {
        return SootMethodRepresentationParser.v().parseClassNames(methodsToCall, false).keySet();
    }

    protected SootMethod createDummyMainInternal()
    {
        Map classMap = SootMethodRepresentationParser.v().parseClassNames(methodsToCall, false);
        for(Iterator iterator = classMap.keySet().iterator(); iterator.hasNext();)
        {
            String className = (String)iterator.next();
            SootClass createdClass = Scene.v().forceResolve(className, 3);
            createdClass.setApplicationClass();
            Local localVal = generateClassConstructor(createdClass);
            if(localVal == null)
            {
                logger.warn("Cannot generate constructor for class: {}", createdClass);
            } else
            {
                Iterator iterator1 = ((Set)classMap.get(className)).iterator();
                while(iterator1.hasNext()) 
                {
                    String method = (String)iterator1.next();
                    SootMethodAndClass methodAndClass = SootMethodRepresentationParser.v().parseSootMethodString(method);
                    SootMethod methodToInvoke = findMethod(Scene.v().getSootClass(methodAndClass.getClassName()), methodAndClass.getSubSignature());
                    if(methodToInvoke == null)
                        logger.warn("Method %s not found, skipping", methodAndClass);
                    else
                    if(methodToInvoke.isConcrete() && !methodToInvoke.isConstructor())
                    {
                        methodToInvoke.retrieveActiveBody();
                        buildMethodCall(methodToInvoke, localVal);
                    }
                }
            }
        }

        body.getUnits().add(Jimple.v().newReturnVoidStmt());
        return mainMethod;
    }

    public Collection getAdditionalMethods()
    {
        return null;
    }

    public Collection getAdditionalFields()
    {
        return null;
    }

    private final Collection methodsToCall;
}
