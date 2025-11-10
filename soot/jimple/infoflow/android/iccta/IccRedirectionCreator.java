// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IccRedirectionCreator.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.components.*;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.tagkit.Tag;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            IccLink

public class IccRedirectionCreator
{
    public static interface IRedirectorCallInserted
    {

        public abstract void onRedirectorCallInserted(IccLink icclink, Stmt stmt, SootMethod sootmethod);
    }


    public IccRedirectionCreator(SootClass dummyMainClass, ComponentEntryPointCollection componentToEntryPoint)
    {
        instrumentationCallback = null;
        this.componentToEntryPoint = componentToEntryPoint;
        this.dummyMainClass = dummyMainClass;
    }

    public void redirectToDestination(IccLink link)
    {
        if(link.getDestinationC().isPhantom())
            return;
        if(SystemClassHandler.v().isClassInSystemPackage(link.getFromSM().getDeclaringClass().getName()))
            return;
        SootMethod redirectSM = getRedirectMethod(link);
        if(redirectSM == null)
        {
            return;
        } else
        {
            insertRedirectMethodCallAfterIccMethod(link, redirectSM);
            return;
        }
    }

    protected SootMethod getRedirectMethod(IccLink link)
    {
        SootClass instrumentedDestinationSC = link.getDestinationC();
        if(!componentToEntryPoint.hasEntryPointForComponent(instrumentedDestinationSC))
            return null;
        SootMethod redirectMethod = (SootMethod)source2RedirectMethod.get(link.toString());
        if(redirectMethod == null)
        {
            String source = link.toString();
            Stmt stmt = (Stmt)link.getFromU();
            if(stmt.containsInvokeExpr())
                if(stmt.getInvokeExpr().getMethod().getName().equals("startActivityForResult"))
                {
                    Value expr = stmt.getInvokeExprBox().getValue();
                    if(expr instanceof InstanceInvokeExpr)
                    {
                        InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)expr;
                        Type tp = iiexpr.getBase().getType();
                        if(tp instanceof RefType)
                        {
                            RefType rt = (RefType)tp;
                            redirectMethod = generateRedirectMethodForStartActivityForResult(rt.getSootClass(), instrumentedDestinationSC);
                            if(redirectMethod == null)
                                return null;
                        }
                    }
                } else
                if(stmt.getInvokeExpr().getMethod().getName().equals("bindService"))
                {
                    Value v = stmt.getInvokeExpr().getArg(1);
                    if(v.getType() instanceof RefType)
                    {
                        RefType rt = (RefType)v.getType();
                        redirectMethod = generateRedirectMethodForBindService(rt.getSootClass(), instrumentedDestinationSC);
                        if(redirectMethod == null)
                            return null;
                    }
                } else
                {
                    redirectMethod = generateRedirectMethod(instrumentedDestinationSC);
                    if(redirectMethod == null)
                        return null;
                }
            if(redirectMethod == null)
                throw new RuntimeException((new StringBuilder()).append("Wrong IccLink [").append(link.toString()).append("]").toString());
            source2RedirectMethod.put(source, redirectMethod);
        }
        return redirectMethod;
    }

    protected SootMethod generateRedirectMethodForStartActivityForResult(SootClass originActivity, SootClass destComp)
    {
        String newSM_name = (new StringBuilder()).append("redirector").append(num++).toString();
        List newSM_parameters = new ArrayList();
        newSM_parameters.add(originActivity.getType());
        newSM_parameters.add(INTENT_TYPE);
        SootMethod newSM = Scene.v().makeSootMethod(newSM_name, newSM_parameters, VoidType.v(), 9);
        dummyMainClass.addMethod(newSM);
        JimpleBody b = Jimple.v().newBody(newSM);
        newSM.setActiveBody(b);
        newSM.addTag(SimulatedCodeElementTag.TAG);
        LocalGenerator lg = Scene.v().createLocalGenerator(b);
        Local originActivityParameterLocal = lg.generateLocal(originActivity.getType());
        Unit originActivityParameterU = Jimple.v().newIdentityStmt(originActivityParameterLocal, Jimple.v().newParameterRef(originActivity.getType(), 0));
        b.getUnits().add(originActivityParameterU);
        Local intentParameterLocal = lg.generateLocal(INTENT_TYPE);
        b.getUnits().add(Jimple.v().newIdentityStmt(intentParameterLocal, Jimple.v().newParameterRef(INTENT_TYPE, 1)));
        Local componentLocal = lg.generateLocal(destComp.getType());
        ActivityEntryPointInfo entryPointInfo = (ActivityEntryPointInfo)componentToEntryPoint.get(destComp);
        SootMethod targetDummyMain = componentToEntryPoint.getEntryPoint(destComp);
        if(targetDummyMain == null)
            throw new RuntimeException(String.format("Destination component %s has no dummy main method", new Object[] {
                destComp.getName()
            }));
        b.getUnits().add(Jimple.v().newAssignStmt(componentLocal, Jimple.v().newStaticInvokeExpr(targetDummyMain.makeRef(), Collections.singletonList(intentParameterLocal))));
        Local arIntentLocal = lg.generateLocal(INTENT_TYPE);
        b.getUnits().add(Jimple.v().newAssignStmt(arIntentLocal, Jimple.v().newInstanceFieldRef(componentLocal, entryPointInfo.getResultIntentField().makeRef())));
        SootMethod method = originActivity.getMethodUnsafe("void onActivityResult(int,int,android.content.Intent)");
        if(method != null)
        {
            List args = new ArrayList();
            args.add(IntConstant.v(-1));
            args.add(IntConstant.v(-1));
            args.add(arIntentLocal);
            b.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newVirtualInvokeExpr(originActivityParameterLocal, method.makeRef(), args)));
        }
        b.getUnits().add(Jimple.v().newReturnVoidStmt());
        return newSM;
    }

    protected SootMethod generateRedirectMethod(SootClass wrapper)
    {
        SootMethod targetDummyMain = componentToEntryPoint.getEntryPoint(wrapper);
        if(targetDummyMain == null)
        {
            logger.warn("Destination component {} has no dummy main method", wrapper.getName());
            return null;
        } else
        {
            String newSM_name = (new StringBuilder()).append("redirector").append(num++).toString();
            SootMethod newSM = Scene.v().makeSootMethod(newSM_name, Collections.singletonList(INTENT_TYPE), VoidType.v(), 9);
            newSM.addTag(SimulatedCodeElementTag.TAG);
            dummyMainClass.addMethod(newSM);
            JimpleBody b = Jimple.v().newBody(newSM);
            newSM.setActiveBody(b);
            LocalGenerator lg = Scene.v().createLocalGenerator(b);
            Local intentParameterLocal = lg.generateLocal(INTENT_TYPE);
            b.getUnits().add(Jimple.v().newIdentityStmt(intentParameterLocal, Jimple.v().newParameterRef(INTENT_TYPE, 0)));
            b.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(targetDummyMain.makeRef(), Collections.singletonList(intentParameterLocal))));
            b.getUnits().add(Jimple.v().newReturnVoidStmt());
            return newSM;
        }
    }

    protected SootMethod generateRedirectMethodForStartActivity(SootClass wrapper)
    {
        SootMethod targetDummyMain = componentToEntryPoint.getEntryPoint(wrapper);
        if(targetDummyMain == null)
        {
            logger.warn("Destination component {} has no dummy main method", wrapper.getName());
            return null;
        } else
        {
            String newSM_name = (new StringBuilder()).append("redirector").append(num++).toString();
            SootMethod newSM = Scene.v().makeSootMethod(newSM_name, Collections.singletonList(INTENT_TYPE), VoidType.v(), 9);
            newSM.addTag(SimulatedCodeElementTag.TAG);
            dummyMainClass.addMethod(newSM);
            JimpleBody b = Jimple.v().newBody(newSM);
            newSM.setActiveBody(b);
            LocalGenerator lg = Scene.v().createLocalGenerator(b);
            Local intentParameterLocal = lg.generateLocal(INTENT_TYPE);
            b.getUnits().add(Jimple.v().newIdentityStmt(intentParameterLocal, Jimple.v().newParameterRef(INTENT_TYPE, 0)));
            b.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(targetDummyMain.makeRef(), Collections.singletonList(intentParameterLocal))));
            b.getUnits().add(Jimple.v().newReturnVoidStmt());
            return newSM;
        }
    }

    protected SootMethod generateRedirectMethodForBindService(SootClass serviceConnection, SootClass destComp)
    {
        ServiceEntryPointInfo entryPointInfo = (ServiceEntryPointInfo)componentToEntryPoint.get(destComp);
        if(entryPointInfo == null)
        {
            logger.warn("Destination component {} has no dummy main method", destComp.getName());
            return null;
        }
        SootMethod targetDummyMain = entryPointInfo.getEntryPoint();
        if(targetDummyMain == null)
        {
            logger.warn("Destination component {} has no dummy main method", destComp.getName());
            return null;
        }
        String newSM_name = (new StringBuilder()).append("redirector").append(num++).toString();
        List newSM_parameters = new ArrayList();
        newSM_parameters.add(serviceConnection.getType());
        newSM_parameters.add(INTENT_TYPE);
        SootMethod newSM = Scene.v().makeSootMethod(newSM_name, newSM_parameters, VoidType.v(), 9);
        newSM.addTag(SimulatedCodeElementTag.TAG);
        dummyMainClass.addMethod(newSM);
        JimpleBody b = Jimple.v().newBody(newSM);
        newSM.setActiveBody(b);
        LocalGenerator lg = Scene.v().createLocalGenerator(b);
        Local originActivityParameterLocal = lg.generateLocal(serviceConnection.getType());
        b.getUnits().add(Jimple.v().newIdentityStmt(originActivityParameterLocal, Jimple.v().newParameterRef(serviceConnection.getType(), 0)));
        Local intentParameterLocal = lg.generateLocal(INTENT_TYPE);
        b.getUnits().add(Jimple.v().newIdentityStmt(intentParameterLocal, Jimple.v().newParameterRef(INTENT_TYPE, 1)));
        Local componentLocal = lg.generateLocal(destComp.getType());
        b.getUnits().add(Jimple.v().newAssignStmt(componentLocal, Jimple.v().newStaticInvokeExpr(targetDummyMain.makeRef(), Collections.singletonList(intentParameterLocal))));
        Local ibinderLocal = lg.generateLocal(IBINDER_TYPE);
        b.getUnits().add(Jimple.v().newAssignStmt(ibinderLocal, Jimple.v().newInstanceFieldRef(componentLocal, entryPointInfo.getBinderField().makeRef())));
        List paramTypes = new ArrayList();
        paramTypes.add(RefType.v("android.content.ComponentName"));
        paramTypes.add(RefType.v("android.os.IBinder"));
        SootMethod method = serviceConnection.getMethod("onServiceConnected", paramTypes);
        Local iLocal1 = lg.generateLocal(RefType.v("android.content.ComponentName"));
        b.getUnits().add(Jimple.v().newAssignStmt(iLocal1, NullConstant.v()));
        List args = new ArrayList();
        args.add(iLocal1);
        args.add(ibinderLocal);
        SootClass sc = Scene.v().getSootClass(originActivityParameterLocal.getType().toString());
        InvokeExpr invoke;
        if(sc.isInterface())
            invoke = Jimple.v().newInterfaceInvokeExpr(originActivityParameterLocal, method.makeRef(), args);
        else
            invoke = Jimple.v().newVirtualInvokeExpr(originActivityParameterLocal, method.makeRef(), args);
        b.getUnits().add(Jimple.v().newInvokeStmt(invoke));
        b.getUnits().add(Jimple.v().newReturnVoidStmt());
        return newSM;
    }

    protected SootMethod generateRedirectMethodForContentProvider(Stmt iccStmt, SootClass destProvider)
    {
        SootMethod iccMethod = iccStmt.getInvokeExpr().getMethod();
        String newSM_name = (new StringBuilder()).append("redirector").append(num++).toString();
        SootMethod newSM = Scene.v().makeSootMethod(newSM_name, iccMethod.getParameterTypes(), iccMethod.getReturnType(), 9);
        newSM.addTag(SimulatedCodeElementTag.TAG);
        dummyMainClass.addMethod(newSM);
        JimpleBody b = Jimple.v().newBody(newSM);
        newSM.setActiveBody(b);
        LocalGenerator lg = Scene.v().createLocalGenerator(b);
        List locals = new ArrayList();
        for(int i = 0; i < iccMethod.getParameterCount(); i++)
        {
            Type type = iccMethod.getParameterType(i);
            Local local = lg.generateLocal(type);
            locals.add(local);
            b.getUnits().add(Jimple.v().newIdentityStmt(local, Jimple.v().newParameterRef(type, i)));
        }

        Local al = lg.generateLocal(destProvider.getType());
        b.getUnits().add(Jimple.v().newAssignStmt(al, Jimple.v().newNewExpr(destProvider.getType())));
        List parameters = new ArrayList();
        List args = new ArrayList();
        SootMethod method = destProvider.getMethod("<init>", parameters, VoidType.v());
        b.getUnits().add(Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(al, method.makeRef(), args)));
        Local rtLocal = lg.generateLocal(iccMethod.getReturnType());
        parameters = iccMethod.getParameterTypes();
        method = destProvider.getMethodByName(iccMethod.getName());
        InvokeExpr invoke = Jimple.v().newVirtualInvokeExpr(al, method.makeRef(), locals);
        b.getUnits().add(Jimple.v().newAssignStmt(rtLocal, invoke));
        b.getUnits().add(Jimple.v().newReturnStmt(rtLocal));
        return newSM;
    }

    protected void insertRedirectMethodCallAfterIccMethod(IccLink link, SootMethod redirectMethod)
    {
        Stmt fromStmt = (Stmt)link.getFromU();
        if(fromStmt == null || !fromStmt.containsInvokeExpr())
            return;
        SootMethod callee = fromStmt.getInvokeExpr().getMethod();
        List args = new ArrayList();
        if(callee.getNumberedSubSignature().equals(subsigStartActivityForResult))
        {
            InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)fromStmt.getInvokeExpr();
            args.add(iiexpr.getBase());
            args.add(iiexpr.getArg(0));
        } else
        if(fromStmt.toString().contains("bindService"))
        {
            Value arg0 = fromStmt.getInvokeExpr().getArg(0);
            Value arg1 = fromStmt.getInvokeExpr().getArg(1);
            args.add(arg1);
            args.add(arg0);
        } else
        {
            if(fromStmt.getInvokeExpr().getArgCount() == 0)
                return;
            Value arg0 = fromStmt.getInvokeExpr().getArg(0);
            args.add(arg0);
        }
        if(redirectMethod == null)
            return;
        Stmt redirectCallU = Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(redirectMethod.makeRef(), args));
        Body body = link.getFromSM().retrieveActiveBody();
        PatchingChain units = body.getUnits();
        copyTags(link.getFromU(), redirectCallU);
        redirectCallU.addTag(SimulatedCodeElementTag.TAG);
        units.insertAfter(redirectCallU, link.getFromU());
        instrumentedUnits.put(body, redirectCallU);
        if(instrumentationCallback != null)
            instrumentationCallback.onRedirectorCallInserted(link, redirectCallU, redirectMethod);
        NumberedString subsig = Scene.v().getSubSigNumberer().find("android.content.Intent createChooser(android.content.Intent,java.lang.CharSequence)");
        SootClass clazz = Scene.v().getSootClassUnsafe("android.content.Intent");
        if(subsig != null && clazz != null)
        {
            Iterator iter = units.snapshotIterator();
            do
            {
                if(!iter.hasNext())
                    break;
                Stmt stmt = (Stmt)iter.next();
                if(stmt.containsInvokeExpr())
                {
                    InvokeExpr expr = stmt.getInvokeExpr();
                    SootMethodRef mr = expr.getMethodRef();
                    if(mr.getDeclaringClass().equals(clazz) && mr.getSubSignature().equals(subsig))
                    {
                        List vbs = stmt.getUseAndDefBoxes();
                        Unit assignU = Jimple.v().newAssignStmt(((ValueBox)vbs.get(0)).getValue(), ((ValueBox)vbs.get(1)).getValue());
                        copyTags(stmt, assignU);
                        assignU.addTag(SimulatedCodeElementTag.TAG);
                        units.insertAfter(assignU, stmt);
                        instrumentedUnits.put(body, assignU);
                    }
                }
            } while(true);
        }
    }

    protected static void copyTags(Unit from, Unit to)
    {
        List tags = from.getTags();
        Tag tag;
        for(Iterator iterator = tags.iterator(); iterator.hasNext(); to.addTag(tag))
        {
            tag = (Tag)iterator.next();
            to.removeTag(tag.getName());
        }

    }

    public void undoInstrumentation()
    {
        SootMethod sm;
        for(Iterator iterator = source2RedirectMethod.values().iterator(); iterator.hasNext(); sm.getDeclaringClass().removeMethod(sm))
            sm = (SootMethod)iterator.next();

        for(Iterator iterator1 = instrumentedUnits.keySet().iterator(); iterator1.hasNext();)
        {
            Body body = (Body)iterator1.next();
            Iterator iterator2 = instrumentedUnits.get(body).iterator();
            while(iterator2.hasNext()) 
            {
                Unit u = (Unit)iterator2.next();
                body.getUnits().remove(u);
            }
        }

        instrumentedUnits.clear();
        source2RedirectMethod.clear();
    }

    public void setInstrumentationCallback(IRedirectorCallInserted instrumentationCallback)
    {
        this.instrumentationCallback = instrumentationCallback;
    }

    private static int num = 0;
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/android/iccta/IccRedirectionCreator);
    private final RefType INTENT_TYPE = RefType.v("android.content.Intent");
    private final RefType IBINDER_TYPE = RefType.v("android.os.IBinder");
    protected final Map source2RedirectMethod = new HashMap();
    protected final MultiMap instrumentedUnits = new HashMultiMap();
    protected final SootClass dummyMainClass;
    protected final ComponentEntryPointCollection componentToEntryPoint;
    protected final NumberedString subsigStartActivityForResult = Scene.v().getSubSigNumberer().findOrAdd("void startActivityForResult(android.content.Intent,int)");
    protected IRedirectorCallInserted instrumentationCallback;

}
