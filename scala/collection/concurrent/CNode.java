// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.concurrent.forkjoin.ThreadLocalRandom;
import scala.math.Ordering;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.concurrent:
//            CNodeBase, CNode$, TrieMap, SNode, 
//            INode, BasicNode, Gen, TNode, 
//            MainNode, LNode

public final class CNode extends CNodeBase
{

    public static MainNode dual(SNode snode, int i, SNode snode1, int j, int k, Gen gen1)
    {
        return CNode$.MODULE$.dual(snode, i, snode1, j, k, gen1);
    }

    public int bitmap()
    {
        return bitmap;
    }

    public BasicNode[] array()
    {
        return array;
    }

    public Gen gen()
    {
        return gen;
    }

    public int cachedSize(Object ct)
    {
        int currsz = READ_SIZE();
        if(currsz == -1) goto _L2; else goto _L1
_L1:
        currsz;
          goto _L3
_L2:
        int sz = computeSize((TrieMap)ct);
        for(; READ_SIZE() == -1; CAS_SIZE(-1, sz));
        READ_SIZE();
_L3:
        return;
    }

    private int computeSize(TrieMap ct)
    {
        int sz;
label0:
        {
            int i = 0;
            sz = 0;
            int offset = array().length <= 0 ? 0 : ThreadLocalRandom.current().nextInt(0, array().length);
            BasicNode basicnode;
            do
            {
                if(i >= array().length)
                    break label0;
                int pos = (i + offset) % array().length;
                basicnode = array()[pos];
                if(basicnode instanceof SNode)
                {
                    sz++;
                } else
                {
                    if(!(basicnode instanceof INode))
                        break;
                    INode inode = (INode)basicnode;
                    sz += inode.cachedSize(ct);
                }
                i++;
            } while(true);
            throw new MatchError(basicnode);
        }
        return sz;
    }

    public CNode updatedAt(int pos, BasicNode nn, Gen gen)
    {
        int len = array().length;
        BasicNode narr[] = new BasicNode[len];
        Array$.MODULE$.copy(array(), 0, narr, 0, len);
        narr[pos] = nn;
        return new CNode(bitmap(), narr, gen);
    }

    public CNode removedAt(int pos, int flag, Gen gen)
    {
        BasicNode arr[] = array();
        int len = arr.length;
        BasicNode narr[] = new BasicNode[len - 1];
        Array$.MODULE$.copy(arr, 0, narr, 0, pos);
        Array$.MODULE$.copy(arr, pos + 1, narr, pos, len - pos - 1);
        return new CNode(bitmap() ^ flag, narr, gen);
    }

    public CNode insertedAt(int pos, int flag, BasicNode nn, Gen gen)
    {
        int len = array().length;
        int bmp = bitmap();
        BasicNode narr[] = new BasicNode[len + 1];
        Array$.MODULE$.copy(array(), 0, narr, 0, pos);
        narr[pos] = nn;
        Array$.MODULE$.copy(array(), pos, narr, pos + 1, len - pos);
        return new CNode(bmp | flag, narr, gen);
    }

    public CNode renewed(Gen ngen, TrieMap ct)
    {
        BasicNode narr[];
label0:
        {
            int i = 0;
            BasicNode arr[] = array();
            int len = arr.length;
            narr = new BasicNode[len];
            BasicNode basicnode;
            do
            {
                if(i >= len)
                    break label0;
                basicnode = arr[i];
                if(basicnode instanceof INode)
                {
                    INode inode = (INode)basicnode;
                    narr[i] = inode.copyToGen(ngen, ct);
                } else
                {
                    if(basicnode == null)
                        break;
                    narr[i] = basicnode;
                }
                i++;
            } while(true);
            throw new MatchError(basicnode);
        }
        return new CNode(bitmap(), narr, ngen);
    }

    private BasicNode resurrect(INode inode, Object inodemain)
    {
        Object obj;
        if(inodemain instanceof TNode)
        {
            TNode tnode = (TNode)inodemain;
            obj = tnode.copyUntombed();
        } else
        {
            obj = inode;
        }
        return ((BasicNode) (obj));
    }

    public MainNode toContracted(int lev)
    {
        if(array().length != 1 || lev <= 0) goto _L2; else goto _L1
_L1:
        Object obj;
        BasicNode basicnode = array()[0];
        if(basicnode instanceof SNode)
        {
            SNode snode = (SNode)basicnode;
            obj = snode.copyTombed();
        } else
        {
            obj = this;
        }
        obj;
          goto _L3
_L2:
        this;
_L3:
        return;
    }

    public MainNode toCompressed(TrieMap ct, int lev, Gen gen)
    {
        int bmp;
        BasicNode tmparray[];
label0:
        {
            bmp = bitmap();
            int i = 0;
            BasicNode arr[] = array();
            tmparray = new BasicNode[arr.length];
            BasicNode sub;
            do
            {
                if(i >= arr.length)
                    break label0;
                sub = arr[i];
                if(sub instanceof INode)
                {
                    INode inode = (INode)sub;
                    MainNode inodemain = inode.gcasRead(ct);
                    Predef$.MODULE$.assert(inodemain != null);
                    tmparray[i] = resurrect(inode, inodemain);
                } else
                {
                    if(!(sub instanceof SNode))
                        break;
                    SNode snode = (SNode)sub;
                    tmparray[i] = snode;
                }
                i++;
            } while(true);
            throw new MatchError(sub);
        }
        return (new CNode(bmp, tmparray, gen)).toContracted(lev);
    }

    public String string(int lev)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("CNode %x\n%s")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(bitmap()), Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])array()).map(new Serializable(lev) {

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
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(java/lang/String)))).mkString("\n")
        }))));
    }

    public Seq scala$collection$concurrent$CNode$$collectElems()
    {
        return (Seq)Predef$.MODULE$.refArrayOps((Object[])array()).flatMap(new Serializable() {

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
, Array$.MODULE$.fallbackCanBuildFrom(scala.Predef.DummyImplicit..MODULE$.dummyImplicit()));
    }

    private Seq collectLocalElems()
    {
        return (Seq)Predef$.MODULE$.refArrayOps((Object[])array()).flatMap(new Serializable() {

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
, Array$.MODULE$.fallbackCanBuildFrom(scala.Predef.DummyImplicit..MODULE$.dummyImplicit()));
    }

    public String toString()
    {
        Seq elems = collectLocalElems();
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("CNode(sz: %d; %s)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(elems.size()), ((TraversableOnce)elems.sorted(scala.math.Ordering.String..MODULE$)).mkString(", ")
        }))));
    }

    public CNode(int bitmap, BasicNode array[], Gen gen)
    {
        this.bitmap = bitmap;
        this.array = array;
        this.gen = gen;
        super();
    }

    private final int bitmap;
    private final BasicNode array[];
    private final Gen gen;
}
