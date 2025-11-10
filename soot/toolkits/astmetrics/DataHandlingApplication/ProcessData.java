// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessData.java

package soot.toolkits.astmetrics.DataHandlingApplication;

import java.io.*;
import java.util.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import soot.CompilationDeathException;

public class ProcessData
{

    public ProcessData()
    {
    }

    public static void main(String args[])
    {
        int argLength = args.length;
        if(argLength == 0)
        {
            printIntro();
            useHelp();
            System.exit(1);
        }
        if(args[0].equals("--help"))
        {
            printHelp();
            System.exit(1);
        } else
        if(args[0].equals("-metricList"))
        {
            metricListFileName(args);
            System.out.println((new StringBuilder()).append("A list of metrics will be stored in: ").append(metricListFileName).toString());
            readXMLFileNames(2, args);
            try
            {
                OutputStream streamOut = new FileOutputStream(metricListFileName);
                PrintWriter writerOut = new PrintWriter(new OutputStreamWriter(streamOut));
                writeMetricLists(writerOut);
                writerOut.flush();
                streamOut.close();
            }
            catch(IOException e)
            {
                throw new CompilationDeathException((new StringBuilder()).append("Cannot output file ").append(metricListFileName).toString());
            }
        } else
        if(args[0].equals("-tables"))
        {
            metricListFileName(args);
            System.out.println((new StringBuilder()).append("Will read column table headings from: ").append(metricListFileName).toString());
            aggregationOption(args);
            if(aggregationMechanism == 1)
            {
                System.out.println("Aggregating over benchmarks...each row is one of the xml files");
                System.out.println((new StringBuilder()).append("Only one tex file with the name").append(metricListFileName).append(".tex will be created").toString());
            } else
            if(aggregationMechanism == 0)
            {
                System.out.println("Aggregating over class...each row is one class...");
                System.out.println("Each benchmark (xml file) will have its own tex file");
            }
            readXMLFileNames(3, args);
            generateMetricsTables();
        } else
        {
            System.out.println("Incorrect argument number 1: expecting -metricList or -tables");
            System.exit(1);
        }
    }

    private static void aggregationOption(String args[])
    {
        if(args.length < 3)
        {
            System.out.println("Expecting -class or -benchmark at argument number 3");
            System.exit(1);
        }
        if(args[2].equals("-class"))
            aggregationMechanism = 0;
        else
        if(args[2].equals("-benchmark"))
        {
            aggregationMechanism = 1;
        } else
        {
            System.out.println("Expecting -class or -benchmark at argument number 3");
            System.exit(1);
        }
    }

    private static void readXMLFileNames(int startIndex, String args[])
    {
        if(args.length < startIndex + 1)
        {
            System.out.println((new StringBuilder()).append("Expecting an xml file OR * symbol as argument number").append(startIndex + 1).toString());
            System.exit(1);
        }
        if(args[startIndex].equals("*"))
        {
            System.out.println("Will read all xml files from directory");
            readStar();
        } else
        {
            for(int i = startIndex; i < args.length; i++)
            {
                String temp = args[i];
                if(temp.endsWith(".xml"))
                    xmlFileList.add(temp);
            }

        }
        for(Iterator it = xmlFileList.iterator(); it.hasNext(); System.out.println((new StringBuilder()).append("Will be reading: ").append((String)it.next()).toString()));
    }

    private static void metricListFileName(String args[])
    {
        if(args.length < 2)
        {
            System.out.println("Expecting name of metricList as argumnet number 2");
            System.exit(1);
        }
        metricListFileName = args[1];
    }

