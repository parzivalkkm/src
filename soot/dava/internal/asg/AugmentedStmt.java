// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AugmentedStmt.java

package soot.dava.internal.asg;

import java.util.LinkedList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dava.internal.SET.SETNode;
import soot.jimple.Stmt;
import soot.util.IterableSet;

public class AugmentedStmt
{

    public AugmentedStmt(Stmt s)
    {
        this.s = s;
        reachers = new IterableSet();
        reset_PredsSuccs();
    }

    public void set_Stmt(Stmt s)
    {
        this.s = s;
    }

    public boolean add_BPred(AugmentedStmt bpred)
    {
        if(!add_CPred(bpred))
            return false;
        if(bpreds.contains(bpred))
        {
            cpreds.remove(bpred);
            return false;
        } else
        {
            bpreds.add(bpred);
            return true;
        }
    }

    public boolean add_BSucc(AugmentedStmt bsucc)
    {
        if(!add_CSucc(bsucc))
            return false;
        if(bsuccs.contains(bsucc))
        {
            csuccs.remove(bsucc);
            return false;
        } else
        {
            bsuccs.add(bsucc);
            return true;
        }
    }

    public boolean add_CPred(AugmentedStmt cpred)
    {
        if(!cpreds.contains(cpred))
        {
            cpreds.add(cpred);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean add_CSucc(AugmentedStmt csucc)
    {
        if(!csuccs.contains(csucc))
        {
            csuccs.add(csucc);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean remove_BPred(AugmentedStmt bpred)
    {
        if(!remove_CPred(bpred))
            return false;
        if(bpreds.contains(bpred))
        {
            bpreds.remove(bpred);
            return true;
        } else
        {
            cpreds.add(bpred);
            return false;
        }
    }

    public boolean remove_BSucc(AugmentedStmt bsucc)
    {
        if(!remove_CSucc(bsucc))
            return false;
        if(bsuccs.contains(bsucc))
        {
            bsuccs.remove(bsucc);
            return true;
        } else
        {
            csuccs.add(bsucc);
            return false;
        }
    }

    public boolean remove_CPred(AugmentedStmt cpred)
    {
        if(cpreds.contains(cpred))
        {
            cpreds.remove(cpred);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean remove_CSucc(AugmentedStmt csucc)
    {
        if(csuccs.contains(csucc))
        {
            csuccs.remove(csucc);
            return true;
        } else
        {
            return false;
        }
    }

    public Stmt get_Stmt()
    {
        return s;
    }

    public IterableSet get_Dominators()
    {
        return dominators;
    }

    public IterableSet get_Reachers()
    {
        return reachers;
    }

    public void set_Reachability(IterableSet reachers)
    {
        this.reachers = reachers;
    }

    public void dump()
    {
        logger.debug((new StringBuilder()).append("").append(toString()).toString());
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(s.toString()).append(" @ ").append(hashCode()).append(")").toString();
    }

    public void reset_PredsSuccs()
    {
        bpreds = new LinkedList();
        bsuccs = new LinkedList();
        cpreds = new LinkedList();
        csuccs = new LinkedList();
    }

    public Object clone()
    {
        return new AugmentedStmt((Stmt)s.clone());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/internal/asg/AugmentedStmt);
    public List bpreds;
    public List bsuccs;
    public List cpreds;
    public List csuccs;
    public SETNode myNode;
    private final IterableSet dominators = new IterableSet();
    private IterableSet reachers;
    private Stmt s;

}
