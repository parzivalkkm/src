// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFieldAnalysis.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            IntValueContainer

public class ClassFieldAnalysis
{

    public ClassFieldAnalysis(soot.Singletons.Global g)
    {
    }

    public static ClassFieldAnalysis v()
    {
        return G.v().soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis();
    }

    protected void internalTransform(SootClass c)
    {
        if(classToFieldInfoMap.containsKey(c))
            return;
        Date start = new Date();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[] ClassFieldAnalysis started on : ").append(start).append(" for ").append(c.getPackageName()).append(c.getName()).toString());
        Hashtable fieldInfoTable = new Hashtable();
        classToFieldInfoMap.put(c, fieldInfoTable);
        HashSet candidSet = new HashSet();
        int arrayTypeFieldNum = 0;
        Iterator fieldIt = c.getFields().iterator();
        do
        {
            if(!fieldIt.hasNext())
                break;
            SootField field = (SootField)fieldIt.next();
            int modifiers = field.getModifiers();
            Type type = field.getType();
            if((type instanceof ArrayType) && ((modifiers & 0x10) != 0 || (modifiers & 2) != 0))
            {
                candidSet.add(field);
                arrayTypeFieldNum++;
            }
        } while(true);
        if(arrayTypeFieldNum == 0)
        {
            if(Options.v().verbose())
                logger.debug("[] ClassFieldAnalysis finished with nothing");
            return;
        }
        for(Iterator methodIt = c.methodIterator(); methodIt.hasNext(); ScanMethod((SootMethod)methodIt.next(), candidSet, fieldInfoTable));
        Date finish = new Date();
        if(Options.v().verbose())
        {
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = (runtime % 60000L) / 1000L;
            logger.debug((new StringBuilder()).append("[] ClassFieldAnalysis finished normally. It took ").append(mins).append(" mins and ").append(secs).append(" secs.").toString());
        }
    }

    public Object getFieldInfo(SootField field)
    {
        SootClass c = field.getDeclaringClass();
        Map fieldInfoTable = (Map)classToFieldInfoMap.get(c);
        if(fieldInfoTable == null)
        {
            internalTransform(c);
            fieldInfoTable = (Map)classToFieldInfoMap.get(c);
        }
        return fieldInfoTable.get(field);
    }

    public void ScanMethod(SootMethod method, Set candidates, Hashtable fieldinfo)
    {
        if(!method.isConcrete())
            return;
        Body body = method.retrieveActiveBody();
        if(body == null)
            return;
        boolean hasArrayLocal = false;
        Collection locals = body.getLocals();
        Iterator localIt = locals.iterator();
        do
        {
            if(!localIt.hasNext())
                break;
            Local local = (Local)localIt.next();
            Type type = local.getType();
            if(!(type instanceof ArrayType))
                continue;
            hasArrayLocal = true;
            break;
        } while(true);
        if(!hasArrayLocal)
            return;
        HashMap stmtfield = new HashMap();
        Iterator unitIt = body.getUnits().iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Stmt stmt = (Stmt)unitIt.next();
            if(stmt.containsFieldRef())
            {
                Value leftOp = ((AssignStmt)stmt).getLeftOp();
                if(leftOp instanceof FieldRef)
                {
                    FieldRef fref = (FieldRef)leftOp;
                    SootField field = fref.getField();
                    if(candidates.contains(field))
                        stmtfield.put(stmt, field);
                }
            }
        } while(true);
        if(stmtfield.size() == 0)
            return;
        if(Options.v().verbose())
            logger.debug("[] ScanMethod for field started.");
        LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(body);
        Set entries = stmtfield.entrySet();
        Iterator entryIt = entries.iterator();
        do
        {
            if(!entryIt.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)entryIt.next();
            Stmt where = (Stmt)entry.getKey();
            SootField which = (SootField)entry.getValue();
            IntValueContainer length = new IntValueContainer();
            Value rightOp = ((AssignStmt)where).getRightOp();
            if(rightOp instanceof Local)
            {
                Local local = (Local)rightOp;
                DefinitionStmt usestmt = (DefinitionStmt)where;
                while(length.isBottom()) 
                {
                    List defs = localDefs.getDefsOfAt(local, usestmt);
                    if(defs.size() == 1)
                    {
                        usestmt = (DefinitionStmt)defs.get(0);
                        if(Options.v().debug())
                            logger.debug((new StringBuilder()).append("        ").append(usestmt).toString());
                        Value tmp_rhs = usestmt.getRightOp();
                        if((tmp_rhs instanceof NewArrayExpr) || (tmp_rhs instanceof NewMultiArrayExpr))
                        {
                            Value size;
                            if(tmp_rhs instanceof NewArrayExpr)
                                size = ((NewArrayExpr)tmp_rhs).getSize();
                            else
                                size = ((NewMultiArrayExpr)tmp_rhs).getSize(0);
                            if(size instanceof IntConstant)
                                length.setValue(((IntConstant)size).value);
                            else
                            if(size instanceof Local)
                                local = (Local)size;
                            else
                                length.setTop();
                        } else
                        if(tmp_rhs instanceof IntConstant)
                            length.setValue(((IntConstant)tmp_rhs).value);
                        else
                        if(tmp_rhs instanceof Local)
                            local = (Local)tmp_rhs;
                        else
                            length.setTop();
                    } else
                    {
                        length.setTop();
                    }
                }
                IntValueContainer oldv = (IntValueContainer)fieldinfo.get(which);
                if(length.isTop())
                {
                    if(oldv == null)
                        fieldinfo.put(which, length.dup());
                    else
                        oldv.setTop();
                    candidates.remove(which);
                } else
                if(length.isInteger())
                    if(oldv == null)
                        fieldinfo.put(which, length.dup());
                    else
                    if(oldv.isInteger() && oldv.getValue() != length.getValue())
                    {
                        oldv.setTop();
                        candidates.remove(which);
                    }
            }
        } while(true);
        if(Options.v().verbose())
            logger.debug("[] ScanMethod finished.");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/arraycheck/ClassFieldAnalysis);
    private final boolean final_in = true;
    private final boolean private_in = true;
    private final Map classToFieldInfoMap = new HashMap();

}
