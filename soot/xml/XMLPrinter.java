// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLPrinter.java

package soot.xml;

import java.io.PrintWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.IdentityStmt;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.LiveLocals;
import soot.toolkits.scalar.SimpleLiveLocals;
import soot.util.Chain;

// Referenced classes of package soot.xml:
//            XMLRoot, XMLNode

public class XMLPrinter
{
    private static class XMLLabel
    {

        public final long id;
        public final String methodName;
        public final String label;
        public long stmtCount;
        public long stmtPercentage;

        public XMLLabel(long in_id, String in_methodName, String in_label)
        {
            id = in_id;
            methodName = in_methodName;
            label = in_label;
        }
    }


    public XMLPrinter(soot.Singletons.Global g)
    {
    }

    public static XMLPrinter v()
    {
        return G.v().soot_xml_XMLPrinter();
    }

    public String toString()
    {
        if(root != null)
            return root.toString();
        else
            throw new RuntimeException("Error generating XML!");
    }

    public XMLNode addElement(String name)
    {
        return addElement(name, "", "", "");
    }

    public XMLNode addElement(String name, String value)
    {
        return addElement(name, value, "", "");
    }

    public XMLNode addElement(String name, String value, String attributes[])
    {
        return addElement(name, value, attributes, ((String []) (null)));
    }

    public XMLNode addElement(String name, String value, String attribute, String attributeValue)
    {
        return addElement(name, value, new String[] {
            attribute
        }, new String[] {
            attributeValue
        });
    }

    public XMLNode addElement(String name, String value, String attributes[], String values[])
    {
        return root.addElement(name, value, attributes, values);
    }