    public static void printHelp()
    {
        printIntro();
        System.out.println("There are two main modes of execution");
        System.out.println("To execute the program the first argument should be one of these modes");
        System.out.println("-metricList and -tables");
        System.out.println("\n\n The -metricList mode");
        System.out.println("The argument at location 1 should be name of a file where the list of metrics will be stored");
        System.out.println("All arguments following argument 1 have to be xml files to be processed");
        System.out.println("If argument at location 2 is * then the current directory is searched and all xml files will be processed");
        System.out.println("\n\n The -tables mode");
        System.out.println("The argument at location 1 should be name of a file where the list of metrics are stored");
        System.out.println("These metrics will become the COLUMNS in the tables created");
        System.out.println("Argument at location 2 is the choice of aggregation");
        System.out.println("\t -class for class level metrics");
        System.out.println("\t -benchmark for benchmark level metrics");
        System.out.println("Each xml file is considered to be a benchmark with a bunch of classes in it");
        System.out.println("All arguments following argument 2 have to be xml files to be processed");
        System.out.println("If argument at location 3 is * then the current directory is searched and all xml files will be processed");
    }

    public static void printIntro()
    {
        System.out.println("Welcome to the processData application");
        System.out.println("The application is an xml document parser.");
        System.out.println("Its primary aim is to create pretty tex tables");
    }

    public static void useHelp()
    {
        System.out.println("Use the --help flag for more details");
    }

    private static void readStar()
    {
        String curDir = System.getProperty("user.dir");
        System.out.println((new StringBuilder()).append("Current system directory is").append(curDir).toString());
        File dir = new File(curDir);
        String children[] = dir.list();
        if(children != null)
        {
            FilenameFilter filter = new FilenameFilter() {

                public boolean accept(File dir, String name)
                {
                    return name.endsWith(".xml");
                }

            }
;
            children = dir.list(filter);
            if(children != null)
            {
                String as[] = children;
                int i = as.length;
                for(int j = 0; j < i; j++)
                {
                    String element = as[j];
                    xmlFileList.add(element);
                }

            }
        }
    }

    private static void writeMetricLists(PrintWriter out)
    {
        ArrayList metricList = new ArrayList();
        for(Iterator it = xmlFileList.iterator(); it.hasNext();)
        {
            String fileName = (String)it.next();
            try
            {
                DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
                DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
                Document doc = docBuilder.parse(new File(fileName));
                System.out.println((new StringBuilder()).append("Retrieving Metric List from xml file: ").append(fileName).toString());
                doc.getDocumentElement().normalize();
                NodeList metrics = doc.getElementsByTagName("Metric");
                int s = 0;
                while(s < metrics.getLength()) 
                {
                    Node metricNode = metrics.item(s);
                    if(metricNode.getNodeType() == 1)
                    {
                        Element metricElement = (Element)metricNode;
                        NodeList metricName = metricElement.getElementsByTagName("MetricName");
                        Element name = (Element)metricName.item(0);
                        NodeList textFNList = name.getChildNodes();
                        if(!metricList.contains(textFNList.item(0).getNodeValue().trim()))
                            metricList.add(textFNList.item(0).getNodeValue().trim());
                    }
                    s++;
                }
            }
            catch(SAXParseException err)
            {
                System.out.println((new StringBuilder()).append("** Parsing error, line ").append(err.getLineNumber()).append(", uri ").append(err.getSystemId()).toString());
                System.out.println((new StringBuilder()).append(" ").append(err.getMessage()).toString());
            }
            catch(SAXException e)
            {
                Exception x = e.getException();
                ((Exception) (x != null ? x : e)).printStackTrace();
            }
            catch(Throwable t)
            {
                t.printStackTrace();
            }
        }

        for(Iterator it = metricList.iterator(); it.hasNext(); out.println((String)it.next()));
        System.out.println((new StringBuilder()).append(metricListFileName).append(" created.").toString());
    }

