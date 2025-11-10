// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VirtualCalls.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.CGOptions;
import soot.toolkits.scalar.Pair;
import soot.util.*;
import soot.util.queue.ChunkedQueue;

public class VirtualCalls
{

    public VirtualCalls(soot.Singletons.Global g)
    {
        baseToPossibleSubTypes = new HashMultiMap();
    }

    public static VirtualCalls v()
    {
        return G.v().soot_jimple_toolkits_callgraph_VirtualCalls();
    }

    public SootMethod resolveSpecial(SootMethodRef calleeRef, SootMethod container)
    {
        return resolveSpecial(calleeRef, container, false);
    }

    public SootMethod resolveSpecial(SootMethodRef calleeRef, SootMethod container, boolean appOnly)
    {
        SootMethod callee = calleeRef.resolve();
        SootClass containerCls = container.getDeclaringClass();
        SootClass calleeCls = callee.getDeclaringClass();
        if(containerCls.getType() != calleeCls.getType() && Scene.v().getOrMakeFastHierarchy().canStoreType(containerCls.getType(), calleeCls.getType()) && !"<init>".equals(callee.getName()) && !"<clinit>".equals(callee.getName()) && !calleeCls.isInterface())
            return resolveNonSpecial(containerCls.getSuperclass().getType(), calleeRef, appOnly);
        else
            return callee;
    }

    public SootMethod resolveNonSpecial(RefType t, SootMethodRef callee)
    {
        return resolveNonSpecial(t, callee, false);
    }

    public SootMethod resolveNonSpecial(RefType t, SootMethodRef callee, boolean appOnly)
    {
        SootClass cls = t.getSootClass();
        if(appOnly && cls.isLibraryClass())
            return null;
        if(!cls.isInterface())
            return Scene.v().getOrMakeFastHierarchy().resolveConcreteDispatch(cls, callee);
        else
            return null;
    }

    public void resolve(Type t, Type declaredType, SootMethodRef callee, SootMethod container, ChunkedQueue targets)
    {
        resolve(t, declaredType, ((Type) (null)), callee, container, targets);
    }

    public void resolve(Type t, Type declaredType, SootMethodRef callee, SootMethod container, ChunkedQueue targets, boolean appOnly)
    {
        resolve(t, declaredType, null, callee, container, targets, appOnly);
    }

    public void resolve(Type t, Type declaredType, Type sigType, SootMethodRef callee, SootMethod container, ChunkedQueue targets)
    {
        resolve(t, declaredType, sigType, callee, container, targets, false);
    }

    public void resolve(Type t, Type declaredType, Type sigType, SootMethodRef callee, SootMethod container, ChunkedQueue targets, boolean appOnly)
    {
        if(declaredType instanceof ArrayType)
            declaredType = Scene.v().getObjectType();
        if(sigType instanceof ArrayType)
            sigType = Scene.v().getObjectType();
        if(t instanceof ArrayType)
            t = Scene.v().getObjectType();
        FastHierarchy fastHierachy = Scene.v().getOrMakeFastHierarchy();
        if(declaredType != null && !fastHierachy.canStoreType(t, declaredType))
            return;
        if(sigType != null && !fastHierachy.canStoreType(t, sigType))
            return;
        if(t instanceof RefType)
        {
            SootMethod target = resolveNonSpecial((RefType)t, callee, appOnly);
            if(target != null)
                targets.add(target);
        } else
        if(t instanceof AnySubType)
        {
            RefType base = ((AnySubType)t).getBase();
            if(options.library() == 3 && base.getSootClass().isInterface())
            {
                LOGGER.warn("Deprecated library dispatch is conducted. The results might be unsound...");
                resolveLibrarySignature(declaredType, sigType, callee, container, targets, appOnly, base);
            } else
            {
                SootMethod dispatch;
                for(Iterator iterator = Scene.v().getOrMakeFastHierarchy().resolveAbstractDispatch(base.getSootClass(), callee).iterator(); iterator.hasNext(); targets.add(dispatch))
                    dispatch = (SootMethod)iterator.next();

            }
        } else
        {
            if(t instanceof NullType)
                return;
            if(t instanceof PrimType)
                return;
            else
                throw new RuntimeException((new StringBuilder()).append("oops ").append(t).toString());
        }
    }

