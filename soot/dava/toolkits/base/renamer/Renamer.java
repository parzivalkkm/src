// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Renamer.java

package soot.dava.toolkits.base.renamer;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTMethodNode;
import soot.util.Chain;

// Referenced classes of package soot.dava.toolkits.base.renamer:
//            infoGatheringAnalysis, heuristicSet

public class Renamer
{

    public Renamer(heuristicSet info, ASTMethodNode node)
    {
        heuristics = info;
        locals = null;
        methodNode = node;
        changedOrNot = new HashMap();
        for(Iterator localIt = info.getLocalsIterator(); localIt.hasNext(); changedOrNot.put(localIt.next(), new Boolean(false)));
        forLoopNames = new ArrayList();
        forLoopNames.add("i");
        forLoopNames.add("j");
        forLoopNames.add("k");
        forLoopNames.add("l");
    }

    public void rename()
    {
        debug("rename", "Renaming started");
        mainMethodArgument();
        forLoopIndexing();
        exceptionNaming();
        arraysGetTypeArray();
        assignedFromAField();
        newClassName();
        castedObject();
        objectsGetClassName();
        removeDollarSigns();
    }

    private void arraysGetTypeArray()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            if(!alreadyChanged(tempLocal))
            {
                debug("arraysGetTypeArray", (new StringBuilder()).append("checking ").append(tempLocal).toString());
                Type type = tempLocal.getType();
                if(type instanceof ArrayType)
                {
                    debug("arraysGetTypeArray", (new StringBuilder()).append("Local:").append(tempLocal).append(" is an Array Type: ").append(type.toString()).toString());
                    String tempClassName = type.toString();
                    if(tempClassName.indexOf('[') >= 0)
                        tempClassName = tempClassName.substring(0, tempClassName.indexOf('['));
                    if(tempClassName.indexOf('.') != -1)
                        tempClassName = tempClassName.substring(tempClassName.lastIndexOf('.') + 1);
                    String newName = tempClassName.toLowerCase();
                    newName = (new StringBuilder()).append(newName).append("Array").toString();
                    int count = 0;
                    newName = (new StringBuilder()).append(newName).append(count).toString();
                    for(count++; !isUniqueName(newName); count++)
                        newName = (new StringBuilder()).append(newName.substring(0, newName.length() - 1)).append(count).toString();

                    setName(tempLocal, newName);
                }
            }
        } while(true);
    }

    private void objectsGetClassName()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            if(!alreadyChanged(tempLocal))
            {
                debug("objectsGetClassName", (new StringBuilder()).append("checking ").append(tempLocal).toString());
                Type type = tempLocal.getType();
                if(!(type instanceof ArrayType) && (type instanceof RefLikeType))
                {
                    debug("objectsGetClassName", (new StringBuilder()).append("Local:").append(tempLocal).append(" Type: ").append(type.toString()).toString());
                    String tempClassName = type.toString();
                    if(tempClassName.indexOf('.') != -1)
                        tempClassName = tempClassName.substring(tempClassName.lastIndexOf('.') + 1);
                    String newName = tempClassName.toLowerCase();
                    int count = 0;
                    newName = (new StringBuilder()).append(newName).append(count).toString();
                    for(count++; !isUniqueName(newName); count++)
                        newName = (new StringBuilder()).append(newName.substring(0, newName.length() - 1)).append(count).toString();

                    setName(tempLocal, newName);
                }
            }
        } while(true);
    }

    private void castedObject()
    {
        debug("castedObject", "");
        Iterator it = heuristics.getLocalsIterator();
label0:
        do
        {
            Local tempLocal;
            String classNameToUse;
label1:
            {
                if(!it.hasNext())
                    break label0;
                tempLocal = (Local)it.next();
                if(alreadyChanged(tempLocal))
                    continue;
                debug("castedObject", (new StringBuilder()).append("checking ").append(tempLocal).toString());
                List classes = heuristics.getCastStrings(tempLocal);
                Iterator itClass = classes.iterator();
                String tempClassName;
label2:
                do
                {
                    for(classNameToUse = null; itClass.hasNext(); classNameToUse = tempClassName)
                    {
                        tempClassName = (String)itClass.next();
                        if(tempClassName.indexOf('.') != -1)
                            tempClassName = tempClassName.substring(tempClassName.lastIndexOf('.') + 1);
                        if(classNameToUse != null)
                            continue label2;
                    }

                    break label1;
                } while(classNameToUse.equals(tempClassName));
                classNameToUse = null;
            }
            if(classNameToUse != null)
            {
                debug("castedObject", "found a classNametoUse through cast expr");
                String newName = classNameToUse.toLowerCase();
                int count = 0;
                newName = (new StringBuilder()).append(newName).append(count).toString();
                for(count++; !isUniqueName(newName); count++)
                    newName = (new StringBuilder()).append(newName.substring(0, newName.length() - 1)).append(count).toString();

                setName(tempLocal, newName);
            }
        } while(true);
    }

    private void newClassName()
    {
        debug("newClassName", "");
        Iterator it = heuristics.getLocalsIterator();
label0:
        do
        {
            Local tempLocal;
            String classNameToUse;
label1:
            {
                if(!it.hasNext())
                    break label0;
                tempLocal = (Local)it.next();
                if(alreadyChanged(tempLocal))
                    continue;
                debug("newClassName", (new StringBuilder()).append("checking ").append(tempLocal).toString());
                List classes = heuristics.getObjectClassName(tempLocal);
                Iterator itClass = classes.iterator();
                String tempClassName;
label2:
                do
                {
                    for(classNameToUse = null; itClass.hasNext(); classNameToUse = tempClassName)
                    {
                        tempClassName = (String)itClass.next();
                        if(tempClassName.indexOf('.') != -1)
                            tempClassName = tempClassName.substring(tempClassName.lastIndexOf('.') + 1);
                        if(classNameToUse != null)
                            continue label2;
                    }

                    break label1;
                } while(classNameToUse.equals(tempClassName));
                classNameToUse = null;
            }
            if(classNameToUse != null)
            {
                debug("newClassName", "found a classNametoUse");
                String newName = classNameToUse.toLowerCase();
                int count = 0;
                newName = (new StringBuilder()).append(newName).append(count).toString();
                for(count++; !isUniqueName(newName); count++)
                    newName = (new StringBuilder()).append(newName.substring(0, newName.length() - 1)).append(count).toString();

                setName(tempLocal, newName);
            }
        } while(true);
    }

    private void assignedFromAField()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            if(!alreadyChanged(tempLocal))
            {
                debug("assignedFromField", (new StringBuilder()).append("checking ").append(tempLocal).toString());
                List fieldNames = heuristics.getFieldName(tempLocal);
                if(fieldNames.size() <= 1 && fieldNames.size() == 1)
                {
                    String fieldName = (String)fieldNames.get(0);
                    for(int count = 0; !isUniqueName(fieldName); count++)
                        if(count == 0)
                            fieldName = (new StringBuilder()).append(fieldName).append(count).toString();
                        else
                            fieldName = (new StringBuilder()).append(fieldName.substring(0, fieldName.length() - 1)).append(count).toString();

                    setName(tempLocal, fieldName);
                }
            }
        } while(true);
    }

    private void removeDollarSigns()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            String currentName = tempLocal.getName();
            int dollarIndex = currentName.indexOf('$');
            if(dollarIndex == 0)
            {
                String newName = currentName.substring(1, currentName.length());
                if(isUniqueName(newName))
                    setName(tempLocal, newName);
            }
        } while(true);
    }

    private void exceptionNaming()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            Type localType = tempLocal.getType();
            String typeString = localType.toString();
            if(typeString.indexOf("Exception") >= 0)
            {
                debug("exceptionNaming", (new StringBuilder()).append("Type is an exception").append(tempLocal).toString());
                String newName = "";
                for(int i = 0; i < typeString.length(); i++)
                {
                    char character = typeString.charAt(i);
                    if(Character.isUpperCase(character))
                        newName = (new StringBuilder()).append(newName).append(Character.toLowerCase(character)).toString();
                }

                int count = 0;
                if(!isUniqueName(newName))
                    for(count++; !isUniqueName((new StringBuilder()).append(newName).append(count).toString()); count++);
                if(count != 0)
                    newName = (new StringBuilder()).append(newName).append(count).toString();
                setName(tempLocal, newName);
            }
        } while(true);
    }

    private void forLoopIndexing()
    {
        Iterator it = heuristics.getLocalsIterator();
        do
        {
            if(!it.hasNext())
                break;
            Local tempLocal = (Local)it.next();
            debug("foeLoopIndexing", (new StringBuilder()).append("Checking local").append(tempLocal.getName()).toString());
            if(heuristics.getHeuristic(tempLocal, 9))
            {
                int count = -1;
                String newName;
                do
                {
                    if(++count >= forLoopNames.size())
                    {
                        newName = null;
                        break;
                    }
                    newName = (String)forLoopNames.get(count);
                } while(!isUniqueName(newName));
                if(newName != null)
                    setName(tempLocal, newName);
            }
        } while(true);
    }

    private void mainMethodArgument()
    {
        for(Iterator it = heuristics.getLocalsIterator(); it.hasNext();)
        {
            Local tempLocal = (Local)it.next();
            if(heuristics.getHeuristic(tempLocal, 7))
            {
                String newName = "args";
                for(int count = 0; !isUniqueName(newName); count++)
                    if(count == 0)
                        newName = (new StringBuilder()).append(newName).append(count).toString();
                    else
                        newName = (new StringBuilder()).append(newName.substring(0, newName.length() - 1)).append(count).toString();

                setName(tempLocal, newName);
                return;
            }
        }

    }

    private void setName(Local var, String newName)
    {
        Object truthValue = changedOrNot.get(var);
        if(truthValue == null)
            changedOrNot.put(var, new Boolean(false));
        else
        if(((Boolean)truthValue).booleanValue())
        {
            debug("setName", (new StringBuilder()).append("Var: ").append(var).append(" had already been renamed").toString());
            return;
        }
        debug("setName", (new StringBuilder()).append("Changed ").append(var.getName()).append(" to ").append(newName).toString());
        var.setName(newName);
        changedOrNot.put(var, new Boolean(true));
    }

    private boolean alreadyChanged(Local var)
    {
        Object truthValue = changedOrNot.get(var);
        if(truthValue == null)
        {
            changedOrNot.put(var, new Boolean(false));
            return false;
        }
        if(((Boolean)truthValue).booleanValue())
        {
            debug("alreadyChanged", (new StringBuilder()).append("Var: ").append(var).append(" had already been renamed").toString());
            return true;
        } else
        {
            return false;
        }
    }

    private boolean isUniqueName(String name)
    {
        Local tempLocal;
        for(Iterator it = getScopedLocals(); it.hasNext(); debug("isUniqueName", (new StringBuilder()).append("New Name ").append(name).append(" is different from local ").append(tempLocal.getName()).toString()))
        {
            tempLocal = (Local)it.next();
            if(tempLocal.getName().equals(name))
            {
                debug("isUniqueName", (new StringBuilder()).append("New Name ").append(name).append(" is not unique (matches some local)..changing").toString());
                return false;
            }
        }

        SootField tempField;
        for(Iterator it = getScopedFields(); it.hasNext(); debug("isUniqueName", (new StringBuilder()).append("New Name ").append(name).append(" is different from field ").append(tempField.getName()).toString()))
        {
            tempField = (SootField)it.next();
            if(tempField.getName().equals(name))
            {
                debug("isUniqueName", (new StringBuilder()).append("New Name ").append(name).append(" is not unique (matches field)..changing").toString());
                return false;
            }
        }

        return true;
    }

    private Iterator getScopedFields()
    {
        SootClass sootClass = methodNode.getDavaBody().getMethod().getDeclaringClass();
        fields = sootClass.getFields();
        return fields.iterator();
    }

    private Iterator getScopedLocals()
    {
        Iterator it = heuristics.getLocalsIterator();
        locals = new ArrayList();
        for(; it.hasNext(); locals.add(it.next()));
        return locals.iterator();
    }

    public void debug(String s, String s1)
    {
    }

    public final boolean DEBUG = false;
    heuristicSet heuristics;
    List locals;
    Chain fields;
    ASTMethodNode methodNode;
    List forLoopNames;
    HashMap changedOrNot;
}
