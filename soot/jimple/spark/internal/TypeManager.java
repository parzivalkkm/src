// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeManager.java

package soot.jimple.spark.internal;

import java.util.*;
import java.util.function.Supplier;
import soot.*;
import soot.jimple.spark.pag.*;
import soot.jimple.toolkits.typing.fast.WeakObjectType;
import soot.util.*;
import soot.util.queue.QueueReader;

public final class TypeManager
{

    public TypeManager(PAG pag)
    {
        class2allocs = new HashMap(1024);
        anySubtypeAllocs = new LinkedList();
        typeMask = null;
        fh = null;
        allocNodeListener = null;
        this.pag = pag;
    }

    public static boolean isUnresolved(Type type)
    {
        if(type instanceof ArrayType)
        {
            ArrayType at = (ArrayType)type;
            type = at.getArrayElementType();
        }
        if(!(type instanceof RefType))
            return false;
        RefType rt = (RefType)type;
        if(!rt.hasSootClass())
            if(rt instanceof WeakObjectType)
            {
                SootClass c = Scene.v().forceResolve(rt.getClassName(), 1);
                if(c == null)
                    return true;
                rt.setSootClass(c);
            } else
            {
                return true;
            }
        SootClass cl = rt.getSootClass();
        return cl.resolvingLevel() < 1;
    }

    public final BitVector get(Type type)
    {
        if(type == null)
            return null;
        while(allocNodeListener.hasNext()) 
        {
            AllocNode n = (AllocNode)allocNodeListener.next();
            Type nt = n.getType();
            Iterable types;
            if((nt instanceof NullType) || (nt instanceof AnySubType))
                types = Scene.v().getTypeNumberer();
            else
                types = Scene.v().getOrMakeFastHierarchy().canStoreTypeList(nt);
            Iterator iterator = types.iterator();
            while(iterator.hasNext()) 
            {
                Type t = (Type)iterator.next();
                if((t instanceof RefLikeType) && !(t instanceof AnySubType) && !isUnresolved(t))
                {
                    BitVector mask = (BitVector)typeMask.get(t);
                    if(mask == null)
                    {
                        typeMask.put(t, mask = new BitVector());
                        Iterator iterator1 = pag.getAllocNodeNumberer().iterator();
                        while(iterator1.hasNext()) 
                        {
                            AllocNode an = (AllocNode)iterator1.next();
                            if(castNeverFails(an.getType(), t))
                                mask.set(an.getNumber());
                        }
                    } else
                    {
                        mask.set(n.getNumber());
                    }
                }
            }
        }
        BitVector ret = (BitVector)typeMask.get(type);
        if(ret == null && fh != null)
        {
            SootClass curClass = ((RefType)type).getSootClass();
            if(curClass.isPhantom())
                return new BitVector();
            while(curClass.hasSuperclass()) 
            {
                curClass = curClass.getSuperclass();
                if((type instanceof RefType) && curClass.isPhantom())
                    return new BitVector();
            }
            throw new RuntimeException((new StringBuilder()).append("Type mask not found for type ").append(type).toString());
        } else
        {
            return ret;
        }
    }

    public final void clearTypeMask()
    {
        typeMask = null;
    }