    public void resolveSuperType(Type t, Type declaredType, SootMethodRef callee, ChunkedQueue targets, boolean appOnly)
    {
        if(declaredType == null || t == null)
            return;
        if(declaredType instanceof ArrayType)
            declaredType = Scene.v().getObjectType();
        if(t instanceof ArrayType)
            t = Scene.v().getObjectType();
        if(declaredType instanceof RefType)
        {
            RefType child;
            if(t instanceof AnySubType)
                child = ((AnySubType)t).getBase();
            else
            if(t instanceof RefType)
                child = (RefType)t;
            else
                return;
            FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
            if(fh.canStoreClass(child.getSootClass(), ((RefType)declaredType).getSootClass()))
            {
                SootMethod target = resolveNonSpecial(child, callee, appOnly);
                if(target != null)
                    targets.add(target);
            }
        }
    }

    /**
     * @deprecated Method resolveLibrarySignature is deprecated
     */

    protected void resolveLibrarySignature(Type declaredType, Type sigType, SootMethodRef callee, SootMethod container, ChunkedQueue targets, boolean appOnly, RefType base)
    {
        FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
        if(!$assertionsDisabled && !(declaredType instanceof RefType))
            throw new AssertionError();
        Pair pair = new Pair(base, callee);
        Set types = baseToPossibleSubTypes.get(pair);
        if(types != null)
        {
            for(Iterator iterator = types.iterator(); iterator.hasNext();)
            {
                Pair tuple = (Pair)iterator.next();
                Type st = (Type)tuple.getO1();
                if(!fh.canStoreType(st, declaredType))
                    resolve(st, st, sigType, callee, container, targets, appOnly);
                else
                    resolve(st, declaredType, sigType, callee, container, targets, appOnly);
            }

            return;
        }
        types = new HashSet();
        Type declaredReturnType = callee.getReturnType();
        List declaredParamTypes = callee.getParameterTypes();
        String declaredName = callee.getName();
        for(Iterator iterator1 = Scene.v().getClasses().iterator(); iterator1.hasNext();)
        {
            SootClass sc = (SootClass)iterator1.next();
            Iterator iterator2 = sc.getMethods().iterator();
            while(iterator2.hasNext()) 
            {
                SootMethod sm = (SootMethod)iterator2.next();
                if(!sm.isAbstract() && (sm.getName().equals(declaredName) && fh.canStoreType(sm.getReturnType(), declaredReturnType)))
                {
                    List paramTypes = sm.getParameterTypes();
                    if(declaredParamTypes.size() == paramTypes.size())
                    {
                        boolean check = true;
                        int i = 0;
                        do
                        {
                            if(i >= paramTypes.size())
                                break;
                            if(!fh.canStoreType((Type)declaredParamTypes.get(i), (Type)paramTypes.get(i)))
                            {
                                check = false;
                                break;
                            }
                            i++;
                        } while(true);
                        if(check)
                        {
                            Type st = sc.getType();
                            if(!fh.canStoreType(st, declaredType))
                            {
                                if(!sc.isFinal())
                                {
                                    resolve(st, st, sigType, sm.makeRef(), container, targets, appOnly);
                                    types.add(new Pair(st, sm.makeRef()));
                                }
                            } else
                            {
                                resolve(st, declaredType, sigType, callee, container, targets, appOnly);
                                types.add(new Pair(st, callee));
                            }
                        }
                    }
                }
            }
        }

        baseToPossibleSubTypes.putAll(pair, types);
    }

    private static final Logger LOGGER = LoggerFactory.getLogger(soot/jimple/toolkits/callgraph/VirtualCalls);
    private final CGOptions options = new CGOptions(PhaseOptions.v().getPhaseOptions("cg"));
    protected MultiMap baseToPossibleSubTypes;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/callgraph/VirtualCalls.desiredAssertionStatus();

}
