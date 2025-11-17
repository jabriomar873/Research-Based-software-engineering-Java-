package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Generates random schedules for the hill climbing algorithm. */
public class ScheduleGenerator {

  /**
   * Generates a random schedule for the given jobs and number of machines.
   *
   * @param jobs the jobs to schedule
   * @param numMachines the number of machines
   * @return a random schedule
   */
  public List<List<Integer>> generateSchedule(int[] jobs, int numMachines) {
    List<List<Integer>> schedule = new ArrayList<>();
    if (numMachines <= 0) {
      return schedule;
    }

    for (int i = 0; i < numMachines; i++) {
      schedule.add(new ArrayList<>());
    }

    if (jobs == null || jobs.length == 0) {
      return schedule;
    }

    Random rnd = new Random();
    for (int job : jobs) {
      int machine = rnd.nextInt(numMachines);
      schedule.get(machine).add(job);
    }

    return schedule;
  }

  /**
   * Generate all neighbors of the current schedule by moving a single from one machine to another.
   *
   * @param schedule the current schedule
   * @return a list of all neighbors of the current schedule
   */
  public List<List<List<Integer>>> getNeighbors(List<List<Integer>> schedule) {
    List<List<List<Integer>>> neighbors = new ArrayList<>();
    if (schedule == null || schedule.isEmpty()) {
      return neighbors;
    }

    int machines = schedule.size();

    for (int src = 0; src < machines; src++) {
      List<Integer> srcList = schedule.get(src);
      if (srcList == null || srcList.isEmpty()) {
        continue;
      }
      for (int jobIndex = 0; jobIndex < srcList.size(); jobIndex++) {
        Integer job = srcList.get(jobIndex);
        for (int dst = 0; dst < machines; dst++) {
          if (dst == src) continue;

          // deep copy schedule
          List<List<Integer>> copy = new ArrayList<>();
          for (int i = 0; i < machines; i++) {
            List<Integer> list = schedule.get(i);
            List<Integer> newList = new ArrayList<>();
            if (list != null) newList.addAll(list);
            copy.add(newList);
          }

          // perform move
          copy.get(src).remove(jobIndex);
          copy.get(dst).add(job);

          neighbors.add(copy);
        }
      }
    }

    return neighbors;
  }
}
