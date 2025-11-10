// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableSet.java

package soot.toolkits.exceptions;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import soot.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;

public class ThrowableSet
{
    private static class ThrowableComparator
        implements Comparator
    {

        private static RefType baseType(RefLikeType o)
        {
            if(o instanceof AnySubType)
                return ((AnySubType)o).getBase();
            else
                return (RefType)o;
        }

        public int compare(RefLikeType o1, RefLikeType o2)
        {
            RefType t1 = baseType(o1);
            RefType t2 = baseType(o2);
            if(t1.equals(t2))
            {
                if(o1 instanceof AnySubType)
                    return !(o2 instanceof AnySubType) ? -1 : 0;
                return !(o2 instanceof AnySubType) ? 0 : 1;
            } else
            {
                return t1.toString().compareTo(t2.toString());
            }
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((RefLikeType)obj, (RefLikeType)obj1);
        }

        private ThrowableComparator()
        {
        }

    }

    public static class Pair
    {

        public ThrowableSet getCaught()
        {
            return caught;
        }

        public ThrowableSet getUncaught()
        {
            return uncaught;
        }

        public boolean equals(Object o)
        {
            if(o == this)
                return true;
            if(!(o instanceof Pair))
                return false;
            Pair tsp = (Pair)o;
            return caught.equals(tsp.caught) && uncaught.equals(tsp.uncaught);
        }

        public int hashCode()
        {
            int result = 31;
            result = 37 * result + caught.hashCode();
            result = 37 * result + uncaught.hashCode();
            return result;
        }

        private ThrowableSet caught;
        private ThrowableSet uncaught;

        protected Pair(ThrowableSet caught, ThrowableSet uncaught)
        {
            this.caught = caught;
            this.uncaught = uncaught;
        }
    }

    public static class AlreadyHasExclusionsException extends IllegalStateException
    {

        private static final long serialVersionUID = 0x5e29d10b7c2fe6b7L;

        public AlreadyHasExclusionsException(String s)
        {
            super(s);
        }
    }

    public static class Manager
    {

        public static Manager v()
        {
            return G.v().soot_toolkits_exceptions_ThrowableSet_Manager();
        }

        protected ThrowableSet registerSetIfNew(Set include, Set exclude)
        {
            ThrowableSet result = new ThrowableSet(include, exclude);
            ThrowableSet ref = (ThrowableSet)registry.get(result);
            if(null != ref)
            {
                return ref;
            } else
            {
                registry.put(result, result);
                return result;
            }
        }

        public String reportInstrumentation()
        {
            int setCount = registry.size();
            StringBuffer buf = (new StringBuffer("registeredSets: ")).append(setCount).append("\naddsOfRefType: ").append(addsOfRefType).append("\naddsOfAnySubType: ").append(addsOfAnySubType).append("\naddsOfSet: ").append(addsOfSet).append("\naddsInclusionFromMap: ").append(addsInclusionFromMap).append("\naddsInclusionFromMemo: ").append(addsInclusionFromMemo).append("\naddsInclusionFromSearch: ").append(addsInclusionFromSearch).append("\naddsInclusionInterrupted: ").append(addsInclusionInterrupted).append("\naddsExclusionWithoutSearch: ").append(addsExclusionWithoutSearch).append("\naddsExclusionWithSearch: ").append(addsExclusionWithSearch).append("\nremovesOfAnySubType: ").append(removesOfAnySubType).append("\nremovesFromMap: ").append(0).append("\nremovesFromMemo: ").append(0).append("\nremovesFromSearch: ").append(removesFromSearch).append("\nregistrationCalls: ").append(registrationCalls).append("\ncatchableAsQueries: ").append(catchableAsQueries).append("\ncatchableAsFromMap: ").append(catchableAsFromMap).append("\ncatchableAsFromSearch: ").append(catchableAsFromSearch).append('\n');
            return buf.toString();
        }

        Set getThrowableSets()
        {
            return registry.keySet();
        }

