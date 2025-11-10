// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionNode.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootClass;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            ExceptionFinder

public class ExceptionNode
{

    public ExceptionNode(IterableSet tryBody, SootClass exception, AugmentedStmt handlerAugmentedStmt)
    {
        this.tryBody = tryBody;
        catchBody = null;
        this.exception = exception;
        this.handlerAugmentedStmt = handlerAugmentedStmt;
        body = new IterableSet(tryBody);
        dirty = true;
        exitList = null;
        catchList = null;
        catch2except = null;
    }

    public boolean add_TryStmts(Collection c)
    {
        for(Iterator iterator = c.iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            if(!add_TryStmt(as))
                return false;
        }

        return true;
    }

    public boolean add_TryStmt(AugmentedStmt as)
    {
        if(body.contains(as) || tryBody.contains(as))
        {
            return false;
        } else
        {
            body.add(as);
            tryBody.add(as);
            return true;
        }
    }

    public void refresh_CatchBody(ExceptionFinder ef)
    {
        if(catchBody != null)
            body.removeAll(catchBody);
        catchBody = ef.get_CatchBody(handlerAugmentedStmt);
        body.addAll(catchBody);
    }

    public IterableSet get_Body()
    {
        return body;
    }

    public IterableSet get_TryBody()
    {
        return tryBody;
    }

    public IterableSet get_CatchBody()
    {
        return catchBody;
    }

    public boolean remove(AugmentedStmt as)
    {
        if(!body.contains(as))
            return false;
        if(tryBody.contains(as))
            tryBody.remove(as);
        else
        if(catchBody != null && catchBody.contains(as))
        {
            catchBody.remove(as);
            dirty = true;
        } else
        {
            return false;
        }
        body.remove(as);
        return true;
    }

