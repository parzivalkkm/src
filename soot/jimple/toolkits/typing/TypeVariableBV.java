// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeVariableBV.java

package soot.jimple.toolkits.typing;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.ArrayType;
import soot.RefType;
import soot.options.Options;
import soot.util.BitSetIterator;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeNode, InternalTypingException, TypeException, TypeResolverBV, 
//            ClassHierarchy

/**
 * @deprecated Class TypeVariableBV is deprecated
 */

class TypeVariableBV
    implements Comparable
{

    public TypeVariableBV(int id, TypeResolverBV resolver)
    {
        rep = this;
        rank = 0;
        parents = new BitVector();
        children = new BitVector();
        this.id = id;
        this.resolver = resolver;
    }

    public TypeVariableBV(int id, TypeResolverBV resolver, TypeNode type)
    {
        rep = this;
        rank = 0;
        parents = new BitVector();
        children = new BitVector();
        this.id = id;
        this.resolver = resolver;
        this.type = type;
        approx = type;
        TypeNode parent;
        for(Iterator parentIt = type.parents().iterator(); parentIt.hasNext(); addParent(resolver.typeVariable(parent)))
            parent = (TypeNode)parentIt.next();

        if(type.hasElement())
        {
            element = resolver.typeVariable(type.element());
            element.array = this;
        }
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
        TypeVariableBV ecr = ((TypeVariableBV)obj).ecr();
        return ecr == this;
    }

    public int compareTo(Object o)
    {
        if(rep != this)
            return ecr().compareTo(o);
        else
            return id - ((TypeVariableBV)o).ecr().id;
    }

    private TypeVariableBV ecr()
    {
        if(rep != this)
            rep = rep.ecr();
        return rep;
    }

    public TypeVariableBV union(TypeVariableBV var)
        throws TypeException
    {
        if(rep != this)
            return ecr().union(var);
        TypeVariableBV y = var.ecr();
        if(this == y)
        {
            parents.clear(var.ownId());
            children.clear(var.ownId());
            return this;
        }
        if(rank > y.rank)
        {
            resolver.invalidateId(y.id());
            y.rep = this;
            merge(y);
            y.clear();
            return this;
        }
        resolver.invalidateId(id());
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

    private void merge(TypeVariableBV var)
        throws TypeException
    {
        if(depth != 0 || var.depth != 0)
            throw new InternalTypingException();
        if(type == null)
            type = var.type;
        else
        if(var.type != null)
            error("Type Error(1): Attempt to merge two types.");
        parents.or(var.parents);
        parents.clear(var.ownId());
        parents.clear(ownId());
        children.or(var.children);
        children.clear(var.ownId());
        children.clear(ownId());
    }

    void validate()
        throws TypeException
    {
        if(rep != this)
        {
            ecr().validate();
            return;
        }
        if(type != null)
        {
            BitSetIterator i = parents.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                TypeVariableBV parent = resolver.typeVariableForId(i.next()).ecr();
                if(parent.type != null && !type.hasAncestor(parent.type))
                    error("Type Error(2): Parent type is not a valid ancestor.");
            } while(true);
            i = children.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                TypeVariableBV child = resolver.typeVariableForId(i.next()).ecr();
                if(child.type != null && !type.hasDescendant(child.type))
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
        BitVector parentsToRemove = new BitVector();
        BitSetIterator parentIt = parents.iterator();
        do
        {
            if(!parentIt.hasNext())
                break;
            int parent = parentIt.next();
            if(indirectAncestors.get(parent))
                parentsToRemove.set(parent);
        } while(true);
        for(BitSetIterator i = parentsToRemove.iterator(); i.hasNext(); removeParent(resolver.typeVariableForId(i.next())));
    }

    private void fixAncestors()
    {
        BitVector ancestors = new BitVector(0);
        BitVector indirectAncestors = new BitVector(0);
        fixParents();
        TypeVariableBV parent;
        for(BitSetIterator i = parents.iterator(); i.hasNext(); indirectAncestors.or(parent.ancestors))
        {
            parent = resolver.typeVariableForId(i.next()).ecr();
            if(parent.ancestors == null)
                parent.fixAncestors();
            ancestors.set(parent.id);
            ancestors.or(parent.ancestors);
        }

        this.ancestors = ancestors;
        this.indirectAncestors = indirectAncestors;
    }

    private void fixParents()
    {
        if(rep != this)
            ecr().fixParents();
        BitVector invalid = new BitVector();
        invalid.or(parents);
        invalid.and(resolver.invalidIds());
        for(BitSetIterator i = invalid.iterator(); i.hasNext(); parents.set(resolver.typeVariableForId(i.next()).id()));
        parents.clear(id);
        parents.clear(id());
        parents.andNot(invalid);
    }

    public int id()
    {
        if(rep != this)
            return ecr().id();
        else
            return id;
    }

    public int ownId()
    {
        return id;
    }

    public void addParent(TypeVariableBV variable)
    {
        if(rep != this)
        {
            ecr().addParent(variable);
            return;
        }
        TypeVariableBV var = variable.ecr();
        if(var == this)
        {
            return;
        } else
        {
            parents.set(var.id);
            var.children.set(id);
            return;
        }
    }

    public void removeParent(TypeVariableBV variable)
    {
        if(rep != this)
        {
            ecr().removeParent(variable);
            return;
        } else
        {
            parents.clear(variable.id());
            parents.clear(variable.ownId());
            variable.children().clear(id);
            return;
        }
    }

    public void addChild(TypeVariableBV variable)
    {
        if(rep != this)
        {
            ecr().addChild(variable);
            return;
        }
        TypeVariableBV var = variable.ecr();
        if(var == this)
        {
            return;
        } else
        {
            children.set(var.id);
            parents.set(var.id);
            return;
        }
    }

    public void removeChild(TypeVariableBV variable)
    {
        if(rep != this)
        {
            ecr().removeChild(variable);
            return;
        } else
        {
            TypeVariableBV var = variable.ecr();
            children.clear(var.id);
            var.parents.clear(var.id);
            return;
        }
    }

    public int depth()
    {
        if(rep != this)
            return ecr().depth();
        else
            return depth;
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

    public TypeVariableBV element()
    {
        if(rep != this)
            return ecr().element();
        else
            return element != null ? element.ecr() : null;
    }

    public TypeVariableBV array()
    {
        if(rep != this)
            return ecr().array();
        else
            return array != null ? array.ecr() : null;
    }

    public BitVector parents()
    {
        if(rep != this)
            return ecr().parents();
        else
            return parents;
    }

    public BitVector children()
    {
        if(rep != this)
            return ecr().children();
        else
            return children;
    }

    public TypeNode approx()
    {
        if(rep != this)
            return ecr().approx();
        else
            return approx;
    }

    public TypeNode type()
    {
        if(rep != this)
            return ecr().type();
        else
            return type;
    }

    static void error(String message)
        throws TypeException
    {
        try
        {
            throw new TypeException(message);
        }
        catch(TypeException e)
        {
            throw e;
        }
    }

    public static void computeApprox(TreeSet workList)
        throws TypeException
    {
        TypeVariableBV var;
        for(; workList.size() > 0; var.fixApprox(workList))
        {
            var = (TypeVariableBV)workList.first();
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
            TypeVariableBV element = element();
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
            TypeVariableBV array = array();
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
        BitSetIterator i = parents.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV parent = resolver.typeVariableForId(i.next()).ecr();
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
            TypeVariableBV element = element();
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
        BitSetIterator i = parents.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV var = resolver.typeVariableForId(i.next()).ecr();
            if(var.depth() == depth)
                element().addParent(var.element());
            else
            if(var.depth() == 0)
            {
                if(var.type() == null && !Options.v().j2me())
                {
                    var.addChild(resolver.typeVariable(resolver.hierarchy().CLONEABLE));
                    var.addChild(resolver.typeVariable(resolver.hierarchy().SERIALIZABLE));
                }
            } else
            if(var.type() == null && !Options.v().j2me())
            {
                var.addChild(resolver.typeVariable(ArrayType.v(RefType.v("java.lang.Cloneable"), var.depth())));
                var.addChild(resolver.typeVariable(ArrayType.v(RefType.v("java.io.Serializable"), var.depth())));
            }
        } while(true);
        TypeVariableBV var;
        for(BitSetIterator varIt = parents.iterator(); varIt.hasNext(); removeParent(var))
            var = resolver.typeVariableForId(varIt.next());

    }

    public String toString()
    {
        if(rep != this)
            return ecr().toString();
        StringBuffer s = new StringBuffer();
        s.append(",[parents:");
        boolean comma = false;
        for(BitSetIterator i = parents.iterator(); i.hasNext(); s.append(i.next()))
            if(comma)
                s.append(",");
            else
                comma = true;

        s.append("],[children:");
        comma = false;
        for(BitSetIterator i = children.iterator(); i.hasNext(); s.append(i.next()))
            if(comma)
                s.append(",");
            else
                comma = true;

        s.append("]");
        return (new StringBuilder()).append("[id:").append(id).append(",depth:").append(depth).append(type == null ? "" : (new StringBuilder()).append(",type:").append(type).toString()).append(",approx:").append(approx).append(s).append(element != null ? (new StringBuilder()).append(",arrayof:").append(element.id()).toString() : "").append("]").toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeVariableBV);
    private static final boolean DEBUG = false;
    private final int id;
    private final TypeResolverBV resolver;
    private TypeVariableBV rep;
    private int rank;
    private TypeNode approx;
    private TypeNode type;
    private TypeVariableBV array;
    private TypeVariableBV element;
    private int depth;
    private BitVector parents;
    private BitVector children;
    private BitVector ancestors;
    private BitVector indirectAncestors;

}
