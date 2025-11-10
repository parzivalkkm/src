// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchNode.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.util.IterableSet;

public class SwitchNode
    implements Comparable
{

    public SwitchNode(AugmentedStmt as, TreeSet indexSet, IterableSet body)
    {
        this.as = as;
        this.indexSet = indexSet;
        this.body = body;
        score = -1;
    }

    public int get_Score()
    {
        if(score == -1)
        {
            score = 0;
            if(preds.size() < 2)
            {
                Iterator sit = succs.iterator();
                do
                {
                    if(!sit.hasNext())
                        break;
                    SwitchNode ssn = (SwitchNode)sit.next();
                    int curScore = ssn.get_Score();
                    if(score < curScore)
                        score = curScore;
                } while(true);
                score++;
            }
        }
        return score;
    }

    public List get_Preds()
    {
        return preds;
    }

    public List get_Succs()
    {
        return succs;
    }

    public AugmentedStmt get_AugStmt()
    {
        return as;
    }

    public TreeSet get_IndexSet()
    {
        return new TreeSet(indexSet);
    }

    public IterableSet get_Body()
    {
        return body;
    }

    public SwitchNode reset()
    {
        preds.clear();
        succs.clear();
        return this;
    }

    public void setup_Graph(HashMap binding)
    {
        Iterator rit = ((AugmentedStmt)as.bsuccs.get(0)).get_Reachers().iterator();
        do
        {
            if(!rit.hasNext())
                break;
            SwitchNode pred = (SwitchNode)binding.get(rit.next());
            if(pred != null)
            {
                if(!preds.contains(pred))
                    preds.add(pred);
                if(!pred.succs.contains(this))
                    pred.succs.add(this);
            }
        } while(true);
    }

    public int compareTo(Object o)
    {
        if(o == this)
            return 0;
        if(indexSet.last() instanceof String)
            return 1;
        if(o instanceof String)
            return -1;
        if(o instanceof Integer)
            return ((Integer)indexSet.last()).intValue() - ((Integer)o).intValue();
        SwitchNode other;
        if(o instanceof TreeSet)
        {
            other = (TreeSet)o;
            if(other.last() instanceof String)
                return -1;
            else
                return ((Integer)indexSet.last()).intValue() - ((Integer)other.last()).intValue();
        }
        other = (SwitchNode)o;
        if(other.indexSet.last() instanceof String)
            return -1;
        else
            return ((Integer)indexSet.last()).intValue() - ((Integer)other.indexSet.last()).intValue();
    }

    private final LinkedList preds = new LinkedList();
    private final LinkedList succs = new LinkedList();
    private AugmentedStmt as;
    private int score;
    private TreeSet indexSet;
    private IterableSet body;
}
