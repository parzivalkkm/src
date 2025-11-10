// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import scala.*;
import scala.collection.immutable.*;
import scala.math.Equiv;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.concurrent:
//            INodeBase, INode$, MainNode, TrieMap, 
//            FailedNode, CNode, SNode, CNode$, 
//            TNode, LNode, Gen, BasicNode

public final class INode extends INodeBase
{

    public static INode newRootNode()
    {
        return INode$.MODULE$.newRootNode();
    }

    public static Object KEY_ABSENT()
    {
        return INode$.MODULE$.KEY_ABSENT();
    }

    public static Object KEY_PRESENT()
    {
        return INode$.MODULE$.KEY_PRESENT();
    }

    public void WRITE(MainNode nval)
    {
        INodeBase.updater.set(this, nval);
    }

    public boolean CAS(MainNode old, MainNode n)
    {
        return INodeBase.updater.compareAndSet(this, old, n);
    }

    public MainNode gcasRead(TrieMap ct)
    {
        return GCAS_READ(ct);
    }

    public MainNode GCAS_READ(TrieMap ct)
    {
        MainNode m = mainnode;
        MainNode prevval = m.prev;
        return prevval != null ? GCAS_Complete(m, ct) : m;
    }

    private MainNode GCAS_Complete(MainNode m, TrieMap ct)
    {
_L12:
        if(m != null) goto _L2; else goto _L1
_L1:
        null;
          goto _L3
_L2:
        INode ctr;
        MainNode prev;
        prev = m.prev;
        ctr = ct.readRoot(true);
        if(prev != null) goto _L5; else goto _L4
_L4:
        MainNode mainnode = m;
          goto _L6
_L5:
        if(!(prev instanceof FailedNode)) goto _L8; else goto _L7
_L7:
        FailedNode failednode = (FailedNode)prev;
        if(CAS(m, failednode.prev))
        {
            mainnode = failednode.prev;
        } else
        {
            m = this.mainnode;
            continue; /* Loop/switch isn't completed */
        }
          goto _L6
_L8:
        if(prev == null)
            break; /* Loop/switch isn't completed */
        if(ctr.gen != gen || !ct.nonReadOnly()) goto _L10; else goto _L9
_L9:
        if(!m.CAS_PREV(prev, null))
            continue; /* Loop/switch isn't completed */
        mainnode = m;
_L6:
        mainnode;
_L3:
        return;
_L10:
        m.CAS_PREV(prev, new FailedNode(prev));
        m = this.mainnode;
        if(true) goto _L12; else goto _L11
_L11:
        throw new MatchError(prev);
    }

    public boolean GCAS(MainNode old, MainNode n, TrieMap ct)
    {
        n.WRITE_PREV(old);
        if(!CAS(old, n)) goto _L2; else goto _L1
_L1:
        GCAS_Complete(n, ct);
        n.prev == null;
          goto _L3
_L2:
        false;
_L3:
        return;
    }

    private boolean equal(Object k1, Object k2, TrieMap ct)
    {
        return ct.equality().equiv(k1, k2);
    }

    private INode inode(MainNode cn)
    {
        INode nin = new INode(gen);
        nin.WRITE(cn);
        return nin;
    }

    public INode copyToGen(Gen ngen, TrieMap ct)
    {
        INode nin = new INode(ngen);
        MainNode main = GCAS_READ(ct);
        nin.WRITE(main);
        return nin;
    }

