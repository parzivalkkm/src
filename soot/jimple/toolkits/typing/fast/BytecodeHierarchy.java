// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytecodeHierarchy.java

package soot.jimple.toolkits.typing.fast;

import java.util.*;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            BottomType, WeakObjectType, IHierarchy, TypeResolver, 
//            IntUtils

public class BytecodeHierarchy
    implements IHierarchy
{
    private static class AncestryTreeNode
    {

        public final AncestryTreeNode next;
        public final RefType type;

        public AncestryTreeNode(AncestryTreeNode next, RefType type)
        {
            this.next = next;
            this.type = type;
        }
    }


    public BytecodeHierarchy()
    {
    }

    private static Collection buildAncestryTree(RefType root)
    {
        if(root.getSootClass().isPhantom())
            return Collections.emptyList();
        LinkedList leafs = new LinkedList();
        leafs.add(new AncestryTreeNode(null, root));
        LinkedList r = new LinkedList();
        RefType objectType = Scene.v().getObjectType();
        do
        {
            if(leafs.isEmpty())
                break;
            AncestryTreeNode node = (AncestryTreeNode)leafs.remove();
            if(TypeResolver.typesEqual(node.type, objectType))
            {
                r.add(node);
            } else
            {
                SootClass sc = node.type.getSootClass();
                SootClass i;
                for(Iterator iterator = sc.getInterfaces().iterator(); iterator.hasNext(); leafs.add(new AncestryTreeNode(node, i.getType())))
                    i = (SootClass)iterator.next();

                if((!sc.isInterface() || sc.getInterfaceCount() == 0) && !sc.isPhantom() && sc.hasSuperclass())
                    leafs.add(new AncestryTreeNode(node, sc.getSuperclass().getType()));
            }
        } while(true);
        return r;
    }

    private static RefType leastCommonNode(AncestryTreeNode a, AncestryTreeNode b)
    {
        RefType r = null;
        for(; a != null && b != null && TypeResolver.typesEqual(a.type, b.type); b = b.next)
        {
            r = a.type;
            a = a.next;
        }

        return r;
    }

    public static Collection lcas_(Type a, Type b)
    {
        return lcas_(a, b, false);
    }

    public static Collection lcas_(Type a, Type b, boolean useWeakObjectType)
    {
        if(TypeResolver.typesEqual(a, b))
            return Collections.singletonList(a);
        if(a instanceof BottomType)
            return Collections.singletonList(b);
        if(b instanceof BottomType)
            return Collections.singletonList(a);
        if((a instanceof WeakObjectType) && (b instanceof RefType))
            return Collections.singletonList(b);
        if((b instanceof WeakObjectType) && (a instanceof RefType))
            return Collections.singletonList(a);
        if((a instanceof IntegerType) && (b instanceof IntegerType))
        {
            int m = Math.max(IntUtils.getMaxValue((IntegerType)a), IntUtils.getMaxValue((IntegerType)b));
            return Collections.singletonList((Type)IntUtils.getTypeByWidth(m));
        }
        if((a instanceof IntegerType) && (b instanceof FloatType))
            return Collections.singletonList(FloatType.v());
        if((b instanceof IntegerType) && (a instanceof FloatType))
            return Collections.singletonList(FloatType.v());
        if((a instanceof PrimType) || (b instanceof PrimType))
            return Collections.emptyList();
        if(a instanceof NullType)
            return Collections.singletonList(b);
        if(b instanceof NullType)
            return Collections.singletonList(a);
        if((a instanceof ArrayType) && (b instanceof ArrayType))
        {
            Type eta = ((ArrayType)a).getElementType();
            Type etb = ((ArrayType)b).getElementType();
            Collection ts;
            if((eta instanceof PrimType) || (etb instanceof PrimType))
                ts = Collections.emptyList();
            else
                ts = lcas_(eta, etb);
            LinkedList r = new LinkedList();
            if(ts.isEmpty())
            {
                if(useWeakObjectType)
                {
                    r.add(new WeakObjectType(Scene.v().getObjectType().toString()));
                } else
                {
                    r.add(RefType.v(Scene.v().getObjectType().toString()));
                    r.add(RefType.v("java.io.Serializable"));
                    r.add(RefType.v("java.lang.Cloneable"));
                }
            } else
            {
                Type t;
                for(Iterator iterator1 = ts.iterator(); iterator1.hasNext(); r.add(t.makeArrayType()))
                    t = (Type)iterator1.next();

            }
            return r;
        }
        if((a instanceof ArrayType) || (b instanceof ArrayType))
        {
            Type rt = (a instanceof ArrayType) ? b : a;
            LinkedList r = new LinkedList();
            if(!TypeResolver.typesEqual(Scene.v().getObjectType(), rt))
            {
                RefType refSerializable = RefType.v("java.io.Serializable");
                if(ancestor_(refSerializable, rt))
                    r.add(refSerializable);
                RefType refCloneable = RefType.v("java.lang.Cloneable");
                if(ancestor_(refCloneable, rt))
                    r.add(refCloneable);
            }
            if(r.isEmpty())
                r.add(Scene.v().getObjectType());
            return r;
        }
        Collection treea = buildAncestryTree((RefType)a);
        Collection treeb = buildAncestryTree((RefType)b);
        LinkedList r = new LinkedList();
        for(Iterator iterator = treea.iterator(); iterator.hasNext();)
        {
            AncestryTreeNode nodea = (AncestryTreeNode)iterator.next();
            Iterator iterator2 = treeb.iterator();
            while(iterator2.hasNext()) 
            {
                AncestryTreeNode nodeb = (AncestryTreeNode)iterator2.next();
                RefType t = leastCommonNode(nodea, nodeb);
                boolean least = true;
                ListIterator i = r.listIterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    Type t_ = (Type)i.next();
                    if(ancestor_(t, t_))
                    {
                        least = false;
                        break;
                    }
                    if(ancestor_(t_, t))
                        i.remove();
                } while(true);
                if(least)
                    r.add(t);
            }
        }

        if(r.isEmpty())
            r.add(Scene.v().getObjectType());
        return r;
    }

    public static boolean ancestor_(Type ancestor, Type child)
    {
        if(TypeResolver.typesEqual(ancestor, child))
            return true;
        if(child instanceof BottomType)
            return true;
        if(ancestor instanceof BottomType)
            return false;
        if((ancestor instanceof IntegerType) && (child instanceof IntegerType))
            return true;
        if((ancestor instanceof PrimType) || (child instanceof PrimType))
            return false;
        if(child instanceof NullType)
            return true;
        if(ancestor instanceof NullType)
            return false;
        else
            return Scene.v().getOrMakeFastHierarchy().canStoreType(child, ancestor);
    }

    private static Deque superclassPath(RefType t, RefType anchor)
    {
        Deque r = new ArrayDeque();
        r.addFirst(t);
        if(TypeResolver.typesEqual(t, anchor))
            return r;
        SootClass sc = t.getSootClass();
        RefType cur;
        do
        {
            if(!sc.hasSuperclass())
                break;
            sc = sc.getSuperclass();
            cur = sc.getType();
            r.addFirst(cur);
        } while(!TypeResolver.typesEqual(cur, anchor));
        if(!TypeResolver.typesEqual((Type)r.getFirst(), anchor))
            r.addFirst(anchor);
        return r;
    }

    public static RefType lcsc(RefType a, RefType b)
    {
        return lcsc(a, b, Scene.v().getObjectType());
    }

    public static RefType lcsc(RefType a, RefType b, RefType anchor)
    {
        if(a == b)
            return a;
        Deque pathA = superclassPath(a, anchor);
        Deque pathB = superclassPath(b, anchor);
        RefType r = null;
        for(; !pathA.isEmpty() && !pathB.isEmpty() && TypeResolver.typesEqual((Type)pathA.getFirst(), (Type)pathB.getFirst()); pathB.removeFirst())
            r = (RefType)pathA.removeFirst();

        return r;
    }

    public Collection lcas(Type a, Type b, boolean useWeakObjectType)
    {
        return lcas_(a, b, useWeakObjectType);
    }

    public boolean ancestor(Type ancestor, Type child)
    {
        return ancestor_(ancestor, child);
    }
}
