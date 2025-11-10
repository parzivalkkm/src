// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.concurrent:
//            INode, INodeBase, CNode, BasicNode, 
//            LNode, SNode, MainNode, Gen, 
//            TNode

public final class CNode$
{

    public MainNode dual(SNode x, int xhc, SNode y, int yhc, int lev, Gen gen)
    {
        if(lev >= 35) goto _L2; else goto _L1
_L1:
        int xidx;
        int yidx;
        int bmp;
        xidx = xhc >>> lev & 0x1f;
        yidx = yhc >>> lev & 0x1f;
        bmp = 1 << xidx | 1 << yidx;
        if(xidx != yidx) goto _L4; else goto _L3
_L3:
        INode subinode;
        subinode = new INode(gen);
        subinode.mainnode = dual(x, xhc, y, yhc, lev + 5, gen);
        new CNode(bmp, (BasicNode[])(Object[])(new BasicNode[] {
            subinode
        }), gen);
          goto _L5
_L4:
        xidx >= yidx ? new CNode(bmp, (BasicNode[])(Object[])(new BasicNode[] {
            y, x
        }), gen) : new CNode(bmp, (BasicNode[])(Object[])(new BasicNode[] {
            x, y
        }), gen);
          goto _L5
_L2:
        new LNode(x.k(), x.v(), y.k(), y.v());
_L5:
        return;
    }

    private CNode$()
    {
    }

    public static final CNode$ MODULE$ = this;

    static 
    {
        new CNode$();
    }

    // Unreferenced inner class scala/collection/concurrent/CNode$$anonfun$string$1

/* anonymous class */
    public class anonfun.string._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(BasicNode x$2)
        {
            return x$2.string(lev$3 + 1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((BasicNode)v1);
        }

        public static final long serialVersionUID = 0L;
        private final int lev$3;

            public 
            {
                this.lev$3 = lev$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/concurrent/CNode$$anonfun$collectLocalElems$1

/* anonymous class */
    public class anonfun.collectLocalElems._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Iterable apply(BasicNode x0$2)
        {
label0:
            {
                Iterable iterable;
                if(x0$2 instanceof SNode)
                {
                    SNode snode = (SNode)x0$2;
                    iterable = Option$.MODULE$.option2Iterable(new Some(snode.kvPair()._2().toString()));
                } else
                {
                    if(!(x0$2 instanceof INode))
                        break label0;
                    INode inode = (INode)x0$2;
                    String s = inode.toString();
                    Predef$ predef$ = Predef$.MODULE$;
                    iterable = Option$.MODULE$.option2Iterable(new Some((new StringBuilder()).append((String)(new StringOps(s)).drop(14)).append("(").append(inode.gen).append(")").toString()));
                }
                return iterable;
            }
            throw new MatchError(x0$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((BasicNode)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/concurrent/CNode$$anonfun$scala$collection$concurrent$CNode$$collectElems$1

/* anonymous class */
    public class anonfun.scala.collection.concurrent.CNode..collectElems._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Iterable apply(BasicNode x0$1)
        {
label0:
            {
                MainNode mainnode;
label1:
                {
                    Object obj1;
                    if(x0$1 instanceof SNode)
                    {
                        SNode snode = (SNode)x0$1;
                        obj1 = Option$.MODULE$.option2Iterable(new Some(snode.kvPair()));
                    } else
                    {
                        if(!(x0$1 instanceof INode))
                            break label0;
                        INode inode = (INode)x0$1;
                        mainnode = inode.mainnode;
                        Object obj;
                        if(mainnode instanceof TNode)
                        {
                            TNode tnode = (TNode)mainnode;
                            obj = Option$.MODULE$.option2Iterable(new Some(tnode.kvPair()));
                        } else
                        if(mainnode instanceof LNode)
                        {
                            LNode lnode = (LNode)mainnode;
                            obj = lnode.listmap().toList();
                        } else
                        {
                            if(!(mainnode instanceof CNode))
                                break label1;
                            CNode cnode = (CNode)mainnode;
                            obj = cnode.scala$collection$concurrent$CNode$$collectElems();
                        }
                        obj1 = obj;
                    }
                    return ((Iterable) (obj1));
                }
                throw new MatchError(mainnode);
            }
            throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((BasicNode)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