    public boolean rec_insert(Object k, Object v, int hc, int lev, INode parent, Gen startgen, TrieMap ct)
    {
        MainNode m;
label0:
        {
            boolean flag2;
label1:
            {
label2:
                {
                    int pos;
                    int flag;
                    CNode cnode;
label3:
                    {
                        BasicNode basicnode;
label4:
                        {
                            boolean flag1;
label5:
                            {
label6:
                                {
label7:
                                    do
                                        do
                                        {
                                            m = GCAS_READ(ct);
                                            if(!(m instanceof CNode))
                                                break label2;
                                            cnode = (CNode)m;
                                            int idx = hc >>> lev & 0x1f;
                                            flag = 1 << idx;
                                            int bmp = cnode.bitmap();
                                            int mask = flag - 1;
                                            pos = Integer.bitCount(bmp & mask);
                                            if((bmp & flag) == 0)
                                                break label3;
                                            basicnode = cnode.array()[pos];
                                            if(!(basicnode instanceof INode))
                                                break label6;
                                            INode inode1 = (INode)basicnode;
                                            if(startgen != inode1.gen)
                                                continue label7;
                                            parent = this;
                                            lev = lev + 5;
                                            this = inode1;
                                        } while(true);
                                    while(GCAS(cnode, cnode.renewed(startgen, ct), ct));
                                    flag1 = false;
                                    break label5;
                                }
                                if(!(basicnode instanceof SNode))
                                    break label4;
                                SNode snode = (SNode)basicnode;
                                if(snode.hc() == hc && equal(snode.k(), k, ct))
                                {
                                    flag1 = GCAS(cnode, cnode.updatedAt(pos, new SNode(k, v, hc), gen), ct);
                                } else
                                {
                                    CNode rn = cnode.gen() != gen ? cnode.renewed(gen, ct) : cnode;
                                    CNode nn = rn.updatedAt(pos, inode(CNode$.MODULE$.dual(snode, snode.hc(), new SNode(k, v, hc), hc, lev + 5, gen)), gen);
                                    flag1 = GCAS(cnode, nn, ct);
                                }
                            }
                            flag2 = flag1;
                            break label1;
                        }
                        throw new MatchError(basicnode);
                    }
                    CNode rn = cnode.gen() != gen ? cnode.renewed(gen, ct) : cnode;
                    CNode ncnode = rn.insertedAt(pos, flag, new SNode(k, v, hc), gen);
                    flag2 = GCAS(cnode, ncnode, ct);
                    break label1;
                }
                if(m instanceof TNode)
                {
                    clean(parent, ct, lev - 5);
                    flag2 = false;
                } else
                {
                    if(!(m instanceof LNode))
                        break label0;
                    LNode lnode = (LNode)m;
                    LNode nn = lnode.inserted(k, v);
                    flag2 = GCAS(lnode, nn, ct);
                }
            }
            return flag2;
        }
        throw new MatchError(m);
    }

