// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IccLink.java

package soot.jimple.infoflow.android.iccta;

import soot.*;

public class IccLink
{

    public IccLink(SootMethod fromSm, Unit fromU, SootClass destinationC)
    {
        fromSM = fromSm;
        this.fromU = fromU;
        this.destinationC = destinationC;
    }

    public String toString()
    {
        return (new StringBuilder()).append(fromSM).append(" [").append(fromU).append("] ").append(destinationC).toString();
    }

    public SootMethod getFromSM()
    {
        return fromSM;
    }

    public Unit getFromU()
    {
        return fromU;
    }

    public String getExit_kind()
    {
        return exit_kind;
    }

    public void setExit_kind(String exit_kind)
    {
        this.exit_kind = exit_kind;
    }

    public SootClass getDestinationC()
    {
        return destinationC;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (destinationC != null ? destinationC.hashCode() : 0);
        result = 31 * result + (exit_kind != null ? exit_kind.hashCode() : 0);
        result = 31 * result + (fromSM != null ? fromSM.hashCode() : 0);
        result = 31 * result + (fromU != null ? fromU.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        IccLink other = (IccLink)obj;
        if(destinationC == null)
        {
            if(other.destinationC != null)
                return false;
        } else
        if(!destinationC.equals(other.destinationC))
            return false;
        if(exit_kind == null)
        {
            if(other.exit_kind != null)
                return false;
        } else
        if(!exit_kind.equals(other.exit_kind))
            return false;
        if(fromSM == null)
        {
            if(other.fromSM != null)
                return false;
        } else
        if(!fromSM.equals(other.fromSM))
            return false;
        if(fromU == null)
        {
            if(other.fromU != null)
                return false;
        } else
        if(!fromU.equals(other.fromU))
            return false;
        return true;
    }

    protected final SootMethod fromSM;
    protected final Unit fromU;
    protected final SootClass destinationC;
    protected String exit_kind;
}
