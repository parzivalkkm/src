// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVariable.java

package soot.jimple.toolkits.typing.integer;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeException, TypeNode, TypeResolver

class TypeVariable
    implements Comparable
{

    public TypeVariable(int id, TypeResolver resolver)
    {
        rep = this;
        rank = 0;
        parents = Collections.emptyList();
        children = Collections.emptyList();
        this.id = id;
    }

    public TypeVariable(int id, TypeResolver resolver, TypeNode type)
    {
        rep = this;
        rank = 0;
        parents = Collections.emptyList();
        children = Collections.emptyList();
        this.id = id;
        this.type = type;
        approx = type;
        inv_approx = type;
    }

    public int hashCode()
    {
        if(rep != this)
            return ecr().hashCode();
        else
            return id;
    }

    public boolean equals(Object obj)
    {
        if(rep != this)
            return ecr().equals(obj);
        if(obj == null || !obj.getClass().equals(getClass()))
            return false;
        else
            return ((TypeVariable)obj).ecr() == this;
    }

    public int compareTo(Object o)
    {
        if(rep != this)
            return ecr().compareTo(o);
        else
            return id - ((TypeVariable)o).ecr().id;
    }

    private TypeVariable ecr()
    {
        if(rep != this)
            rep = rep.ecr();
        return rep;
    }

    public TypeVariable union(TypeVariable var)
        throws TypeException
    {
        if(rep != this)
            return ecr().union(var);
        TypeVariable y = var.ecr();
        if(this == y)
            return this;
        if(rank > y.rank)
        {
            y.rep = this;
            merge(y);
            y.clear();
            return this;
        }
        rep = y;
        if(rank == y.rank)
            y.rank++;
        y.merge(this);
        clear();
        return y;
    }

    private void clear()
    {
        inv_approx = null;
        approx = null;
        type = null;
        parents = null;
        children = null;
    }

    private void merge(TypeVariable var)
        throws TypeException
    {
        if(type == null)
            type = var.type;
        else
        if(var.type != null)
            error("Type Error(22): Attempt to merge two types.");
        Set set = new TreeSet(parents);
        set.addAll(var.parents);
        set.remove(this);
        parents = Collections.unmodifiableList(new LinkedList(set));
        set = new TreeSet(children);
        set.addAll(var.children);
        set.remove(this);
        children = Collections.unmodifiableList(new LinkedList(set));
    }

    public int id()
    {
        return rep == this ? id : ecr().id();
    }

    public void addParent(TypeVariable variable)
    {
        if(rep != this)
        {
            ecr().addParent(variable);
            return;
        }
        TypeVariable var = variable.ecr();
        if(var == this)
        {
            return;
        } else
        {
            Set set = new TreeSet(parents);
            set.add(var);
            parents = Collections.unmodifiableList(new LinkedList(set));
            set = new TreeSet(var.children);
            set.add(this);
            var.children = Collections.unmodifiableList(new LinkedList(set));
            return;
        }
    }

    public void removeParent(TypeVariable variable)
    {
        if(rep != this)
        {
            ecr().removeParent(variable);
            return;
        } else
        {
            TypeVariable var = variable.ecr();
            Set set = new TreeSet(parents);
            set.remove(var);
            parents = Collections.unmodifiableList(new LinkedList(set));
            set = new TreeSet(var.children);
            set.remove(this);
            var.children = Collections.unmodifiableList(new LinkedList(set));
            return;
        }
    }

    public void addChild(TypeVariable variable)
    {
        if(rep != this)
        {
            ecr().addChild(variable);
            return;
        }
        TypeVariable var = variable.ecr();
        if(var == this)
        {
            return;
        } else
        {
            Set set = new TreeSet(children);
            set.add(var);
            children = Collections.unmodifiableList(new LinkedList(set));
            set = new TreeSet(var.parents);
            set.add(this);
            var.parents = Collections.unmodifiableList(new LinkedList(set));
            return;
        }
    }

    public void removeChild(TypeVariable variable)
    {
        if(rep != this)
        {
            ecr().removeChild(variable);
            return;
        } else
        {
            TypeVariable var = variable.ecr();
            Set set = new TreeSet(children);
            set.remove(var);
            children = Collections.unmodifiableList(new LinkedList(set));
            set = new TreeSet(var.parents);
            set.remove(this);
            var.parents = Collections.unmodifiableList(new LinkedList(set));
            return;
        }
    }

    public List parents()
    {
        return rep == this ? parents : ecr().parents();
    }

    public List children()
    {
        return rep == this ? children : ecr().children();
    }

    public TypeNode approx()
    {
        return rep == this ? approx : ecr().approx();
    }

    public TypeNode inv_approx()
    {
        return rep == this ? inv_approx : ecr().inv_approx();
    }

    public TypeNode type()
    {
        return rep == this ? type : ecr().type();
    }

    static void error(String message)
        throws TypeException
    {
        TypeException e = new TypeException(message);
        throw e;
    }

    public static void computeApprox(TreeSet workList)
        throws TypeException
    {
        TypeVariable var;
        for(; workList.size() > 0; var.fixApprox(workList))
        {
            var = (TypeVariable)workList.first();
            workList.remove(var);
        }

    }

    public static void computeInvApprox(TreeSet workList)
        throws TypeException
    {
        TypeVariable var;
        for(; workList.size() > 0; var.fixInvApprox(workList))
        {
            var = (TypeVariable)workList.first();
            workList.remove(var);
        }

    }

    private void fixApprox(TreeSet workList)
        throws TypeException
    {
        if(rep != this)
        {
            ecr().fixApprox(workList);
            return;
        }
        Iterator iterator = parents.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable typeVariable = (TypeVariable)iterator.next();
            TypeVariable parent = typeVariable.ecr();
            if(parent.approx == null)
            {
                parent.approx = approx;
                workList.add(parent);
            } else
            {
                TypeNode type = parent.approx.lca_2(approx);
                if(type != parent.approx)
                {
                    parent.approx = type;
                    workList.add(parent);
                }
            }
        } while(true);
        if(this.type != null)
            approx = this.type;
    }

    private void fixInvApprox(TreeSet workList)
        throws TypeException
    {
        if(rep != this)
        {
            ecr().fixInvApprox(workList);
            return;
        }
        Iterator iterator = children.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable typeVariable = (TypeVariable)iterator.next();
            TypeVariable child = typeVariable.ecr();
            if(child.inv_approx == null)
            {
                child.inv_approx = inv_approx;
                workList.add(child);
            } else
            {
                TypeNode type = child.inv_approx.gcd_2(inv_approx);
                if(type != child.inv_approx)
                {
                    child.inv_approx = type;
                    workList.add(child);
                }
            }
        } while(true);
        if(this.type != null)
            inv_approx = this.type;
    }

    public String toString()
    {
        if(rep != this)
            return ecr().toString();
        StringBuilder s = new StringBuilder();
        s.append("[id:").append(id);
        if(type != null)
            s.append(",type:").append(type);
        s.append(",approx:").append(approx);
        s.append(",inv_approx:").append(inv_approx);
        s.append(",[parents:");
        boolean comma = false;
        TypeVariable typeVariable;
        for(Iterator iterator = parents.iterator(); iterator.hasNext(); s.append(typeVariable.id()))
        {
            typeVariable = (TypeVariable)iterator.next();
            if(comma)
                s.append(',');
            else
                comma = true;
        }

        s.append("],[children:");
        comma = false;
        TypeVariable typeVariable;
        for(Iterator iterator1 = children.iterator(); iterator1.hasNext(); s.append(typeVariable.id()))
        {
            typeVariable = (TypeVariable)iterator1.next();
            if(comma)
                s.append(',');
            else
                comma = true;
        }

        s.append("]]");
        return s.toString();
    }

    public void fixParents()
    {
        if(rep != this)
        {
            ecr().fixParents();
            return;
        } else
        {
            parents = Collections.unmodifiableList(new LinkedList(new TreeSet(parents)));
            return;
        }
    }

    public void fixChildren()
    {
        if(rep != this)
        {
            ecr().fixChildren();
            return;
        } else
        {
            children = Collections.unmodifiableList(new LinkedList(new TreeSet(children)));
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/integer/TypeVariable);
    private static final boolean DEBUG = false;
    private final int id;
    private TypeVariable rep;
    private int rank;
    private TypeNode approx;
    private TypeNode inv_approx;
    private TypeNode type;
    private List parents;
    private List children;

}
