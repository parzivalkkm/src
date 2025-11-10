// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionalBlockGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.exceptions.ThrowableSet;
import soot.util.Chain;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph, ExceptionalUnitGraph, Block, ExceptionalGraph, 
//            UnitGraph, ExceptionalUnitGraphFactory

public class ExceptionalBlockGraph extends BlockGraph
    implements ExceptionalGraph
{
    public static class ExceptionDest
        implements ExceptionalGraph.ExceptionDest
    {

        public Trap getTrap()
        {
            return trap;
        }

        public ThrowableSet getThrowables()
        {
            return throwables;
        }

        public Block getHandlerNode()
        {
            return handler;
        }

        public String toString()
        {
            StringBuilder buf = new StringBuilder();
            buf.append(getThrowables());
            buf.append(" -> ");
            if(trap == null)
            {
                buf.append("(escapes)");
            } else
            {
                buf.append(trap.toString());
                buf.append("handler: ");
                buf.append(getHandlerNode().toString());
            }
            return buf.toString();
        }

        public volatile Object getHandlerNode()
        {
            return getHandlerNode();
        }

        private final Trap trap;
        private final Block handler;
        protected ThrowableSet throwables;

        protected ExceptionDest(Trap trap, ThrowableSet throwables, Block handler)
        {
            this.trap = trap;
            this.throwables = throwables;
            this.handler = handler;
        }
    }


    public ExceptionalBlockGraph(Body body)
    {
        this(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body));
    }

    public ExceptionalBlockGraph(ExceptionalUnitGraph unitGraph)
    {
        super(unitGraph);
        PhaseDumper.v().dumpGraph(this);
    }

    protected Map buildBlocks(Set leaders, UnitGraph uncastUnitGraph)
    {
        ExceptionalUnitGraph unitGraph = (ExceptionalUnitGraph)uncastUnitGraph;
        Map unitToBlock = super.buildBlocks(leaders, unitGraph);
        if(unitGraph.getBody().getTraps().isEmpty())
        {
            throwAnalysis = unitGraph.getThrowAnalysis();
            if(throwAnalysis == null)
                throw new IllegalStateException("ExceptionalUnitGraph lacked a cached ThrowAnalysis for a Body with no Traps.");
        } else
        {
            int initialMapSize = (mBlocks.size() * 2) / 3;
            blockToUnexceptionalPreds = new HashMap(initialMapSize);
            blockToUnexceptionalSuccs = new HashMap(initialMapSize);
            blockToExceptionalPreds = new HashMap(initialMapSize);
            blockToExceptionalSuccs = new HashMap(initialMapSize);
            Iterator iterator = mBlocks.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Block block = (Block)iterator.next();
                Unit blockHead = block.getHead();
                List exceptionalPredUnits = unitGraph.getExceptionalPredsOf(blockHead);
                if(!exceptionalPredUnits.isEmpty())
                {
                    List exceptionalPreds = Collections.unmodifiableList(mappedValues(exceptionalPredUnits, unitToBlock));
                    blockToExceptionalPreds.put(block, exceptionalPreds);
                    List unexceptionalPredUnits = unitGraph.getUnexceptionalPredsOf(blockHead);
                    List unexceptionalPreds = unexceptionalPredUnits.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(mappedValues(unexceptionalPredUnits, unitToBlock));
                    blockToUnexceptionalPreds.put(block, unexceptionalPreds);
                }
                Unit blockTail = block.getTail();
                List exceptionalSuccUnits = unitGraph.getExceptionalSuccsOf(blockTail);
                if(!exceptionalSuccUnits.isEmpty())
                {
                    List exceptionalSuccs = Collections.unmodifiableList(mappedValues(exceptionalSuccUnits, unitToBlock));
                    blockToExceptionalSuccs.put(block, exceptionalSuccs);
                    List unexceptionalSuccUnits = unitGraph.getUnexceptionalSuccsOf(blockTail);
                    List unexceptionalSuccs = unexceptionalSuccUnits.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(mappedValues(unexceptionalSuccUnits, unitToBlock));
                    blockToUnexceptionalSuccs.put(block, unexceptionalSuccs);
                }
            } while(true);
            blockToExceptionDests = buildExceptionDests(unitGraph, unitToBlock);
        }
        return unitToBlock;
    }

    private static List mappedValues(List keys, Map keyToValue)
    {
        ArrayList result = new ArrayList(keys.size());
        Object value;
        for(Iterator iterator = keys.iterator(); iterator.hasNext(); result.add(value))
        {
            Object key = iterator.next();
            value = keyToValue.get(key);
            if(value == null)
                throw new IllegalStateException((new StringBuilder()).append("No value corresponding to key: ").append(key).toString());
        }

        result.trimToSize();
        return result;
    }

    private Map buildExceptionDests(ExceptionalUnitGraph unitGraph, Map unitToBlock)
    {
        Map result = new HashMap(mBlocks.size() * 2 + 1, 0.7F);
        Block block;
        for(Iterator iterator = mBlocks.iterator(); iterator.hasNext(); result.put(block, collectDests(block, unitGraph, unitToBlock)))
            block = (Block)iterator.next();

        return result;
    }

    private Collection collectDests(Block block, ExceptionalUnitGraph unitGraph, Map unitToBlock)
    {
        Unit blockHead = block.getHead();
        Unit blockTail = block.getTail();
        ThrowableSet emptyThrowables = soot.toolkits.exceptions.ThrowableSet.Manager.v().EMPTY;
        ThrowableSet escapingThrowables = emptyThrowables;
        ArrayList blocksDests = null;
        Map trapToThrowables = null;
        int caughtCount = 0;
        for(Iterator iterator = block.iterator(); iterator.hasNext();)
        {
            Unit unit = (Unit)iterator.next();
            Collection unitDests = unitGraph.getExceptionDests(unit);
            if(unitDests.size() != 1 && unit != blockHead && unit != blockTail)
                throw new IllegalStateException("Multiple ExceptionDests associated with a unit which does not begin or end its block.");
            Iterator iterator2 = unitDests.iterator();
            while(iterator2.hasNext()) 
            {
                ExceptionalUnitGraph.ExceptionDest unitDest = (ExceptionalUnitGraph.ExceptionDest)iterator2.next();
                if(unitDest.getTrap() == null)
                {
                    try
                    {
                        escapingThrowables = escapingThrowables.add(unitDest.getThrowables());
                    }
                    catch(soot.toolkits.exceptions.ThrowableSet.AlreadyHasExclusionsException e)
                    {
                        if(escapingThrowables != emptyThrowables)
                        {
                            if(blocksDests == null)
                                blocksDests = new ArrayList(10);
                            blocksDests.add(new ExceptionDest(null, escapingThrowables, null));
                        }
                        escapingThrowables = unitDest.getThrowables();
                    }
                } else
                {
                    if(unit != blockHead && unit != blockTail)
                        throw new IllegalStateException((new StringBuilder()).append("Unit ").append(unit.toString()).append(" is not a block head or tail, yet it throws ").append(unitDest.getThrowables()).append(" to ").append(unitDest.getTrap()).toString());
                    caughtCount++;
                    if(trapToThrowables == null)
                        trapToThrowables = new HashMap(unitDests.size() * 2);
                    Trap trap = unitDest.getTrap();
                    ThrowableSet throwables = (ThrowableSet)trapToThrowables.get(trap);
                    if(throwables == null)
                        throwables = unitDest.getThrowables();
                    else
                        throwables = throwables.add(unitDest.getThrowables());
                    trapToThrowables.put(trap, throwables);
                }
            }
        }

        if(blocksDests == null)
            blocksDests = new ArrayList(caughtCount + 1);
        else
            blocksDests.ensureCapacity(blocksDests.size() + caughtCount);
        if(escapingThrowables != emptyThrowables)
            blocksDests.add(new ExceptionDest(null, escapingThrowables, null));
        if(trapToThrowables != null)
        {
            java.util.Map.Entry entry;
            Trap trap;
            Block trapBlock;
            for(Iterator iterator1 = trapToThrowables.entrySet().iterator(); iterator1.hasNext(); blocksDests.add(new ExceptionDest(trap, (ThrowableSet)entry.getValue(), trapBlock)))
            {
                entry = (java.util.Map.Entry)iterator1.next();
                trap = (Trap)entry.getKey();
                trapBlock = (Block)unitToBlock.get(trap.getHandlerUnit());
                if(trapBlock == null)
                    throw new IllegalStateException("catching unit is not recorded as a block leader.");
            }

        }
        blocksDests.trimToSize();
        return blocksDests;
    }

    public List getUnexceptionalPredsOf(Block b)
    {
        if(blockToUnexceptionalPreds == null || !blockToUnexceptionalPreds.containsKey(b))
            return b.getPreds();
        else
            return (List)blockToUnexceptionalPreds.get(b);
    }

    public List getUnexceptionalSuccsOf(Block b)
    {
        if(blockToUnexceptionalSuccs == null || !blockToUnexceptionalSuccs.containsKey(b))
            return b.getSuccs();
        else
            return (List)blockToUnexceptionalSuccs.get(b);
    }

    public List getExceptionalPredsOf(Block b)
    {
        if(blockToExceptionalPreds == null || !blockToExceptionalPreds.containsKey(b))
            return Collections.emptyList();
        else
            return (List)blockToExceptionalPreds.get(b);
    }

    public List getExceptionalSuccsOf(Block b)
    {
        if(blockToExceptionalSuccs == null || !blockToExceptionalSuccs.containsKey(b))
            return Collections.emptyList();
        else
            return (List)blockToExceptionalSuccs.get(b);
    }

    public Collection getExceptionDests(Block b)
    {
        if(blockToExceptionDests == null)
        {
            ExceptionDest e = new ExceptionDest(null, null, b) {

                public ThrowableSet getThrowables()
                {
                    if(null == throwables)
                    {
                        throwables = soot.toolkits.exceptions.ThrowableSet.Manager.v().EMPTY;
                        for(Iterator iterator = b.iterator(); iterator.hasNext();)
                        {
                            Unit unit = (Unit)iterator.next();
                            throwables = throwables.add(throwAnalysis.mightThrow(unit));
                        }

                    }
                    return throwables;
                }

                final Block val$b;
                final ExceptionalBlockGraph this$0;

            
            {
                this.this$0 = ExceptionalBlockGraph.this;
                b = block;
                super(trap, throwables, handler);
            }
            }
;
            return Collections.singletonList(e);
        } else
        {
            return (Collection)blockToExceptionDests.get(b);
        }
    }

    public volatile Collection getExceptionDests(Object obj)
    {
        return getExceptionDests((Block)obj);
    }

    public volatile List getExceptionalSuccsOf(Object obj)
    {
        return getExceptionalSuccsOf((Block)obj);
    }

    public volatile List getExceptionalPredsOf(Object obj)
    {
        return getExceptionalPredsOf((Block)obj);
    }

    public volatile List getUnexceptionalSuccsOf(Object obj)
    {
        return getUnexceptionalSuccsOf((Block)obj);
    }

    public volatile List getUnexceptionalPredsOf(Object obj)
    {
        return getUnexceptionalPredsOf((Block)obj);
    }

    protected Map blockToExceptionalPreds;
    protected Map blockToExceptionalSuccs;
    protected Map blockToUnexceptionalPreds;
    protected Map blockToUnexceptionalSuccs;
    protected Map blockToExceptionDests;
    protected ThrowAnalysis throwAnalysis;
}