        public final ThrowableSet EMPTY = registerSetIfNew(null, null);
        public final ThrowableSet RESOLVE_CLASS_ERRORS;
        public final RefType RUNTIME_EXCEPTION;
        public final RefType ARITHMETIC_EXCEPTION;
        public final RefType ARRAY_STORE_EXCEPTION;
        public final RefType CLASS_CAST_EXCEPTION;
        public final RefType ILLEGAL_MONITOR_STATE_EXCEPTION;
        public final RefType INDEX_OUT_OF_BOUNDS_EXCEPTION;
        public final RefType ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION;
        public final RefType NEGATIVE_ARRAY_SIZE_EXCEPTION;
        public final RefType NULL_POINTER_EXCEPTION;
        public final RefType INSTANTIATION_ERROR;
        final ThrowableSet ALL_THROWABLES;
        final ThrowableSet VM_ERRORS;
        final ThrowableSet RESOLVE_FIELD_ERRORS;
        final ThrowableSet RESOLVE_METHOD_ERRORS;
        final ThrowableSet INITIALIZATION_ERRORS;
        private final Map registry = CacheBuilder.newBuilder().weakValues().build().asMap();
        private final int removesFromMap = 0;
        private final int removesFromMemo = 0;
        private int addsOfRefType;
        private int addsOfAnySubType;
        private int addsOfSet;
        private int addsInclusionFromMap;
        private int addsInclusionFromMemo;
        private int addsInclusionFromSearch;
        private int addsInclusionInterrupted;
        private int addsExclusionWithSearch;
        private int addsExclusionWithoutSearch;
        private int removesOfAnySubType;
        private int removesFromSearch;
        private int registrationCalls;
        private int catchableAsQueries;
        private int catchableAsFromMap;
        private int catchableAsFromSearch;