    public Option rec_insertif(Object k, Object v, int hc, Object cond, int lev, INode parent, Gen startgen, 
            TrieMap ct)
    {
        Option option;
        LNode lnode;
        Object obj13;
        Object obj14;
        MainNode m;
label0:
        {
            int pos;
            int flag;
            CNode cnode;
label1:
            {
                BasicNode basicnode;
label2:
                {
                    Object obj4;
label3:
                    {
label4:
                        {
label5:
                            do
                                do
                                {
                                    m = GCAS_READ(ct);
                                    if(!(m instanceof CNode))
                                        break label0;
                                    cnode = (CNode)m;
                                    int idx = hc >>> lev & 0x1f;
                                    flag = 1 << idx;
                                    int bmp = cnode.bitmap();
                                    int mask = flag - 1;
                                    pos = Integer.bitCount(bmp & mask);
                                    if((bmp & flag) == 0)
                                        break label1;
                                    basicnode = cnode.array()[pos];
                                    if(!(basicnode instanceof INode))
                                        break label4;
                                    INode inode1 = (INode)basicnode;
                                    if(startgen != inode1.gen)
                                        continue label5;
                                    parent = this;
                                    lev = lev + 5;
                                    this = inode1;
                                } while(true);
                            while(GCAS(cnode, cnode.renewed(startgen, ct), ct));
                            obj4 = null;
                            break label3;
                        }
                        if(!(basicnode instanceof SNode))
                            break label2;
                        SNode snode = (SNode)basicnode;
                        Object obj;
                        Object obj1;
                        Object obj2;
                        Object obj3;
                        if(cond == null)
                        {
                            if(snode.hc() == hc && equal(snode.k(), k, ct))
                            {
                                obj3 = GCAS(cnode, cnode.updatedAt(pos, new SNode(k, v, hc), gen), ct) ? ((Object) (new Some(snode.v()))) : null;
                            } else
                            {
                                CNode rn = cnode.gen() != gen ? cnode.renewed(gen, ct) : cnode;
                                CNode nn = rn.updatedAt(pos, inode(CNode$.MODULE$.dual(snode, snode.hc(), new SNode(k, v, hc), hc, lev + 5, gen)), gen);
                                obj3 = GCAS(cnode, nn, ct) ? ((Object) (None$.MODULE$)) : null;
                            }
                        } else
                        if((obj = INode$.MODULE$.KEY_ABSENT()) != cond ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, cond) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, cond) : obj.equals(cond) : false : true)
                        {
                            if(snode.hc() == hc && equal(snode.k(), k, ct))
                            {
                                obj3 = new Some(snode.v());
                            } else
                            {
                                CNode rn = cnode.gen() != gen ? cnode.renewed(gen, ct) : cnode;
                                CNode nn = rn.updatedAt(pos, inode(CNode$.MODULE$.dual(snode, snode.hc(), new SNode(k, v, hc), hc, lev + 5, gen)), gen);
                                obj3 = GCAS(cnode, nn, ct) ? ((Object) (None$.MODULE$)) : null;
                            }
                        } else
                        if((obj1 = INode$.MODULE$.KEY_PRESENT()) != cond ? obj1 != null ? (obj1 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj1, cond) : (obj1 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj1, cond) : obj1.equals(cond) : false : true)
                            obj3 = snode.hc() != hc || !equal(snode.k(), k, ct) ? ((Object) (None$.MODULE$)) : ((Object) (GCAS(cnode, cnode.updatedAt(pos, new SNode(k, v, hc), gen), ct) ? ((Object) (new Some(snode.v()))) : null));
                        else
                            obj3 = snode.hc() != hc || !equal(snode.k(), k, ct) || ((obj2 = snode.v()) != cond ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, cond) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, cond) : !obj2.equals(cond) : true : false) ? ((Object) (None$.MODULE$)) : ((Object) (GCAS(cnode, cnode.updatedAt(pos, new SNode(k, v, hc), gen), ct) ? ((Object) (new Some(snode.v()))) : null));
                        obj4 = obj3;
                    }
                    obj14 = obj4;
                    break MISSING_BLOCK_LABEL_1741;
                }
                throw new MatchError(basicnode);
            }
            Object obj5;
            boolean flag1;
            if(cond == null)
                flag1 = true;
            else
            if((obj5 = INode$.MODULE$.KEY_ABSENT()) != cond ? obj5 != null ? (obj5 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj5, cond) : (obj5 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj5, cond) : obj5.equals(cond) : false : true)
                flag1 = true;
            else
                flag1 = false;
            Object obj6;
            None$ none$;
            if(flag1)
            {
                CNode rn = cnode.gen() != gen ? cnode.renewed(gen, ct) : cnode;
                CNode ncnode = rn.insertedAt(pos, flag, new SNode(k, v, hc), gen);
                none$ = GCAS(cnode, ncnode, ct) ? None$.MODULE$ : null;
            } else
            if((obj6 = INode$.MODULE$.KEY_PRESENT()) != cond ? obj6 != null ? (obj6 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj6, cond) : (obj6 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj6, cond) : obj6.equals(cond) : false : true)
                none$ = None$.MODULE$;
            else
                none$ = None$.MODULE$;
            obj14 = none$;
            break MISSING_BLOCK_LABEL_1741;
        }
        if(m instanceof TNode)
        {
            clean(parent, ct, lev - 5);
            obj14 = null;
            break MISSING_BLOCK_LABEL_1741;
        }
        if(!(m instanceof LNode))
            break MISSING_BLOCK_LABEL_1744;
        lnode = (LNode)m;
        if(cond == null)
        {
            Option optv = lnode.get(k);
            obj13 = insertln$1(k, v, ct, lnode) ? ((Object) (optv)) : null;
            break MISSING_BLOCK_LABEL_1737;
        }
        Object obj7;
        if((obj7 = INode$.MODULE$.KEY_ABSENT()) != cond ? obj7 != null ? (obj7 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj7, cond) : (obj7 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj7, cond) : !obj7.equals(cond) : true : false)
            break MISSING_BLOCK_LABEL_1414;
        option = lnode.get(k);
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_1370;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_1403;
        break MISSING_BLOCK_LABEL_1378;
        option;
        equals();
        JVM INSTR ifeq 1403;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_1378;
