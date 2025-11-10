// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoadStoreOptimizer.java

package soot.baf.toolkits.base;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.options.Options;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

public class LoadStoreOptimizer extends BodyTransformer
{
    private static class Instance
    {

        public void go()
        {
            if(!mUnits.isEmpty())
            {
                buildUnitToBlockMap();
                if(debug)
                    LoadStoreOptimizer.logger.debug("Calling optimizeLoadStore(1)\n");
                optimizeLoadStores(false);
                if(PhaseOptions.getBoolean(gOptions, "inter"))
                {
                    if(debug)
                        LoadStoreOptimizer.logger.debug("Calling doInterBlockOptimizations");
                    doInterBlockOptimizations();
                }
                if(PhaseOptions.getBoolean(gOptions, "sl2") || PhaseOptions.getBoolean(gOptions, "sll2"))
                {
                    if(debug)
                        LoadStoreOptimizer.logger.debug("Calling optimizeLoadStore(2)");
                    optimizeLoadStores(true);
                }
            }
        }

        private void buildUnitToBlockMap()
        {
            mUnitToBlockMap.clear();
            BlockGraph blockGraph = new ZonedBlockGraph(mBody);
            if(debug)
            {
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("Method ").append(mBody.getMethod().getName()).append(" Block Graph: ").toString());
                LoadStoreOptimizer.logger.debug(blockGraph.toString());
            }
            for(Iterator iterator = blockGraph.getBlocks().iterator(); iterator.hasNext();)
            {
                Block block = (Block)iterator.next();
                Iterator iterator1 = block.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit unit = (Unit)iterator1.next();
                    mUnitToBlockMap.put(unit, block);
                }
            }

        }

        private void computeLocalDefsAndLocalUsesInfo()
        {
            if(mLocalDefs == null)
                mLocalDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(mBody);
            if(mLocalUses == null)
                mLocalUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(mBody, mLocalDefs);
        }

        private void clearLocalDefsAndLocalUsesInfo()
        {
            mLocalDefs = null;
            mLocalUses = null;
        }

        private List buildStoreList()
        {
            List storeList = new ArrayList();
            Iterator iterator = mUnits.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit unit = (Unit)iterator.next();
                if(unit instanceof StoreInst)
                    storeList.add(unit);
            } while(true);
            return storeList;
        }

        private void optimizeLoadStores(boolean mPass2)
        {
            List storeList;
            boolean hasChanged;
            boolean hasChangedFlag;
            computeLocalDefsAndLocalUsesInfo();
            storeList = buildStoreList();
            hasChanged = true;
            hasChangedFlag = false;
_L2:
            if(!hasChanged)
                break;
            hasChanged = false;
            Iterator unitIt = storeList.iterator();
label0:
            do
            {
                if(!unitIt.hasNext())
                    continue;
                Unit unit = (Unit)unitIt.next();
                List uses = mLocalUses.getUsesOf(unit);
                if(uses.size() >= 3)
                    continue;
                for(Iterator iterator = uses.iterator(); iterator.hasNext();)
                {
                    UnitValueBoxPair pair = (UnitValueBoxPair)iterator.next();
                    Unit loadUnit = pair.getUnit();
                    if(!(loadUnit instanceof LoadInst))
                        continue label0;
                    List defs = mLocalDefs.getDefsOfAt((Local)pair.getValueBox().getValue(), loadUnit);
                    if(defs.size() > 1 || defs.get(0) != unit)
                        continue label0;
                }

                Block storeBlock = (Block)mUnitToBlockMap.get(unit);
                for(Iterator iterator1 = uses.iterator(); iterator1.hasNext();)
                {
                    UnitValueBoxPair pair = (UnitValueBoxPair)iterator1.next();
                    Block useBlock = (Block)mUnitToBlockMap.get(pair.getUnit());
                    if(useBlock != storeBlock)
                        continue label0;
                }

                switch(uses.size())
                {
                case 1: // '\001'
                    if(PhaseOptions.getBoolean(gOptions, "sl") && (!mPass2 || PhaseOptions.getBoolean(gOptions, "sl2")))
                    {
                        Unit loadUnit = ((UnitValueBoxPair)uses.get(0)).getUnit();
                        Block block = (Block)mUnitToBlockMap.get(unit);
                        int test = stackIndependent(unit, loadUnit, block, 0);
                        if(test == 1 || test == 4)
                        {
                            block.remove(unit);
                            mUnitToBlockMap.remove(unit);
                            block.remove(loadUnit);
                            mUnitToBlockMap.remove(loadUnit);
                            unitIt.remove();
                            hasChanged = true;
                            hasChangedFlag = false;
                            if(debug)
                                LoadStoreOptimizer.logger.debug("Store/Load elimination occurred case1.");
                        }
                    }
                    break;

                case 2: // '\002'
                    if(PhaseOptions.getBoolean(gOptions, "sll") && (!mPass2 || PhaseOptions.getBoolean(gOptions, "sll2")))
                    {
                        Unit firstLoad = ((UnitValueBoxPair)uses.get(0)).getUnit();
                        Unit secondLoad = ((UnitValueBoxPair)uses.get(1)).getUnit();
                        if(mUnits.follows(firstLoad, secondLoad))
                        {
                            Unit temp = secondLoad;
                            secondLoad = firstLoad;
                            firstLoad = temp;
                        }
                        Block block = (Block)mUnitToBlockMap.get(unit);
                        int result = stackIndependent(unit, firstLoad, block, 0);
                        if(result == 1)
                        {
                            block.remove(firstLoad);
                            block.insertAfter(firstLoad, unit);
                            int res = stackIndependent(unit, secondLoad, block, -1);
                            if(res == 2)
                            {
                                Dup1Inst dup = Baf.v().newDup1Inst(((LoadInst)secondLoad).getOpType());
                                dup.addAllTagsOf(unit);
                                replaceUnit(unit, dup);
                                unitIt.remove();
                                block.remove(firstLoad);
                                mUnitToBlockMap.remove(firstLoad);
                                block.remove(secondLoad);
                                mUnitToBlockMap.remove(secondLoad);
                                hasChanged = true;
                                hasChangedFlag = false;
                            }
                        } else
                        if((result == 4 || result == 5 || result == 6) && !hasChangedFlag)
                        {
                            hasChangedFlag = true;
                            hasChanged = true;
                        }
                    }
                    break;
                }
            } while(true);
              goto _L1
            if(true) goto _L2; else goto _L1
_L1:
        }

        private boolean isRequiredByFollowingUnits(Unit from, Unit to)
        {
            if(from != to)
            {
                int stackHeight = 0;
                Iterator it = mUnits.iterator(from, to);
                it.next();
                do
                {
                    if(!it.hasNext())
                        break;
                    Unit currentInst = (Unit)it.next();
                    if(currentInst == to)
                        break;
                    stackHeight -= ((Inst)currentInst).getInCount();
                    if(stackHeight < 0)
                        return true;
                    stackHeight += ((Inst)currentInst).getOutCount();
                } while(true);
            }
            return false;
        }

        private int pushStoreToLoad(Unit from, Unit to, Block block)
        {
            Unit storePred = block.getPredOf(from);
            if(storePred == null || ((Inst)storePred).getOutCount() != 1)
            {
                if(debug)
                    if(storePred == null)
                        LoadStoreOptimizer.logger.debug("xxx: failed due: cannot move past block tail ");
                    else
                        LoadStoreOptimizer.logger.debug("xxx: failed due: pred out-count != 1 ");
                return 0;
            }
            Set unitsToMove = new HashSet();
            unitsToMove.add(storePred);
            unitsToMove.add(from);
            int h = ((Inst)storePred).getInCount();
            Unit currentUnit = storePred;
            if(h != 0)
            {
                currentUnit = block.getPredOf(storePred);
                do
                {
                    if(currentUnit == null)
                        break;
                    h -= ((Inst)currentUnit).getOutCount();
                    if(h < 0)
                    {
                        if(debug)
                            LoadStoreOptimizer.logger.debug("xxx: negative");
                        return 0;
                    }
                    h += ((Inst)currentUnit).getInCount();
                    unitsToMove.add(currentUnit);
                    if(h == 0)
                        break;
                    currentUnit = block.getPredOf(currentUnit);
                } while(true);
            }
            if(currentUnit == null)
            {
                if(debug)
                    LoadStoreOptimizer.logger.debug("xxx: null");
                return 0;
            }
label0:
            for(Unit uu = block.getSuccOf(from); uu != to; uu = block.getSuccOf(uu))
            {
                Iterator iterator = unitsToMove.iterator();
                do
                {
                    if(!iterator.hasNext())
                        continue label0;
                    Unit nu = (Unit)iterator.next();
                    if(!canMoveUnitOver(nu, uu))
                    {
                        if(debug)
                            LoadStoreOptimizer.logger.debug((new StringBuilder()).append("xxx: failure cannot move ").append(nu).append(" over ").append(uu).toString());
                        return 0;
                    }
                    if(debug)
                        LoadStoreOptimizer.logger.debug((new StringBuilder()).append("can move ").append(nu).append(" over ").append(uu).toString());
                } while(true);
            }

            Unit succ;
            for(Unit unitToMove = currentUnit; unitToMove != from; unitToMove = succ)
            {
                succ = block.getSuccOf(unitToMove);
                if(debug)
                    LoadStoreOptimizer.logger.debug((new StringBuilder()).append("moving ").append(unitToMove).toString());
                block.remove(unitToMove);
                block.insertBefore(unitToMove, to);
            }

            block.remove(from);
            block.insertBefore(from, to);
            if(debug)
                LoadStoreOptimizer.logger.debug("xxx: success pushing forward stuff.");
            return 4;
        }

        private int stackIndependent(Unit from, Unit to, Block block, int aContext)
        {
            if(!$assertionsDisabled && aContext != 0 && aContext != -1)
                throw new AssertionError();
            if(debug)
            {
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("Trying: ").append(from).append("/").append(to).append(" in block  ").append(block.getIndexInMethod()).append(":").toString());
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("context: ").append(aContext != 0 ? "STORE_LOAD_LOAD_ELIMINATION" : "STORE_LOAD_ELIMINATION").toString());
            }
            int minStackHeightAttained = 0;
            int stackHeight = 0;
            Iterator it = mUnits.iterator(mUnits.getSuccOf(from));
            Unit currentInst = (Unit)it.next();
            if(aContext == -1)
                currentInst = (Unit)it.next();
            for(; currentInst != to && it.hasNext(); currentInst = (Unit)it.next())
            {
                stackHeight -= ((Inst)currentInst).getInCount();
                if(stackHeight < minStackHeightAttained)
                    minStackHeightAttained = stackHeight;
                stackHeight += ((Inst)currentInst).getOutCount();
            }

            if(debug)
            {
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("nshv = ").append(stackHeight).toString());
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("mshv = ").append(minStackHeightAttained).toString());
            }
            boolean hasChanged = true;