        public Manager(soot.Singletons.Global g)
        {
            addsOfRefType = 0;
            addsOfAnySubType = 0;
            addsOfSet = 0;
            addsInclusionFromMap = 0;
            addsInclusionFromMemo = 0;
            addsInclusionFromSearch = 0;
            addsInclusionInterrupted = 0;
            addsExclusionWithSearch = 0;
            addsExclusionWithoutSearch = 0;
            removesOfAnySubType = 0;
            removesFromSearch = 0;
            registrationCalls = 0;
            catchableAsQueries = 0;
            catchableAsFromMap = 0;
            catchableAsFromSearch = 0;
            Scene scene = Scene.v();
            Set allThrowablesSet;
            Set vmErrorSet;
            Set resolveClassErrorSet;
            Set resolveFieldErrorSet;
            Set resolveMethodErrorSet;
            Set initializationErrorSet;
            if(Options.v().src_prec() == 7)
            {
                RUNTIME_EXCEPTION = scene.getRefType("System.SystemException");
                ARITHMETIC_EXCEPTION = scene.getRefType("System.ArithmeticException");
                ARRAY_STORE_EXCEPTION = scene.getRefType("System.ArrayTypeMismatchException");
                CLASS_CAST_EXCEPTION = scene.getRefType("System.InvalidCastException");
                ILLEGAL_MONITOR_STATE_EXCEPTION = scene.getRefType("System.Exception");
                INDEX_OUT_OF_BOUNDS_EXCEPTION = scene.getRefType("System.IndexOutOfRangeException");
                ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = scene.getRefType("System.IndexOutOfRangeException");
                NEGATIVE_ARRAY_SIZE_EXCEPTION = scene.getRefType("System.OverflowException");
                NULL_POINTER_EXCEPTION = scene.getRefType("System.NullReferenceException");
                INSTANTIATION_ERROR = scene.getRefType("System.NullReferenceException");
                EMPTY = registerSetIfNew(null, null);
                allThrowablesSet = new HashSet();
                allThrowablesSet.add(AnySubType.v(scene.getRefType("System.Exception")));
                ALL_THROWABLES = registerSetIfNew(allThrowablesSet, null);
                vmErrorSet = new HashSet();
                vmErrorSet.add(scene.getRefType("System.OutOfMemoryException"));
                vmErrorSet.add(scene.getRefType("System.OverflowException"));
                VM_ERRORS = registerSetIfNew(vmErrorSet, null);
                resolveClassErrorSet = new HashSet();
                RESOLVE_CLASS_ERRORS = registerSetIfNew(resolveClassErrorSet, null);
                resolveFieldErrorSet = new HashSet(resolveClassErrorSet);
                resolveFieldErrorSet.add(scene.getRefType("System.MissingFieldException"));
                RESOLVE_FIELD_ERRORS = registerSetIfNew(resolveFieldErrorSet, null);
                resolveMethodErrorSet = new HashSet(resolveClassErrorSet);
                resolveMethodErrorSet.add(scene.getRefType("System.MissingMethodException"));
                RESOLVE_METHOD_ERRORS = registerSetIfNew(resolveMethodErrorSet, null);
                initializationErrorSet = new HashSet();
                INITIALIZATION_ERRORS = registerSetIfNew(initializationErrorSet, null);
                return;
            }
            RUNTIME_EXCEPTION = scene.getRefTypeUnsafe("java.lang.RuntimeException");
            ARITHMETIC_EXCEPTION = scene.getRefTypeUnsafe("java.lang.ArithmeticException");
            ARRAY_STORE_EXCEPTION = scene.getRefTypeUnsafe("java.lang.ArrayStoreException");
            CLASS_CAST_EXCEPTION = scene.getRefTypeUnsafe("java.lang.ClassCastException");
            ILLEGAL_MONITOR_STATE_EXCEPTION = scene.getRefTypeUnsafe("java.lang.IllegalMonitorStateException");
            INDEX_OUT_OF_BOUNDS_EXCEPTION = scene.getRefTypeUnsafe("java.lang.IndexOutOfBoundsException");
            ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = scene.getRefTypeUnsafe("java.lang.ArrayIndexOutOfBoundsException");
            NEGATIVE_ARRAY_SIZE_EXCEPTION = scene.getRefTypeUnsafe("java.lang.NegativeArraySizeException");
            NULL_POINTER_EXCEPTION = scene.getRefTypeUnsafe("java.lang.NullPointerException");
            INSTANTIATION_ERROR = scene.getRefType("java.lang.InstantiationError");
            allThrowablesSet = new HashSet();
            allThrowablesSet.add(AnySubType.v(scene.getRefType("java.lang.Throwable")));
            ALL_THROWABLES = registerSetIfNew(allThrowablesSet, null);
            vmErrorSet = new HashSet();
            vmErrorSet.add(scene.getRefTypeUnsafe("java.lang.InternalError"));
            vmErrorSet.add(scene.getRefTypeUnsafe("java.lang.OutOfMemoryError"));
            vmErrorSet.add(scene.getRefTypeUnsafe("java.lang.StackOverflowError"));
            vmErrorSet.add(scene.getRefTypeUnsafe("java.lang.UnknownError"));
            vmErrorSet.add(scene.getRefTypeUnsafe("java.lang.ThreadDeath"));
            VM_ERRORS = registerSetIfNew(vmErrorSet, null);
            resolveClassErrorSet = new HashSet();
            resolveClassErrorSet.add(scene.getRefType("java.lang.ClassCircularityError"));
            if(!Options.v().j2me())
                resolveClassErrorSet.add(AnySubType.v(Scene.v().getRefTypeUnsafe("java.lang.ClassFormatError")));
            resolveClassErrorSet.add(scene.getRefTypeUnsafe("java.lang.IllegalAccessError"));
            resolveClassErrorSet.add(scene.getRefTypeUnsafe("java.lang.IncompatibleClassChangeError"));
            resolveClassErrorSet.add(scene.getRefTypeUnsafe("java.lang.LinkageError"));
            resolveClassErrorSet.add(scene.getRefTypeUnsafe("java.lang.NoClassDefFoundError"));
            resolveClassErrorSet.add(scene.getRefTypeUnsafe("java.lang.VerifyError"));
            RESOLVE_CLASS_ERRORS = registerSetIfNew(resolveClassErrorSet, null);
            resolveFieldErrorSet = new HashSet(resolveClassErrorSet);
            resolveFieldErrorSet.add(scene.getRefTypeUnsafe("java.lang.NoSuchFieldError"));
            RESOLVE_FIELD_ERRORS = registerSetIfNew(resolveFieldErrorSet, null);
            resolveMethodErrorSet = new HashSet(resolveClassErrorSet);
            resolveMethodErrorSet.add(scene.getRefTypeUnsafe("java.lang.AbstractMethodError"));
            resolveMethodErrorSet.add(scene.getRefTypeUnsafe("java.lang.NoSuchMethodError"));
            resolveMethodErrorSet.add(scene.getRefTypeUnsafe("java.lang.UnsatisfiedLinkError"));
            RESOLVE_METHOD_ERRORS = registerSetIfNew(resolveMethodErrorSet, null);
            initializationErrorSet = new HashSet();
            initializationErrorSet.add(AnySubType.v(scene.getRefTypeUnsafe("java.lang.Error")));
            INITIALIZATION_ERRORS = registerSetIfNew(initializationErrorSet, null);
        }
    }


