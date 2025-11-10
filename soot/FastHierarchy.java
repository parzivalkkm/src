// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastHierarchy.java

package soot;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import java.util.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.spark.internal.TypeManager;
import soot.options.Options;
import soot.util.Chain;
import soot.util.ConcurrentHashMultiMap;
import soot.util.IterableNumberer;
import soot.util.MultiMap;
import soot.util.NumberedString;
import soot.util.StringNumberer;

// Referenced classes of package soot:
//            SootClass, NullType, RefLikeType, RefType, 
//            AnySubType, ArrayType, PrimType, Type, 
//            SootMethod, Scene, Modifier, SootMethodRef

public class FastHierarchy
{
    protected class Interval
    {

        public boolean isSubrange(Interval potentialSubrange)
        {
            return potentialSubrange == this || potentialSubrange != null && lower <= potentialSubrange.lower && upper >= potentialSubrange.upper;
        }

        int lower;
        int upper;
        final FastHierarchy this$0;

        public Interval()
        {
            this.this$0 = FastHierarchy.this;
            super();
        }

        public Interval(int lower, int upper)
        {
            this.this$0 = FastHierarchy.this;
            super();
            this.lower = lower;
            this.upper = upper;
        }
    }


    protected int dfsVisit(int start, SootClass c)
    {
        Interval r = new Interval();
        r.lower = start++;
        Collection col = classToSubclasses.get(c);
        if(col != null)
        {
            Iterator iterator = col.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootClass sc = (SootClass)iterator.next();
                if(!sc.isInterface())
                    start = dfsVisit(start, sc);
            } while(true);
        }
        r.upper = start++;
        if(c.isInterface())
        {
            throw new RuntimeException((new StringBuilder()).append("Attempt to dfs visit interface ").append(c).toString());
        } else
        {
            classToInterval.putIfAbsent(c, r);
            return start;
        }
    }

    public FastHierarchy()
    {
        typeToVtbl = HashBasedTable.create();
        classToSubclasses = new ConcurrentHashMultiMap();
        interfaceToSubinterfaces = new ConcurrentHashMultiMap();
        interfaceToImplementers = new ConcurrentHashMultiMap();
        interfaceToAllSubinterfaces = new ConcurrentHashMultiMap();
        interfaceToAllImplementers = new ConcurrentHashMultiMap();
        classToInterval = new HashMap();
        rtObject = sc.getObjectType();
        buildInverseMaps();
        int r = dfsVisit(0, sc.getObjectType().getSootClass());
        Iterator phantomClassIt = sc.getPhantomClasses().snapshotIterator();
        do
        {
            if(!phantomClassIt.hasNext())
                break;
            SootClass phantomClass = (SootClass)phantomClassIt.next();
            if(!phantomClass.isInterface())
                r = dfsVisit(r, phantomClass);
        } while(true);
    }

    protected void buildInverseMaps()
    {
        Iterator iterator = sc.getClasses().getElementsUnsorted().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass cl = (SootClass)iterator.next();
            if(cl.resolvingLevel() >= 1)
            {
                if(!cl.isInterface())
                {
                    SootClass superClass = cl.getSuperclassUnsafe();
                    if(superClass != null)
                        classToSubclasses.put(superClass, cl);
                }
                Iterator iterator1 = cl.getInterfaces().iterator();
                while(iterator1.hasNext()) 
                {
                    SootClass supercl = (SootClass)iterator1.next();
                    if(cl.isInterface())
                        interfaceToSubinterfaces.put(supercl, cl);
                    else
                        interfaceToImplementers.put(supercl, cl);
                }
            }
        } while(true);
    }

    public boolean isSubclass(SootClass child, SootClass parent)
    {
        child.checkLevel(1);
        parent.checkLevel(1);
        Interval parentInterval = (Interval)classToInterval.get(parent);
        Interval childInterval = (Interval)classToInterval.get(child);
        return parentInterval != null && childInterval != null && parentInterval.isSubrange(childInterval);
    }

    public Set getAllImplementersOfInterface(SootClass parent)
    {
        parent.checkLevel(1);
        Set result = interfaceToAllImplementers.get(parent);
        if(!result.isEmpty())
            return result;
        result = new HashSet();
        Iterator iterator = getAllSubinterfaces(parent).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass subinterface = (SootClass)iterator.next();
            if(subinterface != parent)
                result.addAll(getAllImplementersOfInterface(subinterface));
        } while(true);
        result.addAll(interfaceToImplementers.get(parent));
        interfaceToAllImplementers.putAll(parent, result);
        return result;
    }

    public Set getAllSubinterfaces(SootClass parent)
    {
        parent.checkLevel(1);
        if(!parent.isInterface())
            return Collections.emptySet();
        Set result = interfaceToAllSubinterfaces.get(parent);
        if(!result.isEmpty())
            return result;
        result = new HashSet();
        result.add(parent);
        SootClass si;
        for(Iterator iterator = interfaceToSubinterfaces.get(parent).iterator(); iterator.hasNext(); result.addAll(getAllSubinterfaces(si)))
            si = (SootClass)iterator.next();

        interfaceToAllSubinterfaces.putAll(parent, result);
        return result;
    }

    public boolean canStoreType(Type child, Type parent)
    {
        if(child == parent || child.equals(parent))
            return true;
        if(parent instanceof NullType)
            return false;
        if(child instanceof NullType)
            return parent instanceof RefLikeType;
        if(child instanceof RefType)
        {
            if(parent == rtObject)
                return true;
            if(parent instanceof RefType)
                return canStoreClass(((RefType)child).getSootClass(), ((RefType)parent).getSootClass());
            else
                return false;
        }
        if(child instanceof AnySubType)
        {
            if(!(parent instanceof RefLikeType))
                throw new RuntimeException((new StringBuilder()).append("Unhandled type ").append(parent).append("! Type ").append(child).append(" cannot be stored in type ").append(parent).toString());
            if(parent instanceof ArrayType)
            {
                Type base = ((AnySubType)child).getBase();
                if(Options.v().src_prec() == 7)
                    return base == cilArray;
                else
                    return base == rtObject || base == rtSerializable || base == rtCloneable;
            }
            Deque worklist = new ArrayDeque();
            SootClass base = ((AnySubType)child).getBase().getSootClass();
            if(base.isInterface())
                worklist.addAll(getAllImplementersOfInterface(base));
            else
                worklist.add(base);
            SootClass parentClass = ((RefType)parent).getSootClass();
            Set workset = new HashSet();
            do
            {
                SootClass cl;
                if((cl = (SootClass)worklist.poll()) == null)
                    break;
                if(workset.add(cl))
                {
                    if(cl.isConcrete() && canStoreClass(cl, parentClass))
                        return true;
                    worklist.addAll(getSubclassesOf(cl));
                }
            } while(true);
            return false;
        }
        if(child instanceof ArrayType)
        {
            if(parent instanceof RefType)
                if(Options.v().src_prec() == 7)
                    return parent == cilArray;
                else
                    return parent == rtObject || parent == rtSerializable || parent == rtCloneable;
            if(parent instanceof ArrayType)
            {
                ArrayType aparent = (ArrayType)parent;
                ArrayType achild = (ArrayType)child;
                if(achild.numDimensions == aparent.numDimensions)
                {
                    Type pBaseType = aparent.baseType;
                    Type cBaseType = achild.baseType;
                    if(cBaseType.equals(pBaseType))
                        return true;
                    if((cBaseType instanceof RefType) && (pBaseType instanceof RefType))
                        return canStoreType(cBaseType, pBaseType);
                    else
                        return false;
                }
                if(achild.numDimensions > aparent.numDimensions)
                {
                    Type pBaseType = aparent.baseType;
                    if(Options.v().src_prec() == 7)
                        return pBaseType == cilArray;
                    else
                        return pBaseType == rtObject || pBaseType == rtSerializable || pBaseType == rtCloneable;
                } else
                {
                    return false;
                }
            } else
            {
                return false;
            }
        }
        if(Options.v().src_prec() == 7 && (child instanceof PrimType) && (parent instanceof RefType))
            return parent == cilIcomparable || parent == cilIcomparable1 || parent == cilIconvertible || parent == cilIformattable || parent == cilIequatable1 || parent == rtObject;
        else
            return false;
    }

    public boolean canStoreClass(SootClass child, SootClass parent)
    {
        parent.checkLevel(1);
        child.checkLevel(1);
        Interval parentInterval = (Interval)classToInterval.get(parent);
        Interval childInterval = (Interval)classToInterval.get(child);
        if(parentInterval != null && childInterval != null)
            return parentInterval.isSubrange(childInterval);
        if(childInterval == null)
            if(parentInterval != null)
                return parent == rtObject.getSootClass();
            else
                return getAllSubinterfaces(parent).contains(child);
        Set impl = getAllImplementersOfInterface(parent);
        if(impl.size() > 100)
            return canStoreClassClassic(child, parent);
        for(Iterator iterator = impl.iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            Interval interval = (Interval)classToInterval.get(c);
            if(interval != null && interval.isSubrange(childInterval))
                return true;
        }

        return false;
    }

    protected boolean canStoreClassClassic(SootClass child, SootClass parent)
    {
        boolean parentIsInterface = parent.isInterface();
        ArrayDeque children = new ArrayDeque();
        children.add(child);
        SootClass p;
        while((p = (SootClass)children.poll()) != null) 
        {
            SootClass sc = p;
            while(sc != null) 
            {
                if(sc == parent)
                    return true;
                if(parentIsInterface)
                {
                    SootClass interf;
                    for(Iterator iterator = sc.getInterfaces().iterator(); iterator.hasNext(); children.push(interf))
                    {
                        interf = (SootClass)iterator.next();
                        if(interf == parent)
                            return true;
                    }

                }
                sc = sc.getSuperclassUnsafe();
            }
        }
        return false;
    }

    public Collection resolveConcreteDispatchWithoutFailing(Collection concreteTypes, SootMethod m, RefType declaredTypeOfBase)
    {
        SootClass declaringClass = declaredTypeOfBase.getSootClass();
        declaringClass.checkLevel(1);
        Set ret = new HashSet();
        for(Iterator iterator = concreteTypes.iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            if(t instanceof AnySubType)
            {
                HashSet s = new HashSet();
                s.add(declaringClass);
                do
                {
                    if(s.isEmpty())
                        break;
                    SootClass c = (SootClass)s.iterator().next();
                    s.remove(c);
                    if(!c.isInterface() && !c.isAbstract() && canStoreClass(c, declaringClass))
                    {
                        SootMethod concreteM = resolveConcreteDispatch(c, m);
                        if(concreteM != null)
                            ret.add(concreteM);
                    }
                    Set subclasses = classToSubclasses.get(c);
                    if(subclasses != null)
                        s.addAll(subclasses);
                    Set subinterfaces = interfaceToSubinterfaces.get(c);
                    if(subinterfaces != null)
                        s.addAll(subinterfaces);
                    Set implementers = interfaceToImplementers.get(c);
                    if(implementers != null)
                        s.addAll(implementers);
                } while(true);
                return ret;
            }
            if(t instanceof RefType)
            {
                SootClass concreteClass = ((RefType)t).getSootClass();
                if(canStoreClass(concreteClass, declaringClass))
                {
                    SootMethod concreteM;
                    try
                    {
                        concreteM = resolveConcreteDispatch(concreteClass, m);
                    }
                    catch(Exception e)
                    {
                        concreteM = null;
                    }
                    if(concreteM != null)
                        ret.add(concreteM);
                }
            } else
            if(t instanceof ArrayType)
            {
                SootMethod concreteM;
                try
                {
                    concreteM = resolveConcreteDispatch(sc.getObjectType().getSootClass(), m);
                }
                catch(Exception e)
                {
                    concreteM = null;
                }
                if(concreteM != null)
                    ret.add(concreteM);
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unrecognized reaching type ").append(t).toString());
            }
        }

        return ret;
    }

    public Collection resolveConcreteDispatch(Collection concreteTypes, SootMethod m, RefType declaredTypeOfBase)
    {
        SootClass declaringClass = declaredTypeOfBase.getSootClass();
        declaringClass.checkLevel(1);
        Set ret = new HashSet();
        for(Iterator iterator = concreteTypes.iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            if(t instanceof AnySubType)
            {
                HashSet s = new HashSet();
                s.add(declaringClass);
                do
                {
                    if(s.isEmpty())
                        break;
                    SootClass c = (SootClass)s.iterator().next();
                    s.remove(c);
                    if(!c.isInterface() && !c.isAbstract() && canStoreClass(c, declaringClass))
                    {
                        SootMethod concreteM = resolveConcreteDispatch(c, m);
                        if(concreteM != null)
                            ret.add(concreteM);
                    }
                    Set subclasses = classToSubclasses.get(c);
                    if(subclasses != null)
                        s.addAll(subclasses);
                    Set subinterfaces = interfaceToSubinterfaces.get(c);
                    if(subinterfaces != null)
                        s.addAll(subinterfaces);
                    Set implementers = interfaceToImplementers.get(c);
                    if(implementers != null)
                        s.addAll(implementers);
                } while(true);
                return ret;
            }
            if(t instanceof RefType)
            {
                SootClass concreteClass = ((RefType)t).getSootClass();
                if(canStoreClass(concreteClass, declaringClass))
                {
                    SootMethod concreteM = resolveConcreteDispatch(concreteClass, m);
                    if(concreteM != null)
                        ret.add(concreteM);
                }
            } else
            if(t instanceof ArrayType)
            {
                SootMethod concreteM = resolveConcreteDispatch(rtObject.getSootClass(), m);
                if(concreteM != null)
                    ret.add(concreteM);
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unrecognized reaching type ").append(t).toString());
            }
        }

        return ret;
    }

    private boolean isVisible(SootClass from, SootClass declaringClass, int modifier)
    {
        from.checkLevel(1);
        if(Modifier.isPublic(modifier))
            return true;
        SootClass curDecl = declaringClass;
label0:
        do
            if(curDecl.hasOuterClass())
            {
                curDecl = curDecl.getOuterClass();
                if(from.equals(curDecl))
                    return true;
                SootClass curFrom = from;
                do
                {
                    if(!curFrom.hasOuterClass())
                        continue label0;
                    curFrom = curFrom.getOuterClass();
                } while(!curDecl.equals(curFrom));
                break;
            } else
            {
                if(Modifier.isPrivate(modifier))
                    return from.equals(declaringClass);
                if(Modifier.isProtected(modifier))
                    return canStoreClass(from, declaringClass);
                else
                    return from.getJavaPackageName().equals(declaringClass.getJavaPackageName());
            }
        while(true);
        return true;
    }

    public Set resolveAbstractDispatch(SootClass baseType, SootMethod m)
    {
        return resolveAbstractDispatch(baseType, m.makeRef());
    }

    public Set resolveAbstractDispatch(SootClass baseType, SootMethodRef m)
    {
        final HashSet resolved = new HashSet();
        HashSet ret = new HashSet();
        ArrayDeque worklist = new ArrayDeque() {

            public boolean addAll(Collection c)
            {
                boolean b = false;
                Iterator iterator = c.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    SootClass e = (SootClass)iterator.next();
                    if(add(e))
                        b = true;
                } while(true);
                return b;
            }

            public boolean add(SootClass e)
            {
                if(resolved.contains(e) && classToSubclasses.get(e).isEmpty())
                    return false;
                else
                    return super.add(e);
            }

            public volatile boolean add(Object obj)
            {
                return add((SootClass)obj);
            }

            final HashSet val$resolved;
            final FastHierarchy this$0;

            
            {
                this.this$0 = FastHierarchy.this;
                resolved = hashset;
                super();
            }
        }