    public void printJimpleStyleTo(SootClass cl, PrintWriter out)
    {
        root = new XMLRoot();
        Scene sc = Scene.v();
        XMLNode xmlRootNode = root.addElement("jil");
        StringBuilder cmdlineStr = new StringBuilder();
        String as[] = Main.v().cmdLineArgs;
        int j = as.length;
        for(int k = 0; k < j; k++)
        {
            String element = as[k];
            cmdlineStr.append(element).append(' ');
        }

        String dateStr = (new Date()).toString();
        XMLNode xmlHistoryNode = xmlRootNode.addChild("history");
        xmlHistoryNode.addAttribute("created", dateStr);
        xmlHistoryNode.addChild("soot", new String[] {
            "version", "command", "timestamp"
        }, new String[] {
            Main.versionString, cmdlineStr.toString().trim(), dateStr
        });
        XMLNode xmlClassNode = xmlRootNode.addChild("class", new String[] {
            "name"
        }, new String[] {
            sc.quotedNameOf(cl.getName())
        });
        if(!cl.getPackageName().isEmpty())
            xmlClassNode.addAttribute("package", cl.getPackageName());
        if(cl.hasSuperclass())
            xmlClassNode.addAttribute("extends", sc.quotedNameOf(cl.getSuperclass().getName()));
        XMLNode xmlTempNode = xmlClassNode.addChild("modifiers");
        for(StringTokenizer st = new StringTokenizer(Modifier.toString(cl.getModifiers())); st.hasMoreTokens(); xmlTempNode.addChild("modifier", new String[] {
    "name"
}, new String[] {
    st.nextToken()
}));
        xmlTempNode.addAttribute("count", String.valueOf(xmlTempNode.getNumberOfChildren()));
        XMLNode xmlTempNode = xmlClassNode.addChild("interfaces", "", new String[] {
            "count"
        }, new String[] {
            String.valueOf(cl.getInterfaceCount())
        });
        SootClass next;
        for(Iterator iterator = cl.getInterfaces().iterator(); iterator.hasNext(); xmlTempNode.addChild("implements", "", new String[] {
    "class"
}, new String[] {
    sc.quotedNameOf(next.getName())
}))
            next = (SootClass)iterator.next();

        xmlTempNode = xmlClassNode.addChild("fields", "", new String[] {
            "count"
        }, new String[] {
            String.valueOf(cl.getFieldCount())
        });
        int i = 0;
        next = cl.getFields().iterator();
        do
        {
            if(!next.hasNext())
                break;
            SootField f = (SootField)next.next();
            if(!f.isPhantom())
            {
                XMLNode xmlFieldNode = xmlTempNode.addChild("field", "", new String[] {
                    "id", "name", "type"
                }, new String[] {
                    String.valueOf(i++), f.getName(), f.getType().toString()
                });
                XMLNode xmlModifiersNode = xmlFieldNode.addChild("modifiers");
                for(StringTokenizer st = new StringTokenizer(Modifier.toString(f.getModifiers())); st.hasMoreTokens(); xmlModifiersNode.addChild("modifier", new String[] {
    "name"
}, new String[] {
    st.nextToken()
}));
                xmlModifiersNode.addAttribute("count", String.valueOf(xmlModifiersNode.getNumberOfChildren()));
            }
        } while(true);
        XMLNode methodsNode = xmlClassNode.addChild("methods", new String[] {
            "count"
        }, new String[] {
            String.valueOf(cl.getMethodCount())
        });
        Iterator methodIt = cl.methodIterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootMethod method = (SootMethod)methodIt.next();
            if(!method.isPhantom() && !Modifier.isAbstract(method.getModifiers()) && !Modifier.isNative(method.getModifiers()))
            {
                if(!method.hasActiveBody())
                    throw new RuntimeException((new StringBuilder()).append("method ").append(method.getName()).append(" has no active body!").toString());
                Body body = method.getActiveBody();
                body.validate();
                printStatementsInBody(body, methodsNode);
            }
        } while(true);
        out.println(toString());
    }

    private void printStatementsInBody(Body body, XMLNode methodsNode)
    {
        LabeledUnitPrinter up = new NormalUnitPrinter(body);
        Map stmtToName = up.labels();
        Chain units = body.getUnits();
        String currentLabel = "default";
        long labelCount = 0L;
        String cleanMethodName = cleanMethod(body.getMethod().getName());
        XMLNode methodNode = methodsNode.addChild("method", new String[] {
            "name", "returntype", "class"
        }, new String[] {
            cleanMethodName, body.getMethod().getReturnType().toString(), body.getMethod().getDeclaringClass().getName()
        });
        String declarationStr = body.getMethod().getDeclaration().trim();
        methodNode.addChild("declaration", toCDATA(declarationStr), new String[] {
            "length"
        }, new String[] {
            String.valueOf(declarationStr.length())
        });
        XMLNode parametersNode = methodNode.addChild("parameters", new String[] {
            "method"
        }, new String[] {
            cleanMethodName
        });
        XMLNode localsNode = methodNode.addChild("locals");
        XMLNode labelsNode = methodNode.addChild("labels");
        XMLNode stmtsNode = methodNode.addChild("statements");
        XMLLabel xmlLabel = new XMLLabel(labelCount, cleanMethodName, currentLabel);
        labelsNode.addChild("label", new String[] {
            "id", "name", "method"
        }, new String[] {
            String.valueOf(labelCount++), currentLabel, cleanMethodName
        });
        LiveLocals sll = new SimpleLiveLocals(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body));
        ArrayList useList = new ArrayList();
        ArrayList useDataList = new ArrayList();
        ArrayList defList = new ArrayList();
        ArrayList defDataList = new ArrayList();
        ArrayList paramData = new ArrayList();
        ArrayList xmlLabelsList = new ArrayList();
        long statementCount = 0L;
        long maxStmtCount = 0L;
        long labelID = 0L;
        int j;
        for(Iterator iterator = units.iterator(); iterator.hasNext();)
        {
            Unit currentStmt = (Unit)iterator.next();
            if(stmtToName.containsKey(currentStmt))
            {
                currentLabel = (String)stmtToName.get(currentStmt);
                xmlLabel.stmtCount = labelID;
                xmlLabel.stmtPercentage = (long)(((float)labelID / (float)units.size()) * 100F);
                if(xmlLabel.stmtPercentage > maxStmtCount)
                    maxStmtCount = xmlLabel.stmtPercentage;
                xmlLabelsList.add(xmlLabel);
                xmlLabel = new XMLLabel(labelCount, cleanMethodName, currentLabel);
                labelsNode.addChild("label", new String[] {
                    "id", "name", "method"
                }, new String[] {
                    String.valueOf(labelCount), currentLabel, cleanMethodName
                });
                labelCount++;
                labelID = 0L;
            }
            XMLNode stmtNode = stmtsNode.addChild("statement", new String[] {
                "id", "label", "method", "labelid"
            }, new String[] {
                String.valueOf(statementCount), currentLabel, cleanMethodName, String.valueOf(labelID)
            });
            XMLNode sootstmtNode = stmtNode.addChild("soot_statement", new String[] {
                "branches", "fallsthrough"
            }, new String[] {
                boolToString(currentStmt.branches()), boolToString(currentStmt.fallsThrough())
            });
            j = 0;
            List liveLocalsIn = currentStmt.getUseBoxes().iterator();
            do
            {
                if(!liveLocalsIn.hasNext())
                    break;
                ValueBox box = (ValueBox)liveLocalsIn.next();
                if(box.getValue() instanceof Local)
                {
                    String local = cleanLocal(box.getValue().toString());
                    sootstmtNode.addChild("uses", new String[] {
                        "id", "local", "method"
                    }, new String[] {
                        String.valueOf(j), local, cleanMethodName
                    });
                    j++;
                    ArrayList tempArrayList = null;
                    int useIndex = useList.indexOf(local);
                    if(useIndex == -1)
                    {
                        useDataList.add(tempArrayList);
                        useIndex = useList.size();
                        useList.add(local);
                    }
                    if(useDataList.size() > useIndex)
                    {
                        tempArrayList = (ArrayList)useDataList.get(useIndex);
                        if(tempArrayList == null)
                            tempArrayList = new ArrayList();
                        tempArrayList.add(Long.valueOf(statementCount));
                        useDataList.set(useIndex, tempArrayList);
                    }
                }
            } while(true);
            j = 0;
            liveLocalsIn = currentStmt.getDefBoxes().iterator();
            do
            {
                if(!liveLocalsIn.hasNext())
                    break;
                ValueBox box = (ValueBox)liveLocalsIn.next();
                if(box.getValue() instanceof Local)
                {
                    String local = cleanLocal(box.getValue().toString());
                    sootstmtNode.addChild("defines", new String[] {
                        "id", "local", "method"
                    }, new String[] {
                        String.valueOf(j), local, cleanMethodName
                    });
                    j++;
                    ArrayList tempArrayList = null;
                    int defIndex = defList.indexOf(local);
                    if(defIndex == -1)
                    {
                        defDataList.add(tempArrayList);
                        defIndex = defList.size();
                        defList.add(local);
                    }
                    if(defDataList.size() > defIndex)
                    {
                        tempArrayList = (ArrayList)defDataList.get(defIndex);
                        if(tempArrayList == null)
                            tempArrayList = new ArrayList();
                        tempArrayList.add(Long.valueOf(statementCount));
                        defDataList.set(defIndex, tempArrayList);
                    }
                }
            } while(true);
            liveLocalsIn = sll.getLiveLocalsBefore(currentStmt);
            List liveLocalsOut = sll.getLiveLocalsAfter(currentStmt);
            XMLNode livevarsNode = sootstmtNode.addChild("livevariables", new String[] {
                "incount", "outcount"
            }, new String[] {
                String.valueOf(liveLocalsIn.size()), String.valueOf(liveLocalsOut.size())
            });
            int i;
            Local val;
            for(ListIterator it = liveLocalsIn.listIterator(); it.hasNext(); livevarsNode.addChild("in", new String[] {
    "id", "local", "method"
}, new String[] {
    String.valueOf(i), cleanLocal(val.toString()), cleanMethodName
}))
            {
                i = it.nextIndex();
                val = (Local)it.next();
            }

            int i;
            Local val;
            for(ListIterator it = liveLocalsOut.listIterator(); it.hasNext(); livevarsNode.addChild("out", new String[] {
    "id", "local", "method"
}, new String[] {
    String.valueOf(i), cleanLocal(val.toString()), cleanMethodName
}))
            {
                i = it.nextIndex();
                val = (Local)it.next();
            }

            int i = 0;
            for(int e = body.getMethod().getParameterCount(); i < e; i++)
                paramData.add(new ArrayList());

            currentStmt.toString(up);
            String jimpleStr = up.toString().trim();
            if((currentStmt instanceof IdentityStmt) && jimpleStr.contains("@parameter"))
            {
                String tempStr = jimpleStr.substring(jimpleStr.indexOf("@parameter") + 10);
                int idx = tempStr.indexOf(':');
                if(idx != -1)
                    tempStr = tempStr.substring(0, idx).trim();
                idx = tempStr.indexOf(' ');
                if(idx != -1)
                    tempStr = tempStr.substring(0, idx).trim();
                int paramIndex = Integer.valueOf(tempStr).intValue();
                ArrayList tempVec = (ArrayList)paramData.get(paramIndex);
                if(tempVec != null)
                    tempVec.add(Long.toString(statementCount));
                paramData.set(paramIndex, tempVec);
            }
            sootstmtNode.addChild("jimple", toCDATA(jimpleStr), new String[] {
                "length"
            }, new String[] {
                String.valueOf(jimpleStr.length() + 1)
            });
            labelID++;
            statementCount++;
        }

        stmtsNode.addAttribute("count", String.valueOf(statementCount));
        List parameterTypes = body.getMethod().getParameterTypes();
        parametersNode.addAttribute("count", String.valueOf(parameterTypes.size()));
        XMLNode sootparamNode;
        ArrayList tempVec;
        for(ListIterator it = parameterTypes.listIterator(); it.hasNext(); sootparamNode.addAttribute("uses", String.valueOf(tempVec.size())))
        {
            int i = it.nextIndex();
            Type val = (Type)it.next();
            XMLNode paramNode = parametersNode.addChild("parameter", new String[] {
                "id", "type", "method", "name"
            }, new String[] {
                String.valueOf(i), String.valueOf(val), cleanMethodName, (new StringBuilder()).append("_parameter").append(i).toString()
            });
            sootparamNode = paramNode.addChild("soot_parameter");
            tempVec = (ArrayList)paramData.get(i);
            int k;
            String valk;
            for(ListIterator itk = tempVec.listIterator(); itk.hasNext(); sootparamNode.addChild("use", new String[] {
    "id", "line", "method"
}, new String[] {
    String.valueOf(k), valk, cleanMethodName
}))
            {
                k = itk.nextIndex();
                valk = (String)itk.next();
            }

        }

        xmlLabel.stmtCount = labelID;
        xmlLabel.stmtPercentage = (long)(((float)labelID / (float)units.size()) * 100F);
        if(xmlLabel.stmtPercentage > maxStmtCount)
            maxStmtCount = xmlLabel.stmtPercentage;
        xmlLabelsList.add(xmlLabel);
        Collection locals = body.getLocals();
        ArrayList localTypes = new ArrayList();
        ArrayList typedLocals = new ArrayList();
        ArrayList typeCounts = new ArrayList();
        paramNode = 0;
        int currentType = 0;
        for(Iterator iterator2 = locals.iterator(); iterator2.hasNext();)
        {
            Local localData = (Local)iterator2.next();
            int useCount = 0;
            int defineCount = 0;
            String localType = localData.getType().toString();
            if(!localTypes.contains(localType))
            {
                localTypes.add(localType);
                typedLocals.add(new ArrayList());
                typeCounts.add(Integer.valueOf(0));
            }
            String local = cleanLocal(localData.toString());
            XMLNode localNode = new XMLNode("local", "", new String[] {
                "id", "method", "name", "type"
            }, new String[] {
                String.valueOf(paramNode), cleanMethodName, local, localType
            });
            XMLNode sootlocalNode = localNode.addChild("soot_local");
            currentType = 0;
            ListIterator it = localTypes.listIterator();
            do
            {
                if(!it.hasNext())
                    break;
                String val = (String)it.next();
                if(!localType.equalsIgnoreCase(val))
                    continue;
                int k = it.previousIndex();
                currentType = k;
                typeCounts.set(k, Integer.valueOf(((Integer)typeCounts.get(k)).intValue() + 1));
                break;
            } while(true);
            it = useList.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                String nextUse = (String)it.next();
                if(!local.equalsIgnoreCase(nextUse))
                    continue;
                ArrayList tempArrayList = (ArrayList)useDataList.get(useList.indexOf(local));
                useCount = tempArrayList.size();
                int i;
                Long val;
                for(ListIterator it = tempArrayList.listIterator(); it.hasNext(); sootlocalNode.addChild("use", new String[] {
    "id", "line", "method"
}, new String[] {
    String.valueOf(i), String.valueOf(val), cleanMethodName
}))
                {
                    i = it.nextIndex();
                    val = (Long)it.next();
                }

                break;
            } while(true);
            it = defList.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                String nextDef = (String)it.next();
                if(!local.equalsIgnoreCase(nextDef))
                    continue;
                ArrayList tempArrayList = (ArrayList)defDataList.get(defList.indexOf(local));
                defineCount = tempArrayList.size();
                int i;
                Long val;
                for(ListIterator it = tempArrayList.listIterator(); it.hasNext(); sootlocalNode.addChild("definition", new String[] {
    "id", "line", "method"
}, new String[] {
    String.valueOf(i), String.valueOf(val), cleanMethodName
}))
                {
                    i = it.nextIndex();
                    val = (Long)it.next();
                }

                break;
            } while(true);
            sootlocalNode.addAttribute("uses", String.valueOf(useCount));
            sootlocalNode.addAttribute("defines", String.valueOf(defineCount));
            ArrayList list = (ArrayList)typedLocals.get(currentType);
            list.add(localNode);
            typedLocals.set(currentType, list);
            localsNode.addChild((XMLNode)localNode.clone());
            paramNode++;
        }

        localsNode.addAttribute("count", String.valueOf(locals.size()));
        XMLNode typesNode = localsNode.addChild("types", new String[] {
            "count"
        }, new String[] {
            String.valueOf(localTypes.size())
        });
        for(ListIterator it = localTypes.listIterator(); it.hasNext();)
        {
            int i = it.nextIndex();
            String val = (String)it.next();
            XMLNode typeNode = typesNode.addChild("type", new String[] {
                "id", "type", "count"
            }, new String[] {
                String.valueOf(i), val, String.valueOf(typeCounts.get(i))
            });
            Iterator iterator3 = ((ArrayList)typedLocals.get(i)).iterator();
            while(iterator3.hasNext()) 
            {
                XMLNode n = (XMLNode)iterator3.next();
                typeNode.addChild(n);
            }
        }

        labelsNode.addAttribute("count", String.valueOf(labelCount));
        XMLNode current = labelsNode.child;
        localTypes = xmlLabelsList.iterator();
        do
        {
            if(!localTypes.hasNext())
                break;
            XMLLabel tempLabel = (XMLLabel)localTypes.next();
            tempLabel.stmtPercentage = (long)(((float)tempLabel.stmtPercentage / (float)maxStmtCount) * 100F);
            if(current != null)
            {
                current.addAttribute("stmtcount", String.valueOf(tempLabel.stmtCount));
                current.addAttribute("stmtpercentage", String.valueOf(tempLabel.stmtPercentage));
                current = current.next;
            }
        } while(true);
        int j = 0;
        XMLNode exceptionsNode = methodNode.addChild("exceptions");
        Trap trap;
        XMLNode catchNode;
        for(Iterator iterator1 = body.getTraps().iterator(); iterator1.hasNext(); catchNode.addChild("handler", new String[] {
    "label"
}, new String[] {
    (String)stmtToName.get(trap.getHandlerUnit())
}))
        {
            trap = (Trap)iterator1.next();
            catchNode = exceptionsNode.addChild("exception", new String[] {
                "id", "method", "type"
            }, new String[] {
                String.valueOf(j++), cleanMethodName, Scene.v().quotedNameOf(trap.getException().getName())
            });
            catchNode.addChild("begin", new String[] {
                "label"
            }, new String[] {
                (String)stmtToName.get(trap.getBeginUnit())
            });
            catchNode.addChild("end", new String[] {
                "label"
            }, new String[] {
                (String)stmtToName.get(trap.getEndUnit())
            });
        }

        exceptionsNode.addAttribute("count", String.valueOf(exceptionsNode.getNumberOfChildren()));
    }

    private static String cleanMethod(String str)
    {
        return str.trim().replace('<', '_').replace('>', '_');
    }

    private static String cleanLocal(String str)
    {
        return str.trim();
    }

    private static String toCDATA(String str)
    {
        return (new StringBuilder()).append("<![CDATA[").append(str.replaceAll("]]>", "]]&gt;")).append("]]>").toString();
    }

    private static String boolToString(boolean bool)
    {
        return bool ? "true" : "false";
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/xml/XMLPrinter);
    public static final String xmlHeader = "<?xml version=\"1.0\" ?>\n";
    public static final String dtdHeader = "<!DOCTYPE jil SYSTEM \"http://www.sable.mcgill.ca/~flynn/jil/jil10.dtd\">\n";
    public XMLRoot root;

}
