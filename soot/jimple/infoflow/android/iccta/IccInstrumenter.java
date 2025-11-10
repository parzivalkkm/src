// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IccInstrumenter.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.components.ComponentEntryPointCollection;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.infoflow.handlers.PreAnalysisHandler;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            Ic3Provider, IccRedirectionCreator, IccLink, MessageHandler

public class IccInstrumenter
    implements PreAnalysisHandler
{

    public IccInstrumenter(String iccModel, SootClass dummyMainClass, ComponentEntryPointCollection componentToEntryPoint)
    {
        redirectionCreator = null;
        this.iccModel = iccModel;
        this.dummyMainClass = dummyMainClass;
        this.componentToEntryPoint = componentToEntryPoint;
    }

    public void onBeforeCallgraphConstruction()
    {
        logger.info("[IccTA] Launching IccTA Transformer...");
        logger.info("[IccTA] Loading the ICC Model...");
        Ic3Provider provider = new Ic3Provider(iccModel);
        List iccLinks = provider.getIccLinks();
        logger.info("[IccTA] ...End Loading the ICC Model");
        if(redirectionCreator == null)
            redirectionCreator = new IccRedirectionCreator(dummyMainClass, componentToEntryPoint);
        else
            redirectionCreator.undoInstrumentation();
        logger.info("[IccTA] Lauching ICC Redirection Creation...");
        Iterator iterator = iccLinks.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IccLink link = (IccLink)iterator.next();
            if(link.fromU != null)
                redirectionCreator.redirectToDestination(link);
        } while(true);
        undoInstrumentation();
        instrumentMessenger();
        processedMethods.clear();
        logger.info("[IccTA] ...End ICC Redirection Creation");
    }

    protected void undoInstrumentation()
    {
        for(Iterator iterator = instrumentedUnits.keySet().iterator(); iterator.hasNext();)
        {
            Body body = (Body)iterator.next();
            Iterator iterator1 = instrumentedUnits.get(body).iterator();
            while(iterator1.hasNext()) 
            {
                Unit u = (Unit)iterator1.next();
                body.getUnits().remove(u);
            }
        }

        instrumentedUnits.clear();
    }

    protected void instrumentMessenger()
    {
        logger.info("Launching Messenger Transformer...");
        Chain applicationClasses = Scene.v().getApplicationClasses();
        for(Iterator iter = applicationClasses.snapshotIterator(); iter.hasNext();)
        {
            SootClass sootClass = (SootClass)iter.next();
            List methodCopyList = new ArrayList(sootClass.getMethods());
            Iterator iterator = methodCopyList.iterator();
            while(iterator.hasNext()) 
            {
                SootMethod sootMethod = (SootMethod)iterator.next();
                if(sootMethod.isConcrete())
                {
                    Body body = sootMethod.retrieveActiveBody();
                    LocalGenerator lg = Scene.v().createLocalGenerator(body);
                    if(processedMethods.add(sootMethod))
                    {
                        Iterator unitIter = body.getUnits().snapshotIterator();
                        do
                        {
                            if(!unitIter.hasNext())
                                break;
                            Stmt stmt = (Stmt)unitIter.next();
                            if(stmt.containsInvokeExpr())
                            {
                                SootMethod callee = stmt.getInvokeExpr().getMethod();
                                if(callee == smMessengerSend)
                                {
                                    Set handlers = MessageHandler.v().getAllHandlers();
                                    Iterator iterator1 = handlers.iterator();
                                    while(iterator1.hasNext()) 
                                    {
                                        SootClass handler = (SootClass)iterator1.next();
                                        soot.Local handlerLocal = lg.generateLocal(handler.getType());
                                        Unit newU = Jimple.v().newAssignStmt(handlerLocal, Jimple.v().newNewExpr(handler.getType()));
                                        newU.addTag(SimulatedCodeElementTag.TAG);
                                        body.getUnits().insertAfter(newU, stmt);
                                        instrumentedUnits.put(body, newU);
                                        SootMethod initMethod = handler.getMethod("void <init>()");
                                        Unit initU = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(handlerLocal, initMethod.makeRef()));
                                        initU.addTag(SimulatedCodeElementTag.TAG);
                                        body.getUnits().insertAfter(initU, newU);
                                        instrumentedUnits.put(body, initU);
                                        SootMethod hmMethod = handler.getMethod("void handleMessage(android.os.Message)");
                                        Unit callHMU = Jimple.v().newInvokeStmt(Jimple.v().newVirtualInvokeExpr(handlerLocal, hmMethod.makeRef(), stmt.getInvokeExpr().getArg(0)));
                                        callHMU.addTag(SimulatedCodeElementTag.TAG);
                                        body.getUnits().insertAfter(callHMU, initU);
                                        instrumentedUnits.put(body, callHMU);
                                    }
                                }
                            }
                        } while(true);
                        body.validate();
                    }
                }
            }
        }

    }

    public void onAfterCallgraphConstruction()
    {
    }

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final String iccModel;
    protected final SootClass dummyMainClass;
    protected final ComponentEntryPointCollection componentToEntryPoint;
    protected IccRedirectionCreator redirectionCreator;
    protected final SootMethod smMessengerSend = Scene.v().grabMethod("<android.os.Messenger: void send(android.os.Message)>");
    protected final Set processedMethods = new HashSet();
    protected final MultiMap instrumentedUnits = new HashMultiMap();
}
