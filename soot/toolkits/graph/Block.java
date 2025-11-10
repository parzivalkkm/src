// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Block.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph

public class Block
    implements Iterable
{

    public Block(Unit aHead, Unit aTail, Body aBody, int aIndexInMethod, int aBlockLength, BlockGraph aBlockGraph)
    {
        mBlockLength = 0;
        mIndexInMethod = 0;
        mHead = aHead;
        mTail = aTail;
        mBody = aBody;
        mIndexInMethod = aIndexInMethod;
        mBlockLength = aBlockLength;
    }

    public Body getBody()
    {
        return mBody;
    }

    public Iterator iterator()
    {
        return mBody != null ? mBody.getUnits().iterator(mHead, mTail) : null;
    }

    public void insertBefore(Unit toInsert, Unit point)
    {
        if(point == mHead)
            mHead = toInsert;
        mBody.getUnits().insertBefore(toInsert, point);
    }

    public void insertAfter(Unit toInsert, Unit point)
    {
        if(point == mTail)
            mTail = toInsert;
        mBody.getUnits().insertAfter(toInsert, point);
    }

    public boolean remove(Unit item)
    {
        Chain methodBody = mBody.getUnits();
        if(item == mHead)
            mHead = (Unit)methodBody.getSuccOf(item);
        else
        if(item == mTail)
            mTail = (Unit)methodBody.getPredOf(item);
        return methodBody.remove(item);
    }

    public Unit getSuccOf(Unit aItem)
    {
        return aItem != mTail ? mBody.getUnits().getSuccOf(aItem) : null;
    }

    public Unit getPredOf(Unit aItem)
    {
        return aItem != mHead ? mBody.getUnits().getPredOf(aItem) : null;
    }

    public void setIndexInMethod(int aIndexInMethod)
    {
        mIndexInMethod = aIndexInMethod;
    }

    public int getIndexInMethod()
    {
        return mIndexInMethod;
    }

    public Unit getHead()
    {
        return mHead;
    }

    public Unit getTail()
    {
        return mTail;
    }

    public void setPreds(List preds)
    {
        mPreds = preds;
    }

    public List getPreds()
    {
        return mPreds;
    }

    public void setSuccs(List succs)
    {
        mSuccessors = succs;
    }

    public List getSuccs()
    {
        return mSuccessors;
    }

    public String toShortString()
    {
        return (new StringBuilder()).append("Block #").append(mIndexInMethod).toString();
    }

    public String toString()
    {
        StringBuilder strBuf = new StringBuilder();
        strBuf.append("Block ").append(mIndexInMethod).append(':').append(System.lineSeparator());
        strBuf.append("[preds: ");
        if(mPreds != null)
        {
            Block b;
            for(Iterator iterator1 = mPreds.iterator(); iterator1.hasNext(); strBuf.append(b.getIndexInMethod()).append(' '))
                b = (Block)iterator1.next();

        }
        strBuf.append("] [succs: ");
        if(mSuccessors != null)
        {
            Block b;
            for(Iterator iterator2 = mSuccessors.iterator(); iterator2.hasNext(); strBuf.append(b.getIndexInMethod()).append(' '))
                b = (Block)iterator2.next();

        }
        strBuf.append(']').append(System.lineSeparator());
        Unit tail = mTail;
        Iterator basicBlockIt = mBody.getUnits().iterator(mHead, tail);
        if(basicBlockIt.hasNext())
        {
            Unit someUnit = (Unit)basicBlockIt.next();
            strBuf.append(someUnit.toString()).append(';').append(System.lineSeparator());
            do
            {
                if(!basicBlockIt.hasNext())
                    break;
                someUnit = (Unit)basicBlockIt.next();
                if(someUnit == tail)
                    break;
                strBuf.append(someUnit.toString()).append(';').append(System.lineSeparator());
            } while(true);
            if(tail == null)
                strBuf.append("error: null tail found; block length: ").append(mBlockLength).append(System.lineSeparator());
            else
            if(tail != mHead)
                strBuf.append(tail.toString()).append(';').append(System.lineSeparator());
        }
        return strBuf.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/Block);
    private Unit mHead;
    private Unit mTail;
    private final Body mBody;
    private List mPreds;
    private List mSuccessors;
    private int mBlockLength;
    private int mIndexInMethod;

}
