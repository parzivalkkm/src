// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeResolver.java

package soot.jimple.toolkits.typing;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.ArrayType;
import soot.DoubleType;
import soot.FloatType;
import soot.G;
import soot.IntType;
import soot.Local;
import soot.LocalGenerator;
import soot.LongType;
import soot.NullType;
import soot.PatchingChain;
import soot.RefType;
import soot.Scene;
import soot.SootClass;
import soot.SootMethodRef;
import soot.Type;
import soot.UnitPatchingChain;
import soot.UnknownType;
import soot.jimple.AssignStmt;
import soot.jimple.InvokeStmt;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.jimple.NewExpr;
import soot.jimple.SpecialInvokeExpr;
import soot.jimple.Stmt;
import soot.options.Options;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeVariable, TypeException, ConstraintCollector, ConstraintChecker, 
//            TypeNode, ClassHierarchy

public class TypeResolver
{

    public ClassHierarchy hierarchy()
    {
        return hierarchy;
    }

    public TypeNode typeNode(Type type)
    {
        return hierarchy.typeNode(type);
    }

    TypeVariable typeVariable(Local local)
    {
        TypeVariable result = (TypeVariable)typeVariableMap.get(local);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariable(id, this);
            typeVariableList.set(id, result);
            typeVariableMap.put(local, result);
        }
        return result;
    }

    public TypeVariable typeVariable(TypeNode typeNode)
    {
        TypeVariable result = (TypeVariable)typeVariableMap.get(typeNode);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariable(id, this, typeNode);
            typeVariableList.set(id, result);
            typeVariableMap.put(typeNode, result);
        }
        return result;
    }

    public TypeVariable typeVariable(SootClass sootClass)
    {
        return typeVariable(hierarchy.typeNode(sootClass.getType()));
    }

    public TypeVariable typeVariable(Type type)
    {
        return typeVariable(hierarchy.typeNode(type));
    }

    public TypeVariable typeVariable()
    {
        int id = typeVariableList.size();
        typeVariableList.add(null);
        TypeVariable result = new TypeVariable(id, this);
        typeVariableList.set(id, result);
        return result;
    }

    private TypeResolver(JimpleBody stmtBody, Scene scene)
    {
        this.stmtBody = stmtBody;
        localGenerator = Scene.v().createLocalGenerator(stmtBody);
        hierarchy = ClassHierarchy.classHierarchy(scene);
        OBJECT = hierarchy.OBJECT;
        NULL = hierarchy.NULL;
        typeVariable(OBJECT);
        typeVariable(NULL);
        if(!Options.v().j2me())
        {
            typeVariable(hierarchy.CLONEABLE);
            typeVariable(hierarchy.SERIALIZABLE);
        }
    }

    public static void resolve(JimpleBody stmtBody, Scene scene)
    {
        try
        {
            TypeResolver resolver = new TypeResolver(stmtBody, scene);
            resolver.resolve_step_1();
        }
        catch(TypeException e1)
        {
            try
            {
                TypeResolver resolver = new TypeResolver(stmtBody, scene);
                resolver.resolve_step_2();
            }
            catch(TypeException e2)
            {
                try
                {
                    TypeResolver resolver = new TypeResolver(stmtBody, scene);
                    resolver.resolve_step_3();
                }
                catch(TypeException e3)
                {
                    StringWriter st = new StringWriter();
                    PrintWriter pw = new PrintWriter(st);
                    logger.error(e3.getMessage(), e3);
                    pw.close();
                    throw new RuntimeException(st.toString());
                }
            }
        }
        soot.jimple.toolkits.typing.integer.TypeResolver.resolve(stmtBody);
    }

    private void debug_vars(String s)
    {
    }

    private void debug_body()
    {
    }

    private void resolve_step_1()
        throws TypeException
    {
        collect_constraints_1_2();
        debug_vars("constraints");
        compute_array_depth();
        propagate_array_constraints();
        debug_vars("arrays");
        merge_primitive_types();
        debug_vars("primitive");
        merge_connected_components();
        debug_vars("components");
        remove_transitive_constraints();
        debug_vars("transitive");
        merge_single_constraints();
        debug_vars("single");
        assign_types_1_2();
        debug_vars("assign");
        check_constraints();
    }

    private void resolve_step_2()
        throws TypeException
    {
        debug_body();
        split_new();
        debug_body();
        collect_constraints_1_2();
        debug_vars("constraints");
        compute_array_depth();
        propagate_array_constraints();
        debug_vars("arrays");
        merge_primitive_types();
        debug_vars("primitive");
        merge_connected_components();
        debug_vars("components");
        remove_transitive_constraints();
        debug_vars("transitive");
        merge_single_constraints();
        debug_vars("single");
        assign_types_1_2();
        debug_vars("assign");
        check_constraints();
    }

    private void resolve_step_3()
        throws TypeException
    {
        collect_constraints_3();
        compute_approximate_types();
        assign_types_3();
        check_and_fix_constraints();
    }

    private void collect_constraints_1_2()
    {
        ConstraintCollector collector = new ConstraintCollector(this, true);
        Stmt stmt;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext(); collector.collect(stmt, stmtBody))
            stmt = (Stmt)stmtIt.next();

    }

    private void collect_constraints_3()
    {
        ConstraintCollector collector = new ConstraintCollector(this, false);
        Stmt stmt;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext(); collector.collect(stmt, stmtBody))
            stmt = (Stmt)stmtIt.next();

    }

    private void compute_array_depth()
        throws TypeException
    {
        compute_approximate_types();
        TypeVariable vars[] = new TypeVariable[typeVariableList.size()];
        vars = (TypeVariable[])typeVariableList.toArray(vars);
        TypeVariable atypevariable[] = vars;
        int i = atypevariable.length;
        for(int j = 0; j < i; j++)
        {
            TypeVariable element = atypevariable[j];
            element.fixDepth();
        }

    }

    private void propagate_array_constraints()
    {
        int max = 0;
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            int depth = var.depth();
            if(depth > max)
                max = depth;
        } while(true);
        if(max > 1 && !Options.v().j2me())
        {
            typeVariable(ArrayType.v(RefType.v("java.lang.Cloneable"), max - 1));
            typeVariable(ArrayType.v(RefType.v("java.io.Serializable"), max - 1));
        }
        for(int i = max; i >= 0; i--)
        {
            TypeVariable var;
            for(Iterator iterator1 = typeVariableList.iterator(); iterator1.hasNext(); var.propagate())
                var = (TypeVariable)iterator1.next();

        }

    }

    private void merge_primitive_types()
        throws TypeException
    {
        compute_solved();
        Iterator varIt = solved.iterator();
        do
        {
            if(!varIt.hasNext())
                break;
            TypeVariable var = (TypeVariable)varIt.next();
            boolean finished;
            if((var.type().type() instanceof IntType) || (var.type().type() instanceof LongType) || (var.type().type() instanceof FloatType) || (var.type().type() instanceof DoubleType))
                do
                {
                    finished = true;
                    List parents = var.parents();
                    if(parents.size() != 0)
                    {
                        finished = false;
                        for(Iterator iterator = parents.iterator(); iterator.hasNext();)
                        {
                            TypeVariable parent = (TypeVariable)iterator.next();
                            var = var.union(parent);
                        }

                    }
                    List children = var.children();
                    if(children.size() != 0)
                    {
                        finished = false;
                        for(Iterator iterator1 = children.iterator(); iterator1.hasNext();)
                        {
                            TypeVariable child = (TypeVariable)iterator1.next();
                            var = var.union(child);
                        }

                    }
                } while(!finished);
        } while(true);
    }

    private void merge_connected_components()
        throws TypeException
    {
        refresh_solved();
    }

    private void remove_transitive_constraints()
        throws TypeException
    {
        refresh_solved();
        TypeVariable var;
        for(Iterator iterator = solved.iterator(); iterator.hasNext(); var.removeIndirectRelations())
            var = (TypeVariable)iterator.next();

        TypeVariable var;
        for(Iterator iterator1 = unsolved.iterator(); iterator1.hasNext(); var.removeIndirectRelations())
            var = (TypeVariable)iterator1.next();

    }

    private void merge_single_constraints()
        throws TypeException
    {
        boolean finished = false;
        boolean modified = false;
        do
        {
            categorize();
            if(single_child_not_null.size() != 0)
            {
                finished = false;
                modified = true;
                Iterator i = single_child_not_null.iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)i.next();
                    if(single_child_not_null.contains(var))
                    {
                        TypeVariable child = (TypeVariable)var.children().get(0);
                        var = var.union(child);
                    }
                } while(true);
            }
            if(finished)
            {
                if(single_soft_parent.size() != 0)
                {
                    finished = false;
                    modified = true;
                    Iterator i = single_soft_parent.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariable var = (TypeVariable)i.next();
                        if(single_soft_parent.contains(var))
                        {
                            TypeVariable parent = (TypeVariable)var.parents().get(0);
                            var = var.union(parent);
                        }
                    } while(true);
                }
                if(single_hard_parent.size() != 0)
                {
                    finished = false;
                    modified = true;
                    Iterator i = single_hard_parent.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariable var = (TypeVariable)i.next();
                        if(single_hard_parent.contains(var))
                        {
                            TypeVariable parent = (TypeVariable)var.parents().get(0);
                            debug_vars((new StringBuilder()).append("union single parent\n ").append(var).append("\n ").append(parent).toString());
                            var = var.union(parent);
                        }
                    } while(true);
                }
                if(single_null_child.size() != 0)
                {
                    finished = false;
                    modified = true;
                    Iterator i = single_null_child.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariable var = (TypeVariable)i.next();
                        if(single_null_child.contains(var))
                        {
                            TypeVariable child = (TypeVariable)var.children().get(0);
                            var = var.union(child);
                        }
                    } while(true);
                }
                if(finished)
                    break;
            } else
            if(modified)
            {
                modified = false;
            } else
            {
                finished = true;
                Iterator iterator = multiple_children.iterator();
label0:
                do
                {
                    if(!iterator.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator.next();
                    TypeNode lca = null;
                    List children_to_remove = new LinkedList();
                    var.fixChildren();
                    for(Iterator iterator2 = var.children().iterator(); iterator2.hasNext();)
                    {
                        TypeVariable child = (TypeVariable)iterator2.next();
                        TypeNode type = child.type();
                        if(type != null && type.isNull())
                            var.removeChild(child);
                        else
                        if(type != null && type.isClass())
                        {
                            children_to_remove.add(child);
                            if(lca == null)
                            {
                                lca = type;
                            } else
                            {
                                lca = lca.lcaIfUnique(type);
                                if(lca == null)
                                    continue label0;
                            }
                        }
                    }

                    if(lca != null)
                    {
                        TypeVariable child;
                        for(Iterator iterator3 = children_to_remove.iterator(); iterator3.hasNext(); var.removeChild(child))
                            child = (TypeVariable)iterator3.next();

                        var.addChild(typeVariable(lca));
                    }
                } while(true);
                iterator = multiple_parents.iterator();
                while(iterator.hasNext()) 
                {
                    TypeVariable var = (TypeVariable)iterator.next();
                    List hp = new ArrayList();
                    var.fixParents();
                    Iterator iterator1 = var.parents().iterator();
                    while(iterator1.hasNext()) 
                    {
                        TypeVariable parent = (TypeVariable)iterator1.next();
                        TypeNode type = parent.type();
                        if(type != null)
                        {
                            Iterator k = hp.iterator();
                            do
                            {
                                if(!k.hasNext())
                                    break;
                                TypeVariable otherparent = (TypeVariable)k.next();
                                TypeNode othertype = otherparent.type();
                                if(type.hasDescendant(othertype))
                                {
                                    var.removeParent(parent);
                                    type = null;
                                    break;
                                }
                                if(type.hasAncestor(othertype))
                                {
                                    var.removeParent(otherparent);
                                    k.remove();
                                }
                            } while(true);
                            if(type != null)
                                hp.add(parent);
                        }
                    }
                }
            }
        } while(true);
    }

    private void assign_types_1_2()
        throws TypeException
    {
        for(Iterator localIt = stmtBody.getLocals().iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            TypeVariable var = typeVariable(local);
            if(var == null)
                local.setType(Scene.v().getObjectType());
            else
            if(var.depth() == 0)
            {
                if(var.type() == null)
                    TypeVariable.error("Type Error(5):  Variable without type");
                else
                    local.setType(var.type().type());
            } else
            {
                TypeVariable element = var.element();
                for(int j = 1; j < var.depth(); j++)
                    element = element.element();

                if(element.type() == null)
                    TypeVariable.error("Type Error(6):  Array variable without base type");
                else
                if(element.type().type() instanceof NullType)
                {
                    local.setType(NullType.v());
                } else
                {
                    Type t = element.type().type();
                    if(t instanceof IntType)
                        local.setType(var.approx().type());
                    else
                        local.setType(ArrayType.v(t, var.depth()));
                }
            }
        }

    }

    private void assign_types_3()
        throws TypeException
    {
        for(Iterator localIt = stmtBody.getLocals().iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            TypeVariable var = typeVariable(local);
            if(var == null || var.approx() == null || var.approx().type() == null)
                local.setType(Scene.v().getObjectType());
            else
                local.setType(var.approx().type());
        }

    }

    private void check_constraints()
        throws TypeException
    {
        ConstraintChecker checker = new ConstraintChecker(this, false);
        StringBuffer s = null;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext();)
        {
            Stmt stmt = (Stmt)stmtIt.next();
            try
            {
                checker.check(stmt, stmtBody);
            }
            catch(TypeException e)
            {
                throw e;
            }
        }

    }

    private void check_and_fix_constraints()
        throws TypeException
    {
        ConstraintChecker checker = new ConstraintChecker(this, true);
        StringBuffer s = null;
        PatchingChain units = stmtBody.getUnits();
        Stmt stmts[] = new Stmt[units.size()];
        units.toArray(stmts);
        Stmt astmt[] = stmts;
        int i = astmt.length;
        for(int j = 0; j < i; j++)
        {
            Stmt stmt = astmt[j];
            try
            {
                checker.check(stmt, stmtBody);
            }
            catch(TypeException e)
            {
                throw e;
            }
        }

    }

    private void compute_approximate_types()
        throws TypeException
    {
        TreeSet workList = new TreeSet();
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.type() != null)
                workList.add(var);
        } while(true);
        TypeVariable.computeApprox(workList);
        iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.approx() == NULL)
                var.union(typeVariable(NULL));
            else
            if(var.approx() == null)
                var.union(typeVariable(NULL));
        } while(true);
    }

    private void compute_solved()
    {
        Set unsolved_set = new TreeSet();
        Set solved_set = new TreeSet();
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.depth() == 0)
                if(var.type() == null)
                    unsolved_set.add(var);
                else
                    solved_set.add(var);
        } while(true);
        solved = solved_set;
        unsolved = unsolved_set;
    }

    private void refresh_solved()
        throws TypeException
    {
        Set unsolved_set = new TreeSet();
        Set solved_set = new TreeSet(solved);
        Iterator iterator = unsolved.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.depth() == 0)
                if(var.type() == null)
                    unsolved_set.add(var);
                else
                    solved_set.add(var);
        } while(true);
        solved = solved_set;
        unsolved = unsolved_set;
    }

    private void categorize()
        throws TypeException
    {
        refresh_solved();
        single_soft_parent = new LinkedList();
        single_hard_parent = new LinkedList();
        multiple_parents = new LinkedList();
        single_child_not_null = new LinkedList();
        single_null_child = new LinkedList();
        multiple_children = new LinkedList();
        for(Iterator iterator = unsolved.iterator(); iterator.hasNext();)
        {
            TypeVariable var = (TypeVariable)iterator.next();
            List parents = var.parents();
            int size = parents.size();
            if(size == 0)
            {
                var.addParent(typeVariable(OBJECT));
                single_soft_parent.add(var);
            } else
            if(size == 1)
            {
                TypeVariable parent = (TypeVariable)parents.get(0);
                if(parent.type() == null)
                    single_soft_parent.add(var);
                else
                    single_hard_parent.add(var);
            } else
            {
                multiple_parents.add(var);
            }
            List children = var.children();
            size = children.size();
            if(size == 0)
            {
                var.addChild(typeVariable(NULL));
                single_null_child.add(var);
            } else
            if(size == 1)
            {
                TypeVariable child = (TypeVariable)children.get(0);
                if(child.type() == NULL)
                    single_null_child.add(var);
                else
                    single_child_not_null.add(var);
            } else
            {
                multiple_children.add(var);
            }
        }

    }

    private void split_new()
    {
        LocalDefs defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(stmtBody);
        PatchingChain units = stmtBody.getUnits();
        Stmt stmts[] = new Stmt[units.size()];
        units.toArray(stmts);
        Stmt astmt[] = stmts;
        int i = astmt.length;
label0:
        for(int j = 0; j < i; j++)
        {
            Stmt stmt = astmt[j];
            if(!(stmt instanceof InvokeStmt))
                continue;
            InvokeStmt invoke = (InvokeStmt)stmt;
            if(!(invoke.getInvokeExpr() instanceof SpecialInvokeExpr))
                continue;
            SpecialInvokeExpr special = (SpecialInvokeExpr)invoke.getInvokeExpr();
            if(!"<init>".equals(special.getMethodRef().name()))
                continue;
            List deflist = defs.getDefsOfAt((Local)special.getBase(), invoke);
            AssignStmt assign;
            do
            {
                if(deflist.size() != 1)
                    continue label0;
                Stmt stmt2 = (Stmt)deflist.get(0);
                if(!(stmt2 instanceof AssignStmt))
                    continue label0;
                assign = (AssignStmt)stmt2;
                if(!(assign.getRightOp() instanceof Local))
                    break;
                deflist = defs.getDefsOfAt((Local)assign.getRightOp(), assign);
            } while(true);
            if(assign.getRightOp() instanceof NewExpr)
            {
                Local newlocal = localGenerator.generateLocal(UnknownType.v());
                special.setBase(newlocal);
                units.insertAfter(Jimple.v().newAssignStmt(assign.getLeftOp(), newlocal), assign);
                assign.setLeftOp(newlocal);
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeResolver);
    private final ClassHierarchy hierarchy;
    private final List typeVariableList = new ArrayList();
    private final Map typeVariableMap = new HashMap();
    private final JimpleBody stmtBody;
    private final LocalGenerator localGenerator;
    final TypeNode NULL;
    private final TypeNode OBJECT;
    private static final boolean DEBUG = false;
    private static final boolean IMPERFORMANT_TYPE_CHECK = false;
    private Collection unsolved;
    private Collection solved;
    private List single_soft_parent;
    private List single_hard_parent;
    private List multiple_parents;
    private List single_child_not_null;
    private List single_null_child;
    private List multiple_children;

}
