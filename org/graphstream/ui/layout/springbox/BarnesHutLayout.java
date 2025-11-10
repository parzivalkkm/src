// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BarnesHutLayout.java

package org.graphstream.ui.layout.springbox;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;
import java.util.logging.Logger;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.sync.SinkTime;
import org.graphstream.stream.sync.SourceTime;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphPosLengthUtils;
import org.graphstream.ui.layout.Layout;
import org.miv.pherd.ParticleBox;
import org.miv.pherd.ParticleBoxListener;
import org.miv.pherd.ntree.Anchor;
import org.miv.pherd.ntree.Cell;
import org.miv.pherd.ntree.CellSpace;
import org.miv.pherd.ntree.NTree;
import org.miv.pherd.ntree.OctreeCellSpace;
import org.miv.pherd.ntree.QuadtreeCellSpace;

// Referenced classes of package org.graphstream.ui.layout.springbox:
//            Energies, GraphCellData, NodeParticle, EdgeSpring

public abstract class BarnesHutLayout extends SourceBase
    implements Layout, ParticleBoxListener
{

    public BarnesHutLayout()
    {
        this(false);
    }

    public BarnesHutLayout(boolean is3D)
    {
        this(is3D, new Random(System.currentTimeMillis()));
    }

    public BarnesHutLayout(boolean is3D, Random randomNumberGenerator)
    {
        edges = new HashMap();
        lastElementCount = 0;
        lo = new Point3(0.0D, 0.0D, 0.0D);
        hi = new Point3(1.0D, 1.0D, 1.0D);
        center = new Point3(0.5D, 0.5D, 0.5D);
        energies = new Energies();
        force = 1.0D;
        viewZone = 5D;
        theta = 0.69999998807907104D;
        quality = 1.0D;
        nodesPerCell = 10;
        area = 1.0D;
        stabilizationLimit = 0.90000000000000002D;
        this.is3D = false;
        gravity = 0.0D;
        sendNodeInfos = false;
        outputStats = false;
        outputNodeStats = false;
        sendMoveEventsEvery = 1;
        this.is3D = is3D;
        random = randomNumberGenerator;
        CellSpace space;
        if(is3D)
            space = new OctreeCellSpace(new Anchor(-1D, -1D, -1D), new Anchor(1.0D, 1.0D, 1.0D));
        else
            space = new QuadtreeCellSpace(new Anchor(-1D, -1D, -0.0099999997764825821D), new Anchor(1.0D, 1.0D, 0.0099999997764825821D));
        nodes = new ParticleBox(nodesPerCell, space, new GraphCellData());
        nodes.addParticleBoxListener(this);
        setQuality(quality);
        sinkTime = new SinkTime();
        sourceTime.setSinkTime(sinkTime);
    }

    public Point3 getLowPoint()
    {
        org.miv.pherd.geom.Point3 p = nodes.getNTree().getLowestPoint();
        lo.set(p.x, p.y, p.z);
        return lo;
    }

    public Point3 getHiPoint()
    {
        org.miv.pherd.geom.Point3 p = nodes.getNTree().getHighestPoint();
        hi.set(p.x, p.y, p.z);
        return hi;
    }

    public double randomXInsideBounds()
    {
        org.miv.pherd.geom.Point3 c = ((GraphCellData)nodes.getNTree().getRootCell().getData()).center;
        return c.x + (random.nextDouble() * 2D - 1.0D);
    }

    public double randomYInsideBounds()
    {
        org.miv.pherd.geom.Point3 c = ((GraphCellData)nodes.getNTree().getRootCell().getData()).center;
        return c.y + (random.nextDouble() * 2D - 1.0D);
    }

    public double randomZInsideBounds()
    {
        org.miv.pherd.geom.Point3 c = ((GraphCellData)nodes.getNTree().getRootCell().getData()).center;
        return c.z + (random.nextDouble() * 2D - 1.0D);
    }

    public Point3 getCenterPoint()
    {
        return center;
    }

    public double getGravityFactor()
    {
        return gravity;
    }

    public void setGravityFactor(double value)
    {
        gravity = value;
    }

    public ParticleBox getSpatialIndex()
    {
        return nodes;
    }

    public long getLastStepTime()
    {
        return lastStepTime;
    }

    public abstract String getLayoutAlgorithmName();

    public int getNodeMovedCount()
    {
        return nodeMoveCount;
    }

    public double getStabilization()
    {
        if(lastElementCount == nodes.getParticleCount() + edges.size() && time > energies.getBufferSize())
        {
            return energies.getStabilization();
        } else
        {
            lastElementCount = nodes.getParticleCount() + edges.size();
            return 0.0D;
        }
    }

    public double getStabilizationLimit()
    {
        return stabilizationLimit;
    }

    public int getSteps()
    {
        return time;
    }

    public double getQuality()
    {
        return quality;
    }

    public boolean is3D()
    {
        return is3D;
    }

    public double getForce()
    {
        return force;
    }

    public Random getRandom()
    {
        return random;
    }

    public Energies getEnergies()
    {
        return energies;
    }

    public double getBarnesHutTheta()
    {
        return theta;
    }

    public double getViewZone()
    {
        return viewZone;
    }

    public void setSendNodeInfos(boolean on)
    {
        sendNodeInfos = on;
    }

    public void setBarnesHutTheta(double theta)
    {
        if(theta > 0.0D && theta < 1.0D)
            this.theta = theta;
    }

    public void setForce(double value)
    {
        force = value;
    }

    public void setStabilizationLimit(double value)
    {
        stabilizationLimit = value;
    }

    public void setQuality(double qualityLevel)
    {
        if(qualityLevel > 1.0D)
            qualityLevel = 1.0D;
        else
        if(qualityLevel < 0.0D)
            qualityLevel = 0.0D;
        quality = qualityLevel;
    }

    public void clear()
    {
        energies.clearEnergies();
        nodes.removeAllParticles();
        edges.clear();
        nodeMoveCount = 0;
        lastStepTime = 0L;
    }

    public void compute()
    {
        computeArea();
        maxMoveLength = 4.9406564584124654E-324D;
        long t1 = System.currentTimeMillis();
        nodeMoveCount = 0;
        avgLength = 0.0D;
        nodes.step();
        if(nodeMoveCount > 0)
            avgLength /= nodeMoveCount;
        getLowPoint();
        getHiPoint();
        center.set(lo.x + (hi.x - lo.x) / 2D, lo.y + (hi.y - lo.y) / 2D, lo.z + (hi.z - lo.z) / 2D);
        energies.storeEnergy();
        printStats();
        time++;
        lastStepTime = System.currentTimeMillis() - t1;
    }

    protected void printStats()
    {
        if(outputStats)
        {
            if(statsOut == null)
                try
                {
                    statsOut = new PrintStream("springBox.dat");
                    statsOut.printf("# stabilization nodeMoveCount energy energyDiff maxMoveLength avgLength area%n", new Object[0]);
                    statsOut.flush();
                }
                catch(FileNotFoundException e)
                {
                    e.printStackTrace();
                }
            if(statsOut != null)
            {
                double energyDiff = energies.getEnergy() - energies.getPreviousEnergyValue(30);
                statsOut.printf(Locale.US, "%f %d %f %f %f %f%n", new Object[] {
                    Double.valueOf(getStabilization()), Integer.valueOf(nodeMoveCount), Double.valueOf(energies.getEnergy()), Double.valueOf(energyDiff), Double.valueOf(maxMoveLength), Double.valueOf(avgLength), Double.valueOf(area)
                });
                statsOut.flush();
            }
        }
    }

    protected void computeArea()
    {
        area = getHiPoint().distance(getLowPoint());
    }

    public void shake()
    {
        energies.clearEnergies();
    }

    protected NodeParticle addNode(String sourceId, String id)
    {
        NodeParticle np = newNodeParticle(id);
        nodes.addParticle(np);
        return np;
    }

    public void moveNode(String id, double x, double y, double z)
    {
        NodeParticle node = (NodeParticle)nodes.getParticle(id);
        if(node != null)
        {
            node.moveTo(x, y, z);
            energies.clearEnergies();
        }
    }

    public void freezeNode(String id, boolean on)
    {
        NodeParticle node = (NodeParticle)nodes.getParticle(id);
        if(node != null)
            node.frozen = on;
    }

    protected void setNodeWeight(String id, double weight)
    {
        NodeParticle node = (NodeParticle)nodes.getParticle(id);
        if(node != null)
            node.setWeight(weight);
    }

    protected void removeNode(String sourceId, String id)
    {
        NodeParticle node = (NodeParticle)nodes.removeParticle(id);
        if(node != null)
            node.removeNeighborEdges();
        else
            logger.warning(String.format("layout %s: cannot remove non existing node %s%n", new Object[] {
                getLayoutAlgorithmName(), id
            }));
    }

    protected void addEdge(String sourceId, String id, String from, String to, boolean directed)
    {
        NodeParticle n0 = (NodeParticle)nodes.getParticle(from);
        NodeParticle n1 = (NodeParticle)nodes.getParticle(to);
        if(n0 != null && n1 != null)
        {
            EdgeSpring e = new EdgeSpring(id, n0, n1);
            EdgeSpring o = (EdgeSpring)edges.put(id, e);
            if(o != null)
            {
                logger.warning(String.format("layout %s: edge '%s' already exists.", new Object[] {
                    getLayoutAlgorithmName(), id
                }));
            } else
            {
                n0.registerEdge(e);
                n1.registerEdge(e);
            }
            chooseNodePosition(n0, n1);
        } else
        {
            if(n0 == null)
                logger.warning(String.format("layout %s: node '%s' does not exist, cannot create edge %s.", new Object[] {
                    getLayoutAlgorithmName(), from, id
                }));
            if(n1 == null)
                logger.warning(String.format("layout %s: node '%s' does not exist, cannot create edge %s.", new Object[] {
                    getLayoutAlgorithmName(), to, id
                }));
        }
    }

    protected abstract void chooseNodePosition(NodeParticle nodeparticle, NodeParticle nodeparticle1);

    protected void addEdgeBreakPoint(String edgeId, int points)
    {
        logger.warning(String.format("layout %s: edge break points are not handled yet.", new Object[] {
            getLayoutAlgorithmName()
        }));
    }

    protected void ignoreEdge(String edgeId, boolean on)
    {
        EdgeSpring edge = (EdgeSpring)edges.get(edgeId);
        if(edge != null)
            edge.ignored = on;
    }

    protected void setEdgeWeight(String id, double weight)
    {
        EdgeSpring edge = (EdgeSpring)edges.get(id);
        if(edge != null)
            edge.weight = weight;
    }

    protected void removeEdge(String sourceId, String id)
    {
        EdgeSpring e = (EdgeSpring)edges.remove(id);
        if(e != null)
        {
            e.node0.unregisterEdge(e);
            e.node1.unregisterEdge(e);
        } else
        {
            logger.warning(String.format("layout %s: cannot remove non existing edge %s%n", new Object[] {
                getLayoutAlgorithmName(), id
            }));
        }
    }

    public void particleAdded(Object obj, double d, double d1, double d2, 
            Object obj1)
    {
    }

    public void particleAdded(Object obj, double d, double d1, double d2)
    {
    }

    public void particleMarked(Object obj, Object obj1)
    {
    }

    public void particleMoved(Object id, double x, double y, double z)
    {
        if(time % sendMoveEventsEvery == 0)
        {
            Object xyz[] = new Object[3];
            xyz[0] = Double.valueOf(x);
            xyz[1] = Double.valueOf(y);
            xyz[2] = Double.valueOf(z);
            sendNodeAttributeChanged(sourceId, (String)id, "xyz", ((Object) (xyz)), ((Object) (xyz)));
        }
    }

    public void particleRemoved(Object obj)
    {
    }

    public void stepFinished(int i)
    {
    }

    public void particleAttributeChanged(Object obj, String s, Object obj1, boolean flag)
    {
    }

    public void edgeAdded(String graphId, long time, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            addEdge(graphId, edgeId, fromNodeId, toNodeId, directed);
            sendEdgeAdded(graphId, time, edgeId, fromNodeId, toNodeId, directed);
        }
    }

    public void nodeAdded(String graphId, long time, String nodeId)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            NodeParticle np = addNode(graphId, nodeId);
            sendNodeAdded(graphId, time, nodeId);
        }
    }

    public void edgeRemoved(String graphId, long time, String edgeId)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            removeEdge(graphId, edgeId);
            sendEdgeRemoved(graphId, time, edgeId);
        }
    }

    public void nodeRemoved(String graphId, long time, String nodeId)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            removeNode(graphId, nodeId);
            sendNodeRemoved(graphId, time, nodeId);
        }
    }

    public void graphCleared(String graphId, long time)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            clear();
            sendGraphCleared(graphId, time);
        }
    }

    public void stepBegins(String graphId, long time, double step)
    {
        if(sinkTime.isNewEvent(graphId, time))
            sendStepBegins(graphId, time, step);
    }

    public void graphAttributeAdded(String graphId, long time, String attribute, Object value)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            graphAttributeChanged_(graphId, attribute, null, value);
            sendGraphAttributeAdded(graphId, time, attribute, value);
        }
    }

    public void graphAttributeChanged(String graphId, long time, String attribute, Object oldValue, Object newValue)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            graphAttributeChanged_(graphId, attribute, oldValue, newValue);
            sendGraphAttributeChanged(graphId, time, attribute, oldValue, newValue);
        }
    }

    protected void graphAttributeChanged_(String graphId, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals("layout.force"))
        {
            if(newValue instanceof Number)
                setForce(((Number)newValue).doubleValue());
            energies.clearEnergies();
        } else
        if(attribute.equals("layout.quality"))
        {
            if(newValue instanceof Number)
            {
                int q = ((Number)newValue).intValue();
                q = q <= 4 ? q : 4;
                q = q >= 0 ? q : 0;
                setQuality(q);
                logger.fine(String.format("layout.%s.quality: %d.", new Object[] {
                    getLayoutAlgorithmName(), Integer.valueOf(q)
                }));
            }
            energies.clearEnergies();
        } else
        if(attribute.equals("layout.gravity"))
        {
            if(newValue instanceof Number)
            {
                double value = ((Number)newValue).doubleValue();
                setGravityFactor(value);
                logger.fine(String.format("layout.%s.gravity: %f.", new Object[] {
                    getLayoutAlgorithmName(), Double.valueOf(value)
                }));
            }
        } else
        if(attribute.equals("layout.exact-zone"))
        {
            if(newValue instanceof Number)
            {
                double factor = ((Number)newValue).doubleValue();
                factor = factor <= 1.0D ? factor : 1.0D;
                factor = factor >= 0.0D ? factor : 0.0D;
                viewZone = factor;
                logger.fine(String.format("layout.%s.exact-zone: %f of [0..1]%n", new Object[] {
                    getLayoutAlgorithmName(), Double.valueOf(viewZone)
                }));
                energies.clearEnergies();
            }
        } else
        if(attribute.equals("layout.output-stats"))
        {
            if(newValue == null)
                outputStats = false;
            else
                outputStats = true;
            logger.fine(String.format("layout.%s.output-stats: %b%n", new Object[] {
                getLayoutAlgorithmName(), Boolean.valueOf(outputStats)
            }));
        } else
        if(attribute.equals("layout.stabilization-limit") && (newValue instanceof Number))
        {
            stabilizationLimit = ((Number)newValue).doubleValue();
            if(stabilizationLimit > 1.0D)
                stabilizationLimit = 1.0D;
            else
            if(stabilizationLimit < 0.0D)
                stabilizationLimit = 0.0D;
            energies.clearEnergies();
        }
    }

    public void graphAttributeRemoved(String graphId, long time, String attribute)
    {
        if(sinkTime.isNewEvent(graphId, time))
            sendGraphAttributeRemoved(graphId, time, attribute);
    }

    public void nodeAttributeAdded(String graphId, long time, String nodeId, String attribute, Object value)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            nodeAttributeChanged_(graphId, nodeId, attribute, null, value);
            sendNodeAttributeAdded(graphId, time, nodeId, attribute, value);
        }
    }

    public void nodeAttributeChanged(String graphId, long time, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            nodeAttributeChanged_(graphId, nodeId, attribute, oldValue, newValue);
            sendNodeAttributeChanged(graphId, time, nodeId, attribute, oldValue, newValue);
        }
    }

    protected void nodeAttributeChanged_(String graphId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals("layout.weight"))
        {
            if(newValue instanceof Number)
                setNodeWeight(nodeId, ((Number)newValue).doubleValue());
            else
            if(newValue == null)
                setNodeWeight(nodeId, 1.0D);
            energies.clearEnergies();
        } else
        if(attribute.equals("layout.frozen"))
            freezeNode(nodeId, newValue != null);
        else
        if(attribute.equals("xyz") || attribute.equals("xy"))
        {
            double xyz[] = new double[3];
            GraphPosLengthUtils.positionFromObject(newValue, xyz);
            moveNode(nodeId, xyz[0], xyz[1], xyz[2]);
        } else
        if(attribute.equals("x") && (newValue instanceof Number))
        {
            NodeParticle node = (NodeParticle)nodes.getParticle(nodeId);
            if(node != null)
                moveNode(nodeId, ((Number)newValue).doubleValue(), node.getPosition().y, node.getPosition().z);
        } else
        if(attribute.equals("y") && (newValue instanceof Number))
        {
            NodeParticle node = (NodeParticle)nodes.getParticle(nodeId);
            if(node != null)
                moveNode(nodeId, node.getPosition().x, ((Number)newValue).doubleValue(), node.getPosition().z);
        }
    }

    public void nodeAttributeRemoved(String graphId, long time, String nodeId, String attribute)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            nodeAttributeChanged_(graphId, nodeId, attribute, null, null);
            sendNodeAttributeRemoved(graphId, time, nodeId, attribute);
        }
    }

    public void edgeAttributeAdded(String graphId, long time, String edgeId, String attribute, Object value)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            edgeAttributeChanged_(graphId, edgeId, attribute, null, value);
            sendEdgeAttributeAdded(graphId, time, edgeId, attribute, value);
        }
    }

    public void edgeAttributeChanged(String graphId, long time, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            edgeAttributeChanged_(graphId, edgeId, attribute, oldValue, newValue);
            sendEdgeAttributeChanged(graphId, time, edgeId, attribute, oldValue, newValue);
        }
    }

    protected void edgeAttributeChanged_(String graphId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(attribute.equals("layout.weight"))
        {
            if(newValue instanceof Number)
                setEdgeWeight(edgeId, ((Number)newValue).doubleValue());
            else
            if(newValue == null)
                setEdgeWeight(edgeId, 1.0D);
            energies.clearEnergies();
        } else
        if(attribute.equals("layout.ignored"))
        {
            if(newValue instanceof Boolean)
                ignoreEdge(edgeId, ((Boolean)newValue).booleanValue());
            energies.clearEnergies();
        }
    }

    public void edgeAttributeRemoved(String graphId, long time, String edgeId, String attribute)
    {
        if(sinkTime.isNewEvent(graphId, time))
        {
            edgeAttributeChanged_(graphId, edgeId, attribute, null, null);
            sendEdgeAttributeRemoved(attribute, time, edgeId, attribute);
        }
    }

    public abstract NodeParticle newNodeParticle(String s);

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/layout/springbox/BarnesHutLayout.getName());
    protected ParticleBox nodes;
    protected HashMap edges;
    protected int lastElementCount;
    protected Random random;
    protected Point3 lo;
    protected Point3 hi;
    protected Point3 center;
    protected PrintStream statsOut;
    protected Energies energies;
    protected double force;
    protected double viewZone;
    protected double theta;
    protected double quality;
    protected int nodesPerCell;
    protected double area;
    protected double stabilizationLimit;
    protected int time;
    protected long lastStepTime;
    protected double maxMoveLength;
    protected double avgLength;
    protected int nodeMoveCount;
    protected boolean is3D;
    protected double gravity;
    protected boolean sendNodeInfos;
    protected boolean outputStats;
    protected boolean outputNodeStats;
    protected int sendMoveEventsEvery;
    protected SinkTime sinkTime;

}
