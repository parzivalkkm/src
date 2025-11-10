// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointsOfInterestGenerator.java

package org.graphstream.algorithm.generator;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.graphstream.graph.Graph;
import org.graphstream.graph.implementations.DefaultGraph;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class PointsOfInterestGenerator extends BaseGenerator
{
    public static final class Parameter extends Enum
    {

        public static Parameter[] values()
        {
            return (Parameter[])$VALUES.clone();
        }

        public static Parameter valueOf(String name)
        {
            return (Parameter)Enum.valueOf(org/graphstream/algorithm/generator/PointsOfInterestGenerator$Parameter, name);
        }

        public static final Parameter INITIAL_PEOPLE_COUNT;
        public static final Parameter ADD_PEOPLE_PROBABILITY;
        public static final Parameter DEL_PEOPLE_PROBABILITY;
        public static final Parameter INITIAL_POINT_OF_INTEREST_COUNT;
        public static final Parameter AVERAGE_POINTS_OF_INTEREST_COUNT;
        public static final Parameter ADD_POINT_OF_INTEREST_PROBABILITY;
        public static final Parameter DEL_POINT_OF_INTEREST_PROBABILITY;
        public static final Parameter HAVE_INTEREST_PROBABILITY;
        public static final Parameter LOST_INTEREST_PROBABILITY;
        public static final Parameter LINKS_NEEDED_TO_CREATE_EDGE;
        public static final Parameter LINK_PROBABILITY;
        private static final Parameter $VALUES[];

        static 
        {
            INITIAL_PEOPLE_COUNT = new Parameter("INITIAL_PEOPLE_COUNT", 0);
            ADD_PEOPLE_PROBABILITY = new Parameter("ADD_PEOPLE_PROBABILITY", 1);
            DEL_PEOPLE_PROBABILITY = new Parameter("DEL_PEOPLE_PROBABILITY", 2);
            INITIAL_POINT_OF_INTEREST_COUNT = new Parameter("INITIAL_POINT_OF_INTEREST_COUNT", 3);
            AVERAGE_POINTS_OF_INTEREST_COUNT = new Parameter("AVERAGE_POINTS_OF_INTEREST_COUNT", 4);
            ADD_POINT_OF_INTEREST_PROBABILITY = new Parameter("ADD_POINT_OF_INTEREST_PROBABILITY", 5);
            DEL_POINT_OF_INTEREST_PROBABILITY = new Parameter("DEL_POINT_OF_INTEREST_PROBABILITY", 6);
            HAVE_INTEREST_PROBABILITY = new Parameter("HAVE_INTEREST_PROBABILITY", 7);
            LOST_INTEREST_PROBABILITY = new Parameter("LOST_INTEREST_PROBABILITY", 8);
            LINKS_NEEDED_TO_CREATE_EDGE = new Parameter("LINKS_NEEDED_TO_CREATE_EDGE", 9);
            LINK_PROBABILITY = new Parameter("LINK_PROBABILITY", 10);
            $VALUES = (new Parameter[] {
                INITIAL_PEOPLE_COUNT, ADD_PEOPLE_PROBABILITY, DEL_PEOPLE_PROBABILITY, INITIAL_POINT_OF_INTEREST_COUNT, AVERAGE_POINTS_OF_INTEREST_COUNT, ADD_POINT_OF_INTEREST_PROBABILITY, DEL_POINT_OF_INTEREST_PROBABILITY, HAVE_INTEREST_PROBABILITY, LOST_INTEREST_PROBABILITY, LINKS_NEEDED_TO_CREATE_EDGE, 
                LINK_PROBABILITY
            });
        }

        private Parameter(String s, int i)
        {
            super(s, i);
        }
    }

    protected class Addict
    {

        void step()
        {
            Collections.shuffle(PointsOfInterestGenerator.this.pointsOfInterest, random);
            Iterator i$ = PointsOfInterestGenerator.this.pointsOfInterest.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                PointOfInterest poi = (PointOfInterest)i$.next();
                if(pointsOfInterest.contains(poi))
                {
                    if(random.nextFloat() < lostInterestProbability)
                        poi.delAddict(this);
                } else
                {
                    double p = Math.atan((20D * (double)Math.min(pointsOfInterest.size(), averagePointsOfInterestCount)) / (double)averagePointsOfInterestCount - 10D);
                    p = (p - Math.atan(-10D)) / (Math.atan(10D) - Math.atan(-10D));
                    if((double)random.nextFloat() < (double)haveInterestProbability * (1.0D - p))
                        poi.newAddict(this);
                }
            } while(true);
        }

        void link(Addict a)
        {
            AddictNeighbor an;
            if(!neighbor.containsKey(a))
            {
                an = new AddictNeighbor();
                neighbor.put(a, an);
                a.neighbor.put(this, an);
            }
            an = (AddictNeighbor)neighbor.get(a);
            if(an.incrementAndGet() >= linksNeededToCreateEdge && !an.connected && random.nextDouble() < Math.pow(linkProbability, 1.0D / (double)((an.counter.get() - linksNeededToCreateEdge) + 1)))
            {
                an.connected = true;
                addEdge(PointsOfInterestGenerator.getEdgeId(id, a.id), id, a.id);
            }
        }

        void unlink(Addict a)
        {
            if(neighbor.containsKey(a) && ((AddictNeighbor)neighbor.get(a)).decrementAndGet() < linksNeededToCreateEdge)
            {
                neighbor.remove(a);
                a.neighbor.remove(this);
                delEdge(PointsOfInterestGenerator.getEdgeId(id, a.id));
            }
        }

        void fullUnlink()
        {
            Addict a;
            for(Iterator i$ = neighbor.keySet().iterator(); i$.hasNext(); delEdge(PointsOfInterestGenerator.getEdgeId(id, a.id)))
            {
                a = (Addict)i$.next();
                a.neighbor.remove(this);
            }

            neighbor.clear();
        }

        String id;
        LinkedList pointsOfInterest;
        Map neighbor;
        final PointsOfInterestGenerator this$0;

        Addict(String id)
        {
            this$0 = PointsOfInterestGenerator.this;
            super();
            this.id = id;
            pointsOfInterest = new LinkedList();
            neighbor = new HashMap();
        }
    }

    protected static class AddictNeighbor
    {

        int incrementAndGet()
        {
            return counter.incrementAndGet();
        }

        int decrementAndGet()
        {
            return counter.decrementAndGet();
        }

        boolean isConnected()
        {
            return connected;
        }

        AtomicInteger counter;
        boolean connected;

        public AddictNeighbor()
        {
            counter = new AtomicInteger(0);
            connected = false;
        }

        public AddictNeighbor(AtomicInteger i)
        {
            counter = i;
            connected = false;
        }
    }

    protected class PointOfInterest
    {

        void newAddict(Addict addictA)
        {
            if(!addict.contains(addictA))
            {
                Addict addictB;
                for(Iterator i$ = addict.iterator(); i$.hasNext(); addictA.link(addictB))
                    addictB = (Addict)i$.next();

                addict.add(addictA);
                addictA.pointsOfInterest.add(this);
            }
        }

        void delAddict(Addict addictA)
        {
            if(addict.contains(addictA))
            {
                addict.remove(addictA);
                addictA.pointsOfInterest.remove(this);
                Addict addictB;
                for(Iterator i$ = addict.iterator(); i$.hasNext(); addictA.unlink(addictB))
                    addictB = (Addict)i$.next();

            }
        }

        boolean isAddict(Addict a)
        {
            return addict.contains(a);
        }

        Set addict;
        final PointsOfInterestGenerator this$0;

        PointOfInterest()
        {
            this$0 = PointsOfInterestGenerator.this;
            super();
            addict = new HashSet();
        }
    }


    protected static String getEdgeId(String nodeA, String nodeB)
    {
        return nodeA.compareTo(nodeB) >= 0 ? String.format("%s---%s", new Object[] {
            nodeB, nodeA
        }) : String.format("%s---%s", new Object[] {
            nodeA, nodeB
        });
    }

    public PointsOfInterestGenerator()
    {
        setUseInternalGraph(false);
        initialPeopleCount = 500;
        addPeopleProbability = delPeopleProbability = 0.001F;
        haveInterestProbability = 0.001F;
        lostInterestProbability = 0.005F;
        initialPointOfInterestCount = 15;
        addPointOfInterestProbability = delPointOfInterestProbability = 0.001F;
        linkProbability = 0.3F;
        averagePointsOfInterestCount = 3F;
        linksNeededToCreateEdge = 2;
        addicts = new LinkedList();
        pointsOfInterest = new LinkedList();
        currentStep = 0L;
    }

    public void setParameter(Parameter p, Object value)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter = new int[Parameter.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.INITIAL_PEOPLE_COUNT.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.ADD_PEOPLE_PROBABILITY.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.DEL_PEOPLE_PROBABILITY.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.INITIAL_POINT_OF_INTEREST_COUNT.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.AVERAGE_POINTS_OF_INTEREST_COUNT.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.ADD_POINT_OF_INTEREST_PROBABILITY.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.DEL_POINT_OF_INTEREST_PROBABILITY.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.HAVE_INTEREST_PROBABILITY.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.LOST_INTEREST_PROBABILITY.ordinal()] = 9;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.LINKS_NEEDED_TO_CREATE_EDGE.ordinal()] = 10;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$generator$PointsOfInterestGenerator$Parameter[Parameter.LINK_PROBABILITY.ordinal()] = 11;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.generator.PointsOfInterestGenerator.Parameter[p.ordinal()])
        {
        case 1: // '\001'
            initialPeopleCount = ((Integer)value).intValue();
            break;

        case 2: // '\002'
            addPeopleProbability = ((Float)value).floatValue();
            break;

        case 3: // '\003'
            delPeopleProbability = ((Float)value).floatValue();
            break;

        case 4: // '\004'
            initialPointOfInterestCount = ((Integer)value).intValue();
            break;

        case 5: // '\005'
            averagePointsOfInterestCount = ((Float)value).floatValue();
            break;

        case 6: // '\006'
            addPointOfInterestProbability = ((Float)value).floatValue();
            break;

        case 7: // '\007'
            delPointOfInterestProbability = ((Float)value).floatValue();
            break;

        case 8: // '\b'
            haveInterestProbability = ((Float)value).floatValue();
            break;

        case 9: // '\t'
            lostInterestProbability = ((Float)value).floatValue();
            break;

        case 10: // '\n'
            linksNeededToCreateEdge = ((Integer)value).intValue();
            break;

        case 11: // '\013'
            linkProbability = ((Number)value).floatValue();
            break;
        }
    }

    public void begin()
    {
        pointsOfInterest.clear();
        for(int i = 0; i < initialPointOfInterestCount; i++)
            addPointOfInterest();

        for(int i = 0; i < initialPeopleCount; i++)
            addAddict();

    }

    public boolean nextEvents()
    {
        sendStepBegins(sourceId, currentStep++);
        if(random.nextDouble() < (double)delPeopleProbability)
            killSomeone();
        if(random.nextDouble() < (double)addPeopleProbability)
            addAddict();
        if(random.nextDouble() < (double)delPointOfInterestProbability)
            removeRandomPointOfInterest();
        if(random.nextDouble() < (double)addPointOfInterestProbability)
            addPointOfInterest();
        Addict a;
        for(Iterator i$ = addicts.iterator(); i$.hasNext(); a.step())
            a = (Addict)i$.next();

        return true;
    }

    public void end()
    {
        super.end();
    }

    protected void addPointOfInterest()
    {
        pointsOfInterest.add(new PointOfInterest());
    }

    protected void removePointOfInterest(PointOfInterest poi)
    {
        pointsOfInterest.remove(poi);
        Addict a;
        for(Iterator i$ = poi.addict.iterator(); i$.hasNext(); poi.delAddict(a))
            a = (Addict)i$.next();

    }

    protected void removeRandomPointOfInterest()
    {
        pointsOfInterest.remove(random.nextInt(pointsOfInterest.size()));
    }

    protected void addAddict()
    {
        Addict a = new Addict(String.format("%08x", new Object[] {
            Long.valueOf(currentId++)
        }));
        addicts.add(a);
        addNode(a.id);
    }

    protected void killAddict(Addict a)
    {
        for(; a.pointsOfInterest.size() > 0; ((PointOfInterest)a.pointsOfInterest.peek()).delAddict(a));
        a.fullUnlink();
        addicts.remove(a);
        delNode(a.id);
        a.id = null;
        a.pointsOfInterest.clear();
        a.pointsOfInterest = null;
    }

    protected void killSomeone()
    {
        killAddict((Addict)addicts.get(random.nextInt(addicts.size())));
    }

    public static transient void main(String args[])
    {
        PointsOfInterestGenerator gen = new PointsOfInterestGenerator();
        gen.setParameter(Parameter.INITIAL_PEOPLE_COUNT, Integer.valueOf(300));
        gen.setParameter(Parameter.ADD_PEOPLE_PROBABILITY, Float.valueOf(0.01F));
        gen.setParameter(Parameter.DEL_PEOPLE_PROBABILITY, Float.valueOf(0.01F));
        gen.setParameter(Parameter.INITIAL_POINT_OF_INTEREST_COUNT, Integer.valueOf(30));
        gen.setParameter(Parameter.AVERAGE_POINTS_OF_INTEREST_COUNT, Float.valueOf(5F));
        gen.setParameter(Parameter.ADD_POINT_OF_INTEREST_PROBABILITY, Float.valueOf(0.0F));
        gen.setParameter(Parameter.DEL_POINT_OF_INTEREST_PROBABILITY, Float.valueOf(0.0F));
        gen.setParameter(Parameter.HAVE_INTEREST_PROBABILITY, Float.valueOf(0.1F));
        gen.setParameter(Parameter.LOST_INTEREST_PROBABILITY, Float.valueOf(0.001F));
        gen.setParameter(Parameter.LINKS_NEEDED_TO_CREATE_EDGE, Integer.valueOf(2));
        gen.setParameter(Parameter.LINK_PROBABILITY, Float.valueOf(0.05F));
        Graph g = new DefaultGraph("theGraph");
        gen.addSink(g);
        String stylesheet = "graph {   fill-color: white;  padding: 50px;}node {   fill-color: black;}edge {  fill-color: black;}";
        g.addAttribute("ui.stylesheet", new Object[] {
            stylesheet
        });
        g.addAttribute("ui.quality", new Object[0]);
        g.display();
        gen.begin();
        do
        {
            gen.nextEvents();
            try
            {
                Thread.sleep(60L);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        } while(true);
    }

    protected int initialPeopleCount;
    protected float addPeopleProbability;
    protected float delPeopleProbability;
    protected float haveInterestProbability;
    protected float lostInterestProbability;
    protected int initialPointOfInterestCount;
    protected float addPointOfInterestProbability;
    protected float delPointOfInterestProbability;
    protected float averagePointsOfInterestCount;
    protected int linksNeededToCreateEdge;
    protected float linkProbability;
    protected LinkedList addicts;
    protected LinkedList pointsOfInterest;
    private long currentId;
    private long currentStep;
}
