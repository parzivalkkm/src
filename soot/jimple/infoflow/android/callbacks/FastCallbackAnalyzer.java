// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastCallbackAnalyzer.java

package soot.jimple.infoflow.android.callbacks;

import java.io.IOException;
import java.util.*;
import org.slf4j.Logger;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.values.IValueProvider;
import soot.util.Chain;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.callbacks:
//            AbstractCallbackAnalyzer

public class FastCallbackAnalyzer extends AbstractCallbackAnalyzer
{

    public FastCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses)
        throws IOException
    {
        super(config, entryPointClasses);
    }

    public FastCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses, String callbackFile)
        throws IOException
    {
        super(config, entryPointClasses, callbackFile);
    }

    public FastCallbackAnalyzer(InfoflowAndroidConfiguration config, Set entryPointClasses, Set androidCallbacks)
        throws IOException
    {
        super(config, entryPointClasses, androidCallbacks);
    }

    public void collectCallbackMethods()
    {
        super.collectCallbackMethods();
        logger.info("Collecting callbacks in FAST mode...");
        findClassLayoutMappings();
        Iterator iterator = Scene.v().getApplicationClasses().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass sc = (SootClass)iterator.next();
            if(sc.isConcrete())
            {
                Iterator iterator1 = sc.getMethods().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    SootMethod sm = (SootMethod)iterator1.next();
                    if(sm.isConcrete())
                    {
                        analyzeMethodForCallbackRegistrations(null, sm);
                        analyzeMethodForDynamicBroadcastReceiver(sm);
                        analyzeMethodForServiceConnection(sm);
                    }
                } while(true);
                analyzeMethodOverrideCallbacks(sc);
            }
        } while(true);
    }

    private void findClassLayoutMappings()
    {
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            if(sc.isConcrete())
            {
                Iterator iterator1 = sc.getMethods().iterator();
                while(iterator1.hasNext()) 
                {
                    SootMethod sm = (SootMethod)iterator1.next();
                    if(sm.isConcrete())
                    {
                        Iterator iterator2 = sm.retrieveActiveBody().getUnits().iterator();
                        while(iterator2.hasNext()) 
                        {
                            Unit u = (Unit)iterator2.next();
                            if(u instanceof Stmt)
                            {
                                Stmt stmt = (Stmt)u;
                                if(stmt.containsInvokeExpr())
                                {
                                    InvokeExpr inv = stmt.getInvokeExpr();
                                    if(invokesSetContentView(inv))
                                    {
                                        Iterator iterator3 = inv.getArgs().iterator();
                                        while(iterator3.hasNext()) 
                                        {
                                            Value val = (Value)iterator3.next();
                                            Integer intValue = (Integer)valueProvider.getValue(sm, stmt, val, java/lang/Integer);
                                            if(intValue != null)
                                                layoutClasses.put(sm.getDeclaringClass(), intValue);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    public void excludeEntryPoint(SootClass sootclass)
    {
    }
}