label0:
            do
            {
                if(hasChanged)
                {
                    hasChanged = false;
                    if(aContext == -1)
                    {
                        if(stackHeight == 0 && minStackHeightAttained == 0)
                        {
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: succ: -1, makedup ");
                            return 2;
                        }
                        if(stackHeight == -1 && minStackHeightAttained == -1)
                        {
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: succ: -1, makedup , -1");
                            return 2;
                        }
                        if(stackHeight == -2 && minStackHeightAttained == -2)
                        {
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: succ -1 , make dupx1 ");
                            return 3;
                        }
                        if(minStackHeightAttained < -2)
                        {
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: failed due: minStackHeightAttained < -2 ");
                            return 0;
                        }
                    } else
                    if(aContext == 0)
                    {
                        if(stackHeight == 0 && minStackHeightAttained == 0)
                        {
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: success due: 0, SUCCESS");
                            return 1;
                        }
                        if(minStackHeightAttained < 0)
                            return pushStoreToLoad(from, to, block);
                    }
                    Iterator it = mUnits.iterator(mUnits.getSuccOf(from), to);
                    Unit u = (Unit)it.next();
                    if(aContext == -1)
                        u = (Unit)it.next();
                    do
                    {
                        if(u == to)
                            continue label0;
                        Unit unitToMove = null;
                        if(((Inst)u).getNetCount() == 1)
                            if((u instanceof LoadInst) || (u instanceof PushInst) || (u instanceof NewInst) || (u instanceof StaticGetInst) || (u instanceof Dup1Inst))
                            {
                                if(!isRequiredByFollowingUnits(u, to))
                                    unitToMove = u;
                            } else
                            if(debug)
                                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("(LoadStoreOptimizer@stackIndependent): found unknown unit w/ getNetCount == 1: ").append(u).toString());
                        if(unitToMove != null && tryToMoveUnit(unitToMove, block, from, to, 0))
                        {
                            if(stackHeight > -2 && minStackHeightAttained == -2)
                            {
                                if(debug)
                                    LoadStoreOptimizer.logger.debug("xxx: has changed ");
                                return 5;
                            }
                            if(--stackHeight < minStackHeightAttained)
                                minStackHeightAttained = stackHeight;
                            hasChanged = true;
                            continue label0;
                        }
                        u = (Unit)it.next();
                    } while(true);
                }
                if(isCommutativeBinOp(block.getSuccOf(to)))
                {
                    if(aContext == 0 && stackHeight == 1 && minStackHeightAttained == 0)
                    {
                        if(debug)
                            LoadStoreOptimizer.logger.debug("xxx: commutative ");
                        return 4;
                    }
                    Inst toAsInst = (Inst)to;
                    if(toAsInst.getOutCount() == 1 && toAsInst.getInCount() == 0)
                    {
                        Inst toPred = (Inst)mUnits.getPredOf(to);
                        if(toPred.getOutCount() == 1 && toPred.getInCount() == 0)
                        {
                            block.remove(toPred);
                            block.insertAfter(toPred, to);
                            if(debug)
                                LoadStoreOptimizer.logger.debug("xxx: (commutative) has changed ");
                            return 5;
                        }
                    }
                    if(debug)
                        LoadStoreOptimizer.logger.debug("xxx: (commutative) failed due: ??? ");
                    return 0;
                }
                if(aContext == 0)
                    return pushStoreToLoad(from, to, block);
                if(debug)
                    LoadStoreOptimizer.logger.debug("xxx: failed due: ??? ");
                return 0;
            } while(true);
        }

        private boolean isNonLocalReadOrWrite(Unit aUnit)
        {
            return (aUnit instanceof FieldArgInst) || (aUnit instanceof ArrayReadInst) || (aUnit instanceof ArrayWriteInst);
        }

        private boolean canMoveUnitOver(Unit aUnitToMove, Unit aUnitToGoOver)
        {
            if((aUnitToGoOver instanceof MethodArgInst) && (aUnitToMove instanceof MethodArgInst) || (aUnitToGoOver instanceof MethodArgInst) && isNonLocalReadOrWrite(aUnitToMove) || isNonLocalReadOrWrite(aUnitToGoOver) && (aUnitToMove instanceof MethodArgInst) || (aUnitToGoOver instanceof ArrayReadInst) && (aUnitToMove instanceof ArrayWriteInst) || (aUnitToGoOver instanceof ArrayWriteInst) && (aUnitToMove instanceof ArrayReadInst) || (aUnitToGoOver instanceof ArrayWriteInst) && (aUnitToMove instanceof ArrayWriteInst) || (aUnitToGoOver instanceof FieldPutInst) && (aUnitToMove instanceof FieldGetInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField() || (aUnitToGoOver instanceof FieldGetInst) && (aUnitToMove instanceof FieldPutInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField() || (aUnitToGoOver instanceof FieldPutInst) && (aUnitToMove instanceof FieldPutInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField() || (aUnitToGoOver instanceof StaticPutInst) && (aUnitToMove instanceof StaticGetInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField() || (aUnitToGoOver instanceof StaticGetInst) && (aUnitToMove instanceof StaticPutInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField() || (aUnitToGoOver instanceof StaticPutInst) && (aUnitToMove instanceof StaticPutInst) && ((FieldArgInst)aUnitToGoOver).getField() == ((FieldArgInst)aUnitToMove).getField())
                return false;
            if((aUnitToGoOver instanceof EnterMonitorInst) || (aUnitToGoOver instanceof ExitMonitorInst) || (aUnitToMove instanceof EnterMonitorInst) || (aUnitToGoOver instanceof ExitMonitorInst))
                return false;
            if((aUnitToGoOver instanceof IdentityInst) || (aUnitToMove instanceof IdentityInst))
                return false;
            if(aUnitToMove instanceof LoadInst)
                if(aUnitToGoOver instanceof StoreInst)
                {
                    if(((StoreInst)aUnitToGoOver).getLocal() == ((LoadInst)aUnitToMove).getLocal())
                        return false;
                } else
                if((aUnitToGoOver instanceof IncInst) && ((IncInst)aUnitToGoOver).getLocal() == ((LoadInst)aUnitToMove).getLocal())
                    return false;
            if(aUnitToMove instanceof StoreInst)
                if(aUnitToGoOver instanceof LoadInst)
                {
                    if(((LoadInst)aUnitToGoOver).getLocal() == ((StoreInst)aUnitToMove).getLocal())
                        return false;
                } else
                if((aUnitToGoOver instanceof IncInst) && ((IncInst)aUnitToGoOver).getLocal() == ((StoreInst)aUnitToMove).getLocal())
                    return false;
            if(aUnitToMove instanceof IncInst)
                if(aUnitToGoOver instanceof StoreInst)
                {
                    if(((StoreInst)aUnitToGoOver).getLocal() == ((IncInst)aUnitToMove).getLocal())
                        return false;
                } else
                if((aUnitToGoOver instanceof LoadInst) && ((LoadInst)aUnitToGoOver).getLocal() == ((IncInst)aUnitToMove).getLocal())
                    return false;
            return true;
        }

        private boolean tryToMoveUnit(Unit unitToMove, Block block, Unit from, Unit to, int flag)
        {
            if(debug)
                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("[tryToMoveUnit]: trying to move:").append(unitToMove).toString());
            if(unitToMove == null)
                return false;
            int h = 0;
            boolean reachedStore = false;
            boolean reorderingOccurred = false;
            Unit current = unitToMove;
            do
            {
                if(current == block.getHead())
                    break;
                current = (Unit)mUnits.getPredOf(current);
                if(!canMoveUnitOver(current, unitToMove))
                    return false;
                if(current == from)
                    reachedStore = true;
                h -= ((Inst)current).getOutCount();
                if(h < 0)
                {
                    if(debug)
                        LoadStoreOptimizer.logger.debug("(LoadStoreOptimizer@stackIndependent): Stack went negative while trying to reorder code.");
                    if(flag == 1 && (current instanceof DupInst))
                    {
                        block.remove(unitToMove);
                        block.insertAfter(unitToMove, current);
                    }
                    return false;
                }
                h += ((Inst)current).getInCount();
                if(h != 0 || !reachedStore || isRequiredByFollowingUnits(unitToMove, to))
                    continue;
                if(debug)
                    LoadStoreOptimizer.logger.debug((new StringBuilder()).append("(LoadStoreOptimizer@stackIndependent): reordering bytecode move: ").append(unitToMove).append(" before: ").append(current).toString());
                block.remove(unitToMove);
                block.insertBefore(unitToMove, current);
                reorderingOccurred = true;
                break;
            } while(true);
            if(debug)
                if(reorderingOccurred)
                    LoadStoreOptimizer.logger.debug("reordering occurred");
                else
                    LoadStoreOptimizer.logger.debug("(LoadStoreOptimizer@stackIndependent):failed to find a new slot for unit to move");
            return reorderingOccurred;
        }

        private void replaceUnit(Unit aToReplace1, Unit aToReplace2, Unit aReplacement)
        {
            Block block = (Block)mUnitToBlockMap.get(aToReplace1);
            if(aToReplace2 != null)
            {
                block.insertAfter(aReplacement, aToReplace2);
                block.remove(aToReplace2);
                mUnitToBlockMap.remove(aToReplace2);
            } else
            {
                block.insertAfter(aReplacement, aToReplace1);
            }
            block.remove(aToReplace1);
            mUnitToBlockMap.remove(aToReplace1);
            mUnitToBlockMap.put(aReplacement, block);
        }

        private void replaceUnit(Unit aToReplace, Unit aReplacement)
        {
            replaceUnit(aToReplace, null, aReplacement);
        }

        private boolean isExceptionHandlerBlock(Block aBlock)
        {
            Unit blockHead = aBlock.getHead();
            for(Iterator iterator = mBody.getTraps().iterator(); iterator.hasNext();)
            {
                Trap trap = (Trap)iterator.next();
                if(trap.getHandlerUnit() == blockHead)
                    return true;
            }

            return false;
        }

        private int getDeltaStackHeightFromTo(Unit aFrom, Unit aTo)
        {
            int h = 0;
            for(Iterator it = mUnits.iterator(aFrom, aTo); it.hasNext();)
            {
                Unit next = (Unit)it.next();
                h += ((Inst)next).getNetCount();
            }

            return h;
        }

        private boolean isZeroStackDeltaWithoutClobbering(Unit aFrom, Unit aTo)
        {
            int h = 0;
            for(Iterator it = mUnits.iterator(aFrom, aTo); it.hasNext();)
            {
                Inst next = (Inst)it.next();
                if(next.getInCount() > h)
                    return false;
                h += next.getNetCount();
                if(h < 0)
                    return false;
            }

            return h == 0;
        }

        private void doInterBlockOptimizations()
        {
            boolean hasChanged = true;
            do
            {
                if(!hasChanged)
                    break;
                computeLocalDefsAndLocalUsesInfo();
                hasChanged = false;
                if(debug)
                    LoadStoreOptimizer.logger.debug("[doInterBlockOptimizations] begin pass...");
                Iterator iterator = (new ArrayList(mUnits)).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Unit u = (Unit)iterator.next();
                    if(!(u instanceof LoadInst))
                        continue;
                    if(debug)
                        LoadStoreOptimizer.logger.debug((new StringBuilder()).append("interopt trying: ").append(u).toString());
                    Block loadBlock = (Block)mUnitToBlockMap.get(u);
                    List defs = mLocalDefs.getDefsOfAt(((LoadInst)u).getLocal(), u);
                    if(debug)
                    {
                        LoadStoreOptimizer.logger.debug((new StringBuilder()).append("  loadBlock: ").append(loadBlock).toString());
                        LoadStoreOptimizer.logger.debug((new StringBuilder()).append("  defs: ").append(defs).toString());
                    }
                    if(defs.size() == 1)
                    {
                        Unit def = (Unit)defs.get(0);
                        Block defBlock = (Block)mUnitToBlockMap.get(def);
                        if(defBlock == loadBlock || isExceptionHandlerBlock(loadBlock) || !(def instanceof StoreInst))
                            continue;
                        List uses = mLocalUses.getUsesOf(def);
                        if(uses.size() != 1 || !allSuccesorsOfAreThePredecessorsOf(defBlock, loadBlock) || !isZeroStackDeltaWithoutClobbering(defBlock.getSuccOf(def), defBlock.getTail()))
                            continue;
                        boolean res = true;
                        Iterator iterator1 = defBlock.getSuccs().iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            Block b = (Block)iterator1.next();
                            if(getDeltaStackHeightFromTo(b.getHead(), b.getTail()) == 0 && b.getPreds().size() == 1 && b.getSuccs().size() == 1)
                                continue;
                            res = false;
                            break;
                        } while(true);
                        if(debug)
                            LoadStoreOptimizer.logger.debug((new StringBuilder()).append(defBlock.toString()).append(loadBlock.toString()).toString());
                        if(res)
                        {
                            defBlock.remove(def);
                            mUnitToBlockMap.put(def, loadBlock);
                            loadBlock.insertBefore(def, loadBlock.getHead());
                            hasChanged = true;
                            if(debug)
                                LoadStoreOptimizer.logger.debug((new StringBuilder()).append("inter-block opt 1 occurred ").append(def).append(" ").append(u).toString());
                            if(debug)
                                LoadStoreOptimizer.logger.debug((new StringBuilder()).append(defBlock.toString()).append(loadBlock.toString()).toString());
                        }
                        continue;
                    }
                    if(defs.size() == 2)
                    {
                        Unit def0 = (Unit)defs.get(0);
                        Block defBlock0 = (Block)mUnitToBlockMap.get(def0);
                        Unit def1 = (Unit)defs.get(1);
                        Block defBlock1 = (Block)mUnitToBlockMap.get(def1);
                        if(defBlock0 != loadBlock && defBlock1 != loadBlock && defBlock0 != defBlock1 && !isExceptionHandlerBlock(loadBlock))
                        {
                            if(mLocalUses.getUsesOf(def0).size() == 1 && mLocalUses.getUsesOf(def1).size() == 1)
                            {
                                List def0Succs = defBlock0.getSuccs();
                                List def1Succs = defBlock1.getSuccs();
                                if(def0Succs.size() == 1 && def1Succs.size() == 1)
                                {
                                    if(def0Succs.get(0) == loadBlock && def1Succs.get(0) == loadBlock)
                                    {
                                        if(loadBlock.getPreds().size() == 2)
                                        {
                                            Unit tailB0 = defBlock0.getTail();
                                            Unit tailB1 = defBlock1.getTail();
                                            if((def0 == tailB0 || isZeroStackDeltaWithoutClobbering(defBlock0.getSuccOf(def0), tailB0)) && (def1 == tailB1 || isZeroStackDeltaWithoutClobbering(defBlock1.getSuccOf(def1), tailB1)))
                                            {
                                                defBlock0.remove(def0);
                                                defBlock1.remove(def1);
                                                loadBlock.insertBefore(def0, loadBlock.getHead());
                                                mUnitToBlockMap.put(def0, loadBlock);
                                                mUnitToBlockMap.remove(def1);
                                                hasChanged = true;
                                                if(debug)
                                                    LoadStoreOptimizer.logger.debug((new StringBuilder()).append("inter-block opt 2 occurred ").append(def0).toString());
                                            } else
                                            if(debug)
                                                LoadStoreOptimizer.logger.debug("failed: inter: unacceptable stack offset");
                                        } else
                                        if(debug)
                                            LoadStoreOptimizer.logger.debug("failed: inter: 'loadBlock' #preds != 2");
                                    } else
                                    if(debug)
                                        LoadStoreOptimizer.logger.debug("failed: inter: successor is not 'loadBlock'");
                                } else
                                if(debug)
                                    LoadStoreOptimizer.logger.debug("failed: inter: #successors != 1");
                            } else
                            if(debug)
                                LoadStoreOptimizer.logger.debug("failed: inter: #defs != 1");
                        } else
                        if(debug)
                            LoadStoreOptimizer.logger.debug("failed: inter: unacceptable blocks");
                    }
                } while(true);
                if(debug)
                    LoadStoreOptimizer.logger.debug((new StringBuilder()).append("[doInterBlockOptimizations] completed pass. changed? ").append(hasChanged).toString());
                if(hasChanged)
                    clearLocalDefsAndLocalUsesInfo();
            } while(true);
        }

        private boolean allSuccesorsOfAreThePredecessorsOf(Block aFirstBlock, Block aSecondBlock)
        {
            List preds = aSecondBlock.getPreds();
            for(Iterator iterator = aFirstBlock.getSuccs().iterator(); iterator.hasNext();)
            {
                Block next = (Block)iterator.next();
                if(!preds.contains(next))
                    return false;
            }

            return aFirstBlock.getSuccs().size() == preds.size();
        }

        private boolean isCommutativeBinOp(Unit aUnit)
        {
            return (aUnit instanceof AddInst) || (aUnit instanceof MulInst) || (aUnit instanceof AndInst) || (aUnit instanceof OrInst) || (aUnit instanceof XorInst);
        }

        private boolean unitToBlockMapIsValid()
        {
            for(Iterator iterator = mUnits.iterator(); iterator.hasNext();)
            {
                Unit u = (Unit)iterator.next();
                if(!$assertionsDisabled && !mUnitToBlockMap.containsKey(u))
                    throw new AssertionError();
            }

            HashSet blocks = new HashSet();
            for(Iterator iterator1 = mUnitToBlockMap.entrySet().iterator(); iterator1.hasNext();)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
                blocks.add(e.getValue());
                if(!$assertionsDisabled && !contains((Block)e.getValue(), (Unit)e.getKey()))
                    throw new AssertionError();
            }

            for(Iterator iterator2 = blocks.iterator(); iterator2.hasNext();)
            {
                Block b = (Block)iterator2.next();
                Unit t = b.getTail();
                if(!$assertionsDisabled && mUnitToBlockMap.get(t) != b)
                    throw new AssertionError();
                Unit u2 = b.getHead();
                while(u2 != t) 
                {
                    if(!$assertionsDisabled && mUnitToBlockMap.get(u2) != b)
                        throw new AssertionError();
                    u2 = b.getSuccOf(u2);
                }
            }

            return true;
        }

        private static boolean contains(Block b, Unit u)
        {
            Unit t = b.getTail();
            if(u == t)
                return true;
            for(Unit u2 = b.getHead(); u2 != t; u2 = b.getSuccOf(u2))
                if(u == u2)
                    return true;

            return false;
        }

        private final boolean debug;
        private final Map gOptions;
        private final Chain mUnits;
        private final Body mBody;
        private final Map mUnitToBlockMap = new HashMap();
        private LocalDefs mLocalDefs;
        private LocalUses mLocalUses;
        static final boolean $assertionsDisabled = !soot/baf/toolkits/base/LoadStoreOptimizer.desiredAssertionStatus();


        public Instance(Body b, Map options, boolean debug)
        {
            mBody = b;
            mUnits = b.getUnits();
            gOptions = options;
            this.debug = debug;
        }
    }


    public LoadStoreOptimizer(soot.Singletons.Global g)
    {
    }

    public static LoadStoreOptimizer v()
    {
        return G.v().soot_baf_toolkits_base_LoadStoreOptimizer();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        boolean debug = PhaseOptions.getBoolean(options, "debug");
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Performing LoadStore optimizations...").toString());
        if(debug)
            logger.debug((new StringBuilder()).append("\n\nOptimizing Method: ").append(body.getMethod().getName()).toString());
        (new Instance(body, options, debug)).go();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/baf/toolkits/base/LoadStoreOptimizer);
    private static final boolean SKIP_SLOW_ASSERTS = true;
    private static final int FAILURE = 0;
    private static final int SUCCESS = 1;
    private static final int MAKE_DUP = 2;
    private static final int MAKE_DUP1_X1 = 3;
    private static final int SPECIAL_SUCCESS = 4;
    private static final int HAS_CHANGED = 5;
    private static final int SPECIAL_SUCCESS2 = 6;
    private static final int STORE_LOAD_ELIMINATION = 0;
    private static final int STORE_LOAD_LOAD_ELIMINATION = -1;


}
