class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<vehicle> vehicles = new ArrayList<>();
        for(int i = 0 ; i < position.length; i++){
            vehicles.add(new vehicle(position[i],speed[i]));
        }
        //sort by vehicles.position
        vehicles.sort(
                Comparator.comparing((vehicle v) -> v.position).reversed()
        );
        int fleets = 0;
        double currentTime = 0;
        for(vehicle v:vehicles){
            double time  = (double)(target - v.position)/v.speed;
            if(time > currentTime){
                currentTime = time;
                fleets++;
            }
        }
        return fleets;
    }

    class vehicle{
        int position;
        int speed;
        public vehicle(int position, int speed){
            this.position = position;
            this.speed = speed;
        }
    }
}