    protected ThrowableSet(Set include, Set exclude)
    {
        exceptionsIncluded = getImmutable(include);
        exceptionsExcluded = getImmutable(exclude);
    }

    private static Set getImmutable(Set in)
    {
        if(null == in || in.isEmpty())
            return Collections.emptySet();
        if(1 == in.size())
            return Collections.singleton(in.iterator().next());
        else
            return Collections.unmodifiableSet(in);
    }

    private static Iterator sortedThrowableIterator(Collection coll)
    {
        if(coll.size() <= 1)
        {
            return coll.iterator();
        } else
        {
            RefLikeType array[] = (RefLikeType[])(RefLikeType[])coll.toArray(new RefLikeType[coll.size()]);
            Arrays.sort(array, new ThrowableComparator());
            return Arrays.asList(array).iterator();
        }
    }

    private ThrowableSet getMemoizedAdds(Object key)
    {
        return memoizedAdds != null ? (ThrowableSet)memoizedAdds.get(key) : null;
    }

    private void addToMemoizedAdds(Object key, ThrowableSet value)
    {
        if(memoizedAdds == null)
            memoizedAdds = new ConcurrentHashMap();
        memoizedAdds.put(key, value);
    }

    public ThrowableSet add(RefType e)
        throws AlreadyHasExclusionsException
    {
        ThrowableSet result;
label0:
        {
            if(exceptionsIncluded.contains(e))
                return this;
            result = getMemoizedAdds(e);
            if(result != null)
                return result;
            FastHierarchy hierarchy = Scene.v().getOrMakeFastHierarchy();
            boolean eHasNoHierarchy = hasNoHierarchy(e);
            for(Iterator iterator = exceptionsExcluded.iterator(); iterator.hasNext();)
            {
                AnySubType excludedType = (AnySubType)iterator.next();
                RefType exclusionBase = excludedType.getBase();
                if(eHasNoHierarchy && exclusionBase.equals(e) || !eHasNoHierarchy && hierarchy.canStoreType(e, exclusionBase))
                    throw new AlreadyHasExclusionsException((new StringBuilder()).append("ThrowableSet.add(RefType): adding").append(e.toString()).append(" to the set [ ").append(toString()).append("] where ").append(exclusionBase.toString()).append(" is excluded.").toString());
            }

            if(eHasNoHierarchy)
                break label0;
            Iterator iterator1 = exceptionsIncluded.iterator();
            RefLikeType incumbent;
label1:
            do
            {
                RefType incumbentBase;
                do
                {
                    if(!iterator1.hasNext())
                        break label0;
                    incumbent = (RefLikeType)iterator1.next();
                    if(!(incumbent instanceof AnySubType))
                        continue label1;
                    incumbentBase = ((AnySubType)incumbent).getBase();
                } while(!hierarchy.canStoreType(e, incumbentBase));
                addToMemoizedAdds(e, this);
                return this;
            } while(incumbent instanceof RefType);
            throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(RefType): Set element ").append(incumbent.toString()).append(" is neither a RefType nor an AnySubType.").toString());
        }
        Set resultSet = new HashSet(exceptionsIncluded);
        resultSet.add(e);
        result = Manager.v().registerSetIfNew(resultSet, exceptionsExcluded);
        addToMemoizedAdds(e, result);
        return result;
    }

