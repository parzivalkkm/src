// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractComponentEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.lang.reflect.Modifier;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.AbstractAndroidEntryPointCreator;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils;
import soot.jimple.infoflow.android.manifest.IManifestHandler;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.toolkits.scalar.NopEliminator;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            ComponentEntryPointInfo

public abstract class AbstractComponentEntryPointCreator extends AbstractAndroidEntryPointCreator
{

    public AbstractComponentEntryPointCreator(SootClass component, SootClass applicationClass, IManifestHandler manifest)
    {
        super(manifest);
        callbacks = null;
        thisLocal = null;
        intentLocal = null;
        intentField = null;
        INTENT_TYPE = RefType.v("android.content.Intent");
        this.component = component;
        this.applicationClass = applicationClass;
        overwriteDummyMainMethod = true;
    }

    public void setCallbacks(Set callbacks)
    {
        this.callbacks = callbacks;
    }

    protected void createAdditionalFields()
    {
        super.createAdditionalFields();
        String fieldName = "ipcIntent";
        int fieldIdx = 0;
        for(; component.declaresFieldByName(fieldName); fieldName = (new StringBuilder()).append("ipcIntent_").append(fieldIdx++).toString());
        intentField = Scene.v().makeSootField(fieldName, RefType.v("android.content.Intent"), 1);
        intentField.addTag(SimulatedCodeElementTag.TAG);
        component.addField(intentField);
    }

    protected void createEmptyMainMethod()
    {
        String componentPart = component.getName();
        if(componentPart.contains("."))
            componentPart = componentPart.replace("_", "__").replace(".", "_");
        String baseMethodName = (new StringBuilder()).append(dummyMethodName).append("_").append(componentPart).toString();
        int methodIndex = 0;
        String methodName = baseMethodName;
        SootClass mainClass = Scene.v().getSootClass(dummyClassName);
        if(!overwriteDummyMainMethod)
            for(; mainClass.declaresMethodByName(methodName); methodName = (new StringBuilder()).append(baseMethodName).append("_").append(methodIndex++).toString());
        mainMethod = mainClass.getMethodByNameUnsafe(methodName);
        if(mainMethod != null)
        {
            mainClass.removeMethod(mainMethod);
            mainMethod = null;
        }
        List defaultParams = getDefaultMainMethodParams();
        List additionalParams = getAdditionalMainMethodParams();
        List argList = new ArrayList(defaultParams);
        if(additionalParams != null && !additionalParams.isEmpty())
            argList.addAll(additionalParams);
        mainMethod = Scene.v().makeSootMethod(methodName, argList, component.getType());
        JimpleBody body = Jimple.v().newBody();
        body.setMethod(mainMethod);
        mainMethod.setActiveBody(body);
        mainClass.addMethod(mainMethod);
        mainClass.setApplicationClass();
        mainMethod.setModifiers(9);
        body.insertIdentityStmts();
        intentLocal = body.getParameterLocal(0);
        for(int i = 0; i < argList.size(); i++)
        {
            Local lc = body.getParameterLocal(i);
            if(lc.getType() instanceof RefType)
            {
                RefType rt = (RefType)lc.getType();
                localVarsForClasses.put(rt.getSootClass(), lc);
            }
        }

    }

    protected final List getDefaultMainMethodParams()
    {
        return Collections.singletonList(RefType.v("android.content.Intent"));
    }

    protected List getAdditionalMainMethodParams()
    {
        return null;
    }

    public Collection getRequiredClasses()
    {
        return null;
    }

