package Graphs;
import java.util.*;
public class MST_01 {
	
	static TreeSet<Integer>[] arr;
	static TreeSet<Integer> set;
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		arr = new TreeSet[n];
		for (int i = 0; i < n; i++) {
			arr[i] = new TreeSet<>();
		}
		for (int i = 0; i < m; i++) {
			int a = sc.nextInt() - 1;
			int b = sc.nextInt() - 1;
			arr[a].add(b);
			arr[b].add(a);
		}
		set = new TreeSet<>();
//		for (HashSet<Integer> a : arr) {
//			System.out.print(a + " ");
//		}
		for (int i = 0; i < n; i++) {
			set.add(i);
		}
		int ans = 0;
		for (int i = 0; i < n; i++) {
			if (set.remove(i)) {
				ans++;
				dfs(i);
			}
		}
		System.out.println(ans - 1);
		sc.close();
 
	}
 
	public static void dfs(int x) {
		List<Integer> ll = new ArrayList<Integer>();
		for (int i : set) {
			if (!arr[x].contains(i)) {
				ll.add(i);
			}
		}
 
		for (int i : ll) {
			set.remove(i);
		}
		for (int i : ll) {
			dfs(i);
		}
 
	}
	
//	public static int prims() {
//		PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> x.cost - y.cost);
//		pq.add(new Pair(1,0));
//		HashSet<Integer> visited = new HashSet<>();
//		int sum = 0;
//		while (!pq.isEmpty()) {
//			// 1. remove
//			Pair rp = pq.remove();
//			// 2. Ignore if already visited
//			if (visited.contains(rp.vtx)) continue;
//			// 3. Mark visited
//			visited.add(rp.vtx);
//			// 4. Self Work
//			sum+=rp.cost;
//			// 5. Add unvisited nbrs
//			for(int nbrs=1; nbrs<=map.size(); nbrs++) {
//				if (!visited.contains(nbrs)) {
//					int cost = 0;
//					if (map.get(rp.vtx).contains(nbrs)) {
//						cost++;
//					}
//					pq.add(new Pair(nbrs, cost));
//				}
//			}
//			
//		}
//		
//		return sum;
//	}
//	static class Pair{
//		int vtx;
//		int cost;
//		public Pair(int vtx, int cost) {
//			this.cost = cost;
//			this.vtx = vtx;
//		}
//	}

}