// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalsToBitField.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.util.Chain;

public class LocalsToBitField extends BodyTransformer
    implements IJbcoTransform
{

    public LocalsToBitField()
    {
        replaced = 0;
        locals = 0;
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Local fields inserted into bitfield: ").append(replaced).toString());
        out.println((new StringBuilder()).append("Original number of locals: ").append(locals).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        Chain bLocals = b.getLocals();
        PatchingChain u = b.getUnits();
        Unit first = null;
        List params = new ArrayList();
        Iterator uit = u.iterator();
        do
        {
            if(!uit.hasNext())
                break;
            Unit unit = (Unit)uit.next();
            if(unit instanceof IdentityInst)
            {
                IdentityInst ii = (IdentityInst)unit;
                if(ii.getRightOpBox().getValue() instanceof ParameterRef)
                {
                    soot.Value v = ii.getLeftOp();
                    if(v instanceof Local)
                    {
                        params.add(v);
                        first = unit;
                    }
                }
            }
        } while(true);
        Map bafToJLocals = new HashMap();
        Iterator jlocIt = ((List)Main.methods2JLocals.get(b.getMethod())).iterator();
label0:
        do
        {
            if(!jlocIt.hasNext())
                break;
            Local jl = (Local)jlocIt.next();
            Iterator blocIt = bLocals.iterator();
            Local bl;
            do
            {
                if(!blocIt.hasNext())
                    continue label0;
                bl = (Local)blocIt.next();
            } while(!bl.getName().equals(jl.getName()));
            bafToJLocals.put(bl, jl);
        } while(true);
        List booleans = new ArrayList();
        List bytes = new ArrayList();
        List chars = new ArrayList();
        List ints = new ArrayList();
        Map sizes = new HashMap();
        Iterator blocs = bLocals.iterator();
        do
        {
            if(!blocs.hasNext())
                break;
            Local bl = (Local)blocs.next();
            if(!params.contains(bl))
            {
                locals++;
                Local jlocal = (Local)bafToJLocals.get(bl);
                if(jlocal != null)
                {
                    Type t = jlocal.getType();
                    if((t instanceof PrimType) && !(t instanceof DoubleType) && !(t instanceof LongType) && Rand.getInt(10) <= weight)
                        if(t instanceof BooleanType)
                        {
                            booleans.add(bl);
                            sizes.put(bl, Integer.valueOf(1));
                        } else
                        if(t instanceof ByteType)
                        {
                            bytes.add(bl);
                            sizes.put(bl, Integer.valueOf(8));
                        } else
                        if(t instanceof CharType)
                        {
                            chars.add(bl);
                            sizes.put(bl, Integer.valueOf(16));
                        } else
                        if(t instanceof IntType)
                        {
                            ints.add(bl);
                            sizes.put(bl, Integer.valueOf(32));
                        }
                }
            }
        } while(true);
        int count = 0;
        Map bafToNewLocs = new HashMap();
        int total = booleans.size() + bytes.size() * 8 + chars.size() * 16 + ints.size() * 32;
        Map newLocs = new HashMap();
        for(; total >= 32 && booleans.size() + bytes.size() + chars.size() + ints.size() > 2; total = booleans.size() + bytes.size() * 8 + chars.size() * 16 + ints.size() * 32)
        {
            Local nloc = Baf.v().newLocal((new StringBuilder()).append("newDumby").append(count++).toString(), LongType.v());
            Map nlocMap = new HashMap();
            boolean done = false;
            int index = 0;
            do
            {
                if(index >= 64 || done)
                    break;
                int max = 64 - index;
                max = max <= 31 ? ((int) (max <= 15 ? ((int) (max <= 7 ? 1 : 2)) : 3)) : 4;
                int rand = Rand.getInt(max);
                max = index;
                switch(rand)
                {
                default:
                    break;

                case 3: // '\003'
                    if(ints.size() > 0)
                    {
                        Local l = (Local)ints.remove(Rand.getInt(ints.size()));
                        nlocMap.put(l, Integer.valueOf(index));
                        index += 32;
                        bafToNewLocs.put(l, nloc);
                        index = getNewIndex(index, ints, chars, bytes, booleans);
                        break;
                    }
                    // fall through

                case 2: // '\002'
                    if(chars.size() > 0)
                    {
                        Local l = (Local)chars.remove(Rand.getInt(chars.size()));
                        nlocMap.put(l, Integer.valueOf(index));
                        index += 16;
                        bafToNewLocs.put(l, nloc);
                        index = getNewIndex(index, ints, chars, bytes, booleans);
                        break;
                    }
                    // fall through

                case 1: // '\001'
                    if(bytes.size() > 0)
                    {
                        Local l = (Local)bytes.remove(Rand.getInt(bytes.size()));
                        nlocMap.put(l, Integer.valueOf(index));
                        index += 8;
                        bafToNewLocs.put(l, nloc);
                        index = getNewIndex(index, ints, chars, bytes, booleans);
                        break;
                    }
                    // fall through

                case 0: // '\0'
                    if(booleans.size() > 0)
                    {
                        Local l = (Local)booleans.remove(Rand.getInt(booleans.size()));
                        nlocMap.put(l, Integer.valueOf(index++));
                        bafToNewLocs.put(l, nloc);
                        index = getNewIndex(index, ints, chars, bytes, booleans);
                    }
                    break;
                }
                if(max == index)
                    done = true;
            } while(true);
            newLocs.put(nloc, nlocMap);
            bLocals.add(nloc);
            if(first != null)
            {
                u.insertAfter(Baf.v().newStoreInst(LongType.v(), nloc), first);
                u.insertAfter(Baf.v().newPushInst(LongConstant.v(0L)), first);
            } else
            {
                u.addFirst(Baf.v().newStoreInst(LongType.v(), nloc));
                u.addFirst(Baf.v().newPushInst(LongConstant.v(0L)));
            }
        }

        if(bafToNewLocs.size() == 0)
            return;
        Iterator it = u.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit unit = (Unit)it.next();
            if(unit instanceof StoreInst)
            {
                StoreInst si = (StoreInst)unit;
                Local bafLoc = si.getLocal();
                Local nloc = (Local)bafToNewLocs.get(bafLoc);
                if(nloc != null)
                {
                    Local jloc = (Local)bafToJLocals.get(bafLoc);
                    int index = ((Integer)((Map)newLocs.get(nloc)).get(bafLoc)).intValue();
                    int size = ((Integer)sizes.get(bafLoc)).intValue();
                    long longmask = ~((size != 1 ? size != 8 ? size != 16 ? 0xffffffffL : 65535L : 255L : 1L) << index);
                    u.insertBefore(Baf.v().newPrimitiveCastInst(jloc.getType(), LongType.v()), unit);
                    if(index > 0)
                    {
                        u.insertBefore(Baf.v().newPushInst(IntConstant.v(index)), unit);
                        u.insertBefore(Baf.v().newShlInst(LongType.v()), unit);
                    }
                    u.insertBefore(Baf.v().newPushInst(LongConstant.v(~longmask)), unit);
                    u.insertBefore(Baf.v().newAndInst(LongType.v()), unit);
                    u.insertBefore(Baf.v().newLoadInst(LongType.v(), nloc), unit);
                    u.insertBefore(Baf.v().newPushInst(LongConstant.v(longmask)), unit);
                    u.insertBefore(Baf.v().newAndInst(LongType.v()), unit);
                    u.insertBefore(Baf.v().newXorInst(LongType.v()), unit);
                    u.insertBefore(Baf.v().newStoreInst(LongType.v(), nloc), unit);
                    u.remove(unit);
                }
            } else
            if(unit instanceof LoadInst)
            {
                LoadInst li = (LoadInst)unit;
                Local bafLoc = li.getLocal();
                Local nloc = (Local)bafToNewLocs.get(bafLoc);
                if(nloc != null)
                {
                    int index = ((Integer)((Map)newLocs.get(nloc)).get(bafLoc)).intValue();
                    int size = ((Integer)sizes.get(bafLoc)).intValue();
                    long longmask = (size != 1 ? size != 8 ? size != 16 ? 0xffffffffL : 65535L : 255L : 1L) << index;
                    u.insertBefore(Baf.v().newLoadInst(LongType.v(), nloc), unit);
                    u.insertBefore(Baf.v().newPushInst(LongConstant.v(longmask)), unit);
                    u.insertBefore(Baf.v().newAndInst(LongType.v()), unit);
                    if(index > 0)
                    {
                        u.insertBefore(Baf.v().newPushInst(IntConstant.v(index)), unit);
                        u.insertBefore(Baf.v().newShrInst(LongType.v()), unit);
                    }
                    Type origType = ((Local)bafToJLocals.get(bafLoc)).getType();
                    Type t = getType(origType);
                    u.insertBefore(Baf.v().newPrimitiveCastInst(LongType.v(), t), unit);
                    if(!(origType instanceof IntType) && !(origType instanceof BooleanType))
                        u.insertBefore(Baf.v().newPrimitiveCastInst(t, origType), unit);
                    u.remove(unit);
                }
            } else
            if(unit instanceof IncInst)
            {
                IncInst ii = (IncInst)unit;
                Local bafLoc = ii.getLocal();
                Local nloc = (Local)bafToNewLocs.get(bafLoc);
                if(nloc != null)
                {
                    Type jlocType = getType(((Local)bafToJLocals.get(bafLoc)).getType());
                    int index = ((Integer)((Map)newLocs.get(nloc)).get(bafLoc)).intValue();
                    int size = ((Integer)sizes.get(bafLoc)).intValue();
                    long longmask = (size != 1 ? size != 8 ? size != 16 ? 0xffffffffL : 65535L : 255L : 1L) << index;
                    u.insertBefore(Baf.v().newPushInst(ii.getConstant()), unit);
                    u.insertBefore(Baf.v().newLoadInst(LongType.v(), nloc), unit);
                    u.insertBefore(Baf.v().newPushInst(LongConstant.v(longmask)), unit);
                    u.insertBefore(Baf.v().newAndInst(LongType.v()), unit);
                    if(index > 0)
                    {
                        u.insertBefore(Baf.v().newPushInst(IntConstant.v(index)), unit);
                        u.insertBefore(Baf.v().newShrInst(LongType.v()), unit);
                    }
                    u.insertBefore(Baf.v().newPrimitiveCastInst(LongType.v(), ii.getConstant().getType()), unit);
                    u.insertBefore(Baf.v().newAddInst(ii.getConstant().getType()), unit);
                    u.insertBefore(Baf.v().newPrimitiveCastInst(jlocType, LongType.v()), unit);
                    if(index > 0)
                    {
                        u.insertBefore(Baf.v().newPushInst(IntConstant.v(index)), unit);
                        u.insertBefore(Baf.v().newShlInst(LongType.v()), unit);
                    }
                    longmask = ~longmask;
                    u.insertBefore(Baf.v().newLoadInst(LongType.v(), nloc), unit);
                    u.insertBefore(Baf.v().newPushInst(LongConstant.v(longmask)), unit);
                    u.insertBefore(Baf.v().newAndInst(LongType.v()), unit);
                    u.insertBefore(Baf.v().newXorInst(LongType.v()), unit);
                    u.insertBefore(Baf.v().newStoreInst(LongType.v(), nloc), unit);
                    u.remove(unit);
                }
            }
        } while(true);
        Iterator localIterator = bLocals.snapshotIterator();
        do
        {
            if(!localIterator.hasNext())
                break;
            Local l = (Local)localIterator.next();
            if(bafToNewLocs.containsKey(l))
            {
                bLocals.remove(l);
                replaced++;
            }
        } while(true);
    }

    private Type getType(Type t)
    {
        if((t instanceof BooleanType) || (t instanceof CharType) || (t instanceof ShortType) || (t instanceof ByteType))
            return IntType.v();
        else
            return t;
    }

    private int getNewIndex(int index, List ints, List chars, List bytes, List booleans)
    {
        int max = 0;
        if(booleans.size() > 0 && index < 63)
            max = 64;
        else
        if(bytes.size() > 0 && index < 56)
            max = 57;
        else
        if(chars.size() > 0 && index < 48)
            max = 49;
        else
        if(ints.size() > 0 && index < 32)
            max = 33;
        if(max != 0)
        {
            int rand = Rand.getInt(4);
            max -= index;
            if(max > rand)
                max = rand;
            else
            if(max != 1)
                max = Rand.getInt(max);
            index += max;
        }
        return index;
    }

    int replaced;
    int locals;
    public static String dependancies[] = {
        "jtp.jbco_jl", "bb.jbco_plvb", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_plvb";

}