    protected SootMethod createDummyMainInternal()
    {
        Stmt beforeComponentStmt;
        Stmt endClassStmt;
        beforeComponentStmt = Jimple.v().newNopStmt();
        body.getUnits().add(beforeComponentStmt);
        endClassStmt = Jimple.v().newNopStmt();
        createIfStmt(endClassStmt);
        thisLocal = generateClassConstructor(component);
        if(thisLocal != null)
        {
            localVarsForClasses.put(component, thisLocal);
            body.getUnits().add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(thisLocal, intentField.makeRef()), intentLocal));
            generateComponentLifecycle();
        }
        createIfStmt(beforeComponentStmt);
        body.getUnits().add(endClassStmt);
        if(thisLocal == null)
            body.getUnits().add(Jimple.v().newReturnStmt(NullConstant.v()));
        else
            body.getUnits().add(Jimple.v().newReturnStmt(thisLocal));
        break MISSING_BLOCK_LABEL_247;
        Exception exception;
        exception;
        body.getUnits().add(endClassStmt);
        if(thisLocal == null)
            body.getUnits().add(Jimple.v().newReturnStmt(NullConstant.v()));
        else
            body.getUnits().add(Jimple.v().newReturnStmt(thisLocal));
        throw exception;
        NopEliminator.v().transform(body);
        instrumentDummyMainMethod();
        return mainMethod;
    }

    protected void instrumentDummyMainMethod()
    {
        Body body = mainMethod.getActiveBody();
        PatchingChain units = body.getUnits();
        Iterator iter = units.snapshotIterator();
        do
        {
            if(!iter.hasNext())
                break;
            Stmt stmt = (Stmt)iter.next();
            if(!(stmt instanceof IdentityStmt) && stmt.containsInvokeExpr())
            {
                InvokeExpr iexpr = stmt.getInvokeExpr();
                if(!iexpr.getMethodRef().isConstructor())
                {
                    List types = stmt.getInvokeExpr().getMethod().getParameterTypes();
                    int i = 0;
                    while(i < types.size()) 
                    {
                        Type type = (Type)types.get(i);
                        if(type.equals(INTENT_TYPE))
                            try
                            {
                                assignIntent(component, stmt.getInvokeExpr().getMethod(), i);
                            }
                            catch(Exception ex)
                            {
                                logger.error((new StringBuilder()).append("Assign Intent for ").append(stmt.getInvokeExpr().getMethod()).append(" fails.").toString(), ex);
                            }
                        i++;
                    }
                }
            }
        } while(true);
    }

    public void assignIntent(SootClass hostComponent, SootMethod method, int indexOfArgs)
    {
label0:
        {
            if(method.isStatic())
                break label0;
            Body body = method.retrieveActiveBody();
            SootMethod m = hostComponent.getMethodUnsafe("android.content.Intent getIntent()");
            if(m == null)
                break label0;
            PatchingChain units = body.getUnits();
            Local thisLocal = body.getThisLocal();
            Local intentV = body.getParameterLocal(indexOfArgs);
            Iterator iter = units.snapshotIterator();
            Stmt stmt;
            do
            {
                if(!iter.hasNext())
                    break label0;
                stmt = (Stmt)iter.next();
            } while(stmt instanceof IdentityStmt);
            if(stmt.getTag("SimulatedCodeElementTag") == null || !stmt.getInvokeExpr().getMethod().equals(m))
            {
                Unit setIntentU = Jimple.v().newAssignStmt(intentV, Jimple.v().newVirtualInvokeExpr(thisLocal, m.makeRef()));
                setIntentU.addTag(SimulatedCodeElementTag.TAG);
                units.insertBefore(setIntentU, stmt);
            }
        }
    }

    protected abstract void generateComponentLifecycle();

    public Collection getAdditionalMethods()
    {
        return Collections.emptySet();
    }

    public Collection getAdditionalFields()
    {
        if(intentField == null)
            return Collections.emptySet();
        else
            return Collections.singleton(intentField);
    }

    protected boolean addCallbackMethods()
    {
        return addCallbackMethods(null, "");
    }

    protected boolean addCallbackMethods(Set referenceClasses, String callbackSignature)
    {
        if(callbacks == null)
            return false;
        MultiMap callbackClasses = getCallbackMethods(callbackSignature);
        if(referenceClasses == null || referenceClasses.isEmpty())
        {
            referenceClasses = Collections.singleton(component);
        } else
        {
            referenceClasses = new HashSet(referenceClasses);
            referenceClasses.add(component);
        }
        Stmt beforeCallbacks = Jimple.v().newNopStmt();
        body.getUnits().add(beforeCallbacks);
        boolean callbackFound = false;
        Iterator iterator = callbackClasses.keySet().iterator();
label0:
        do
        {
            SootClass callbackClass;
            Set callbackMethods;
            Local classLocal;
            Set tempLocals;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                callbackClass = (SootClass)iterator.next();
                callbackMethods = callbackClasses.get(callbackClass);
                boolean hasParentClass = false;
                classLocal = referenceClasses.iterator();
                do
                {
                    if(!classLocal.hasNext())
                        break;
                    SootClass parentClass = (SootClass)classLocal.next();
                    Local parentLocal = (Local)localVarsForClasses.get(parentClass);
                    if(isCompatible(parentClass, callbackClass))
                    {
                        addSingleCallbackMethod(referenceClasses, callbackMethods, callbackClass, parentLocal);
                        callbackFound = true;
                        hasParentClass = true;
                    }
                } while(true);
                if(hasParentClass)
                    continue label0;
                classLocal = (Local)localVarsForClasses.get(callbackClass);
                tempLocals = new HashSet();
                if(classLocal != null)
                    break;
                classLocal = generateClassConstructor(callbackClass, new HashSet(), referenceClasses, tempLocals);
            } while(classLocal == null);
            addSingleCallbackMethod(referenceClasses, callbackMethods, callbackClass, classLocal);
            callbackFound = true;
            Iterator iterator1 = tempLocals.iterator();
            while(iterator1.hasNext()) 
            {
                Local tempLocal = (Local)iterator1.next();
                body.getUnits().add(Jimple.v().newAssignStmt(tempLocal, NullConstant.v()));
            }
        } while(true);
        if(callbackFound)
            createIfStmt(beforeCallbacks);
        return callbackFound;
    }

    private MultiMap getCallbackMethods(String callbackSignature)
    {
        MultiMap callbackClasses = new HashMultiMap();
        Iterator iterator = callbacks.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod theMethod = (SootMethod)iterator.next();
            if((callbackSignature.isEmpty() || callbackSignature.equals(theMethod.getSubSignature())) && !entryPointUtils.isEntryPointMethod(theMethod))
                callbackClasses.put(theMethod.getDeclaringClass(), theMethod);
        } while(true);
        return callbackClasses;
    }

    private void addSingleCallbackMethod(Set referenceClasses, Set callbackMethods, SootClass callbackClass, Local classLocal)
    {
        soot.jimple.NopStmt thenStmt;
        for(Iterator iterator = callbackMethods.iterator(); iterator.hasNext(); body.getUnits().add(thenStmt))
        {
            SootMethod callbackMethod = (SootMethod)iterator.next();
            thenStmt = Jimple.v().newNopStmt();
            createIfStmt(thenStmt);
            buildMethodCall(callbackMethod, classLocal, referenceClasses);
        }

    }

    protected void reset()
    {
        super.reset();
        component.removeField(intentField);
        intentField = null;
    }

    public ComponentEntryPointInfo getComponentInfo()
    {
        ComponentEntryPointInfo info = new ComponentEntryPointInfo(mainMethod);
        info.setIntentField(intentField);
        return info;
    }

    protected void createGetIntentMethod()
    {
        if(component.declaresMethod("android.content.Intent getIntent()"))
        {
            return;
        } else
        {
            Type intentType = RefType.v("android.content.Intent");
            SootMethod sm = Scene.v().makeSootMethod("getIntent", Collections.emptyList(), intentType, 1);
            sm.addTag(SimulatedCodeElementTag.TAG);
            component.addMethod(sm);
            sm.addTag(SimulatedCodeElementTag.TAG);
            JimpleBody b = Jimple.v().newBody(sm);
            sm.setActiveBody(b);
            b.insertIdentityStmts();
            LocalGenerator localGen = Scene.v().createLocalGenerator(b);
            Local lcIntent = localGen.generateLocal(intentType);
            b.getUnits().add(Jimple.v().newAssignStmt(lcIntent, Jimple.v().newInstanceFieldRef(b.getThisLocal(), intentField.makeRef())));
            b.getUnits().add(Jimple.v().newReturnStmt(lcIntent));
            return;
        }
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    protected final SootClass component;
    protected final SootClass applicationClass;
    protected Set callbacks;
    protected Local thisLocal;
    protected Local intentLocal;
    protected SootField intentField;
    private RefType INTENT_TYPE;
}