    private boolean hasNoHierarchy(RefType type)
    {
        SootClass sootClass = type.getSootClass();
        return !sootClass.hasSuperclass() && JAVA_LANG_OBJECT_CLASS != sootClass;
    }

    public ThrowableSet add(AnySubType e)
        throws AlreadyHasExclusionsException
    {
        ThrowableSet result = getMemoizedAdds(e);
        if(result != null)
            return result;
        SootClass objectClass = Scene.v().getObjectType().getSootClass();
        FastHierarchy hierarchy = Scene.v().getOrMakeFastHierarchy();
        RefType newBase = e.getBase();
        boolean newBaseHasNoHierarchy = hasNoHierarchy(newBase);
        for(Iterator iterator = exceptionsExcluded.iterator(); iterator.hasNext();)
        {
            AnySubType excludedType = (AnySubType)iterator.next();
            RefType exclusionBase = excludedType.getBase();
            boolean exclusionBaseHasNoHierarchy = !exclusionBase.getSootClass().hasSuperclass() && exclusionBase.getSootClass() != objectClass;
            boolean isExcluded = exclusionBaseHasNoHierarchy && exclusionBase.equals(newBase);
            isExcluded |= !exclusionBaseHasNoHierarchy && (hierarchy.canStoreType(newBase, exclusionBase) || hierarchy.canStoreType(exclusionBase, newBase));
            if(isExcluded)
                throw new AlreadyHasExclusionsException((new StringBuilder()).append("ThrowableSet.add(").append(e.toString()).append(") to the set [ ").append(toString()).append("] where ").append(exclusionBase.toString()).append(" is excluded.").toString());
        }

        if(exceptionsIncluded.contains(e))
            return this;
        int changes = 0;
        boolean addNewException = true;
        Set resultSet = new HashSet();
        for(Iterator iterator1 = exceptionsIncluded.iterator(); iterator1.hasNext();)
        {
            RefLikeType incumbent = (RefLikeType)iterator1.next();
            if(incumbent instanceof RefType)
            {
                if(hierarchy.canStoreType(incumbent, newBase))
                    changes++;
                else
                    resultSet.add(incumbent);
            } else
            if(incumbent instanceof AnySubType)
            {
                RefType incumbentBase = ((AnySubType)incumbent).getBase();
                if(newBaseHasNoHierarchy)
                {
                    if(!incumbentBase.equals(newBase))
                        resultSet.add(incumbent);
                } else
                if(hierarchy.canStoreType(newBase, incumbentBase))
                {
                    addNewException = false;
                    resultSet.add(incumbent);
                } else
                if(hierarchy.canStoreType(incumbentBase, newBase))
                    changes++;
                else
                    resultSet.add(incumbent);
            } else
            {
                throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(AnySubType): Set element ").append(incumbent.toString()).append(" is neither a RefType nor an AnySubType.").toString());
            }
        }

        if(addNewException)
        {
            resultSet.add(e);
            changes++;
        }
        if(changes > 0)
            result = Manager.v().registerSetIfNew(resultSet, exceptionsExcluded);
        else
            result = this;
        addToMemoizedAdds(e, result);
        return result;
    }

    public ThrowableSet add(ThrowableSet s)
        throws AlreadyHasExclusionsException
    {
        if(exceptionsExcluded.size() > 0 || s.exceptionsExcluded.size() > 0)
            throw new AlreadyHasExclusionsException((new StringBuilder()).append("ThrowableSet.Add(ThrowableSet): attempt to add to [").append(toString()).append("] after removals recorded.").toString());
        ThrowableSet result = getMemoizedAdds(s);
        if(result == null)
        {
            result = add(s.exceptionsIncluded);
            addToMemoizedAdds(s, result);
        }
        return result;
    }

    public boolean isEmpty()
    {
        return exceptionsIncluded.isEmpty();
    }

