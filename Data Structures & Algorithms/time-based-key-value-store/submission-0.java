
class TimeMap {

    HashMap<String, ArrayList<Integer>> tm;
    HashMap<String, ArrayList<String>> vm;

    public TimeMap() {
        tm = new HashMap<>();
        vm = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        tm.putIfAbsent(key, new ArrayList<>());
        vm.putIfAbsent(key, new ArrayList<>());

        tm.get(key).add(timestamp);
        vm.get(key).add(value);
    }
    
    public String get(String key, int timestamp) {
        if(!tm.containsKey(key)) return "";

        ArrayList<Integer> ts = tm.get(key);
        ArrayList<String> vs = vm.get(key);

        int l = 0, r = ts.size()-1;
        int ans = -1;

        while(l <= r) {
            int mid = l + (r-l)/2;

            if(ts.get(mid) <= timestamp) {
                ans = mid;
                l = mid+1;
            }
            else {
                r = mid-1;
            }
        }

        if(ans == -1) return "";

        return vs.get(ans);
    }
}
