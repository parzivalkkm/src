// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeBlockRWSet.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.jimple.spark.sets.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            MethodRWSet, StmtRWSet, SiteRWSet, RWSet, 
//            FullObjectSet

public class CodeBlockRWSet extends MethodRWSet
{

    public CodeBlockRWSet()
    {
    }

    public String toString()
    {
        StringBuilder ret = new StringBuilder();
        boolean empty = true;
        if(fields != null)
        {
            for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
                ret.append("[Field: ").append(e.getKey()).append(' ');
                PointsToSet baseObj = (PointsToSet)e.getValue();
                if(baseObj instanceof PointsToSetInternal)
                {
                    int baseSize = ((PointsToSetInternal)baseObj).size();
                    ret.append(baseSize).append(baseSize != 1 ? " Nodes]\n" : " Node]\n");
                } else
                {
                    ret.append(baseObj).append("]\n");
                }
                empty = false;
            }

        }
        if(globals != null)
        {
            for(Iterator iterator1 = globals.iterator(); iterator1.hasNext();)
            {
                SootField global = (SootField)iterator1.next();
                ret.append("[Global: ").append(global).append("]\n");
                empty = false;
            }

        }
        if(empty)
            ret.append("[emptyset]\n");
        return ret.toString();
    }

    public boolean union(RWSet other)
    {
        if(other == null || isFull)
            return false;
        boolean ret = false;
        if(other instanceof MethodRWSet)
        {
            MethodRWSet o = (MethodRWSet)other;
            if(o.getCallsNative())
            {
                ret = (!getCallsNative()) | ret;
                setCallsNative();
            }
            if(o.isFull)
            {
                ret = (!isFull) | ret;
                isFull = true;
                throw new RuntimeException((new StringBuilder()).append("attempt to add full set ").append(o).append(" into ").append(this).toString());
            }
            if(o.globals != null)
            {
                if(globals == null)
                    globals = new HashSet();
                ret = globals.addAll(o.globals) | ret;
                if(globals.size() > 0x7fffffff)
                {
                    globals = null;
                    isFull = true;
                    throw new RuntimeException((new StringBuilder()).append("attempt to add full set ").append(o).append(" into ").append(this).toString());
                }
            }
            if(o.fields != null)
            {
                for(Iterator iterator = o.fields.keySet().iterator(); iterator.hasNext();)
                {
                    Object field = iterator.next();
                    ret = addFieldRef(o.getBaseForField(field), field) | ret;
                }

            }
        } else
        if(other instanceof StmtRWSet)
        {
            StmtRWSet oth = (StmtRWSet)other;
            if(oth.base != null)
                ret = addFieldRef(oth.base, oth.field) | ret;
            else
            if(oth.field != null)
                ret = addGlobal((SootField)oth.field) | ret;
        } else
        if(other instanceof SiteRWSet)
        {
            SiteRWSet oth = (SiteRWSet)other;
            RWSet set;
            for(Iterator iterator1 = oth.sets.iterator(); iterator1.hasNext(); union(set))
                set = (RWSet)iterator1.next();

        }
        if(!getCallsNative() && other.getCallsNative())
        {
            setCallsNative();
            return true;
        } else
        {
            return ret;
        }
    }

    public boolean containsField(Object field)
    {
        return fields != null && fields.containsKey(field);
    }

    public CodeBlockRWSet intersection(MethodRWSet other)
    {
        CodeBlockRWSet ret = new CodeBlockRWSet();
        if(isFull)
            return ret;
        if(globals != null && other.globals != null && !globals.isEmpty() && !other.globals.isEmpty())
        {
            Iterator iterator = other.globals.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootField sg = (SootField)iterator.next();
                if(globals.contains(sg))
                    ret.addGlobal(sg);
            } while(true);
        }
        if(fields != null && other.fields != null && !fields.isEmpty() && !other.fields.isEmpty())
        {
            Iterator iterator1 = other.fields.keySet().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object field = iterator1.next();
                if(fields.containsKey(field))
                {
                    PointsToSet pts1 = getBaseForField(field);
                    PointsToSet pts2 = other.getBaseForField(field);
                    if(pts1 instanceof FullObjectSet)
                        ret.addFieldRef(pts2, field);
                    else
                    if(pts2 instanceof FullObjectSet)
                        ret.addFieldRef(pts1, field);
                    else
                    if(pts1.hasNonEmptyIntersection(pts2) && (pts1 instanceof PointsToSetInternal) && (pts2 instanceof PointsToSetInternal))
                    {
                        PointsToSetInternal pti1 = (PointsToSetInternal)pts1;
                        final PointsToSetInternal pti2 = (PointsToSetInternal)pts2;
                        final PointsToSetInternal newpti = new HashPointsToSet(pti1.getType(), (PAG)Scene.v().getPointsToAnalysis());
                        pti1.forall(new P2SetVisitor() {

                            public void visit(Node n)
                            {
                                if(pti2.contains(n))
                                    newpti.add(n);
                            }

                            final PointsToSetInternal val$pti2;
                            final PointsToSetInternal val$newpti;
                            final CodeBlockRWSet this$0;

            
            {
                this.this$0 = CodeBlockRWSet.this;
                pti2 = pointstosetinternal;
                newpti = pointstosetinternal1;
                super();
            }
                        }
);
                        ret.addFieldRef(newpti, field);
                    }
                }
            } while(true);
        }
        return ret;
    }

    public boolean addFieldRef(PointsToSet otherBase, Object field)
    {
        boolean ret = false;
        if(fields == null)
            fields = new HashMap();
        PointsToSet base = getBaseForField(field);
        if(base instanceof FullObjectSet)
            return false;
        if(otherBase instanceof FullObjectSet)
        {
            fields.put(field, otherBase);
            return true;
        }
        if(otherBase.equals(base))
            return false;
        if(base == null)
        {
            base = new HashPointsToSet(((PointsToSetInternal)otherBase).getType(), (PAG)Scene.v().getPointsToAnalysis());
            fields.put(field, base);
        }
        return ((PointsToSetInternal)base).addAll((PointsToSetInternal)otherBase, null) | ret;
    }
}