    private ThrowableSet add(Set addedExceptions)
    {
        Set resultSet = new HashSet(exceptionsIncluded);
        int changes = 0;
        FastHierarchy hierarchy = Scene.v().getOrMakeFastHierarchy();
        ThrowableSet result = addedExceptions.iterator();
        do
        {
            if(!result.hasNext())
                break;
            RefLikeType newType = (RefLikeType)result.next();
            if(resultSet.contains(newType))
                continue;
            boolean addNewType = true;
            if(newType instanceof RefType)
            {
                for(Iterator iterator = resultSet.iterator(); iterator.hasNext();)
                {
                    RefLikeType incumbentType = (RefLikeType)iterator.next();
                    if(incumbentType instanceof RefType)
                    {
                        if(newType == incumbentType)
                            throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(Set): resultSet.contains() failed to screen duplicate RefType ").append(newType).toString());
                    } else
                    if(incumbentType instanceof AnySubType)
                    {
                        RefType incumbentBase = ((AnySubType)incumbentType).getBase();
                        if(hierarchy.canStoreType(newType, incumbentBase))
                            addNewType = false;
                    } else
                    {
                        throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(Set): incumbent Set element ").append(incumbentType).append(" is neither a RefType nor an AnySubType.").toString());
                    }
                }

            } else
            if(newType instanceof AnySubType)
            {
                RefType newBase = ((AnySubType)newType).getBase();
                for(Iterator j = resultSet.iterator(); j.hasNext();)
                {
                    RefLikeType incumbentType = (RefLikeType)j.next();
                    if(incumbentType instanceof RefType)
                    {
                        RefType incumbentBase = (RefType)incumbentType;
                        if(hierarchy.canStoreType(incumbentBase, newBase))
                        {
                            j.remove();
                            changes++;
                        }
                    } else
                    if(incumbentType instanceof AnySubType)
                    {
                        RefType incumbentBase = ((AnySubType)incumbentType).getBase();
                        if(newBase == incumbentBase)
                            throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(Set): resultSet.contains() failed to screen duplicate AnySubType ").append(newBase).toString());
                        if(hierarchy.canStoreType(incumbentBase, newBase))
                        {
                            j.remove();
                            changes++;
                        } else
                        if(hierarchy.canStoreType(newBase, incumbentBase))
                            addNewType = false;
                    } else
                    {
                        throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.add(Set): old Set element ").append(incumbentType).append(" is neither a RefType nor an AnySubType.").toString());
                    }
                }

            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("ThrowableSet.add(Set): new Set element ").append(newType).append(" is neither a RefType nor an AnySubType.").toString());
            }
            if(addNewType)
            {
                changes++;
                resultSet.add(newType);
            }
        } while(true);
        result = null;
        if(changes > 0)
            result = Manager.v().registerSetIfNew(resultSet, exceptionsExcluded);
        else
            result = this;
        return result;
    }

    private ThrowableSet remove(Set removedExceptions)
    {
        if(removedExceptions.isEmpty())
            return this;
        int changes = 0;
        Set resultSet = new HashSet(exceptionsIncluded);
        ThrowableSet result = removedExceptions.iterator();
        do
        {
            if(!result.hasNext())
                break;
            RefLikeType tp = (RefLikeType)result.next();
            if((tp instanceof RefType) && resultSet.remove(tp))
                changes++;
        } while(true);
        result = null;
        if(changes > 0)
            result = Manager.v().registerSetIfNew(resultSet, exceptionsExcluded);
        else
            result = this;
        return result;
    }

    public ThrowableSet remove(ThrowableSet s)
    {
        if(exceptionsExcluded.size() > 0 || s.exceptionsExcluded.size() > 0)
            throw new AlreadyHasExclusionsException((new StringBuilder()).append("ThrowableSet.Add(ThrowableSet): attempt to add to [").append(toString()).append("] after removals recorded.").toString());
        else
            return remove(s.exceptionsIncluded);
    }

    public boolean catchableAs(RefType catcher)
    {
        FastHierarchy h;
        boolean catcherHasNoHierarchy;
label0:
        {
            h = Scene.v().getOrMakeFastHierarchy();
            catcherHasNoHierarchy = hasNoHierarchy(catcher);
            if(exceptionsExcluded.size() <= 0)
                break label0;
            Iterator iterator = exceptionsExcluded.iterator();
            AnySubType exclusion;
label1:
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    exclusion = (AnySubType)iterator.next();
                    if(!catcherHasNoHierarchy)
                        continue label1;
                } while(!exclusion.getBase().equals(catcher));
                return false;
            } while(!h.canStoreType(catcher, exclusion.getBase()));
            return false;
        }
