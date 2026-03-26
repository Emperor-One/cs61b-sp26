import java.util.Map;

import edu.princeton.cs.algs4.StdRandom;

import java.awt.Color;

public class Particle {
    public static final int PLANT_LIFESPAN = 150;
    public static final int FLOWER_LIFESPAN = 75;
    public static final int FIRE_LIFESPAN = 10;
    public static final Map<ParticleFlavor, Integer> LIFESPANS =
            Map.of(ParticleFlavor.FLOWER, FLOWER_LIFESPAN,
                   ParticleFlavor.PLANT, PLANT_LIFESPAN,
                   ParticleFlavor.FIRE, FIRE_LIFESPAN);

    public ParticleFlavor flavor;
    public int lifespan;
    
    public Particle(ParticleFlavor flavor) {
        this.flavor = flavor;
        this.lifespan = LIFESPANS.getOrDefault(flavor, -1);
    }

    public Color color(){
        switch (this.flavor) {
            case ParticleFlavor.EMPTY:
                return Color.BLACK;
            case ParticleFlavor.SAND:
                return Color.YELLOW;
            case ParticleFlavor.BARRIER:
                return Color.GRAY;
            case ParticleFlavor.WATER:
                return Color.BLUE;
            case ParticleFlavor.FOUNTAIN:
                return Color.CYAN;
            case ParticleFlavor.PLANT:
                double ratio = (double) Math.max(0, Math.min(lifespan, PLANT_LIFESPAN)) / PLANT_LIFESPAN;
                int g = 120 + (int) Math.round((255 - 120) * ratio);
                return new Color(0, g, 0);
            case ParticleFlavor.FIRE:
                ratio = (double) Math.max(0, Math.min(lifespan, FIRE_LIFESPAN)) / FIRE_LIFESPAN;
                int r = (int) Math.round(255 * ratio);
                return new Color(r, 0, 0);
            case ParticleFlavor.FLOWER:
                ratio = (double) Math.max(0, Math.min(lifespan, FLOWER_LIFESPAN)) / FLOWER_LIFESPAN;
                r = 120 + (int) Math.round((255 - 120) * ratio);
                g = 70 + (int) Math.round((141 - 70) * ratio);
                int b = 80 + (int) Math.round((161 - 80) * ratio);
                return new Color(r, g, b);
            default:
                break;
        }
        return Color.BLACK;
    }

    public void moveInto(Particle other) {
        other.flavor = this.flavor;
        other.lifespan = this.lifespan;

        this.flavor = ParticleFlavor.EMPTY;
        this.lifespan = -1;
    }

    public void fall(Map<Direction, Particle> neighbors) {
        Particle particleBelow = neighbors.get(Direction.DOWN);

        if (particleBelow.flavor == ParticleFlavor.EMPTY) {
            this.moveInto(particleBelow);
        }
    }

    public void action(Map<Direction, Particle> neighbors) {
        if (this.flavor == ParticleFlavor.EMPTY) {
            return;
        }

        if (this.flavor != ParticleFlavor.BARRIER) {
            this.fall(neighbors);
        }

        if (this.flavor == ParticleFlavor.WATER) {
            this.flow(neighbors);
        }

        if (this.flavor == ParticleFlavor.FLOWER || this.flavor == ParticleFlavor.PLANT) {
            this.grow(neighbors);
        }

        if (this.flavor == ParticleFlavor.FIRE) {
            this.burn(neighbors);
        }
    }

    public void flow(Map<Direction, Particle> neighbors) {
        int randomAction = StdRandom.uniformInt(3);

        switch (randomAction) {
            case 0:
                return;
            case 1:
                Particle leftNeighbor = neighbors.get(Direction.LEFT);
                if (leftNeighbor.flavor == ParticleFlavor.EMPTY) {
                    this.moveInto(leftNeighbor);
                }
                return;
            case 2:
                Particle rightNeighbor = neighbors.get(Direction.RIGHT);
                if (rightNeighbor.flavor == ParticleFlavor.EMPTY) {
                    this.moveInto(rightNeighbor);
                }
                return;
            default:
                System.err.println("[-] [flow] Impossible case reached!");
                return;
        }
    }

    public void copy(Particle other) {
        other.flavor = this.flavor;
        other.lifespan = this.lifespan;
    }

    public void grow(Map<Direction, Particle> neighbors) {
        int randomAction = StdRandom.uniformInt(10);
        switch (randomAction) {
            case 0:
                Particle upNeighbor = neighbors.get(Direction.UP);
                if (upNeighbor.flavor == ParticleFlavor.EMPTY) {
                    this.copy(upNeighbor);
                }
                return;
            case 1:
                Particle leftNeighbor = neighbors.get(Direction.LEFT);
                if (leftNeighbor.flavor == ParticleFlavor.EMPTY) {
                    this.copy(leftNeighbor);
                }
                return;
            case 2:
                Particle rightNeighbor = neighbors.get(Direction.RIGHT);
                if (rightNeighbor.flavor == ParticleFlavor.EMPTY) {
                    this.copy(rightNeighbor);
                }
                return;
            default:
                return;
        }
    }

    public void decrementLifespan() {
        if (this.lifespan > 0) {
            this.lifespan--;
        } else if (this.lifespan == 0) {
            this.flavor = ParticleFlavor.EMPTY;
            this.lifespan = -1;
        }
    }

    public void burn(Map<Direction, Particle> neighbors) {
        int randomAction = StdRandom.uniformInt(10);

        for (Particle particle : neighbors.values()) {
            if (randomAction >= 0 && randomAction < 4) {
                if (particle.flavor == ParticleFlavor.PLANT || particle.flavor == ParticleFlavor.FLOWER) {
                    particle.flavor = this.flavor;
                    particle.lifespan = FIRE_LIFESPAN;
                }
            }
        }
    }
}