    public List get_CatchExits()
    {
        if(catchBody == null)
            return null;
        if(dirty)
        {
            exitList = new LinkedList();
            dirty = false;
            Iterator iterator = catchBody.iterator();
label0:
            do
            {
                if(!iterator.hasNext())
                    break;
                AugmentedStmt as = (AugmentedStmt)iterator.next();
                Iterator iterator1 = as.bsuccs.iterator();
                AugmentedStmt succ;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    succ = (AugmentedStmt)iterator1.next();
                } while(catchBody.contains(succ));
                exitList.add(as);
            } while(true);
        }
        return exitList;
    }

    public void splitOff_ExceptionNode(IterableSet newTryBody, AugmentedStmtGraph asg, IterableSet enlist)
    {
        IterableSet oldTryBody = new IterableSet();
        oldTryBody.addAll(tryBody);
        IterableSet oldBody = new IterableSet();
        oldBody.addAll(body);
        for(Iterator iterator = newTryBody.iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            if(!remove(as))
            {
                StringBuffer b = new StringBuffer();
                AugmentedStmt auBody;
                for(Iterator iterator5 = newTryBody.iterator(); iterator5.hasNext(); b.append((new StringBuilder()).append("\n").append(auBody.toString()).toString()))
                    auBody = (AugmentedStmt)iterator5.next();

                b.append("\n-");
                AugmentedStmt auBody;
                for(Iterator iterator6 = oldTryBody.iterator(); iterator6.hasNext(); b.append((new StringBuilder()).append("\n").append(auBody.toString()).toString()))
                    auBody = (AugmentedStmt)iterator6.next();

                b.append("\n-");
                AugmentedStmt auBody;
                for(Iterator iterator7 = oldBody.iterator(); iterator7.hasNext(); b.append((new StringBuilder()).append("\n").append(auBody.toString()).toString()))
                    auBody = (AugmentedStmt)iterator7.next();

                b.append("\n-");
                throw new RuntimeException((new StringBuilder()).append("Tried to split off a new try body that isn't in the old one.\n").append(as).append("\n - ").append(b.toString()).toString());
            }
        }

        asg.clone_Body(catchBody);
        AugmentedStmt oldCatchTarget = handlerAugmentedStmt;
        AugmentedStmt newCatchTarget = asg.get_CloneOf(handlerAugmentedStmt);
        AugmentedStmt as;
        for(Iterator iterator1 = newTryBody.iterator(); iterator1.hasNext(); oldCatchTarget.remove_CPred(as))
        {
            as = (AugmentedStmt)iterator1.next();
            as.remove_CSucc(oldCatchTarget);
        }

        AugmentedStmt as;
        for(Iterator iterator2 = tryBody.iterator(); iterator2.hasNext(); newCatchTarget.remove_CPred(as))
        {
            as = (AugmentedStmt)iterator2.next();
            as.remove_CSucc(newCatchTarget);
        }

        Iterator iterator3 = enlist.iterator();
        do
        {
            if(!iterator3.hasNext())
                break;
            ExceptionNode en = (ExceptionNode)iterator3.next();
            if(this != en && catchBody.isSupersetOf(en.get_Body()))
            {
                IterableSet clonedTryBody = new IterableSet();
                AugmentedStmt au;
                for(Iterator iterator8 = en.get_TryBody().iterator(); iterator8.hasNext(); clonedTryBody.add(asg.get_CloneOf(au)))
                    au = (AugmentedStmt)iterator8.next();

                enlist.addLast(new ExceptionNode(clonedTryBody, en.exception, asg.get_CloneOf(en.handlerAugmentedStmt)));
            }
        } while(true);
        enlist.addLast(new ExceptionNode(newTryBody, exception, asg.get_CloneOf(handlerAugmentedStmt)));
        ExceptionNode en;
        for(Iterator iterator4 = enlist.iterator(); iterator4.hasNext(); en.refresh_CatchBody(ExceptionFinder.v()))
            en = (ExceptionNode)iterator4.next();

        asg.find_Dominators();
    }

    public void add_CatchBody(ExceptionNode other)
    {
        if(other.get_CatchList() == null)
        {
            add_CatchBody(other.get_CatchBody(), other.get_Exception());
            return;
        }
        IterableSet c;
        for(Iterator iterator = other.get_CatchList().iterator(); iterator.hasNext(); add_CatchBody(c, other.get_Exception(c)))
            c = (IterableSet)iterator.next();

    }

    public void add_CatchBody(IterableSet newCatchBody, SootClass except)
    {
        if(catchList == null)
        {
            catchList = new LinkedList();
            catchList.addLast(catchBody);
            catch2except = new HashMap();
            catch2except.put(catchBody, exception);
        }
        body.addAll(newCatchBody);
        catchList.addLast(newCatchBody);
        catch2except.put(newCatchBody, except);
    }

    public List get_CatchList()
    {
        List l = catchList;
        if(l == null)
        {
            l = new LinkedList();
            l.add(catchBody);
        }
        return l;
    }

    public Map get_ExceptionMap()
    {
        Map m = catch2except;
        if(m == null)
        {
            m = new HashMap();
            m.put(catchBody, exception);
        }
        return m;
    }

    public SootClass get_Exception()
    {
        return exception;
    }

    public SootClass get_Exception(IterableSet catchBody)
    {
        if(catch2except == null)
            return exception;
        else
            return (SootClass)catch2except.get(catchBody);
    }

    public void dump()
    {
        logger.debug("try {");
        AugmentedStmt au;
        for(Iterator iterator = get_TryBody().iterator(); iterator.hasNext(); logger.debug((new StringBuilder()).append("\t").append(au).toString()))
            au = (AugmentedStmt)iterator.next();

        logger.debug("}");
        for(Iterator iterator1 = get_CatchList().iterator(); iterator1.hasNext(); logger.debug("}"))
        {
            IterableSet catchBody = (IterableSet)iterator1.next();
            logger.debug((new StringBuilder()).append("catch ").append(get_ExceptionMap().get(catchBody)).append(" {").toString());
            AugmentedStmt au;
            for(Iterator iterator2 = catchBody.iterator(); iterator2.hasNext(); logger.debug((new StringBuilder()).append("\t").append(au).toString()))
                au = (AugmentedStmt)iterator2.next();

        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/toolkits/base/finders/ExceptionNode);
    private final IterableSet body;
    private IterableSet tryBody;
    private IterableSet catchBody;
    private boolean dirty;
    private List exitList;
    private LinkedList catchList;
    private SootClass exception;
    private HashMap catch2except;
    private AugmentedStmt handlerAugmentedStmt;

}