label2:
        {
            if(exceptionsIncluded.contains(catcher))
                return true;
            Iterator iterator1 = exceptionsIncluded.iterator();
            RefType thrownBase;
label3:
            do
            {
                do
                {
                    RefLikeType thrownType;
                    do
                    {
                        if(!iterator1.hasNext())
                            break label2;
                        thrownType = (RefLikeType)iterator1.next();
                        if(!(thrownType instanceof RefType))
                            break;
                        if(thrownType == catcher)
                            throw new IllegalStateException((new StringBuilder()).append("ThrowableSet.catchableAs(RefType): exceptions.contains() failed to match contained RefType ").append(catcher).toString());
                        if(!catcherHasNoHierarchy && h.canStoreType(thrownType, catcher))
                            return true;
                    } while(true);
                    thrownBase = ((AnySubType)thrownType).getBase();
                    if(!catcherHasNoHierarchy)
                        continue label3;
                } while(!thrownBase.equals(catcher) && !thrownBase.getClassName().equals(Scene.v().getBaseExceptionType().toString()));
                return true;
            } while(!h.canStoreType(thrownBase, catcher) && !h.canStoreType(catcher, thrownBase));
            return true;
        }
        return false;
    }

    public Pair whichCatchableAs(RefType catcher)
    {
        FastHierarchy h = Scene.v().getOrMakeFastHierarchy();
        Set caughtIncluded = null;
        Set caughtExcluded = null;
        Set uncaughtIncluded = null;
        Set uncaughtExcluded = null;
        boolean catcherHasNoHierarchy = hasNoHierarchy(catcher);
        for(Iterator iterator = exceptionsExcluded.iterator(); iterator.hasNext();)
        {
            AnySubType exclusion = (AnySubType)iterator.next();
            RefType exclusionBase = exclusion.getBase();
            if(catcherHasNoHierarchy && exclusionBase.equals(catcher))
                return new Pair(Manager.v().EMPTY, this);
            if(h.canStoreType(catcher, exclusionBase))
                return new Pair(Manager.v().EMPTY, this);
            if(h.canStoreType(exclusionBase, catcher))
                caughtExcluded = addExceptionToSet(exclusion, caughtExcluded);
            else
                uncaughtExcluded = addExceptionToSet(exclusion, uncaughtExcluded);
        }

        for(Iterator iterator1 = exceptionsIncluded.iterator(); iterator1.hasNext();)
        {
            RefLikeType inclusion = (RefLikeType)iterator1.next();
            if(inclusion instanceof RefType)
            {
                if(catcherHasNoHierarchy)
                {
                    if(inclusion.equals(catcher))
                        caughtIncluded = addExceptionToSet(inclusion, caughtIncluded);
                    else
                        uncaughtIncluded = addExceptionToSet(inclusion, uncaughtIncluded);
                } else
                if(h.canStoreType(inclusion, catcher))
                    caughtIncluded = addExceptionToSet(inclusion, caughtIncluded);
                else
                    uncaughtIncluded = addExceptionToSet(inclusion, uncaughtIncluded);
            } else
            {
                RefType base = ((AnySubType)inclusion).getBase();
                if(catcherHasNoHierarchy)
                {
                    if(base.equals(catcher))
                    {
                        caughtIncluded = addExceptionToSet(inclusion, caughtIncluded);
                    } else
                    {
                        if(base.getClassName().equals(Scene.v().getBaseExceptionType().getClassName()))
                            caughtIncluded = addExceptionToSet(catcher, caughtIncluded);
                        uncaughtIncluded = addExceptionToSet(inclusion, uncaughtIncluded);
                    }
                } else
                if(h.canStoreType(base, catcher))
                    caughtIncluded = addExceptionToSet(inclusion, caughtIncluded);
                else
                if(h.canStoreType(catcher, base))
                {
                    uncaughtIncluded = addExceptionToSet(inclusion, uncaughtIncluded);
                    uncaughtExcluded = addExceptionToSet(AnySubType.v(catcher), uncaughtExcluded);
                    caughtIncluded = addExceptionToSet(AnySubType.v(catcher), caughtIncluded);
                } else
                {
                    uncaughtIncluded = addExceptionToSet(inclusion, uncaughtIncluded);
                }
            }
        }

        ThrowableSet caughtSet = Manager.v().registerSetIfNew(caughtIncluded, caughtExcluded);
        ThrowableSet uncaughtSet = Manager.v().registerSetIfNew(uncaughtIncluded, uncaughtExcluded);
        return new Pair(caughtSet, uncaughtSet);
    }

    private Set addExceptionToSet(Object e, Set set)
    {
        if(set == null)
            set = new HashSet();
        set.add(e);
        return set;
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer(toBriefString());
        buffer.append(":\n  ");
        RefLikeType ei;
        for(Iterator iterator = exceptionsIncluded.iterator(); iterator.hasNext(); buffer.append(ei != null ? ei.toString() : "null"))
        {
            ei = (RefLikeType)iterator.next();
            buffer.append('+');
        }

        RefLikeType ee;
        for(Iterator iterator1 = exceptionsExcluded.iterator(); iterator1.hasNext(); buffer.append(ee.toString()))
        {
            ee = (RefLikeType)iterator1.next();
            buffer.append('-');
        }

        return buffer.toString();
    }

    public String toBriefString()
    {
        return super.toString();
    }

    public String toAbbreviatedString()
    {
        return (new StringBuilder()).append(toAbbreviatedString(exceptionsIncluded, '+')).append(toAbbreviatedString(exceptionsExcluded, '-')).toString();
    }

    private String toAbbreviatedString(Set s, char connector)
    {
        String JAVA_LANG = "java.lang.";
        String EXCEPTION = "Exception";
        Collection vmErrorThrowables = Manager.v().VM_ERRORS.exceptionsIncluded;
        boolean containsAllVmErrors = s.containsAll(vmErrorThrowables);
        StringBuffer buf = new StringBuffer();
        if(containsAllVmErrors)
        {
            buf.append(connector);
            buf.append("vmErrors");
        }
        Iterator it = sortedThrowableIterator(s);
        do
        {
            if(!it.hasNext())
                break;
            RefLikeType reflikeType = (RefLikeType)it.next();
            RefType baseType = null;
            if(reflikeType instanceof RefType)
            {
                baseType = (RefType)reflikeType;
                if(containsAllVmErrors && vmErrorThrowables.contains(baseType))
                    continue;
                buf.append(connector);
            } else
            if(reflikeType instanceof AnySubType)
            {
                buf.append(connector);
                buf.append('(');
                baseType = ((AnySubType)reflikeType).getBase();
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unsupported type ").append(reflikeType.getClass().getName()).toString());
            }
            String typeName = baseType.toString();
            int start = 0;
            int end = typeName.length();
            if(typeName.startsWith("java.lang."))
                start += "java.lang.".length();
            if(typeName.endsWith("Exception"))
                end -= "Exception".length();
            buf.append(typeName, start, end);
            if(reflikeType instanceof AnySubType)
                buf.append(')');
        } while(true);
        return buf.toString();
    }

    Collection typesIncluded()
    {
        return exceptionsIncluded;
    }

    Collection typesExcluded()
    {
        return exceptionsExcluded;
    }

    Map getMemoizedAdds()
    {
        if(memoizedAdds == null)
            return Collections.emptyMap();
        else
            return Collections.unmodifiableMap(memoizedAdds);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + exceptionsIncluded.hashCode();
        result = 31 * result + exceptionsExcluded.hashCode();
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            ThrowableSet other = (ThrowableSet)obj;
            return exceptionsIncluded.equals(other.exceptionsIncluded) && exceptionsExcluded.equals(other.exceptionsExcluded);
        }
    }

    private static final boolean INSTRUMENTING = false;
    private final SootClass JAVA_LANG_OBJECT_CLASS = Scene.v().getObjectType().getSootClass();
    protected final Set exceptionsIncluded;
    protected final Set exceptionsExcluded;
    protected Map memoizedAdds;
}
