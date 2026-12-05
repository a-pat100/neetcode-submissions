class TimeMap {

    class Node{
        String value;
        int timestamp;
        Node(String value, int timestamp){
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    HashMap<String, List<Node>> map;

    public TimeMap() {
        map = new HashMap<String, List<Node>>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key)){
            List<Node> values = map.get(key);
            values.add(new Node(value,timestamp));
        }
        else{
            ArrayList<Node> values = new ArrayList<Node>();
            values.add(new Node(value,timestamp));
            map.put(key,values);
        }
    }
    
    public String get(String key, int timestamp) {
        if(map.containsKey(key)){
            List<Node> values = map.get(key);
            return nearestSmallerSearch(values,timestamp,0,values.size()-1);
        }
        else return "";
    }

    public String nearestSmallerSearch(List<Node> values,int timestamp,int start, int end){
        if(end < start) return "";
        int mid = (start+end+1)/2;
        if(values.get(mid).timestamp == timestamp) return values.get(mid).value;
        if(start == end){
            if(values.get(start).timestamp > timestamp){ 
                return "";
            }
            else{
                return values.get(start).value;
            }
        } 
        
        if(values.get(mid).timestamp > timestamp){
            return nearestSmallerSearch(values,timestamp,start,mid-1);
        }
        else{
            return nearestSmallerSearch(values,timestamp,mid,end);
        }
    }










}
