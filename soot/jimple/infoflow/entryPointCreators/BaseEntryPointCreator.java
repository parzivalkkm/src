// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseEntryPointCreator.java

package soot.jimple.infoflow.entryPointCreators;

import java.lang.reflect.Modifier;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.util.SystemClassHandler;

// Referenced classes of package soot.jimple.infoflow.entryPointCreators:
//            IEntryPointCreator, SimulatedCodeElementTag

public abstract class BaseEntryPointCreator
    implements IEntryPointCreator
{

    public BaseEntryPointCreator()
    {
        localVarsForClasses = new HashMap();
        substituteCallParams = false;
        allowSelfReferences = false;
        ignoreSystemClassParams = true;
        allowNonPublicConstructors = false;
        dummyClassName = "dummyMainClass";
        dummyMethodName = "dummyMainMethod";
        shallowMode = false;
        overwriteDummyMainMethod = false;
        warnOnConstructorLoop = false;
        mainMethod = null;
        body = null;
        generator = null;
    }

    public Set getFailedClasses()
    {
        return new HashSet(failedClasses);
    }

    public Set getFailedMethods()
    {
        return new HashSet(failedMethods);
    }

    public void setSubstituteCallParams(boolean b)
    {
        substituteCallParams = b;
    }

    public void setSubstituteClasses(List l)
    {
        substituteClasses = l;
    }

    public SootMethod createDummyMain()
    {
        if(substituteCallParams)
        {
            String className;
            for(Iterator iterator = substituteClasses.iterator(); iterator.hasNext(); Scene.v().forceResolve(className, 3).setApplicationClass())
                className = (String)iterator.next();

        }
        createAdditionalFields();
        createAdditionalMethods();
        createEmptyMainMethod();
        this.body = mainMethod.getActiveBody();
        Body body = mainMethod.getActiveBody();
        generator = Scene.v().createLocalGenerator(body);
        conditionCounter = 0;
        intCounter = generator.generateLocal(IntType.v());
        body.getUnits().add(Jimple.v().newAssignStmt(intCounter, IntConstant.v(conditionCounter)));
        SootMethod m = createDummyMainInternal();
        m.addTag(SimulatedCodeElementTag.TAG);
        return m;
    }

    protected abstract SootMethod createDummyMainInternal();

    protected SootClass getOrCreateDummyMainClass()
    {
        SootClass mainClass = Scene.v().getSootClassUnsafe(dummyClassName);
        if(mainClass == null)
        {
            mainClass = Scene.v().makeSootClass(dummyClassName);
            mainClass.setResolvingLevel(3);
            Scene.v().addClass(mainClass);
        }
        return mainClass;
    }

    protected void createEmptyMainMethod()
    {
        int methodIndex = 0;
        String methodName = dummyMethodName;
        SootClass mainClass = getOrCreateDummyMainClass();
        if(!overwriteDummyMainMethod)
            for(; mainClass.declaresMethodByName(methodName); methodName = (new StringBuilder()).append(dummyMethodName).append("_").append(methodIndex++).toString());
        Type stringArrayType = ArrayType.v(RefType.v("java.lang.String"), 1);
        mainMethod = mainClass.getMethodByNameUnsafe(methodName);
        if(mainMethod != null)
        {
            mainClass.removeMethod(mainMethod);
            mainMethod = null;
        }
        mainMethod = Scene.v().makeSootMethod(methodName, Collections.singletonList(stringArrayType), VoidType.v());
        Body body = Jimple.v().newBody();
        body.setMethod(mainMethod);
        mainMethod.setActiveBody(body);
        mainClass.addMethod(mainMethod);
        mainClass.setApplicationClass();
        mainMethod.setModifiers(9);
        LocalGenerator lg = Scene.v().createLocalGenerator(body);
        Local paramLocal = lg.generateLocal(stringArrayType);
        body.getUnits().addFirst(Jimple.v().newIdentityStmt(paramLocal, Jimple.v().newParameterRef(stringArrayType, 0)));
    }

    protected void createAdditionalFields()
    {
    }

    protected void createAdditionalMethods()
    {
    }

    protected String getNonCollidingFieldName(String baseName)
    {
        String fieldName = baseName;
        int fieldIdx = 0;
        for(SootClass mainClass = getOrCreateDummyMainClass(); mainClass.declaresFieldByName(fieldName); fieldName = (new StringBuilder()).append(baseName).append("_").append(fieldIdx++).toString());
        return fieldName;
    }

    protected Stmt buildMethodCall(SootMethod methodToCall, Local classLocal)
    {
        return buildMethodCall(methodToCall, classLocal, Collections.emptySet());
    }

    protected Stmt buildMethodCall(SootMethod methodToCall, Local classLocal, Set parentClasses)
    {
        if(methodToCall == null)
            return null;
        if(classLocal == null && !methodToCall.isStatic())
        {
            logger.warn("Cannot call method {}, because there is no local for base object: {}", methodToCall, methodToCall.getDeclaringClass());
            failedMethods.add(methodToCall);
            return null;
        }
        List args = new LinkedList();
        InvokeExpr invokeExpr;
        if(methodToCall.getParameterCount() > 0)
        {
            Type tp;
            Set constructionStack;
            for(Iterator iterator = methodToCall.getParameterTypes().iterator(); iterator.hasNext(); args.add(getValueForType(tp, constructionStack, parentClasses)))
            {
                tp = (Type)iterator.next();
                constructionStack = new HashSet();
                if(!allowSelfReferences)
                    constructionStack.add(methodToCall.getDeclaringClass());
            }

            if(methodToCall.isStatic())
            {
                invokeExpr = Jimple.v().newStaticInvokeExpr(methodToCall.makeRef(), args);
            } else
            {
                if(!$assertionsDisabled && classLocal == null)
                    throw new AssertionError("Class local method was null for non-static method call");
                if(methodToCall.isConstructor())
                    invokeExpr = Jimple.v().newSpecialInvokeExpr(classLocal, methodToCall.makeRef(), args);
                else
                if(methodToCall.getDeclaringClass().isInterface())
                    invokeExpr = Jimple.v().newInterfaceInvokeExpr(classLocal, methodToCall.makeRef(), args);
                else
                    invokeExpr = Jimple.v().newVirtualInvokeExpr(classLocal, methodToCall.makeRef(), args);
            }
        } else
        if(methodToCall.isStatic())
        {
            invokeExpr = Jimple.v().newStaticInvokeExpr(methodToCall.makeRef());
        } else
        {
            if(!$assertionsDisabled && classLocal == null)
                throw new AssertionError("Class local method was null for non-static method call");
            if(methodToCall.isConstructor())
                invokeExpr = Jimple.v().newSpecialInvokeExpr(classLocal, methodToCall.makeRef());
            else
            if(methodToCall.getDeclaringClass().isInterface())
                invokeExpr = Jimple.v().newInterfaceInvokeExpr(classLocal, methodToCall.makeRef(), args);
            else
                invokeExpr = Jimple.v().newVirtualInvokeExpr(classLocal, methodToCall.makeRef());
        }
        Stmt stmt;
        if(!(methodToCall.getReturnType() instanceof VoidType))
        {
            Local returnLocal = generator.generateLocal(methodToCall.getReturnType());
            stmt = Jimple.v().newAssignStmt(returnLocal, invokeExpr);
        } else
        {
            stmt = Jimple.v().newInvokeStmt(invokeExpr);
        }
        body.getUnits().add(stmt);
        Iterator iterator1 = args.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Value val = (Value)iterator1.next();
            if((val instanceof Local) && (val.getType() instanceof RefType) && !parentClasses.contains(((RefType)val.getType()).getSootClass()))
            {
                body.getUnits().add(Jimple.v().newAssignStmt(val, NullConstant.v()));
                localVarsForClasses.remove(((RefType)val.getType()).getSootClass());
            }
        } while(true);
        return stmt;
    }

    protected Value getValueForType(Type tp, Set constructionStack, Set parentClasses)
    {
        return getValueForType(tp, constructionStack, parentClasses, null);
    }

    protected Value getValueForType(Type tp, Set constructionStack, Set parentClasses, Set generatedLocals)
    {
        if(isSimpleType(tp.toString()))
            return getSimpleDefaultValue(tp);
        if(tp instanceof RefType)
        {
            SootClass classToType = ((RefType)tp).getSootClass();
            Value arrVal;
            if(classToType != null)
            {
                for(Iterator iterator = parentClasses.iterator(); iterator.hasNext();)
                {
                    SootClass parent = (SootClass)iterator.next();
                    if(isCompatible(parent, classToType))
                    {
                        Value val = (Value)localVarsForClasses.get(parent);
                        if(val != null)
                            return val;
                    }
                }

                if(ignoreSystemClassParams && SystemClassHandler.v().isClassInSystemPackage(classToType.getName()))
                    return NullConstant.v();
                Value val = generateClassConstructor(classToType, constructionStack, parentClasses, generatedLocals);
                if(val == null)
                    return NullConstant.v();
                if(generatedLocals != null && (val instanceof Local))
                    generatedLocals.add((Local)val);
                return val;
            } else
            {
                throw new RuntimeException("Should never see me");
            }
        } else
        if(tp instanceof ArrayType)
        {
            arrVal = buildArrayOfType((ArrayType)tp, constructionStack, parentClasses, generatedLocals);
            if(arrVal == null)
            {
                logger.warn("Array parameter substituted by null");
                return NullConstant.v();
            } else
            {
                return arrVal;
            }
        } else
        {
            logger.warn("Unsupported parameter type: {}", tp.toString());
            return null;
        }
    }

    private Value buildArrayOfType(ArrayType tp, Set constructionStack, Set parentClasses, Set generatedLocals)
    {
        Value singleElement = getValueForType(tp.getElementType(), constructionStack, parentClasses);
        Local local = generator.generateLocal(tp);
        soot.jimple.NewArrayExpr newArrayExpr = Jimple.v().newNewArrayExpr(tp.getElementType(), IntConstant.v(1));
        AssignStmt assignArray = Jimple.v().newAssignStmt(local, newArrayExpr);
        body.getUnits().add(assignArray);
        AssignStmt assign = Jimple.v().newAssignStmt(Jimple.v().newArrayRef(local, IntConstant.v(0)), singleElement);
        body.getUnits().add(assign);
        return local;
    }

    protected Local generateClassConstructor(SootClass createdClass)
    {
        return generateClassConstructor(createdClass, ((Set) (new HashSet())), Collections.emptySet(), null);
    }

    protected Local generateClassConstructor(SootClass createdClass, Set parentClasses)
    {
        return generateClassConstructor(createdClass, ((Set) (new HashSet())), parentClasses, null);
    }

    protected boolean acceptClass(SootClass clazz)
    {
        if(clazz.isPhantom() || clazz.isPhantomClass())
        {
            logger.warn("Cannot generate constructor for phantom class {}", clazz.getName());
            return false;
        } else
        {
            return true;
        }
    }

    protected Local generateClassConstructor(SootClass createdClass, Set constructionStack, Set parentClasses, Set tempLocals)
    {
        if(createdClass == null || failedClasses.contains(createdClass))
            return null;
        Local existingLocal = (Local)localVarsForClasses.get(createdClass);
        if(existingLocal != null)
            return existingLocal;
        if(!acceptClass(createdClass))
        {
            failedClasses.add(createdClass);
            return null;
        }
        if(isSimpleType(createdClass.toString()))
        {
            Local varLocal = generator.generateLocal(getSimpleTypeFromType(createdClass.getType()));
            AssignStmt aStmt = Jimple.v().newAssignStmt(varLocal, getSimpleDefaultValue(createdClass.getType()));
            body.getUnits().add(aStmt);
            return varLocal;
        }
        boolean isInnerClass = createdClass.getName().contains("$");
        SootClass outerClass = isInnerClass ? Scene.v().getSootClassUnsafe(createdClass.getName().substring(0, createdClass.getName().lastIndexOf("$"))) : null;
        if(!constructionStack.add(createdClass))
        {
            if(warnOnConstructorLoop)
                logger.warn((new StringBuilder()).append("Ran into a constructor generation loop for class ").append(createdClass).append(", substituting with null...").toString());
            Local tempLocal = generator.generateLocal(RefType.v(createdClass));
            AssignStmt assignStmt = Jimple.v().newAssignStmt(tempLocal, NullConstant.v());
            body.getUnits().add(assignStmt);
            return tempLocal;
        }
        if(createdClass.isInterface() || createdClass.isAbstract())
            return generateSubstitutedClassConstructor(createdClass, constructionStack, parentClasses);
        List constructors = new ArrayList();
        Iterator iterator = createdClass.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod currentMethod = (SootMethod)iterator.next();
            if(currentMethod.isConstructor() && (allowNonPublicConstructors || !currentMethod.isPrivate() && !currentMethod.isProtected()))
                constructors.add(currentMethod);
        } while(true);
        Collections.sort(constructors, new Comparator() {

            public int compare(SootMethod o1, SootMethod o2)
            {
                if((o1.isPrivate() || o1.isProtected()) != (o2.isPrivate() || o2.isProtected()))
                    return !o1.isPrivate() && !o1.isProtected() ? -1 : 1;
                if(o1.getParameterCount() == o2.getParameterCount())
                {
                    int o1Prims = 0;
                    int o2Prims = 0;
                    for(int i = 0; i < o1.getParameterCount(); i++)
                        if(o1.getParameterType(i) instanceof PrimType)
                            o1Prims++;

                    for(int i = 0; i < o2.getParameterCount(); i++)
                        if(o2.getParameterType(i) instanceof PrimType)
                            o2Prims++;

                    return o1Prims - o2Prims;
                } else
                {
                    return o1.getParameterCount() - o2.getParameterCount();
                }
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((SootMethod)obj, (SootMethod)obj1);
            }

            final BaseEntryPointCreator this$0;

            
            {
                this.this$0 = BaseEntryPointCreator.this;
                super();
            }
        }
);
        if(!constructors.isEmpty())
        {
            SootMethod currentMethod = (SootMethod)constructors.remove(0);
            List params = new LinkedList();
            for(Iterator iterator1 = currentMethod.getParameterTypes().iterator(); iterator1.hasNext();)
            {
                Type type = (Type)iterator1.next();
                Set newStack = new HashSet(constructionStack);
                SootClass typeClass = (type instanceof RefType) ? ((RefType)type).getSootClass() : null;
                if(typeClass != null && isInnerClass && typeClass == outerClass && localVarsForClasses.containsKey(outerClass))
                    params.add(localVarsForClasses.get(outerClass));
                else
                if(shallowMode)
                {
                    if(isSimpleType(type.toString()))
                        params.add(getSimpleDefaultValue(type));
                    else
                        params.add(NullConstant.v());
                } else
                {
                    Value val = getValueForType(type, newStack, parentClasses, tempLocals);
                    params.add(val);
                }
            }

            NewExpr newExpr = Jimple.v().newNewExpr(RefType.v(createdClass));
            Local tempLocal = generator.generateLocal(RefType.v(createdClass));
            AssignStmt assignStmt = Jimple.v().newAssignStmt(tempLocal, newExpr);
            body.getUnits().add(assignStmt);
            InvokeExpr vInvokeExpr;
            if(params.isEmpty() || params.contains(null))
                vInvokeExpr = Jimple.v().newSpecialInvokeExpr(tempLocal, currentMethod.makeRef());
            else
                vInvokeExpr = Jimple.v().newSpecialInvokeExpr(tempLocal, currentMethod.makeRef(), params);
            body.getUnits().add(Jimple.v().newInvokeStmt(vInvokeExpr));
            if(tempLocals != null)
                tempLocals.add(tempLocal);
            return tempLocal;
        } else
        {
            failedClasses.add(createdClass);
            return null;
        }
    }

    private Local generateSubstitutedClassConstructor(SootClass createdClass, Set constructionStack, Set parentClasses)
    {
        if(!substituteCallParams)
        {
            logger.warn("Cannot create valid constructor for {}, because it is {} and cannot substitute with subclass", createdClass, createdClass.isInterface() ? "an interface" : ((Object) (createdClass.isAbstract() ? "abstract" : "")));
            failedClasses.add(createdClass);
            return null;
        }
        List classes;
        if(createdClass.isInterface())
            classes = Scene.v().getActiveHierarchy().getImplementersOf(createdClass);
        else
            classes = Scene.v().getActiveHierarchy().getSubclassesOf(createdClass);
        for(Iterator iterator = classes.iterator(); iterator.hasNext();)
        {
            SootClass sClass = (SootClass)iterator.next();
            if(substituteClasses.contains(sClass.toString()))
            {
                Local cons = generateClassConstructor(sClass, constructionStack, parentClasses, null);
                if(cons != null)
                    return cons;
            }
        }

        logger.warn("Cannot create valid constructor for {}, because it is {} and cannot substitute with subclass", createdClass, createdClass.isInterface() ? "an interface" : ((Object) (createdClass.isAbstract() ? "abstract" : "")));
        failedClasses.add(createdClass);
        return null;
    }

    protected Type getSimpleTypeFromType(Type type)
    {
        if(type.toString().equals("java.lang.String"))
            if(!$assertionsDisabled && !(type instanceof RefType))
                throw new AssertionError();
            else
                return RefType.v(((RefType)type).getSootClass());
        if(type.toString().equals("void"))
            return VoidType.v();
        if(type.toString().equals("char"))
            return CharType.v();
        if(type.toString().equals("byte"))
            return ByteType.v();
        if(type.toString().equals("short"))
            return ShortType.v();
        if(type.toString().equals("int"))
            return IntType.v();
        if(type.toString().equals("float"))
            return FloatType.v();
        if(type.toString().equals("long"))
            return LongType.v();
        if(type.toString().equals("double"))
            return DoubleType.v();
        if(type.toString().equals("boolean"))
            return BooleanType.v();
        else
            throw new RuntimeException((new StringBuilder()).append("Unknown simple type: ").append(type).toString());
    }

    protected static boolean isSimpleType(String t)
    {
        return t.equals("java.lang.String") || t.equals("void") || t.equals("char") || t.equals("byte") || t.equals("short") || t.equals("int") || t.equals("float") || t.equals("long") || t.equals("double") || t.equals("boolean");
    }

    protected Value getSimpleDefaultValue(Type t)
    {
        if(t == RefType.v("java.lang.String"))
            return StringConstant.v("");
        if(t instanceof CharType)
            return IntConstant.v(0);
        if(t instanceof ByteType)
            return IntConstant.v(0);
        if(t instanceof ShortType)
            return IntConstant.v(0);
        if(t instanceof IntType)
            return IntConstant.v(0);
        if(t instanceof FloatType)
            return FloatConstant.v(0.0F);
        if(t instanceof LongType)
            return LongConstant.v(0L);
        if(t instanceof DoubleType)
            return DoubleConstant.v(0.0D);
        if(t instanceof BooleanType)
            return IntConstant.v(0);
        else
            return NullConstant.v();
    }

    protected SootMethod findMethod(SootClass currentClass, String subsignature)
    {
        SootMethod m = currentClass.getMethodUnsafe(subsignature);
        if(m != null)
            return m;
        if(currentClass.hasSuperclass())
            return findMethod(currentClass.getSuperclass(), subsignature);
        else
            return null;
    }

    protected boolean isCompatible(SootClass actual, SootClass expected)
    {
        return Scene.v().getOrMakeFastHierarchy().canStoreType(actual.getType(), expected.getType());
    }

    protected void eliminateSelfLoops()
    {
        Iterator unitIt = body.getUnits().iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof IfStmt)
            {
                IfStmt ifStmt = (IfStmt)u;
                if(ifStmt.getTarget() == ifStmt)
                    unitIt.remove();
            }
        } while(true);
    }

    public void setDummyClassName(String dummyClassName)
    {
        this.dummyClassName = dummyClassName;
    }

    public void setDummyMethodName(String dummyMethodName)
    {
        this.dummyMethodName = dummyMethodName;
    }

    public void setAllowSelfReferences(boolean value)
    {
        allowSelfReferences = value;
    }

    public void setShallowMode(boolean shallowMode)
    {
        this.shallowMode = shallowMode;
    }

    public boolean getShallowMode()
    {
        return shallowMode;
    }

    public void setIgnoreSystemClassParams(boolean ignoreSystemClassParams)
    {
        this.ignoreSystemClassParams = ignoreSystemClassParams;
    }

    public void setAllowNonPublicConstructors(boolean allowNonPublicConstructors)
    {
        this.allowNonPublicConstructors = allowNonPublicConstructors;
    }

    public void setOverwriteDummyMainMethod(boolean overwriteDummyMainValue)
    {
        overwriteDummyMainMethod = overwriteDummyMainValue;
    }

    public boolean getOverwriteDummyMainMethod()
    {
        return overwriteDummyMainMethod;
    }

    public void setWarnOnConstructorLoop(boolean warnOnConstructorLoop)
    {
        this.warnOnConstructorLoop = warnOnConstructorLoop;
    }

    public boolean getWarnOnConstructorLoop()
    {
        return warnOnConstructorLoop;
    }

    protected void reset()
    {
        localVarsForClasses.clear();
        conditionCounter = 0;
    }

    protected void createIfStmt(Unit target)
    {
        if(target == null)
        {
            return;
        } else
        {
            Jimple jimple = Jimple.v();
            soot.jimple.EqExpr cond = jimple.newEqExpr(intCounter, IntConstant.v(conditionCounter++));
            IfStmt ifStmt = jimple.newIfStmt(cond, target);
            body.getUnits().add(ifStmt);
            return;
        }
    }

    public SootMethod getGeneratedMainMethod()
    {
        return mainMethod;
    }

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected Map localVarsForClasses;
    private final Set failedClasses = new HashSet();
    private boolean substituteCallParams;
    private List substituteClasses;
    private boolean allowSelfReferences;
    private boolean ignoreSystemClassParams;
    private boolean allowNonPublicConstructors;
    private final Set failedMethods = new HashSet();
    protected String dummyClassName;
    protected String dummyMethodName;
    protected boolean shallowMode;
    protected boolean overwriteDummyMainMethod;
    protected boolean warnOnConstructorLoop;
    protected Value intCounter;
    protected int conditionCounter;
    protected SootMethod mainMethod;
    protected Body body;
    protected LocalGenerator generator;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/entryPointCreators/BaseEntryPointCreator.desiredAssertionStatus();

}
