package Graphs;
import java.util.*;
public class Kruskal_Algorithm {

	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public Kruskal_Algorithm(int v) {
		// TODO Auto-generated constructor stub
		map = new HashMap<>();
		for (int i = 1; i <= v; i++) {
			map.put(i, new HashMap<>());
		}
	}

	public void AddEdge(int v1, int v2, int cost) {
		map.get(v1).put(v2, cost);
		map.get(v2).put(v1, cost);
	}
	
	class EdgePair{
		int e1, e2, cost;
		public EdgePair(int e1, int e2, int cost) {
			this.e1 = e1;
			this.e2 = e2;
			this.cost = cost;
		}
	}
	
	@Override
	public String toString() {
		return map.toString();
	}
	
	public List<EdgePair>  getAllEdge() {
		List<EdgePair> ll = new ArrayList<>();
		for(int e1: map.keySet()) {
			for(int e2: map.get(e1).keySet()) {
				int cost = map.get(e1).get(e2);
				// only add each undirected edge once
				if (e1 < e2) {
					ll.add(new EdgePair(e1, e2, cost));
				}
			}
		}
		return ll;
	}
	
	public void Kruskal_Algo() {
		List<EdgePair> ll= getAllEdge();
		Collections.sort(ll, (a, b) -> a.cost - b.cost);
		DisJoinSet dsu = new DisJoinSet();
		for(int v: map.keySet()) {
			dsu.create(v);
		}
		for(EdgePair e: ll) {
			int re1 = dsu.find(e.e1);
			int re2 = dsu.find(e.e2);
			if(re1 != re2) {
				System.out.println(e.e1 + " -- " + e.e2 + " @ " + e.cost);
				dsu.union(re1, re2);
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Kruskal_Algorithm g = new Kruskal_Algorithm(7);
		g.AddEdge(1, 2, 5);
		g.AddEdge(1, 4, 8);
		g.AddEdge(2, 3, 10);
		g.AddEdge(4, 3, 2);
		g.AddEdge(2, 5, 7);
		g.AddEdge(5, 6, 3);
		g.AddEdge(6, 7, 1);
		g.AddEdge(5, 7, 6);
		System.out.println(g.toString());
		g.Kruskal_Algo();

	}

}