import java.util.HashMap;
import java.util.Map;

import edu.princeton.cs.algs4.StdDraw;

public class ParticleSimulator {
    public Particle[][] particles;
    public int width;
    public int height;

    public static final Map<Character, ParticleFlavor> LETTER_TO_PARTICLE = Map.of(
        's', ParticleFlavor.SAND,
        'b', ParticleFlavor.BARRIER,
        'w', ParticleFlavor.WATER,
        'p', ParticleFlavor.PLANT,
        'f', ParticleFlavor.FIRE,
        '.', ParticleFlavor.EMPTY,
        'n', ParticleFlavor.FOUNTAIN,
        'r', ParticleFlavor.FLOWER
    );


    ParticleSimulator(int width, int height) {
        this.width = width;
        this.height = height;

        this.particles = new Particle[this.width][this.height];
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                this.particles[i][j] = new Particle(ParticleFlavor.EMPTY);
            }
        }
    }

    @Override
    public String toString() {
        // 1. Build a reverse map to look up characters by Flavor
        Map<ParticleFlavor, Character> flavorToChar = new HashMap<>();
        for (Map.Entry<Character, ParticleFlavor> entry : LETTER_TO_PARTICLE.entrySet()) {
            flavorToChar.put(entry.getValue(), entry.getKey());
        }

        StringBuilder sb = new StringBuilder();

        // Have to iterate from the top so that
        // the top particles are shown first.
        for (int y = height - 1; y >= 0; y -= 1) {
            for (int x = 0; x < width; x += 1) {
                Particle p = particles[x][y];
                sb.append(flavorToChar.get(p.flavor));
            }
            sb.append("\n");
        }
        return sb.toString();
    }


    public void drawParticles() {
        for (int x = 0; x < width; x += 1) {
            for (int y = 0; y < height; y += 1) {
                StdDraw.setPenColor(particles[x][y].color());
                StdDraw.filledSquare(x, y, 0.5);
            }
        }
    }

    public boolean validIndex(int x, int y) {
        if (x < 0 || x >= this.width) {
            return false;
        } else if (y < 0 || y >= this.height) {
            return false;
        }
        return true;
    }

    Particle getParticle(int x, int y) {
        return this.validIndex(x, y) ? this.particles[x][y] : new Particle(ParticleFlavor.BARRIER);
    }

    public Map<Direction, Particle> getNeighbors(int x, int y) {
        return Map.of(
            Direction.UP, getParticle(x, y + 1),
            Direction.DOWN, getParticle(x, y - 1),
            Direction.RIGHT, getParticle(x + 1, y),
            Direction.LEFT, getParticle(x - 1, y)
        );
    }

    public void tick() {
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                this.particles[i][j].action(getNeighbors(i, j));
                this.particles[i][j].decrementLifespan();
            }
        }
    }

    public static void main() {
        ParticleSimulator particleSimulator = new ParticleSimulator(150, 150);
        StdDraw.setXscale(0, particleSimulator.width);
        StdDraw.setYscale(0, particleSimulator.height);
        StdDraw.enableDoubleBuffering();
        StdDraw.clear(StdDraw.BLACK);
        ParticleFlavor nextParticleFlavor = ParticleFlavor.SAND;

        while (true) {        
            if (StdDraw.isMousePressed()) {
                int x = (int) StdDraw.mouseX();
                int y = (int) StdDraw.mouseY();
                if (particleSimulator.validIndex(x, y)){
                    particleSimulator.particles[x][y] = new Particle(nextParticleFlavor);
                }
            }

            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                nextParticleFlavor = LETTER_TO_PARTICLE.getOrDefault(key, ParticleFlavor.EMPTY);
            }

            particleSimulator.tick();
            particleSimulator.drawParticles();
            StdDraw.show();
            StdDraw.pause(5);
        }


    }
}