_L2:
        break MISSING_BLOCK_LABEL_1403;
        Object obj8;
        obj8 = insertln$1(k, v, ct, lnode) ? ((Object) (None$.MODULE$)) : null;
        break MISSING_BLOCK_LABEL_1407;
        obj8 = option;
        obj13 = obj8;
        break MISSING_BLOCK_LABEL_1737;
        Object obj10;
        Option option1;
        Object obj9;
        if((obj9 = INode$.MODULE$.KEY_PRESENT()) != cond ? obj9 != null ? (obj9 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj9, cond) : (obj9 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj9, cond) : !obj9.equals(cond) : true : false)
            break MISSING_BLOCK_LABEL_1596;
        option1 = lnode.get(k);
        if(option1 instanceof Some)
        {
            Some some = (Some)option1;
            obj10 = insertln$1(k, v, ct, lnode) ? ((Object) (new Some(some.x()))) : null;
            break MISSING_BLOCK_LABEL_1579;
        }
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_1566;
        JVM INSTR pop ;
        if(option1 != null)
            break MISSING_BLOCK_LABEL_1586;
        break MISSING_BLOCK_LABEL_1574;
        option1;
        equals();
        JVM INSTR ifeq 1586;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_1574;
_L4:
        break MISSING_BLOCK_LABEL_1586;
        obj10 = None$.MODULE$;
        obj13 = obj10;
        break MISSING_BLOCK_LABEL_1737;
        throw new MatchError(option1);
        Object obj12;
label6:
        {
            Option option2 = lnode.get(k);
            if(option2 instanceof Some)
            {
                Some some1 = (Some)option2;
                Object obj11;
                if((obj11 = some1.x()) != cond ? obj11 != null ? (obj11 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj11, cond) : (obj11 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj11, cond) : obj11.equals(cond) : false : true)
                {
                    obj12 = insertln$1(k, v, ct, lnode) ? ((Object) (new Some(cond))) : null;
                    break label6;
                }
            }
            obj12 = None$.MODULE$;
        }
        obj13 = obj12;
        obj14 = obj13;
        return ((Option) (obj14));
        throw new MatchError(m);
    }

    public Object rec_lookup(Object k, int hc, int lev, INode parent, Gen startgen, TrieMap ct)
    {
        Object obj2;
        MainNode m;
label0:
        do
label1:
            do
            {
label2:
                {
                    m = GCAS_READ(ct);
                    if(!(m instanceof CNode))
                        break label2;
                    CNode cnode = (CNode)m;
                    int idx = hc >>> lev & 0x1f;
                    int flag = 1 << idx;
                    int bmp = cnode.bitmap();
                    if((bmp & flag) == 0)
                    {
                        obj2 = null;
                        break MISSING_BLOCK_LABEL_327;
                    }
                    int pos = bmp != -1 ? Integer.bitCount(bmp & flag - 1) : idx;
                    BasicNode sub = cnode.array()[pos];
                    if(sub instanceof INode)
                    {
                        INode inode1 = (INode)sub;
                        if(!ct.isReadOnly() && startgen != inode1.gen)
                            continue label0;
                        parent = this;
                        lev = lev + 5;
                        this = inode1;
                    } else
                    {
label3:
                        {
                            Object obj1;
label4:
                            {
                                if(!(sub instanceof SNode))
                                    break label3;
                                SNode snode = (SNode)sub;
                                if(snode.hc() == hc)
                                {
                                    Object obj = snode.k();
                                    if(ct.equality().equiv(obj, k))
                                    {
                                        obj1 = snode.v();
                                        break label4;
                                    }
                                }
                                obj1 = null;
                            }
                            obj2 = obj1;
                            break MISSING_BLOCK_LABEL_327;
                        }
                        throw new MatchError(sub);
                    }
                }
            } while(true);
        while(GCAS(cnode, cnode.renewed(startgen, ct), ct));
        return INodeBase.RESTART;
        Option option1;
        if(m instanceof TNode)
        {
            TNode tnode = (TNode)m;
            obj2 = cleanReadOnly$1(tnode, k, hc, lev, parent, ct);
        } else
        {
            if(!(m instanceof LNode))
                break MISSING_BLOCK_LABEL_330;
            LNode lnode = (LNode)m;
            scala.Predef..less.colon.less less1;
            Option option;
            option1 = lnode.listmap().get(k);
            less1 = Predef$.MODULE$.conforms();
            option = option1;
            if(option1.isEmpty())
                obj2 = less1.apply(null);
            else
                obj2 = option.get();
        }
        return obj2;
        throw new MatchError(m);
    }

    public Option rec_remove(Object k, Object v, int hc, int lev, INode parent, Gen startgen, TrieMap ct)
    {
        int bmp;
        int flag;
        CNode cnode;
        MainNode m;
        m = GCAS_READ(ct);
        if(!(m instanceof CNode))
            break MISSING_BLOCK_LABEL_436;
        cnode = (CNode)m;
        int idx = hc >>> lev & 0x1f;
        bmp = cnode.bitmap();
        flag = 1 << idx;
        if((bmp & flag) != 0) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        Object obj1;
        BasicNode sub;
        int pos = Integer.bitCount(bmp & flag - 1);
        sub = cnode.array()[pos];
        if(sub instanceof INode)
        {
            INode inode1 = (INode)sub;
            obj1 = startgen != inode1.gen ? ((Object) (GCAS(cnode, cnode.renewed(startgen, ct), ct) ? ((Object) (rec_remove(k, v, hc, lev, parent, startgen, ct))) : null)) : ((Object) (inode1.rec_remove(k, v, hc, lev + 5, this, startgen, ct)));
        } else
        {
            if(!(sub instanceof SNode))
                break MISSING_BLOCK_LABEL_426;
            SNode snode = (SNode)sub;
            Object obj;
            MainNode ncn;
            obj1 = snode.hc() != hc || !equal(snode.k(), k, ct) || v != null && ((obj = snode.v()) != v ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, v) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, v) : !obj.equals(v) : true : false) ? ((Object) (None$.MODULE$)) : ((Object) (GCAS(cnode, ncn = cnode.removedAt(pos, flag, gen).toContracted(lev), ct) ? ((Object) (new Some(snode.v()))) : null));
        }
        obj1;
        None$ none$ = None$.MODULE$;
        if(obj1 != null) goto _L5; else goto _L4
