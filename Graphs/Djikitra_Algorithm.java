package Graphs;
import java.util.*;
public class Djikitra_Algorithm {
	
	private HashMap<Integer, HashMap<Integer, Integer>> map;

	public Djikitra_Algorithm(int v) {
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
	
	class DjikitraPair{
		int vtx;
		String acqPath;
		int cost;
		public DjikitraPair(int vtx, String acqPath, int cost) {
			this.vtx =vtx;
			this.acqPath = acqPath;
			this.cost = cost;
		}
		
		@Override 
		public String toString() {
			return "[vtx=" + vtx + ", acqPath=" + acqPath + ", cost=" + cost + "]";
		}
	}
	
	
	
	public void Djikitra() {
		PriorityQueue<DjikitraPair> pq = new PriorityQueue<>((a,b)-> a.cost - b.cost);
		HashSet<Integer> visited = new HashSet<>();
		pq.add(new DjikitraPair(1, "1", 0));
		while(!pq.isEmpty()) {
			//1.remove
			DjikitraPair rp = pq.poll();
			
			//2. ignore if already visited
			if (visited.contains(rp.vtx)) continue;
			
			//3. mark visited
			visited.add(rp.vtx);
			
			//4. self work
			System.out.println(rp);
			
			//5. add unvisited nbrs
			for (int nbrs : map.get(rp.vtx).keySet()) {
				if (!visited.contains(nbrs)) {
					int cost = map.get(rp.vtx).get(nbrs);
					pq.add(new DjikitraPair(nbrs, rp.acqPath + nbrs, rp.cost + map.get(rp.vtx).get(nbrs)));
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Djikitra_Algorithm g = new Djikitra_Algorithm(7);
		g.AddEdge(1, 2, 5);
		g.AddEdge(1, 4, 2);
		g.AddEdge(3, 2, 3);
		g.AddEdge(3, 4, 1);
		g.AddEdge(5, 4, 6);
		g.AddEdge(5, 6, 2);
		g.AddEdge(5, 7, 4);
		g .AddEdge(7, 6, 8);
		g.Djikitra();

	}

}
