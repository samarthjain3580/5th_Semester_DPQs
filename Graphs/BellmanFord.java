package Graphs;
import java.util.*;
public class BellmanFord {
	
	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public BellmanFord(int v) {
		// TODO Auto-generated constructor stub
		map = new HashMap<>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());
		}
	}

	public void AddEdge(int v1, int v2, int cost) {
		// changed: make the edge directed (only from v1 to v2)
		map.get(v1).put(v2, cost);
	}
	
	class EdgePair {
		int e1, e2, cost;
		
		public EdgePair(int e1, int e2, int cost) {
			this.e1 = e1;
			this.e2 = e2;
			this.cost = cost;
		}
		
		@Override
		public String toString() {
			return "[e1=" + e1 + ", e2=" + e2 + ", cost=" + cost + "]";
		}
	}
	
	public List<EdgePair> getAllEdge() {
		List<EdgePair> ll = new ArrayList<>();
		for(int e1: map.keySet()) {
			for(int e2: map.get(e1).keySet()) {
				int cost = map.get(e1).get(e2);
				ll.add(new EdgePair(e1, e2, cost));
			}
		}
		return ll;
	}
	
	public void BellmanFord_algo() {
		int v = map.size();
		int[] dp = new int[v+1];
		final int INF = 1_000_000_000; // large value to represent infinity
		// initialize distances
		for(int i=1; i<=v; i++) {
			dp[i] = INF;
		}
		dp[1] = 0; // source is vertex 1
		
		List<EdgePair> ll = getAllEdge();
		for(int i=1; i<=v; i++) {
			for(EdgePair e: ll) {
				// avoid relaxing from unreachable vertices
				if (dp[e.e1] == INF) continue;
				if (dp[e.e2] > dp[e.e1] + e.cost) {
					if (i == v) {
						System.out.println("Negative Weight Cycle Detected");
						return;
					}
					dp[e.e2] = dp[e.e1] + e.cost;
				}
			}
		}
		
		for(int i=1; i<dp.length; i++) {
			if (dp[i] == INF) {
				System.out.println("Distance from 1 to " + i + " is: INF");
			} else {
				System.out.println("Distance from 1 to " + i + " is: " + dp[i]);
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BellmanFord bf = new BellmanFord(5);
		bf.AddEdge(1, 2, 8);
		bf.AddEdge(1, 3, 4);
		bf.AddEdge(1, 4, 5);
		bf.AddEdge(2, 5, 2);
		bf.AddEdge(5, 2, 1);
		bf.AddEdge(3, 4, -3);
		bf.AddEdge(4, 5, 4);
		bf.BellmanFord_algo();
	}
}