;
        worklist.add(baseType);
        do
        {
            SootClass concreteType = (SootClass)worklist.poll();
            if(concreteType == null)
                break;
            if(concreteType.isInterface())
            {
                worklist.addAll(getAllImplementersOfInterface(concreteType));
            } else
            {
                Collection c = classToSubclasses.get(concreteType);
                if(c != null)
                    worklist.addAll(c);
                if(!resolved.contains(concreteType))
                {
                    SootMethod resolvedMethod = resolveMethod(concreteType, m, false, resolved);
                    if(resolvedMethod != null)
                        ret.add(resolvedMethod);
                }
            }
        } while(true);
        return ret;
    }

    public SootMethod resolveConcreteDispatch(SootClass baseType, SootMethod m)
    {
        return resolveConcreteDispatch(baseType, m.makeRef());
    }

    public SootMethod resolveConcreteDispatch(SootClass baseType, SootMethodRef m)
    {
        baseType.checkLevel(1);
        if(baseType.isInterface())
            throw new RuntimeException((new StringBuilder()).append("A concrete type cannot be an interface: ").append(baseType).toString());
        else
            return resolveMethod(baseType, m, false);
    }

    public SootMethod resolveMethod(SootClass baseType, SootMethod m, boolean allowAbstract)
    {
        return resolveMethod(baseType, m.makeRef(), allowAbstract);
    }

    public SootMethod resolveMethod(SootClass baseType, SootMethodRef m, boolean allowAbstract)
    {
        return resolveMethod(baseType, m, allowAbstract, ((Set) (new HashSet())));
    }

    private SootMethod resolveMethod(SootClass baseType, SootMethodRef m, boolean allowAbstract, Set ignoreList)
    {
        return resolveMethod(baseType, m.getDeclaringClass(), m.getName(), m.getParameterTypes(), m.getReturnType(), allowAbstract, ignoreList, m.getSubSignature());
    }

    public SootMethod resolveMethod(SootClass baseType, SootClass declaringClass, String name, List parameterTypes, Type returnType, boolean allowAbstract)
    {
        return resolveMethod(baseType, declaringClass, name, parameterTypes, returnType, allowAbstract, ((Set) (new HashSet())), null);
    }

    public SootMethod resolveMethod(SootClass baseType, SootClass declaringClass, String name, List parameterTypes, Type returnType, boolean allowAbstract, NumberedString subsignature)
    {
        return resolveMethod(baseType, declaringClass, name, parameterTypes, returnType, allowAbstract, ((Set) (new HashSet())), subsignature);
    }

    private SootMethod resolveMethod(SootClass baseType, SootClass declaringClass, String name, List parameterTypes, Type returnType, boolean allowAbstract, Set ignoreList, 
            NumberedString subsignature)
    {
        NumberedString methodSignature;
        if(subsignature == null)
            methodSignature = Scene.v().getSubSigNumberer().findOrAdd(SootMethod.getSubSignature(name, parameterTypes, returnType));
        else
            methodSignature = subsignature;
        SootMethod resolvedMethod = (SootMethod)typeToVtbl.get(baseType, methodSignature);
        if(resolvedMethod != null)
            return resolvedMethod;
        SootMethod candidate = null;
        boolean calleeExist = declaringClass.getMethodUnsafe(subsignature) != null;
        SootClass concreteType = baseType;
        do
        {
            if(concreteType == null || !ignoreList.add(concreteType))
                break;
            candidate = getSignaturePolymorphicMethod(concreteType, name, parameterTypes, returnType);
            if(candidate != null && (!calleeExist || isVisible(concreteType, declaringClass, candidate.getModifiers())))
            {
                if(!allowAbstract && candidate.isAbstract())
                {
                    candidate = null;
                } else
                {
                    if(!candidate.isAbstract())
                        typeToVtbl.put(baseType, methodSignature, candidate);
                    return candidate;
                }
                break;
            }
            concreteType = concreteType.getSuperclassUnsafe();
        } while(true);
        if(isHandleDefaultMethods())
        {
            HashSet interfaceIgnoreList = new HashSet();
label0:
            for(SootClass concreteType = baseType; concreteType != null; concreteType = concreteType.getSuperclassUnsafe())
            {
                Queue worklist = new LinkedList(concreteType.getInterfaces());
                do
                {
                    if(worklist.isEmpty())
                        continue label0;
                    SootClass iFace = (SootClass)worklist.poll();
                    if(interfaceIgnoreList.add(iFace))
                    {
                        SootMethod method = getSignaturePolymorphicMethod(iFace, name, parameterTypes, returnType);
                        if(method != null && isVisible(declaringClass, iFace, method.getModifiers()))
                        {
                            if((allowAbstract || !method.isAbstract()) && (candidate == null || canStoreClass(method.getDeclaringClass(), candidate.getDeclaringClass())))
                                candidate = method;
                        } else
                        {
                            worklist.addAll(iFace.getInterfaces());
                        }
                    }
                } while(true);
            }

            ignoreList.addAll(interfaceIgnoreList);
        }
        if(candidate != null)
            typeToVtbl.put(baseType, methodSignature, candidate);
        return candidate;
    }

    private boolean isHandleDefaultMethods()
    {
        int version = Options.v().java_version();
        return version == 0 || version > 7;
    }

    public SootMethod resolveSpecialDispatch(SootMethod callee, SootMethod container)
    {
        SootClass containerClass = container.getDeclaringClass();
        SootClass calleeClass = callee.getDeclaringClass();
        if(containerClass.getType() != calleeClass.getType() && canStoreType(containerClass.getType(), calleeClass.getType()) && !"<init>".equals(callee.getName()) && !"<clinit>".equals(callee.getName()) && !calleeClass.isInterface())
            return resolveConcreteDispatch(containerClass, callee);
        else
            return callee;
    }

    private SootMethod getSignaturePolymorphicMethod(SootClass concreteType, String name, List parameterTypes, Type returnType)
    {
        if(concreteType == null)
            throw new RuntimeException("The concreteType cannot not be null!");
        SootMethod candidate = null;
        Iterator iterator = concreteType.getMethodsByNameAndParamCount(name, parameterTypes.size()).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod method = (SootMethod)iterator.next();
            if(method.getParameterTypes().equals(parameterTypes) && canStoreType(method.getReturnType(), returnType))
            {
                candidate = method;
                returnType = method.getReturnType();
            }
            if(Options.v().src_prec() == 7 && method.getParameterCount() == parameterTypes.size() && canStoreType(returnType, method.getReturnType()))
            {
                boolean canStore = true;
                for(int i = 0; i < method.getParameterCount(); i++)
                {
                    Type methodParameter = method.getParameterType(i);
                    Type calleeParameter = (Type)parameterTypes.get(i);
                    if(!methodParameter.equals(calleeParameter) && !canStoreType(calleeParameter, methodParameter))
                        canStore = false;
                }

                if(canStore)
                {
                    candidate = method;
                    returnType = method.getReturnType();
                }
            }
        } while(true);
        return candidate;
    }

    public Collection getSubclassesOf(SootClass c)
    {
        c.checkLevel(1);
        Set ret = classToSubclasses.get(c);
        return ret != null ? ret : Collections.emptySet();
    }

    public Iterable canStoreTypeList(final Type nt)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                final Iterator it = Scene.v().getTypeNumberer().iterator();
                return new Iterator() {

                    public boolean hasNext()
                    {
                        if(crt != null)
                            return true;
                        Type c = null;
                        while(it.hasNext()) 
                        {
                            c = (Type)it.next();
                            if(!TypeManager.isUnresolved(c) && canStoreType(nt, c))
                            {
                                crt = c;
                                return true;
                            }
                        }
                        return false;
                    }

                    public Type next()
                    {
                        Type old = crt;
                        crt = null;
                        hasNext();
                        return old;
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    Type crt;
                    final Iterator val$it;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        it = iterator1;
                        super();
                        crt = null;
                    }
                }
;
            }

            final Type val$nt;
            final FastHierarchy this$0;

            
            {
                this.this$0 = FastHierarchy.this;
                nt = type;
                super();
            }
        }
;
    }

    protected static final int USE_INTERVALS_BOUNDARY = 100;
    protected Table typeToVtbl;
    protected MultiMap classToSubclasses;
    protected MultiMap interfaceToSubinterfaces;
    protected MultiMap interfaceToImplementers;
    protected MultiMap interfaceToAllSubinterfaces;
    protected MultiMap interfaceToAllImplementers;
    protected Map classToInterval;
    protected final Scene sc = Scene.v();
    protected final RefType rtObject;
    protected final RefType rtSerializable = RefType.v("java.io.Serializable");
    protected final RefType rtCloneable = RefType.v("java.lang.Cloneable");
    protected final RefType cilArray = RefType.v("System.Array");
    protected final RefType cilIcomparable1 = RefType.v("System.IComparable`1");
    protected final RefType cilIcomparable = RefType.v("System.IComparable");
    protected final RefType cilIconvertible = RefType.v("System.IConvertible");
    protected final RefType cilIequatable1 = RefType.v("System.IEquatable`1");
    protected final RefType cilIformattable = RefType.v("System.IFormattable");
}
