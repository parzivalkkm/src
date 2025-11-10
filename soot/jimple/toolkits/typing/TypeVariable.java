// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVariable.java

package soot.jimple.toolkits.typing;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.ArrayType;
import soot.RefType;
import soot.options.Options;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeNode, InternalTypingException, TypeException, TypeResolver, 
//            ClassHierarchy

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
        this.resolver = resolver;
    }

    public TypeVariable(int id, TypeResolver resolver, TypeNode type)
    {
        rep = this;
        rank = 0;
        parents = Collections.emptyList();
        children = Collections.emptyList();
        this.id = id;
        this.resolver = resolver;
        this.type = type;
        approx = type;
        TypeNode parent;
        for(Iterator iterator = type.parents().iterator(); iterator.hasNext(); addParent(resolver.typeVariable(parent)))
            parent = (TypeNode)iterator.next();

        if(type.hasElement())
        {
            element = resolver.typeVariable(type.element());
            element.array = this;
        }
    }

    public int hashCode()
    {
        return rep == this ? id : ecr().hashCode();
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
        approx = null;
        type = null;
        element = null;
        array = null;
        parents = null;
        children = null;
        ancestors = null;
        indirectAncestors = null;
    }

    private void merge(TypeVariable var)
        throws TypeException
    {
        if(depth != 0 || var.depth != 0)
            throw new InternalTypingException();
        if(type == null)
            type = var.type;
        else
        if(var.type != null)
            error("Type Error(1): Attempt to merge two types.");
        Set set = new TreeSet(parents);
        set.addAll(var.parents);
        set.remove(this);
        parents = Collections.unmodifiableList(new LinkedList(set));
        set = new TreeSet(children);
        set.addAll(var.children);
        set.remove(this);
        children = Collections.unmodifiableList(new LinkedList(set));
    }

    void validate()
        throws TypeException
    {
        if(rep != this)
        {
            ecr().validate();
            return;
        }
        TypeNode thisType = type;
        if(thisType != null)
        {
            Iterator iterator = parents.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TypeVariable typeVariable = (TypeVariable)iterator.next();
                TypeNode parentType = typeVariable.ecr().type;
                if(parentType != null && !thisType.hasAncestor(parentType))
                    error("Type Error(2): Parent type is not a valid ancestor.");
            } while(true);
            iterator = children.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TypeVariable typeVariable = (TypeVariable)iterator.next();
                TypeVariable child = typeVariable.ecr();
                TypeNode childType = child.type;
                if(childType != null && !thisType.hasDescendant(childType))
                    error("Type Error(3): Child type is not a valid descendant.");
            } while(true);
        }
    }

    public void removeIndirectRelations()
    {
        if(rep != this)
        {
            ecr().removeIndirectRelations();
            return;
        }
        if(indirectAncestors == null)
            fixAncestors();
        List parentsToRemove = new LinkedList();
        Iterator iterator = parents.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable parent = (TypeVariable)iterator.next();
            if(indirectAncestors.get(parent.id()))
                parentsToRemove.add(parent);
        } while(true);
        TypeVariable parent;
        for(Iterator iterator1 = parentsToRemove.iterator(); iterator1.hasNext(); removeParent(parent))
            parent = (TypeVariable)iterator1.next();

    }

    private void fixAncestors()
    {
        BitVector ancestors = new BitVector(0);
        BitVector indirectAncestors = new BitVector(0);
        TypeVariable parent;
        for(Iterator iterator = parents.iterator(); iterator.hasNext(); indirectAncestors.or(parent.ancestors))
        {
            TypeVariable typeVariable = (TypeVariable)iterator.next();
            parent = typeVariable.ecr();
            if(parent.ancestors == null)
                parent.fixAncestors();
            ancestors.set(parent.id);
            ancestors.or(parent.ancestors);
        }

        this.ancestors = ancestors;
        this.indirectAncestors = indirectAncestors;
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

    public int depth()
    {
        return rep == this ? depth : ecr().depth();
    }

    public void makeElement()
    {
        if(rep != this)
        {
            ecr().makeElement();
            return;
        }
        if(element == null)
        {
            element = resolver.typeVariable();
            element.array = this;
        }
    }

    public TypeVariable element()
    {
        if(rep != this)
            return ecr().element();
        else
            return element != null ? element.ecr() : null;
    }

    public TypeVariable array()
    {
        if(rep != this)
            return ecr().array();
        else
            return array != null ? array.ecr() : null;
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

    private void fixApprox(TreeSet workList)
        throws TypeException
    {
        if(rep != this)
        {
            ecr().fixApprox(workList);
            return;
        }
        if(this.type == null && approx != resolver.hierarchy().NULL)
        {
            TypeVariable element = element();
            if(element != null)
            {
                if(!approx.hasElement())
                {
                    logger.debug((new StringBuilder()).append("*** ").append(this).append(" ***").toString());
                    error("Type Error(4)");
                }
                TypeNode temp = approx.element();
                if(element.approx == null)
                {
                    element.approx = temp;
                    workList.add(element);
                } else
                {
                    TypeNode type = element.approx.lca(temp);
                    if(type != element.approx)
                    {
                        element.approx = type;
                        workList.add(element);
                    } else
                    if(element.approx != resolver.hierarchy().INT)
                    {
                        type = approx.lca(element.approx.array());
                        if(type != approx)
                        {
                            approx = type;
                            workList.add(this);
                        }
                    }
                }
            }
            TypeVariable array = array();
            if(array != null && approx != resolver.hierarchy().NULL && approx != resolver.hierarchy().INT)
            {
                TypeNode temp = approx.array();
                if(array.approx == null)
                {
                    array.approx = temp;
                    workList.add(array);
                } else
                {
                    TypeNode type = array.approx.lca(temp);
                    if(type != array.approx)
                    {
                        array.approx = type;
                        workList.add(array);
                    } else
                    {
                        type = approx.lca(array.approx.element());
                        if(type != approx)
                        {
                            approx = type;
                            workList.add(this);
                        }
                    }
                }
            }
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
                TypeNode type = parent.approx.lca(approx);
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

    public void fixDepth()
        throws TypeException
    {
        if(rep != this)
        {
            ecr().fixDepth();
            return;
        }
        if(type != null)
        {
            if(type.type() instanceof ArrayType)
            {
                ArrayType at = (ArrayType)type.type();
                depth = at.numDimensions;
            } else
            {
                depth = 0;
            }
        } else
        if(approx.type() instanceof ArrayType)
        {
            ArrayType at = (ArrayType)approx.type();
            depth = at.numDimensions;
        } else
        {
            depth = 0;
        }
        if(depth == 0 && element() != null)
            error("Type Error(11)");
        else
        if(depth > 0 && element() == null)
        {
            makeElement();
            TypeVariable element = element();
            for(element.depth = depth - 1; element.depth != 0; element = element.element())
            {
                element.makeElement();
                element.element().depth = element.depth - 1;
            }

        }
    }

    public void propagate()
    {
        if(rep != this)
            ecr().propagate();
        if(depth == 0)
            return;
        Iterator iterator = parents.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable typeVariable = (TypeVariable)iterator.next();
            TypeVariable var = typeVariable.ecr();
            int varDepth = var.depth();
            if(varDepth == depth)
                element().addParent(var.element());
            else
            if(varDepth == 0)
            {
                if(var.type() == null && !Options.v().j2me())
                {
                    var.addChild(resolver.typeVariable(resolver.hierarchy().CLONEABLE));
                    var.addChild(resolver.typeVariable(resolver.hierarchy().SERIALIZABLE));
                }
            } else
            if(var.type() == null && !Options.v().j2me())
            {
                var.addChild(resolver.typeVariable(ArrayType.v(RefType.v("java.lang.Cloneable"), varDepth)));
                var.addChild(resolver.typeVariable(ArrayType.v(RefType.v("java.io.Serializable"), varDepth)));
            }
        } while(true);
        TypeVariable var;
        for(Iterator iterator1 = parents.iterator(); iterator1.hasNext(); removeParent(var))
            var = (TypeVariable)iterator1.next();

    }

    public String toString()
    {
        if(rep != this)
            return ecr().toString();
        StringBuilder s = new StringBuilder();
        s.append("[id:").append(id).append(",depth:").append(depth);
        if(type != null)
            s.append(",type:").append(type);
        s.append(",approx:").append(approx);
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

        s.append(']');
        if(element != null)
            s.append(",arrayof:").append(element.id());
        s.append(']');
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

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeVariable);
    private static final boolean DEBUG = false;
    private final int id;
    private final TypeResolver resolver;
    private TypeVariable rep;
    private int rank;
    private TypeNode approx;
    private TypeNode type;
    private TypeVariable array;
    private TypeVariable element;
    private int depth;
    private List parents;
    private List children;
    private BitVector ancestors;
    private BitVector indirectAncestors;

}