_L4:
        JVM INSTR pop ;
        if(none$ == null) goto _L7; else goto _L6
_L5:
        none$;
        equals();
        JVM INSTR ifne 378;
           goto _L6 _L7
_L6:
        if(obj1 != null) goto _L8; else goto _L7
_L7:
        obj1;
          goto _L3
_L8:
        if(parent != null)
        {
            MainNode n = GCAS_READ(ct);
            if(n instanceof TNode)
                cleanParent$1(n, hc, lev, parent, startgen, ct);
        }
        obj1;
_L3:
        Object obj4;
        obj4;
        break MISSING_BLOCK_LABEL_661;
        throw new MatchError(sub);
        Object obj3;
label0:
        {
            if(m instanceof TNode)
            {
                clean(parent, ct, lev - 5);
                obj4 = null;
                break MISSING_BLOCK_LABEL_661;
            }
            if(!(m instanceof LNode))
                break MISSING_BLOCK_LABEL_664;
            LNode lnode = (LNode)m;
            if(v == null)
            {
                Option optv = lnode.get(k);
                MainNode nn = lnode.removed(k, ct);
                obj4 = GCAS(lnode, nn, ct) ? ((Object) (optv)) : null;
                break MISSING_BLOCK_LABEL_661;
            }
            Option option = lnode.get(k);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                Object obj2;
                if((obj2 = some.x()) != v ? obj2 != null ? (obj2 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj2, v) : (obj2 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj2, v) : obj2.equals(v) : false : true)
                {
                    MainNode nn = lnode.removed(k, ct);
                    obj3 = GCAS(lnode, nn, ct) ? ((Object) (some)) : null;
                    break label0;
                }
            }
            obj3 = None$.MODULE$;
        }
        obj4 = obj3;
        return ((Option) (obj4));
        throw new MatchError(m);
    }

    private void clean(INode nd, TrieMap ct, int lev)
    {
        MainNode m = nd.GCAS_READ(ct);
        if(m instanceof CNode)
        {
            CNode cnode = (CNode)m;
            nd.GCAS(cnode, cnode.toCompressed(ct, lev, gen), ct);
        }
    }

    public boolean isNullInode(TrieMap ct)
    {
        return GCAS_READ(ct) == null;
    }

    public int cachedSize(TrieMap ct)
    {
        MainNode m = GCAS_READ(ct);
        return m.cachedSize(ct);
    }

    public String string(int lev)
    {
        Predef$ predef$ = Predef$.MODULE$;
        new StringOps("%sINode -> %s");
        Predef$.MODULE$;
        Object aobj[] = new Object[2];
        aobj;
        aobj;
_L3:
        0;
        if(true) goto _L2; else goto _L1
_L1:
        Predef$ predef$1 = Predef$.MODULE$;
          goto _L3
_L2:
        (new StringOps("  ")).$times(lev);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_46;
_L4:
        1;
        break MISSING_BLOCK_LABEL_231;
        String s;
        MainNode mainnode = this.mainnode;
        if(mainnode == null)
            s = "<null>";
        else
        if(mainnode instanceof TNode)
        {
            TNode tnode = (TNode)mainnode;
            Predef$ predef$2 = Predef$.MODULE$;
            s = (new StringOps("TNode(%s, %s, %d, !)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                tnode.k(), tnode.v(), BoxesRunTime.boxToInteger(tnode.hc())
            }))));
        } else
        if(mainnode instanceof CNode)
        {
            CNode cnode = (CNode)mainnode;
            s = cnode.string(lev);
        } else
        if(mainnode instanceof LNode)
        {
            LNode lnode = (LNode)mainnode;
            s = lnode.string(lev);
        } else
        {
            Predef$ predef$3 = Predef$.MODULE$;
            s = (new StringOps("<elem: %s>")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                mainnode
            }))));
        }
          goto _L4
        s;
        JVM INSTR aastore ;
        genericWrapArray();
        format();
        return;
    }

    private final boolean insertln$1(Object k$1, Object v$1, TrieMap ct$1, LNode x4$1)
    {
        LNode nn = x4$1.inserted(k$1, v$1);
        return GCAS(x4$1, nn, ct$1);
    }

    private final Object cleanReadOnly$1(TNode tn, Object k$2, int hc$1, int lev$1, INode parent$1, TrieMap ct$2)
    {
        if(!ct$2.nonReadOnly()) goto _L2; else goto _L1
_L1:
        clean(parent$1, ct$2, lev$1 - 5);
        INodeBase.RESTART;
          goto _L3
_L2:
        Object obj;
        tn.hc() != hc$1 || ((obj = tn.k()) != k$2 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, k$2) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, k$2) : !obj.equals(k$2) : true : false) ? null : tn.v();
