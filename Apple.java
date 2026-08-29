public class Apple {
    float mass;
    float diameter = 1.0f;
    int x, y;
    public static final int SMALL = 0;
    public static final int MEDIUM = 1;
    public static final int LARGE = 2;

    public boolean isTouching(Apple other){
       double xdiff = x - other.x;
       double ydiff = y - other.y;
       double distance = Math.sqrt(xdiff * xdiff + ydiff * ydiff);
       if (distance < diameter / 2 + other.diameter / 2){
        return true;
       } else{
        return false;
       }
    }

    public void printDetails() {
        System.out.println(" mass: " + mass);
        System.out.println(" diameter: " + diameter);
        String niceNames[] = getAppleSizes();
        if (diameter < 5.0f) {
            System.out.println(niceNames[SMALL]);
        } else if (diameter < 10.0f) {
            System.out.println(niceNames[MEDIUM]);
        } else {
            System.out.println(niceNames[LARGE]);
        }
        System.out.println(" position: (" + x + ", " + y + ")");
    }

    public void moveTo(int x, int y){
        System.out.println("Moving apple to " + x + ", " + y);
        //store the new x value
        this.x = x;
        // store the new y value if it is high enough
        if (y > diameter) {
            this.y = y;
        } else {
            // otherwise set y to the height of the apple
            this.y = (int)diameter;
        }
    }

    public static String[] getAppleSizes(){
        // Return names for out constants
        return new String[] {"SMALL", "MEDIUM", "LARGE"};
    }
}
