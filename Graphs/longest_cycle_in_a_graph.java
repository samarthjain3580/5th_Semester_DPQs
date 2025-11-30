package Graphs;
import java.util.*;
public class longest_cycle_in_a_graph {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] edges = {2, -1, 3, 2};
		System.out.println(longestCycle(edges));
	}
	
	public static int longestCycle(int[] edges) {
		int[] indegree = new int[edges.length];
		for(int i=0; i<edges.length; i++) {
			if (edges[i] != -1) {
				indegree[edges[i]]++;
			}
		}
		
		Queue<Integer> q = new LinkedList<>();
		for(int i=0; i<indegree.length; i++) {
			if (indegree[i] == 0) {
				q.add(i);
			}
		}
		boolean[] visited = new boolean[edges.length];
		while(!q.isEmpty()) {
			int e = q.poll();
			visited[e] = true;
			if (edges[e] != -1) {
				indegree[edges[e]]--;
				if (indegree[edges[e]] == 0) {
					q.add(edges[e]);
				}
			}
		}
		
		int ans = -1;
		for(int i=0; i<visited.length; i++) {
			if (visited[i] == false) {
				int c=1;
				visited[i] = true;
				int nbrs = edges[i];
				while (nbrs != i) {
					c++;
					visited[nbrs] = true;
					nbrs = edges[nbrs];
				}
				ans = Math.max(ans, c);
			}
		}
		return ans;
	}
}