    public final void makeTypeMask()
    {
        RefType.v("java.lang.Class");
        typeMask = new LargeNumberedMap(Scene.v().getTypeNumberer());
        if(fh == null)
            return;
        initClass2allocs();
        makeClassTypeMask(Scene.v().getSootClass(Scene.v().getObjectType().getClassName()));
        BitVector visitedTypes = new BitVector();
        Type t;
        for(Iterator it = typeMask.keyIterator(); it.hasNext(); visitedTypes.set(t.getNumber()))
            t = (Type)it.next();

        ArrayNumberer allocNodes = pag.getAllocNodeNumberer();
        Iterator iterator = Scene.v().getTypeNumberer().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Type t = (Type)iterator.next();
            if((t instanceof RefLikeType) && !(t instanceof AnySubType) && !isUnresolved(t))
                if((t instanceof RefType) && t != rtObject && t != rtSerializable && t != rtCloneable)
                {
                    RefType rt = (RefType)t;
                    SootClass sc = rt.getSootClass();
                    if(sc.isInterface())
                        makeMaskOfInterface(sc);
                    if(!visitedTypes.get(t.getNumber()) && !rt.getSootClass().isPhantom())
                        makeClassTypeMask(rt.getSootClass());
                } else
                {
                    BitVector mask = new BitVector(allocNodes.size());
                    Iterator iterator1 = allocNodes.iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        Node n = (Node)iterator1.next();
                        if(castNeverFails(n.getType(), t))
                            mask.set(n.getNumber());
                    } while(true);
                    typeMask.put(t, mask);
                }
        } while(true);
        allocNodeListener = pag.allocNodeListener();
    }

    public final boolean castNeverFails(Type src, Type dst)
    {
        if(dst == null)
            return true;
        if(dst == src)
            return true;
        if(src == null)
            return false;
        if(src instanceof NullType)
            return true;
        if(src instanceof AnySubType)
            return true;
        if(dst instanceof NullType)
            return false;
        if(dst instanceof AnySubType)
            throw new RuntimeException((new StringBuilder()).append("oops src=").append(src).append(" dst=").append(dst).toString());
        FastHierarchy fh = getFastHierarchy();
        if(fh == null)
            return true;
        else
            return fh.canStoreType(src, dst);
    }

    public void setFastHierarchy(Supplier fh)
    {
        this.fh = fh;
    }

    public FastHierarchy getFastHierarchy()
    {
        return fh != null ? (FastHierarchy)fh.get() : null;
    }

    private void initClass2allocs()
    {
        AllocNode an;
        for(Iterator iterator = pag.getAllocNodeNumberer().iterator(); iterator.hasNext(); addAllocNode(an))
            an = (AllocNode)iterator.next();

    }

    private final void addAllocNode(final AllocNode alloc)
    {
        alloc.getType().apply(new TypeSwitch() {

            public final void caseRefType(RefType t)
            {
                SootClass cl = t.getSootClass();
                List list;
                if((list = (List)class2allocs.get(cl)) == null)
                {
                    list = new LinkedList();
                    class2allocs.put(cl, list);
                }
                list.add(alloc);
            }

            public final void caseAnySubType(AnySubType t)
            {
                anySubtypeAllocs.add(alloc);
            }

            final AllocNode val$alloc;
            final TypeManager this$0;

            
            {
                this.this$0 = TypeManager.this;
                alloc = allocnode;
                super();
            }
        }
);
    }

    private final BitVector makeClassTypeMask(SootClass clazz)
    {
        BitVector cachedMask = (BitVector)typeMask.get(clazz.getType());
        if(cachedMask != null)
            return cachedMask;
        int nBits = pag.getAllocNodeNumberer().size();
        BitVector mask = new BitVector(nBits);
        List allocs = null;
        if(clazz.isConcrete())
            allocs = (List)class2allocs.get(clazz);
        if(allocs != null)
        {
            AllocNode an;
            for(Iterator iterator = allocs.iterator(); iterator.hasNext(); mask.set(an.getNumber()))
                an = (AllocNode)iterator.next();

        }
        Collection subclasses = ((FastHierarchy)fh.get()).getSubclassesOf(clazz);
        if(subclasses == Collections.EMPTY_LIST)
        {
            AllocNode an;
            for(Iterator iterator1 = anySubtypeAllocs.iterator(); iterator1.hasNext(); mask.set(an.getNumber()))
                an = (AllocNode)iterator1.next();

            typeMask.put(clazz.getType(), mask);
            return mask;
        }
        SootClass subcl;
        for(Iterator iterator2 = subclasses.iterator(); iterator2.hasNext(); mask.or(makeClassTypeMask(subcl)))
            subcl = (SootClass)iterator2.next();

        typeMask.put(clazz.getType(), mask);
        return mask;
    }

    private final BitVector makeMaskOfInterface(SootClass interf)
    {
        if(!interf.isInterface())
            throw new RuntimeException();
        BitVector ret = new BitVector(pag.getAllocNodeNumberer().size());
        typeMask.put(interf.getType(), ret);
        Collection implementers = getFastHierarchy().getAllImplementersOfInterface(interf);
        BitVector other;
        for(Iterator iterator = implementers.iterator(); iterator.hasNext(); ret.or(other))
        {
            SootClass impl = (SootClass)iterator.next();
            other = (BitVector)typeMask.get(impl.getType());
            if(other == null)
                other = makeClassTypeMask(impl);
        }

        if(implementers.size() == 0)
        {
            AllocNode an;
            for(Iterator iterator1 = anySubtypeAllocs.iterator(); iterator1.hasNext(); ret.set(an.getNumber()))
                an = (AllocNode)iterator1.next();

        }
        return ret;
    }

    private Map class2allocs;
    private List anySubtypeAllocs;
    protected final RefType rtObject = Scene.v().getObjectType();
    protected final RefType rtSerializable = RefType.v("java.io.Serializable");
    protected final RefType rtCloneable = RefType.v("java.lang.Cloneable");
    private LargeNumberedMap typeMask;
    protected Supplier fh;
    protected PAG pag;
    protected QueueReader allocNodeListener;


}