    private static void generateMetricsTables()
    {
        Vector columns = new Vector();
        try
        {
            FileReader file = new FileReader(metricListFileName);
            BufferedReader fileInput = new BufferedReader(file);
            String text;
            while((text = fileInput.readLine()) != null) 
                columns.add(text);
            fileInput.close();
        }
        catch(Exception e)
        {
            System.out.println((new StringBuilder()).append("Exception while reading from metricList").append(metricListFileName).toString());
            System.exit(1);
        }
        Vector allMetrics = new Vector();
        try
        {
            FileReader file = new FileReader("myList");
            BufferedReader fileInput = new BufferedReader(file);
            String text;
            while((text = fileInput.readLine()) != null) 
                allMetrics.add(text);
            fileInput.close();
        }
        catch(Exception e)
        {
            System.out.println((new StringBuilder()).append("Exception while reading from metricList").append(metricListFileName).toString());
            System.exit(1);
        }
        String newClassName = "";
        if(aggregationMechanism == 1)
        {
            newClassName = metricListFileName;
            newClassName = (new StringBuilder()).append(newClassName).append(".csv").toString();
            System.out.println((new StringBuilder()).append("Creating csv file").append(newClassName).append(" from metrics info").toString());
            bench = openWriteFile(newClassName);
            Map benchMarkToFiles = new HashMap();
            for(Iterator it = xmlFileList.iterator(); it.hasNext();)
            {
                String fileName = (String)it.next();
                if(fileName.indexOf('-') < 0)
                {
                    System.out.println("XML files should have following syntax:\n <BENCHMARKNAME>-<PROPERTY>.xml\n PROPERTY should be enabled disabled etc");
                    return;
                }
                String benchmark = fileName.substring(0, fileName.indexOf('-'));
                List temp = (List)benchMarkToFiles.get(benchmark);
                List tempList = null;
                if(temp == null)
                    tempList = new ArrayList();
                else
                    tempList = temp;
                tempList.add(fileName);
                benchMarkToFiles.put(benchmark, tempList);
                if(fileName.indexOf('-') < 0 || fileName.lastIndexOf(".xml") < 0)
                {
                    System.out.println("XML files should have following syntax:\n <BENCHMARKNAME>-<PROPERTY>.xml\n PROPERTY should be enabled disabled etc");
                    return;
                }
                String xmlfileColumnType = fileName.substring(fileName.lastIndexOf('-') + 1, fileName.lastIndexOf(".xml"));
                System.out.println((new StringBuilder()).append("XML FILE COLUMN TYPE").append(xmlfileColumnType).toString());
                if(!xmlfileColumnType.equals("Jad") && !xmlfileColumnType.equals("original") && !xmlfileColumnType.equals("SourceAgain") && !xmlfileColumnType.equals("disabled") && !xmlfileColumnType.equals("enabled"))
                    throw new RuntimeException("XML FILE <property> not recognized");
            }

            printCSVHeader(bench);
            Iterator keys = benchMarkToFiles.keySet().iterator();
            do
            {
                if(!keys.hasNext())
                    break;
                String key = (String)keys.next();
                List tempValue = (List)benchMarkToFiles.get(key);
                if(tempValue != null)
                {
                    List files = tempValue;
                    if(files.size() != 5)
                        throw new RuntimeException("not all xml files available for this benchmark!!");
                    System.out.println((new StringBuilder()).append("old order").append(files.toString()).toString());
                    String newFileOrder[] = new String[files.size()];
                    for(Iterator tempIt = files.iterator(); tempIt.hasNext();)
                    {
                        String fileSort = (String)tempIt.next();
                        if(fileSort.indexOf("original") > -1)
                            newFileOrder[0] = fileSort;
                        else
                        if(fileSort.indexOf("jbco-enabled") > -1)
                            newFileOrder[1] = fileSort;
                        else
                        if(fileSort.indexOf("jbco-disabled") > -1)
                            newFileOrder[2] = fileSort;
                        else
                        if(fileSort.indexOf("klassmaster-enabled") > -1)
                            newFileOrder[3] = fileSort;
                        else
                        if(fileSort.indexOf("klassmaster-disabled") > -1)
                            newFileOrder[4] = fileSort;
                        else
                            throw new RuntimeException("property xml not correct");
                    }

                    files = new ArrayList();
                    files.add(newFileOrder[0]);
                    files.add(newFileOrder[1]);
                    files.add(newFileOrder[2]);
                    files.add(newFileOrder[3]);
                    files.add(newFileOrder[4]);
                    System.out.println((new StringBuilder()).append("new order").append(files.toString()).toString());
                    Iterator fileIt = files.iterator();
                    int count = -1;
label0:
                    do
                    {
                        if(!fileIt.hasNext())
                            break;
                        String fileName = (String)fileIt.next();
                        count++;
                        try
                        {
                            DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
                            DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
                            Document doc = docBuilder.parse(new File(fileName));
                            System.out.println((new StringBuilder()).append("Gethering metric info from from xml file: ").append(fileName).toString());
                            HashMap aggregatedValues = new HashMap();
                            Iterator tempIt;
                            for(tempIt = allMetrics.iterator(); tempIt.hasNext(); aggregatedValues.put(tempIt.next(), new Integer(0)));
                            int numClasses = aggregateXMLFileMetrics(doc, aggregatedValues);
                            Object myTemp = aggregatedValues.get("Total-Conditionals");
                            if(myTemp == null)
                            {
                                System.out.println("Total-Conditionals not found in aggregatedValues");
                                System.exit(1);
                            }
                            double total_if_ifelse = ((Integer)myTemp).doubleValue();
                            myTemp = aggregatedValues.get("Total Loops");
                            if(myTemp == null)
                            {
                                System.out.println("Total Loops not found in aggregatedValues");
                                System.exit(1);
                            }
                            double totalLoops = ((Integer)myTemp).doubleValue();
                            double totalConditional = total_if_ifelse + totalLoops;
                            myTemp = aggregatedValues.get("AST-Node-Count");
                            if(myTemp == null)
                            {
                                System.out.println("AST-Node-Count not found in aggregatedValues");
                                System.exit(1);
                            }
                            double astCount = ((Integer)myTemp).doubleValue();
                            myTemp = aggregatedValues.get("NameCount");
                            if(myTemp == null)
                            {
                                System.out.println("NameCount not found in aggregatedValues");
                                System.exit(1);
                            }
                            double nameCount = ((Double)myTemp).doubleValue();
                            myTemp = aggregatedValues.get("Expr-Count");
                            if(myTemp == null)
                            {
                                System.out.println("ExprCount not found in aggregatedValues");
                                System.exit(1);
                            }
                            double exprCount = ((Double)myTemp).doubleValue();
                            tempIt = columns.iterator();
                            do
                            {
                                do
                                {
                                    if(!tempIt.hasNext())
                                        continue label0;
                                    String nexttempit = (String)tempIt.next();
                                    Object temp = aggregatedValues.get(nexttempit);
                                    if(temp instanceof Integer)
                                    {
                                        int val = ((Integer)temp).intValue();
                                        switch(count)
                                        {
                                        case 0: // '\0'
                                            bench.print(fileName.substring(0, fileName.indexOf('-')));
                                            // fall through

                                        case 1: // '\001'
                                        case 2: // '\002'
                                        case 3: // '\003'
                                        case 4: // '\004'
                                            if(nexttempit.equals("Total-Abrupt"))
                                                bench.print((new StringBuilder()).append(",").append(val).toString());
                                            else
                                            if(nexttempit.equals("Total-Cond-Complexity"))
                                            {
                                                if(totalConditional != 0.0D)
                                                {
                                                    System.out.println((new StringBuilder()).append("conditional complexit is").append(val).toString());
                                                    System.out.println((new StringBuilder()).append("totalConditionals are").append(totalConditional).toString());
                                                    bench.print((new StringBuilder()).append(",").append((double)val / totalConditional).toString());
                                                } else
                                                if(val == 0)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but totalConditionals are zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("D-W-Complexity"))
                                            {
                                                if(astCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append((double)val / astCount).toString());
                                                else
                                                if(val == 0)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but astcount is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("Expr-Complexity"))
                                            {
                                                if(exprCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append((double)val / exprCount).toString());
                                                else
                                                if(val == 0)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but exprcount is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("Name-Complexity"))
                                            {
                                                if(nameCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append((double)val / nameCount).toString());
                                                else
                                                if(val == 0)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but name-count is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            {
                                                bench.print((new StringBuilder()).append(",").append(val).toString());
                                            }
                                            break;

                                        default:
                                            System.out.println("unhandled count value");
                                            System.exit(1);
                                            break;
                                        }
                                    } else
                                    if(temp instanceof Double)
                                    {
                                        double val = ((Double)temp).doubleValue();
                                        switch(count)
                                        {
                                        case 0: // '\0'
                                            bench.print(fileName.substring(0, fileName.indexOf('-')));
                                            // fall through

                                        case 1: // '\001'
                                        case 2: // '\002'
                                        case 3: // '\003'
                                        case 4: // '\004'
                                            if(nexttempit.equals("Total-Abrupt"))
                                                bench.print((new StringBuilder()).append(",").append(val).toString());
                                            else
                                            if(nexttempit.equals("Total-Cond-Complexity"))
                                            {
                                                if(totalConditional != 0.0D)
                                                {
                                                    System.out.println((new StringBuilder()).append("conditional complexit is").append(val).toString());
                                                    System.out.println((new StringBuilder()).append("totalConditionals are").append(totalConditional).toString());
                                                    bench.print((new StringBuilder()).append(",").append(val / totalConditional).toString());
                                                } else
                                                if(val == 0.0D)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but totalConditionals are zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("D-W-Complexity"))
                                            {
                                                if(astCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append(val / astCount).toString());
                                                else
                                                if(val == 0.0D)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but astcount is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("Expr-Complexity"))
                                            {
                                                if(exprCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append(val / exprCount).toString());
                                                else
                                                if(val == 0.0D)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but exprcount is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            if(nexttempit.equals("Name-Complexity"))
                                            {
                                                if(nameCount != 0.0D)
                                                    bench.print((new StringBuilder()).append(",").append(val / nameCount).toString());
                                                else
                                                if(val == 0.0D)
                                                {
                                                    bench.print((new StringBuilder()).append(",").append(val).toString());
                                                } else
                                                {
                                                    System.out.println("Val not 0 but name-count is zero!!!");
                                                    System.exit(1);
                                                }
                                            } else
                                            {
                                                bench.print((new StringBuilder()).append(",").append(val).toString());
                                            }
                                            break;

                                        default:
                                            System.out.println("unhandled count value");
                                            System.exit(1);
                                            break;
                                        }
                                    } else
                                    {
                                        throw new RuntimeException("Unknown type of object stored!!!");
                                    }
                                } while(!tempIt.hasNext());
                                System.out.println("Only allowed one metric for CSV");
                                System.exit(1);
                            } while(true);
                        }
                        catch(SAXParseException err)
                        {
                            System.out.println((new StringBuilder()).append("** Parsing error, line ").append(err.getLineNumber()).append(", uri ").append(err.getSystemId()).toString());
                            System.out.println((new StringBuilder()).append(" ").append(err.getMessage()).toString());
                        }
                        catch(SAXException e)
                        {
                            Exception x = e.getException();
                            ((Exception) (x != null ? x : e)).printStackTrace();
                        }
                        catch(Throwable t)
                        {
                            t.printStackTrace();
                        }
                    } while(true);
                    bench.println("");
                }
            } while(true);
            closeWriteFile(bench, newClassName);
        } else
        {
            for(Iterator it = xmlFileList.iterator(); it.hasNext();)
            {
                String fileName = (String)it.next();
                try
                {
                    DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
                    DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
                    Document doc = docBuilder.parse(new File(fileName));
                    System.out.println((new StringBuilder()).append("Gethering metric info from from xml file: ").append(fileName).toString());
                    doc.getDocumentElement().normalize();
                    if(aggregationMechanism == 0)
                    {
                        getClassMetrics(fileName, doc, columns);
                    } else
                    {
                        System.out.println("Unknown aggregation Mechanism");
                        System.exit(1);
                    }
                }
                catch(SAXParseException err)
                {
                    System.out.println((new StringBuilder()).append("** Parsing error, line ").append(err.getLineNumber()).append(", uri ").append(err.getSystemId()).toString());
                    System.out.println((new StringBuilder()).append(" ").append(err.getMessage()).toString());
                }
                catch(SAXException e)
                {
                    Exception x = e.getException();
                    ((Exception) (x != null ? x : e)).printStackTrace();
                }
                catch(Throwable t)
                {
                    t.printStackTrace();
                }
            }

        }
    }

    private static PrintWriter openWriteFile(String fileName)
    {
        PrintWriter writerOut;
        try
        {
            streamOut = new FileOutputStream(fileName);
            writerOut = new PrintWriter(new OutputStreamWriter(streamOut));
        }
        catch(IOException e)
        {
            throw new CompilationDeathException((new StringBuilder()).append("Cannot output file ").append(fileName).toString());
        }
        return writerOut;
    }

    private static void closeWriteFile(PrintWriter writerOut, String fileName)
    {
        try
        {
            writerOut.flush();
            streamOut.close();
        }
        catch(IOException e)
        {
            throw new CompilationDeathException((new StringBuilder()).append("Cannot output file ").append(fileName).toString());
        }
    }

    private static int aggregateXMLFileMetrics(Document doc, HashMap aggregated)
    {
        NodeList classes = doc.getElementsByTagName("Class");
        int numClasses = classes.getLength();
        System.out.println((new StringBuilder()).append("NumClasses for this document are").append(numClasses).toString());
        NodeList metrics = doc.getElementsByTagName("Metric");
        for(int s = 0; s < metrics.getLength(); s++)
        {
            Node metricNode = metrics.item(s);
            if(metricNode.getNodeType() != 1)
                continue;
            Element metricElement = (Element)metricNode;
            NodeList metricName = metricElement.getElementsByTagName("MetricName");
            Element name = (Element)metricName.item(0);
            NodeList textFNList = name.getChildNodes();
            String tempName = textFNList.item(0).getNodeValue().trim();
            Object tempObj = aggregated.get(tempName);
            if(tempObj == null)
                continue;
            NodeList value = metricElement.getElementsByTagName("Value");
            Element name1 = (Element)value.item(0);
            NodeList textFNList1 = name1.getChildNodes();
            String valToPrint = textFNList1.item(0).getNodeValue().trim();
            boolean notInt = false;
            try
            {
                int temp = Integer.parseInt(valToPrint);
                if(tempObj instanceof Integer)
                {
                    Integer valSoFar = (Integer)tempObj;
                    aggregated.put(tempName, new Integer(valSoFar.intValue() + temp));
                } else
                if(tempObj instanceof Double)
                {
                    Double valSoFar = (Double)tempObj;
                    aggregated.put(tempName, new Double(valSoFar.doubleValue() + (double)temp));
                } else
                {
                    throw new RuntimeException("\n\nobject type not found");
                }
            }
            catch(Exception e)
            {
                notInt = true;
            }
            if(!notInt)
                continue;
            try
            {
                double temp = Double.parseDouble(valToPrint);
                if(tempObj instanceof Integer)
                {
                    Integer valSoFar = (Integer)tempObj;
                    aggregated.put(tempName, new Double((double)valSoFar.intValue() + temp));
                    continue;
                }
                if(tempObj instanceof Double)
                {
                    Double valSoFar = (Double)tempObj;
                    aggregated.put(tempName, new Double(valSoFar.doubleValue() + temp));
                } else
                {
                    throw new RuntimeException("\n\nobject type not found");
                }
            }
            catch(Exception e)
            {
                throw new RuntimeException("\n\n not an integer not a double unhandled!!!!");
            }
        }

        return numClasses;
    }

    private static void getClassMetrics(String fileName, Document doc, Vector columns)
    {
        String newClassName = fileName;
        if(newClassName.endsWith(".xml"))
            newClassName = newClassName.substring(0, newClassName.length() - 4);
        newClassName = (new StringBuilder()).append(newClassName).append(".tex").toString();
        System.out.println((new StringBuilder()).append("Creating tex file").append(newClassName).append(" from metrics info in file").append(fileName).toString());
        PrintWriter writerOut = openWriteFile(newClassName);
        printTexTableHeader(writerOut, "Classes", columns);
        ArrayList classNames = new ArrayList();
        HashMap classData = new HashMap();
        NodeList classes = doc.getElementsByTagName("Class");
        for(int cl = 0; cl < classes.getLength(); cl++)
        {
            Node classNode = classes.item(cl);
            if(classNode.getNodeType() != 1)
                continue;
            Element classElement = (Element)classNode;
            NodeList classNameNodeList = classElement.getElementsByTagName("ClassName");
            Element classNameElement = (Element)classNameNodeList.item(0);
            NodeList classNameTextFNList = classNameElement.getChildNodes();
            String className = classNameTextFNList.item(0).getNodeValue().trim();
            className = className.replace('_', '-');
            if(className.length() > 15)
            {
                className = className.substring(0, 15);
                classNames.add(className);
            } else
            {
                classNames.add(className);
            }
            System.out.print((new StringBuilder()).append("\nclassName ").append(className).toString());
            String data = "   ";
            NodeList metrics = classElement.getElementsByTagName("Metric");
            int columnIndex = 0;
            for(int s = 0; s < metrics.getLength() && columnIndex < columns.size(); s++)
            {
                Node metricNode = metrics.item(s);
                if(metricNode.getNodeType() != 1)
                    continue;
                Element metricElement = (Element)metricNode;
                NodeList metricName = metricElement.getElementsByTagName("MetricName");
                Element name = (Element)metricName.item(0);
                NodeList textFNList = name.getChildNodes();
                String tempName = textFNList.item(0).getNodeValue().trim();
                if(!tempName.equals(columns.elementAt(columnIndex)))
                    continue;
                NodeList value = metricElement.getElementsByTagName("Value");
                Element name1 = (Element)value.item(0);
                NodeList textFNList1 = name1.getChildNodes();
                String valToPrint = textFNList1.item(0).getNodeValue().trim();
                System.out.print((new StringBuilder()).append(" ").append(valToPrint).toString());
                data = (new StringBuilder()).append(data).append("&").append(valToPrint).toString();
                columnIndex++;
                if(columns.size() > columnIndex)
                    data = (new StringBuilder()).append(data).append("   ").toString();
                else
                    data = (new StringBuilder()).append(data).append("\\\\").toString();
            }

            classData.put(className, data);
        }

        Collections.sort(classNames);
        String data;
        for(Iterator tempIt = classNames.iterator(); tempIt.hasNext(); writerOut.println(data))
        {
            String className = (String)tempIt.next();
            data = (String)classData.get(className);
            writerOut.print(className);
        }

        printTexTableFooter(writerOut, fileName);
        closeWriteFile(writerOut, metricListFileName);
    }

    private static void printTexTableFooter(PrintWriter out, String tableCaption)
    {
        out.println("");
        out.println("\\hline");
        out.println("\\end{tabular}");
        out.println((new StringBuilder()).append("\\caption{ ...").append(tableCaption).append("..... }").toString());
        out.println("\\end{table}");
    }

    private static void printCSVHeader(PrintWriter out)
    {
        out.println(",Original,JBCO-enabled,JBCO-disabled,klassmaster-enabled,klassmaster-disabled");
    }

    private static void printTexTableHeader(PrintWriter out, String rowHeading, Vector columns)
    {
        out.println("\\begin{table}[hbtp]");
        out.print("\\begin{tabular}{");
        for(int i = 0; i <= columns.size(); i++)
            out.print("|l");

        out.println("|}");
        out.println("\\hline");
        out.print((new StringBuilder()).append(rowHeading).append("   ").toString());
        Iterator it = columns.iterator();
        do
        {
            if(!it.hasNext())
                break;
            out.print((new StringBuilder()).append("&").append((String)it.next()).toString());
            if(it.hasNext())
                out.print("   ");
        } while(true);
        out.println("\\\\");
        out.println("\\hline");
    }

    private static final int CLASSNAMESIZE = 15;
    private static final int CLASS = 0;
    private static final int BENCHMARK = 1;
    private static String metricListFileName = null;
    private static final ArrayList xmlFileList = new ArrayList();
    private static int aggregationMechanism = -1;
    private static OutputStream streamOut;
    private static PrintWriter bench;
    private static final boolean CSV = true;
    private static final boolean decompiler = false;

}