_L3:
        return;
    }

    private final void cleanParent$1(Object nonlive, int hc$2, int lev$2, INode parent$2, Gen startgen$1, TrieMap ct$3)
    {
_L1:
        MainNode pm = parent$2.GCAS_READ(ct$3);
        if(!(pm instanceof CNode))
            break MISSING_BLOCK_LABEL_181;
        CNode cnode = (CNode)pm;
        int idx = hc$2 >>> lev$2 - 5 & 0x1f;
        int bmp = cnode.bitmap();
        int flag = 1 << idx;
        if((bmp & flag) == 0)
            break MISSING_BLOCK_LABEL_181;
        int pos = Integer.bitCount(bmp & flag - 1);
        BasicNode sub = cnode.array()[pos];
        if(sub != this)
            break MISSING_BLOCK_LABEL_181;
        if(!(nonlive instanceof TNode))
            break MISSING_BLOCK_LABEL_172;
        TNode tnode = (TNode)nonlive;
        MainNode ncn = cnode.updatedAt(pos, tnode.copyUntombed(), gen).toContracted(lev$2 - 5);
        if(parent$2.GCAS(cnode, ncn, ct$3))
            break MISSING_BLOCK_LABEL_181;
        ct$3.readRoot(ct$3.readRoot$default$1()).gen;
        if(ct$3.readRoot(ct$3.readRoot$default$1()).gen != null)
            break MISSING_BLOCK_LABEL_161;
        JVM INSTR pop ;
        if(startgen$1 != null)
            break MISSING_BLOCK_LABEL_181;
          goto _L1
        startgen$1;
        equals();
        JVM INSTR ifne 0;
           goto _L2 _L1
_L2:
        break MISSING_BLOCK_LABEL_181;
        throw new MatchError(nonlive);
    }

    public INode(MainNode bn, Gen g)
    {
        super(g);
        WRITE(bn);
    }

    public INode(Gen g)
    {
        this(null, g);
    }
}
