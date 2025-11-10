// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallLocalityContext.java

package soot.jimple.toolkits.infoflow;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.jimple.*;

public class CallLocalityContext
{

    public CallLocalityContext(List nodes)
    {
        this.nodes = new ArrayList();
        this.nodes.addAll(nodes);
        isNodeLocal = new ArrayList(nodes.size());
        for(int i = 0; i < nodes.size(); i++)
            isNodeLocal.add(i, Boolean.FALSE);

    }

    public void setFieldLocal(EquivalentValue fieldRef)
    {
        for(int i = 0; i < nodes.size(); i++)
            if(fieldRef.equals(nodes.get(i)))
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.TRUE);
                return;
            }

        nodes.add(fieldRef);
        isNodeLocal.add(Boolean.TRUE);
    }

    public void setFieldShared(EquivalentValue fieldRef)
    {
        for(int i = 0; i < nodes.size(); i++)
            if(fieldRef.equals(nodes.get(i)))
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.FALSE);
                return;
            }

        nodes.add(fieldRef);
        isNodeLocal.add(Boolean.FALSE);
    }

    public void setAllFieldsLocal()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(r instanceof InstanceFieldRef)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.TRUE);
            }
        }

    }

    public void setAllFieldsShared()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(r instanceof InstanceFieldRef)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.FALSE);
            }
        }

    }

    public void setParamLocal(int index)
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(!(r instanceof ParameterRef))
                continue;
            ParameterRef pr = (ParameterRef)r;
            if(pr.getIndex() == index)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.TRUE);
            }
        }

    }

    public void setParamShared(int index)
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(!(r instanceof ParameterRef))
                continue;
            ParameterRef pr = (ParameterRef)r;
            if(pr.getIndex() == index)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.FALSE);
            }
        }

    }

    public void setAllParamsLocal()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(!(r instanceof ParameterRef))
                continue;
            ParameterRef pr = (ParameterRef)r;
            if(pr.getIndex() != -1)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.TRUE);
            }
        }

    }

    public void setAllParamsShared()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(!(r instanceof ParameterRef))
                continue;
            ParameterRef pr = (ParameterRef)r;
            if(pr.getIndex() != -1)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.FALSE);
            }
        }

    }

    public void setThisLocal()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(r instanceof ThisRef)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.TRUE);
            }
        }

    }

    public void setThisShared()
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(r instanceof ThisRef)
            {
                isNodeLocal.remove(i);
                isNodeLocal.add(i, Boolean.FALSE);
            }
        }

    }

    public void setReturnLocal()
    {
        setParamLocal(-1);
    }

    public void setReturnShared()
    {
        setParamShared(-1);
    }

    public List getLocalRefs()
    {
        List ret = new ArrayList();
        for(int i = 0; i < nodes.size(); i++)
            if(((Boolean)isNodeLocal.get(i)).booleanValue())
                ret.add(nodes.get(i));

        return ret;
    }

    public List getSharedRefs()
    {
        List ret = new ArrayList();
        for(int i = 0; i < nodes.size(); i++)
            if(!((Boolean)isNodeLocal.get(i)).booleanValue())
                ret.add(nodes.get(i));

        return ret;
    }

    public boolean isFieldLocal(EquivalentValue fieldRef)
    {
        for(int i = 0; i < nodes.size(); i++)
            if(fieldRef.equals(nodes.get(i)))
                return ((Boolean)isNodeLocal.get(i)).booleanValue();

        return false;
    }

    public boolean containsField(EquivalentValue fieldRef)
    {
        for(int i = 0; i < nodes.size(); i++)
            if(fieldRef.equals(nodes.get(i)))
                return true;

        return false;
    }

    public boolean merge(CallLocalityContext other)
    {
        boolean isChanged = false;
        if(other.nodes.size() > nodes.size())
        {
            isChanged = true;
            for(int i = nodes.size(); i < other.nodes.size(); i++)
            {
                nodes.add(other.nodes.get(i));
                isNodeLocal.add(other.isNodeLocal.get(i));
            }

        }
        for(int i = 0; i < other.nodes.size(); i++)
        {
            Boolean temp = new Boolean(((Boolean)isNodeLocal.get(i)).booleanValue() && ((Boolean)other.isNodeLocal.get(i)).booleanValue());
            if(!temp.equals(isNodeLocal.get(i)))
                isChanged = true;
            isNodeLocal.remove(i);
            isNodeLocal.add(i, temp);
        }

        return isChanged;
    }

    public boolean equals(Object o)
    {
        if(o instanceof CallLocalityContext)
        {
            CallLocalityContext other = (CallLocalityContext)o;
            return isNodeLocal.equals(other.isNodeLocal);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return isNodeLocal.hashCode();
    }

    public boolean isAllShared(boolean refsOnly)
    {
        for(int i = 0; i < nodes.size(); i++)
        {
            if(!refsOnly && ((Boolean)isNodeLocal.get(i)).booleanValue())
                return false;
            if((((EquivalentValue)nodes.get(i)).getValue().getType() instanceof RefLikeType) && ((Boolean)isNodeLocal.get(i)).booleanValue())
                return false;
        }

        return true;
    }

    public String toString()
    {
        String fieldrefs = "";
        String staticrefs = "";
        String paramrefs = "";
        String thisref = "";
        if(nodes.size() == 0)
            return "Call Locality Context: NO NODES\n";
        for(int i = 0; i < nodes.size(); i++)
        {
            Ref r = (Ref)((EquivalentValue)nodes.get(i)).getValue();
            if(r instanceof InstanceFieldRef)
            {
                fieldrefs = (new StringBuilder()).append(fieldrefs).append(r).append(": ").append(((Boolean)isNodeLocal.get(i)).booleanValue() ? "local" : "shared").append("\n").toString();
                continue;
            }
            if(r instanceof StaticFieldRef)
            {
                staticrefs = (new StringBuilder()).append(staticrefs).append(r).append(": ").append(((Boolean)isNodeLocal.get(i)).booleanValue() ? "local" : "shared").append("\n").toString();
                continue;
            }
            if(r instanceof ParameterRef)
            {
                paramrefs = (new StringBuilder()).append(paramrefs).append(r).append(": ").append(((Boolean)isNodeLocal.get(i)).booleanValue() ? "local" : "shared").append("\n").toString();
                continue;
            }
            if(r instanceof ThisRef)
                thisref = (new StringBuilder()).append(thisref).append(r).append(": ").append(((Boolean)isNodeLocal.get(i)).booleanValue() ? "local" : "shared").append("\n").toString();
            else
                return (new StringBuilder()).append("Call Locality Context: HAS STRANGE NODE ").append(r).append("\n").toString();
        }

        return (new StringBuilder()).append("Call Locality Context: \n").append(fieldrefs).append(paramrefs).append(thisref).append(staticrefs).toString();
    }

    public String toShortString()
    {
        String ret = "[";
        for(int i = 0; i < nodes.size(); i++)
            ret = (new StringBuilder()).append(ret).append(((Boolean)isNodeLocal.get(i)).booleanValue() ? "L" : "S").toString();

        return (new StringBuilder()).append(ret).append("]").toString();
    }

    List nodes;
    List isNodeLocal;
}
