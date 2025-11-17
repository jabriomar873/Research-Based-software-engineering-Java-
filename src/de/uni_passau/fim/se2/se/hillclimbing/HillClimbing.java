package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.List;

/** Hill climbing algorithm with restarts to solve the job scheduling problem. */
public final class HillClimbing {

  private final ScheduleGenerator generator;
  private final FitnessFunction fitnessFunction;

  public HillClimbing(ScheduleGenerator generator, FitnessFunction fitnessFunction) {
    this.generator = generator;
    this.fitnessFunction = fitnessFunction;
  }

  /**
   * Optimize the job scheduling problem using the hill climbing algorithm with restarts.
   *
   * @param jobs the jobs to schedule
   * @param numMachines the number of machines
   * @param maxIterations the maximum number of iterations
   * @return the optimal schedule
   */
  public List<List<Integer>> optimize(int[] jobs, int numMachines, int maxIterations) {
    if (numMachines <= 0) {
      return List.of();
    }

    // initial solution
    List<List<Integer>> current = generator.generateSchedule(jobs, numMachines);
    List<List<Integer>> best = current;
    int bestFitness = fitnessFunction.calculateMakespan(best);

    for (int iter = 0; iter < maxIterations; iter++) {
      List<List<List<Integer>>> neighbors = generator.getNeighbors(current);

      // find best neighbor
      List<List<Integer>> bestNeighbor = null;
      int bestNeighborFitness = Integer.MAX_VALUE;
      for (List<List<Integer>> neighbor : neighbors) {
        int f = fitnessFunction.calculateMakespan(neighbor);
        if (f < bestNeighborFitness) {
          bestNeighborFitness = f;
          bestNeighbor = neighbor;
        }
      }

      if (bestNeighbor != null
          && bestNeighborFitness < fitnessFunction.calculateMakespan(current)) {
        current = bestNeighbor;
        if (bestNeighborFitness < bestFitness) {
          bestFitness = bestNeighborFitness;
          best = bestNeighbor;
        }
      } else {
        // restart
        current = generator.generateSchedule(jobs, numMachines);
        int f = fitnessFunction.calculateMakespan(current);
        if (f < bestFitness) {
          bestFitness = f;
          best = current;
        }
      }
    }

    return best;
  }
}
